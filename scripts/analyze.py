#!/usr/bin/env python3
"""Analyze JMH JSON outputs for JOT dispatch experiment.
Inputs: data/jmh_jdk{21,25}_{primary,secondary,loadonly}.json
Outputs: data/results_long.csv, data/comparisons.csv, data/crossjdk.csv, data/summary.txt
Frozen gates (EXPERIMENT_CONTRACT.md §5): interpretable diff = rel>=5% AND 99% CI disjoint AND abs>=0.5 ns/op.
"""
import json, csv, math, os, re, statistics as st

DATA = os.path.join(os.path.dirname(__file__), "..", "data")
Z99 = 2.5758  # normal approx; with n=10 also report t-based half width below

def t99(n):
    # two-sided 99% t critical values for small df
    table = {1:63.657,2:9.925,3:5.841,4:4.604,5:4.032,6:3.707,7:3.499,8:3.355,9:3.250,10:3.169,12:3.055,15:2.947,20:2.845,30:2.750}
    df = n - 1
    if df in table: return table[df]
    ks = sorted(table)
    for k in ks:
        if k >= df: return table[k]
    return 2.576

def load(tag):
    rows = []
    for part in ["primary", "secondary", "loadonly"]:
        p = os.path.join(DATA, f"jmh_{tag}_{part}.json")
        if not os.path.exists(p):
            print("MISSING", p); continue
        with open(p) as f:
            data = json.load(f)
        for b in data:
            name = b["benchmark"].split(".")[-1]
            params = b.get("params", {})
            pm = b["primaryMetric"]
            raw = []
            for fork in pm.get("rawData", []):
                raw.extend(fork)
            rows.append({
                "jdk": tag, "part": part, "method": name,
                "hit": params.get("hit"), "nullPct": int(params.get("nullPct", -1)),
                "score": pm["score"], "scoreError": pm["scoreError"],
                "unit": pm["scoreUnit"], "raw": raw,
                "n": len(raw),
            })
    return rows

def parse_method(m):
    if m == "loadOnly":
        return ("loadOnly", "none", 0)
    mm = re.match(r"(instanceofPattern|traditional|virtual|visitor|switch)(Open|Sealed)(\d+)$", m)
    return (mm.group(1), mm.group(2).lower(), int(mm.group(3)))

def stats(raw):
    n = len(raw); mean = st.mean(raw)
    sd = st.stdev(raw) if n > 1 else 0.0
    half = t99(n) * sd / math.sqrt(n) if n > 1 else 0.0
    return mean, sd, mean - half, mean + half

def cohen_d(a, b):
    na, nb = len(a), len(b)
    if na < 2 or nb < 2: return 0.0
    va, vb = st.variance(a), st.variance(b)
    sp = math.sqrt(((na-1)*va + (nb-1)*vb) / (na+nb-2))
    return (st.mean(a) - st.mean(b)) / sp if sp > 0 else 0.0

rows = load("jdk21") + load("jdk25")
for r in rows:
    r["strategy"], r["hierarchy"], r["N"] = parse_method(r["method"])
    r["mean"], r["sd"], r["ci99_lo"], r["ci99_hi"] = stats(r["raw"])

with open(os.path.join(DATA, "results_long.csv"), "w", newline="") as f:
    w = csv.writer(f)
    w.writerow(["jdk","part","method","strategy","hierarchy","N","hit","nullPct","n_iter","mean_ns","sd_ns","ci99_lo","ci99_hi","jmh_score","jmh_scoreError"])
    for r in sorted(rows, key=lambda x:(x["jdk"],x["strategy"],x["hierarchy"],x["N"],x["hit"],x["nullPct"])):
        w.writerow([r["jdk"],r["part"],r["method"],r["strategy"],r["hierarchy"],r["N"],r["hit"],r["nullPct"],r["n"],f"{r['mean']:.4f}",f"{r['sd']:.4f}",f"{r['ci99_lo']:.4f}",f"{r['ci99_hi']:.4f}",r["score"],r["scoreError"]])

def interpretable(a, b):
    rel = abs(a["mean"] - b["mean"]) / min(a["mean"], b["mean"])
    disjoint = a["ci99_hi"] < b["ci99_lo"] or b["ci99_hi"] < a["ci99_lo"]
    return rel >= 0.05 and disjoint and abs(a["mean"]-b["mean"]) >= 0.5, rel, disjoint

# pairwise strategy comparisons within (jdk,N,hit,nullPct) on matching hierarchy where applicable
comps = []
from collections import defaultdict
groups = defaultdict(list)
for r in rows:
    if r["strategy"] == "loadOnly": continue
    groups[(r["jdk"], r["N"], r["hit"], r["nullPct"])].append(r)
for key, g in sorted(groups.items()):
    for i in range(len(g)):
        for j in range(i+1, len(g)):
            a, b = g[i], g[j]
            ok, rel, dis = interpretable(a, b)
            comps.append([key[0], key[1], key[2], key[3],
                f"{a['strategy']}/{a['hierarchy']}", f"{b['strategy']}/{b['hierarchy']}",
                f"{a['mean']:.3f}", f"{b['mean']:.3f}", f"{rel*100:.1f}%", f"{cohen_d(a['raw'],b['raw']):.2f}",
                "INTERPRETABLE" if ok else "not-interpretable",
                (a['strategy']+"/"+a['hierarchy']) if a["mean"]<b["mean"] else (b['strategy']+"/"+b['hierarchy'])])
with open(os.path.join(DATA, "comparisons.csv"), "w", newline="") as f:
    w = csv.writer(f)
    w.writerow(["jdk","N","hit","nullPct","A","B","meanA_ns","meanB_ns","rel_diff","cohen_d","gate","faster"])
    w.writerows(comps)

# cross-JDK
cross = []
by = {(r["method"], r["hit"], r["nullPct"], r["jdk"]): r for r in rows}
keys = sorted({(r["method"], r["hit"], r["nullPct"]) for r in rows})
for m, hit, nz in keys:
    a = by.get((m, hit, nz, "jdk21")); b = by.get((m, hit, nz, "jdk25"))
    if not a or not b: continue
    d = cohen_d(b["raw"], a["raw"])
    ratio = b["mean"]/a["mean"]
    band = "negligible" if abs(d)<0.2 else "small" if abs(d)<0.5 else "medium" if abs(d)<0.8 else "large"
    cross.append([m, a["strategy"], a["hierarchy"], a["N"], hit, nz, f"{a['mean']:.3f}", f"{b['mean']:.3f}", f"{ratio:.3f}", f"{d:.2f}", band])
with open(os.path.join(DATA, "crossjdk.csv"), "w", newline="") as f:
    w = csv.writer(f)
    w.writerow(["method","strategy","hierarchy","N","hit","nullPct","jdk21_ns","jdk25_ns","ratio25_21","cohen_d","band"])
    w.writerows(cross)

# summary text: position gradients, rankings per cell, null effects, loadOnly
S = []
S.append(f"total combos: {len(rows)} (jdk21={sum(1 for r in rows if r['jdk']=='jdk21')}, jdk25={sum(1 for r in rows if r['jdk']=='jdk25')})")
S.append(f"interpretable pairwise diffs: {sum(1 for c in comps if c[10]=='INTERPRETABLE')} / {len(comps)}")
S.append("")
S.append("== loadOnly ==")
for r in rows:
    if r["strategy"]=="loadOnly":
        S.append(f"{r['jdk']} hit={r['hit']} null={r['nullPct']}: {r['mean']:.3f} ns [{r['ci99_lo']:.3f},{r['ci99_hi']:.3f}]")
S.append("")
S.append("== position gradients FIRST->LAST (null=0) ==")
idx = {(r["jdk"],r["method"],r["hit"],r["nullPct"]): r for r in rows}
for r in sorted([x for x in rows if x["hit"]=="FIRST" and x["nullPct"]==0 and x["strategy"]!="loadOnly"], key=lambda x:(x["jdk"],x["method"])):
    last = idx.get((r["jdk"], r["method"], "LAST", 0))
    if last:
        inc = (last["mean"]-r["mean"])/r["mean"]*100
        ok,_,_ = interpretable(r,last)
        S.append(f"{r['jdk']} {r['method']}: FIRST {r['mean']:.2f} -> LAST {last['mean']:.2f} ({inc:+.1f}%) {'POSITION-SENSITIVE' if (inc>=20 and ok) else ''}")
S.append("")
S.append("== fastest per cell (N,hit,null=0) ==")
for key, g in sorted(groups.items()):
    if key[3] != 0: continue
    g2 = sorted(g, key=lambda x: x["mean"])
    S.append(f"{key[0]} N={key[1]} {key[2]}: " + " < ".join(f"{x['strategy']}/{x['hierarchy']} {x['mean']:.2f}" for x in g2))
S.append("")
S.append("== null effect (10% vs 0%, N=4/32 LAST/UNIFORM) ==")
for r in sorted([x for x in rows if x["nullPct"]==10 and x["strategy"]!="loadOnly"], key=lambda x:(x["jdk"],x["method"],x["hit"])):
    base = idx.get((r["jdk"], r["method"], r["hit"], 0))
    if base:
        S.append(f"{r['jdk']} {r['method']} {r['hit']}: 0% {base['mean']:.2f} -> 10% {r['mean']:.2f} ({(r['mean']-base['mean'])/base['mean']*100:+.1f}%) d={cohen_d(r['raw'],base['raw']):.2f}")
S.append("")
S.append("== sealed vs open (same strategy/N/hit/null=0) ==")
for r in sorted([x for x in rows if x["hierarchy"]=="sealed" and x["nullPct"]==0], key=lambda x:(x["jdk"],x["method"],x["hit"])):
    om = r["method"].replace("Sealed","Open")
    o = idx.get((r["jdk"], om, r["hit"], 0))
    if o:
        S.append(f"{r['jdk']} {r['strategy']} N={r['N']} {r['hit']}: sealed {r['mean']:.2f} vs open {o['mean']:.2f} ({(r['mean']-o['mean'])/o['mean']*100:+.1f}%)")
S.append("")
S.append("== cross-JDK bands ==")
from collections import Counter
S.append(str(Counter(c[10] for c in cross)))
for c in cross:
    if c[10] in ("medium","large"):
        S.append(f"{c[0]} {c[4]} null={c[5]}: 21={c[6]} 25={c[7]} ratio={c[8]} d={c[9]} {c[10]}")
with open(os.path.join(DATA, "summary.txt"), "w") as f:
    f.write("\n".join(S) + "\n")
print("\n".join(S[:15]))
print("... wrote results_long.csv comparisons.csv crossjdk.csv summary.txt")
