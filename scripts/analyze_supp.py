#!/usr/bin/env python3
"""Analyze JOT supplementary threshold + mechanism runs. Reads only supplementary JSONs."""
import json, os, re, statistics

BASE = os.path.join(os.path.dirname(__file__), "..", "data", "supplementary")
OUT = os.path.join(BASE, "threshold_summary.txt")

def load(tag):
    with open(os.path.join(BASE, f"jmh_{tag}_threshold.json")) as f:
        return json.load(f)

def stats(entry):
    vals = []
    for fork in entry["primaryMetric"]["rawData"]:
        vals.extend(fork)
    n = len(vals)
    mean = statistics.mean(vals)
    sd = statistics.stdev(vals) if n > 1 else 0.0
    # t_{0.995, df=9} = 3.250 for 99% CI (matches main analysis convention)
    half = 3.250 * sd / (n ** 0.5)
    return mean, mean - half, mean + half, n

rows = {}
for tag in ("jdk21", "jdk25"):
    for e in load(tag):
        bench = e["benchmark"].split(".")[-1]
        hit = e["params"]["hit"]
        m = re.match(r"(switchSealed|switchOpen)(\d+)$", bench)
        strat, n = m.group(1), int(m.group(2))
        mean, lo, hi, cnt = stats(e)
        rows[(tag, strat, n, hit)] = (mean, lo, hi, cnt)

lines = []
lines.append("JOT supplementary threshold summary (ns/op, mean [99% CI], n=10)")
lines.append("Order: JDK25 ran before JDK21 in supplementary window.")
for strat in ("switchSealed", "switchOpen"):
    for hit in ("FIRST", "LAST"):
        lines.append(f"\n== {strat} hit={hit} ==")
        lines.append("N    JDK21 mean [lo,hi]        JDK25 mean [lo,hi]        ratio25/21  verdict")
        for n in (16, 20, 24, 28, 32):
            a = rows[("jdk21", strat, n, hit)]
            b = rows[("jdk25", strat, n, hit)]
            ratio = b[0] / a[0]
            nonoverlap = b[1] > a[2] or a[1] > b[2]
            verdict = "ELEVATED" if (ratio >= 1.05 and nonoverlap and abs(b[0]-a[0]) >= 0.5) else "normal"
            lines.append(f"{n:<4} {a[0]:6.3f} [{a[1]:.3f},{a[2]:.3f}]  {b[0]:6.3f} [{b[1]:.3f},{b[2]:.3f}]  {ratio:7.3f}    {verdict}")

# threshold localization per strat/hit: first N with ELEVATED on JDK25 side
lines.append("\n== Threshold localization (first ELEVATED N) ==")
for strat in ("switchSealed", "switchOpen"):
    for hit in ("FIRST", "LAST"):
        first = None
        for n in (16, 20, 24, 28, 32):
            a = rows[("jdk21", strat, n, hit)]; b = rows[("jdk25", strat, n, hit)]
            if b[0]/a[0] >= 1.05 and b[1] > a[2] and abs(b[0]-a[0]) >= 0.5:
                first = n; break
        lines.append(f"{strat} {hit}: first elevated N = {first}")

# anchor reproducibility vs main matrix frozen values
lines.append("\n== Anchor check vs main matrix (PHASE1 frozen) ==")
anchors = {("switchSealed",32,"FIRST"):(1.160,4.561), ("switchSealed",32,"LAST"):(1.172,4.548),
           ("switchOpen",32,"FIRST"):(1.122,4.569)}
for (strat,n,hit),(m21,m25) in anchors.items():
    a = rows[("jdk21",strat,n,hit)][0]; b = rows[("jdk25",strat,n,hit)][0]
    lines.append(f"{strat}{n} {hit}: supp JDK21 {a:.3f} vs main {m21} ({(a/m21-1)*100:+.1f}%); supp JDK25 {b:.3f} vs main {m25} ({(b/m25-1)*100:+.1f}%)")

text = "\n".join(lines) + "\n"
with open(OUT, "w") as f:
    f.write(text)
print(text)
