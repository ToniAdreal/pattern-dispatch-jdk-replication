#!/usr/bin/env python3
"""Render all 16 JOT-line figures from frozen data only.

Data sources (read-only):
  data/results_long.csv, data/crossjdk.csv, data/comparisons.csv,
  data/jmh_jdk21_primary.json, data/jmh_jdk25_primary.json,
  data/supplementary/jmh_jdk21_threshold.json,
  data/supplementary/jmh_jdk25_threshold.json,
  data/javap_dispatchbench.txt, data/env_record.txt
Reference layouts: figure_refs_high/ref01..ref16.png (layout/style only,
no numbers taken from them). JDK colors are global: JDK 21 deep blue,
JDK 25 orange-red. Error bars are 99% CIs (ci99_lo/ci99_hi).
"""
import csv
import json
import math
import os
import statistics

import matplotlib
matplotlib.use("Agg")
import matplotlib.pyplot as plt
from matplotlib.patches import FancyBboxPatch, FancyArrowPatch
import numpy as np

ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
DATA = os.path.join(ROOT, "data")
OUT = os.path.join(ROOT, "figures")
os.makedirs(OUT, exist_ok=True)

NAVY = "#1f4e79"
GRAYBLUE = "#7f9dbd"
BRICK = "#b34a3c"
OLIVE = "#6a7f4f"
WARMGRAY = "#8a8378"
ORANGE = "#d95f2b"  # JDK 25

plt.rcParams.update({
    "font.family": "DejaVu Sans",
    "font.size": 9,
    "axes.titlesize": 10,
    "axes.labelsize": 9,
    "xtick.labelsize": 8,
    "ytick.labelsize": 8,
    "legend.fontsize": 7.5,
    "axes.spines.top": False,
    "axes.spines.right": False,
    "axes.edgecolor": WARMGRAY,
    "savefig.dpi": 300,
})

STRATEGIES = ["instanceofPattern", "switch", "traditional", "virtual", "visitor"]
STRAT_LABEL = {
    "instanceofPattern": "instanceof pattern chain",
    "switch": "switch pattern matching",
    "traditional": "traditional cast chain",
    "virtual": "virtual dispatch",
    "visitor": "visitor",
}
STRAT_COLOR = {
    "instanceofPattern": NAVY,
    "switch": BRICK,
    "traditional": GRAYBLUE,
    "virtual": OLIVE,
    "visitor": "#9467bd",
}
STRAT_MARKER = {
    "instanceofPattern": "o",
    "switch": "s",
    "traditional": "^",
    "virtual": "D",
    "visitor": "v",
}
HITS = ["FIRST", "MIDDLE", "LAST"]
NS = [4, 8, 16, 32]


def load_csv(name):
    with open(os.path.join(DATA, name), newline="") as f:
        return list(csv.DictReader(f))


ROWS = load_csv("results_long.csv")
CROSS = load_csv("crossjdk.csv")
COMPS = load_csv("comparisons.csv")
IDX = {}
for r in ROWS:
    key = (r["jdk"], r["strategy"], r["hierarchy"], int(r["N"]), r["hit"], int(r["nullPct"]))
    IDX[key] = r


def cell(jdk, strategy, hierarchy, n, hit, null=0):
    r = IDX[(jdk, strategy, hierarchy, n, hit, null)]
    return float(r["mean_ns"]), float(r["ci99_lo"]), float(r["ci99_hi"])


def save(fig, name):
    path = os.path.join(OUT, name)
    fig.savefig(path, bbox_inches="tight")
    fig.savefig(path.replace(".png", ".pdf"), bbox_inches="tight")
    plt.close(fig)
    print("wrote", name)
    return path


def line_with_ci(ax, xs, series, **kw):
    """series: list of (mean, lo, hi)."""
    ys = [s[0] for s in series]
    yerr = [[s[0] - s[1] for s in series], [s[2] - s[0] for s in series]]
    ax.errorbar(xs, ys, yerr=yerr, capsize=3, lw=1.6, ms=5, **kw)


# ---------------------------------------------------------------- assertions
def assertions():
    assert len(ROWS) == 404, len(ROWS)
    assert sum(1 for r in ROWS if r["jdk"] == "jdk21") == 202
    assert sum(1 for r in ROWS if r["jdk"] == "jdk25") == 202
    m, lo, hi = cell("jdk21", "instanceofPattern", "open", 32, "LAST")
    assert abs(m - 4.935) < 0.01, m
    m25, _, _ = cell("jdk25", "instanceofPattern", "open", 32, "LAST")
    assert abs(m25 - 1.155) < 0.01, m25
    assert abs(m25 / m - 0.234) < 0.005
    s21, _, _ = cell("jdk21", "switch", "sealed", 32, "FIRST")
    s25, _, _ = cell("jdk25", "switch", "sealed", 32, "FIRST")
    assert abs(s25 / s21 - 3.93) < 0.05, s25 / s21
    v1, _, _ = cell("jdk21", "virtual", "open", 32, "FIRST")
    vu, _, _ = cell("jdk21", "virtual", "open", 32, "UNIFORM")
    assert 10.5 < vu / v1 < 11.8, vu / v1
    assert sum(1 for r in COMPS if r["gate"] == "INTERPRETABLE") == 567
    assert len(COMPS) == 1800
    assert len(CROSS) == 202
    # traditional vs pattern: 80 pairs, 0 interpretable
    pairs = 0
    cells80 = [(n, h, 0) for n in NS for h in HITS + ["UNIFORM"]] + \
              [(n, h, 10) for n in (4, 32) for h in ("LAST", "UNIFORM")]
    for jdk in ("jdk21", "jdk25"):
        for hier in ("open", "sealed"):
            for n, hit, null in cells80:
                a = cell(jdk, "traditional", hier, n, hit, null)
                b = cell(jdk, "instanceofPattern", hier, n, hit, null)
                rel = abs(a[0] - b[0]) / min(a[0], b[0])
                overlap = not (a[2] < b[1] or b[2] < a[1])
                assert not (rel >= 0.05 and not overlap and abs(a[0] - b[0]) >= 0.5), (jdk, hier, n, hit, null)
                pairs += 1
    assert pairs == 80, pairs
    print("ASSERTIONS PASS: 404 combos, open-chain 4.935->1.155, switch32 ratio 3.93, "
          "virtual cliff ~11x, 567/1800 gates, 80/80 traditional-pattern equivalence")


# ---------------------------------------------------------------- Fig.1
def fig01():
    fig, ax = plt.subplots(figsize=(7.2, 2.6))
    ax.set_xlim(0, 10)
    ax.set_ylim(0, 3.4)
    ax.axis("off")
    boxes = [
        (0.05, 1.9, 1.25, 0.95, "Source\ngeneration\ngen_sources.py", NAVY),
        (1.55, 1.9, 1.05, 0.95, "javac 21\n(class 65)", NAVY),
        (2.9, 1.9, 1.05, 0.95, "Same\nbytecode", NAVY),
        (4.2, 1.7, 1.8, 1.3, "JMH 1.37\nbenchmarking\n202 combos each", NAVY),
        (6.25, 1.9, 1.05, 0.95, "Raw JMH\nJSON", NAVY),
        (7.6, 1.9, 1.05, 0.95, "analyze.py\nfrozen tables", NAVY),
        (8.95, 1.9, 0.95, 0.95, "Decision\ngates", BRICK),
    ]
    for x, y, w, h, label, color in boxes:
        ax.add_patch(FancyBboxPatch((x, y), w, h, boxstyle="round,pad=0.02,rounding_size=0.04",
                                    fc="white", ec=color, lw=1.6))
        yt = y + h - 0.30 if label.startswith("JMH") else y + h / 2
        ax.text(x + w / 2, yt, label, ha="center", va="center", fontsize=6.2, color=NAVY)
    for i in range(len(boxes) - 1):
        x0 = boxes[i][0] + boxes[i][2]
        x1 = boxes[i + 1][0]
        y = 2.37
        ax.annotate("", xy=(x1, y), xytext=(x0, y),
                    arrowprops=dict(arrowstyle="->", color=NAVY, lw=1.4))
    for j, lab in enumerate(["JDK 21\n21.0.13.1", "JDK 25\n25.0.5.1"]):
        x = 4.32 + j * 0.88
        ax.add_patch(FancyBboxPatch((x, 1.85), 0.78, 0.42, boxstyle="round,pad=0.01,rounding_size=0.03",
                                    fc="#eef3f8", ec=GRAYBLUE, lw=1.1))
        ax.text(x + 0.39, 2.06, lab, ha="center", va="center", fontsize=6.2, color=NAVY)
    ax.add_patch(FancyBboxPatch((3.65, 0.25), 2.9, 1.15, boxstyle="round,pad=0.02,rounding_size=0.04",
                                fc="white", ec=OLIVE, lw=1.4))
    ax.text(5.1, 1.18, "Isolation: sqj-job CPUs 0-3, 6 GiB", ha="center", fontsize=6.6, color=NAVY)
    ax.text(5.1, 0.88, "HEAVY_LOCK serial execution", ha="center", fontsize=6.6, color=NAVY)
    ax.text(5.1, 0.58, "Temurin HotSpot, WSL2 x86-64", ha="center", fontsize=6.6, color=NAVY)
    ax.plot([5.1, 5.1], [1.4, 1.75], color=GRAYBLUE, lw=1.2)
    save(fig, "fig01.png")


# ---------------------------------------------------------------- Fig.2
def fig02():
    fig, ax = plt.subplots(figsize=(7.2, 3.4))
    ax.set_xlim(0, 10)
    ax.set_ylim(0, 4.4)
    ax.axis("off")
    strategies = [
        ("instanceof pattern chain", "if (x instanceof T t) return t.f;"),
        ("switch / sealed", "switch (x) { case T t -> t.f; }"),
        ("switch / open", "switch (x) { case T t -> t.f; default -> -1; }"),
        ("traditional cast chain", "if (x instanceof T) return ((T) x).f;"),
        ("virtual dispatch", "x.op()"),
        ("visitor", "x.accept(visitor)"),
    ]
    for i, (name, code) in enumerate(strategies):
        y = 3.55 - i * 0.52
        ax.add_patch(FancyBboxPatch((0.1, y), 3.1, 0.44, boxstyle="round,pad=0.01,rounding_size=0.03",
                                    fc="white", ec=NAVY, lw=1.2))
        ax.text(0.22, y + 0.22, name, fontsize=7.0, color=NAVY, va="center", weight="bold")
        ax.text(3.32, y + 0.22, code, fontsize=5.6, color="#333333", va="center", family="DejaVu Sans Mono")
    factors = [
        ("Branches N", "4 / 8 / 16 / 32", "RQ1"),
        ("Hit position", "FIRST / MID / LAST / UNIFORM", "RQ2"),
        ("Runtime", "JDK 21 / 25, same bytecode", "RQ3"),
        ("Null share", "0% / 10%", "RQ4"),
        ("Hierarchy", "sealed / open", "RQ4"),
    ]
    for i, (name, vals, rq) in enumerate(factors):
        y = 3.55 - i * 0.62
        ax.add_patch(FancyBboxPatch((7.3, y), 2.6, 0.54, boxstyle="round,pad=0.01,rounding_size=0.03",
                                    fc="#f4f7fa", ec=GRAYBLUE, lw=1.2))
        ax.text(7.42, y + 0.36, name, fontsize=7.4, color=NAVY, weight="bold")
        ax.text(7.42, y + 0.14, vals, fontsize=5.7, color="#333333")
        ax.text(9.78, y + 0.27, rq, fontsize=7.4, color=BRICK, ha="right", weight="bold")
    ax.text(0.1, 4.15, "Six dispatch strategies (code forms)", fontsize=8.5, color=NAVY, weight="bold")
    ax.text(7.3, 4.15, "Crossed factors", fontsize=8.5, color=NAVY, weight="bold")
    ax.annotate("", xy=(7.25, 2.2), xytext=(7.05, 2.2),
                arrowprops=dict(arrowstyle="->", color=WARMGRAY, lw=1.2, ls="--"))
    save(fig, "fig02.png")


# ---------------------------------------------------------------- Fig.3
def fig03():
    fig, ax = plt.subplots(figsize=(3.6, 2.8))
    xs = [0, 1, 2]
    combos = [("open", 32, NAVY, "o"), ("open", 16, GRAYBLUE, "s"),
              ("sealed", 32, BRICK, "^"), ("sealed", 16, OLIVE, "D")]
    for hier, n, color, marker in combos:
        series = [cell("jdk21", "instanceofPattern", hier, n, h) for h in HITS]
        line_with_ci(ax, xs, series, color=color, marker=marker, label=f"{hier}, N={n}")
    ax.set_xticks(xs)
    ax.set_xticklabels(["FIRST", "MIDDLE", "LAST"])
    ax.set_xlabel("Hit position")
    ax.set_ylabel("ns/op")
    ax.set_title("JDK 21 instanceof pattern chains", loc="left")
    ax.legend(frameon=False, loc="upper left")
    ax.grid(axis="y", color="#e5e5e5", lw=0.6)
    save(fig, "fig03.png")


# ---------------------------------------------------------------- Fig.4
def fig04():
    fig, ax = plt.subplots(figsize=(3.6, 2.8))
    xs = [0, 1, 2]
    for strat, ls in [("instanceofPattern", "-"), ("traditional", "--")]:
        for jdk, color in [("jdk21", NAVY), ("jdk25", ORANGE)]:
            series = [cell(jdk, strat, "open", 32, h) for h in HITS]
            lab = f"{'pattern' if strat=='instanceofPattern' else 'traditional'}, {'JDK 21' if jdk=='jdk21' else 'JDK 25'}"
            line_with_ci(ax, xs, series, color=color, ls=ls, marker="o",
                         markerfacecolor="white" if strat == "traditional" else color, label=lab)
    ax.set_xticks(xs)
    ax.set_xticklabels(["FIRST", "MIDDLE", "LAST"])
    ax.set_xlabel("Hit position (open hierarchy, N=32)")
    ax.set_ylabel("ns/op")
    ax.set_title("Open-chain position gradient vanishes on JDK 25", loc="left")
    ax.legend(frameon=False)
    ax.grid(axis="y", color="#e5e5e5", lw=0.6)
    save(fig, "fig04.png")


# ---------------------------------------------------------------- Fig.5
def threshold_series():
    """Return dict[(hier,hit)][jdk] -> {N:(mean,lo,hi)} from supplementary JSONs."""
    out = {}
    for jdk, fname in [("jdk21", "jmh_jdk21_threshold.json"), ("jdk25", "jmh_jdk25_threshold.json")]:
        data = json.load(open(os.path.join(DATA, "supplementary", fname)))
        for e in data:
            bench = e["benchmark"].split(".")[-1]
            hier = "sealed" if "Sealed" in bench else "open"
            n = int(bench.replace("switchSealed", "").replace("switchOpen", ""))
            hit = e["params"]["hit"]
            raw = [v for fork in e["primaryMetric"]["rawData"] for v in fork]
            mean = statistics.mean(raw)
            sd = statistics.stdev(raw)
            half = 3.250 * sd / math.sqrt(len(raw))  # t(0.995,9)=3.250
            out.setdefault((hier, hit), {}).setdefault(jdk, {})[n] = (mean, mean - half, mean + half)
    return out


def fig05():
    thr = threshold_series()
    # assertions on threshold localization
    for (hier, hit), d in thr.items():
        r20 = d["jdk25"][20][0] / d["jdk21"][20][0]
        r24 = d["jdk25"][24][0] / d["jdk21"][24][0]
        assert r20 < 1.1, (hier, hit, r20)
        assert r24 > 2.2, (hier, hit, r24)
        assert 4.44 <= d["jdk25"][24][0] <= 4.51
    print("Fig.5 assertions PASS: threshold between N=20 and N=24 in all four cells; JDK 25 plateau 4.44-4.50")
    fig, axes = plt.subplots(1, 2, figsize=(7.2, 2.9), gridspec_kw={"width_ratios": [1.25, 1]})
    ax = axes[0]
    # main-matrix ratios for N=4,8,16,32 (LAST) + supplementary ratios 20,24,28
    for hier, color, marker in [("sealed", BRICK, "s"), ("open", NAVY, "o")]:
        main_ns, main_r = [], []
        for n in NS:
            a = cell("jdk21", "switch", hier, n, "LAST")[0]
            b = cell("jdk25", "switch", hier, n, "LAST")[0]
            main_ns.append(n)
            main_r.append(b / a)
        ax.plot(main_ns, main_r, color=color, marker=marker, lw=1.6, ms=5,
                label=f"switch/{hier}, main matrix")
        d = thr[(hier, "LAST")]
        supp_ns = [20, 24, 28]
        supp_r = [d["jdk25"][n][0] / d["jdk21"][n][0] for n in supp_ns]
        ax.plot(supp_ns, supp_r, color=color, marker=marker, mfc="white", lw=1.2, ls="--",
                label=f"switch/{hier}, supplementary window")
        anch_ns = [16, 32]
        anch_r = [d["jdk25"][n][0] / d["jdk21"][n][0] for n in anch_ns]
        ax.plot(anch_ns, anch_r, color=color, marker=marker, mfc="white", lw=0, ms=5)
    ax.axvspan(20, 24, color="#f2e3c9", alpha=0.7, zorder=0)
    ax.text(22, 3.92, "threshold\n20-24", ha="center", fontsize=7, color="#7a5b1e")
    ax.axhline(1.0, color=WARMGRAY, lw=0.9)
    ax.set_xscale("log", base=2)
    ax.set_xticks([4, 8, 16, 20, 24, 28, 32])
    ax.get_xaxis().set_major_formatter(matplotlib.ticker.ScalarFormatter())
    ax.set_xlabel("Branches N (LAST, null=0)")
    ax.set_ylabel("JDK 25 / JDK 21 mean ratio")
    ax.set_title("(a) Switch ratio by branch count", loc="left")
    ax.legend(frameon=False, fontsize=6.8, loc="center left", bbox_to_anchor=(0.02, 0.60))
    ax.grid(axis="y", color="#e5e5e5", lw=0.6)
    ax2 = axes[1]
    for hier, ls in [("sealed", "-"), ("open", "--")]:
        d = thr[(hier, "LAST")]
        ns = sorted(d["jdk21"].keys())
        line_with_ci(ax2, ns, [d["jdk21"][n] for n in ns], color=NAVY, ls=ls, marker="o",
                     label=f"{hier}, JDK 21")
        line_with_ci(ax2, ns, [d["jdk25"][n] for n in ns], color=ORANGE, ls=ls, marker="s",
                     label=f"{hier}, JDK 25")
    ax2.axvspan(20, 24, color="#f2e3c9", alpha=0.7, zorder=0)
    ax2.set_xticks([16, 20, 24, 28, 32])
    ax2.set_xlabel("Branches N (supplementary window, LAST)")
    ax2.set_ylabel("ns/op")
    ax2.set_title("(b) Same-window absolute means", loc="left")
    ax2.legend(frameon=False, fontsize=6.8, loc="center right", bbox_to_anchor=(0.99, 0.40))
    ax2.grid(axis="y", color="#e5e5e5", lw=0.6)
    save(fig, "fig05.png")


# ---------------------------------------------------------------- Fig.6/7
def uniform_series(jdk):
    plan = [("instanceofPattern", "open"), ("instanceofPattern", "sealed"),
            ("switch", "sealed"), ("switch", "open"),
            ("traditional", "open"), ("virtual", "open"), ("visitor", "open")]
    out = []
    for strat, hier in plan:
        series = [cell(jdk, strat, hier, n, "UNIFORM") for n in NS]
        label = f"{STRAT_LABEL[strat]} ({hier})" if strat in ("instanceofPattern", "switch") else STRAT_LABEL[strat]
        color = STRAT_COLOR[strat] if hier == "open" or strat == "switch" else GRAYBLUE
        out.append((label, series, color, STRAT_MARKER[strat]))
    return out


def fig06():
    fig, ax = plt.subplots(figsize=(3.6, 2.9))
    for label, series, color, marker in uniform_series("jdk21"):
        line_with_ci(ax, NS, series, color=color, marker=marker, label=label)
    ax.set_xscale("log", base=2)
    ax.set_xticks(NS)
    ax.get_xaxis().set_major_formatter(matplotlib.ticker.ScalarFormatter())
    ax.set_yscale("log")
    ax.set_xlabel("Branches N (UNIFORM, JDK 21)")
    ax.set_ylabel("ns/op (log scale)")
    ax.set_title("Polymorphic scaling, JDK 21", loc="left")
    ax.set_ylim(1.2, 90)
    ax.legend(frameon=True, facecolor="white", framealpha=0.9, edgecolor="none", fontsize=6.6, loc="upper left")
    ax.grid(axis="y", color="#e5e5e5", lw=0.6, which="both")
    save(fig, "fig06.png")


def fig07():
    fig, axes = plt.subplots(1, 2, figsize=(7.2, 2.9), sharey=True)
    for ax, jdk in zip(axes, ["jdk21", "jdk25"]):
        for label, series, color, marker in uniform_series(jdk):
            line_with_ci(ax, NS, series, color=color, marker=marker, label=label)
        ax.set_xscale("log", base=2)
        ax.set_xticks(NS)
        ax.get_xaxis().set_major_formatter(matplotlib.ticker.ScalarFormatter())
        ax.set_yscale("log")
        ax.set_xlabel("Branches N (UNIFORM)")
        ax.set_title("JDK 21" if jdk == "jdk21" else "JDK 25", loc="left")
        ax.grid(axis="y", color="#e5e5e5", lw=0.6, which="both")
    axes[0].set_ylabel("ns/op (log scale)")
    axes[0].set_ylim(1.2, 90)
    axes[0].legend(frameon=True, facecolor="white", framealpha=0.9, edgecolor="none", fontsize=6.6, loc="upper left")
    save(fig, "fig07.png")


# ---------------------------------------------------------------- Fig.8
def fig08():
    plan = [("instanceofPattern", "open", "pattern chain"), ("instanceofPattern", "sealed", "pattern (sealed)"),
            ("switch", "sealed", "switch (sealed)"), ("switch", "open", "switch (open)"),
            ("traditional", "open", "traditional chain"), ("virtual", "open", "virtual"),
            ("visitor", "open", "visitor")]
    fig, ax = plt.subplots(figsize=(3.8, 2.9))
    x = np.arange(len(plan))
    w = 0.38
    first = [cell("jdk21", s, h, 32, "FIRST")[0] for s, h, _ in plan]
    uni = [cell("jdk21", s, h, 32, "UNIFORM")[0] for s, h, _ in plan]
    ax.bar(x - w / 2, first, w, color=GRAYBLUE, label="FIRST (monomorphic)")
    ax.bar(x + w / 2, uni, w, color=NAVY, label="UNIFORM (polymorphic)")
    for i, (f, u) in enumerate(zip(first, uni)):
        ax.text(i, u + 0.35, f"{u/f:.1f}x", ha="center", fontsize=7, color=BRICK)
    ax.set_xticks(x)
    ax.set_xticklabels([p[2] for p in plan], rotation=28, ha="right")
    ax.set_ylabel("ns/op (JDK 21, N=32)")
    ax.set_title("Monomorphic to polymorphic cliff", loc="left")
    ax.legend(frameon=False)
    ax.grid(axis="y", color="#e5e5e5", lw=0.6)
    save(fig, "fig08.png")


# ---------------------------------------------------------------- Fig.9
def fig09():
    fig, axes = plt.subplots(1, 2, figsize=(7.2, 2.9), sharex=True, sharey=True)
    for ax, jdk in zip(axes, ["jdk21", "jdk25"]):
        for hier, color, marker in [("open", NAVY, "o"), ("sealed", BRICK, "s")]:
            xs, ys = [], []
            for n in NS:
                for hit in HITS + ["UNIFORM"]:
                    xs.append(cell(jdk, "traditional", hier, n, hit)[0])
                    ys.append(cell(jdk, "instanceofPattern", hier, n, hit)[0])
            ax.scatter(xs, ys, s=26, color=color, marker=marker, alpha=0.85, label=hier)
        lim = [0.9, 8.2]
        ax.plot(lim, lim, color=WARMGRAY, lw=1.0, ls="--")
        ax.set_xlim(lim)
        ax.set_ylim(lim)
        ax.set_xlabel("traditional chain mean (ns/op)")
        ax.set_title("JDK 21" if jdk == "jdk21" else "JDK 25", loc="left")
        ax.grid(color="#e5e5e5", lw=0.6)
        ax.legend(frameon=False)
    axes[0].set_ylabel("pattern chain mean (ns/op)")
    save(fig, "fig09.png")


# ---------------------------------------------------------------- Fig.10
def fig10():
    fig, axes = plt.subplots(1, 2, figsize=(7.2, 3.1), sharey=True)
    strats = ["instanceofPattern", "switch", "traditional", "virtual", "visitor"]
    rows = [(s, n) for s in strats for n in NS]
    hits = HITS + ["UNIFORM"]
    for ax, jdk in zip(axes, ["jdk21", "jdk25"]):
        mat = np.zeros((len(rows), len(hits)))
        for i, (s, n) in enumerate(rows):
            for j, hit in enumerate(hits):
                sealed = cell(jdk, s, "sealed", n, hit)[0]
                open_ = cell(jdk, s, "open", n, hit)[0]
                mat[i, j] = (sealed - open_) / open_ * 100
        im = ax.imshow(mat, cmap="RdBu_r", vmin=-80, vmax=80, aspect="auto")
        ax.set_xticks(range(len(hits)))
        ax.set_xticklabels(hits, rotation=20)
        ax.set_yticks(range(len(rows)))
        ax.set_yticklabels([f"{STRAT_LABEL[s]} N={n}" for s, n in rows], fontsize=6.2)
        ax.set_title("JDK 21" if jdk == "jdk21" else "JDK 25", loc="left")
        for i in range(len(rows)):
            for j in range(len(hits)):
                if abs(mat[i, j]) >= 20:
                    ax.text(j, i, f"{mat[i,j]:.0f}", ha="center", va="center", fontsize=5.8, color="white")
    fig.colorbar(im, ax=axes, shrink=0.9, label="(sealed - open) / open (%)")
    save(fig, "fig10.png")


# ---------------------------------------------------------------- Fig.11
def fig11():
    fig, ax = plt.subplots(figsize=(7.2, 3.3))
    order = ["instanceofPattern", "traditional", "switch", "virtual", "visitor"]
    xpos = 0
    xticks, xlabels = [], []
    for s in order:
        sub = [r for r in CROSS if r["strategy"] == s]
        sub.sort(key=lambda r: (int(r["N"]), r["hit"], r["hierarchy"]))
        xs = list(range(xpos, xpos + len(sub)))
        ys = [float(r["ratio25_21"]) for r in sub]
        ax.scatter(xs, ys, s=18, color=STRAT_COLOR[s], label=STRAT_LABEL[s], alpha=0.85)
        xticks.append(xpos + len(sub) / 2 - 0.5)
        xlabels.append(STRAT_LABEL[s])
        xpos += len(sub) + 3
    ax.axhline(1.0, color=WARMGRAY, lw=1.0)
    ax.set_yscale("log")
    ax.set_yticks([0.25, 0.5, 1, 2, 4])
    ax.get_yaxis().set_major_formatter(matplotlib.ticker.ScalarFormatter())
    ax.set_xticks(xticks)
    ax.set_xticklabels(xlabels, rotation=12, ha="right")
    ax.set_ylabel("JDK 25 / JDK 21 ratio (log scale)")
    ax.set_title("Cross-JDK ratios for all 202 matched cells", loc="left")
    ax.annotate("open-chain monomorphic\nimprovement (0.23-0.44)", xy=(18, 0.24), xytext=(36, 0.26),
                fontsize=7, color=NAVY, arrowprops=dict(arrowstyle="->", color=NAVY, lw=0.9))
    ax.annotate("switch N=32 regression\n(3.9-4.1)", xy=(97, 4.0), xytext=(124, 3.5),
                fontsize=7, color=BRICK, arrowprops=dict(arrowstyle="->", color=BRICK, lw=0.9))
    ax.legend(frameon=False, fontsize=7, loc="upper center", bbox_to_anchor=(0.5, -0.20), ncol=5)
    ax.grid(axis="y", color="#e5e5e5", lw=0.6, which="both")
    save(fig, "fig11.png")


# ---------------------------------------------------------------- Fig.12
def fig12():
    plan = [("instanceofPattern", "open", "pattern open"), ("switch", "sealed", "switch sealed"),
            ("virtual", "open", "virtual"), ("visitor", "open", "visitor")]
    fig, axes = plt.subplots(1, 2, figsize=(7.2, 2.9), sharey=True)
    for ax, jdk in zip(axes, ["jdk21", "jdk25"]):
        labels, v0, v10 = [], [], []
        for s, h, lab in plan:
            for n in (4, 32):
                labels.append(f"{lab}\nN={n}")
                v0.append(cell(jdk, s, h, n, "UNIFORM", 0)[0])
                v10.append(cell(jdk, s, h, n, "UNIFORM", 10)[0])
        x = np.arange(len(labels))
        w = 0.38
        ax.bar(x - w / 2, v0, w, color=GRAYBLUE, label="null 0%")
        ax.bar(x + w / 2, v10, w, color=BRICK, label="null 10%")
        for i, (a, b) in enumerate(zip(v0, v10)):
            pct = (b - a) / a * 100
            ax.text(i, max(a, b) + 0.3, f"{pct:+.0f}%", ha="center", fontsize=6.6,
                    color=OLIVE if pct < 0 else BRICK)
        ax.set_xticks(x)
        ax.set_xticklabels(labels, fontsize=6.2, rotation=28, ha="right")
        ax.set_title("JDK 21" if jdk == "jdk21" else "JDK 25", loc="left")
        ax.grid(axis="y", color="#e5e5e5", lw=0.6)
    axes[0].set_ylabel("ns/op (UNIFORM)")
    axes[0].legend(frameon=False)
    save(fig, "fig12.png")


# ---------------------------------------------------------------- Fig.13
def raw_iterations(jdk, method, hit, null=0):
    data = json.load(open(os.path.join(DATA, f"jmh_{jdk}_primary.json")))
    for e in data:
        if e["benchmark"].endswith("." + method) and e["params"]["hit"] == hit and int(e["params"]["nullPct"]) == null:
            return [v for fork in e["primaryMetric"]["rawData"] for v in fork]
    raise KeyError((jdk, method, hit))


def fig13():
    cells = [
        ("instanceofPatternOpen32", "LAST", "pattern open32 LAST"),
        ("switchSealed32", "FIRST", "switch sealed32 FIRST"),
        ("virtualOpen32", "UNIFORM", "virtual open32 UNIFORM"),
    ]
    fig, ax = plt.subplots(figsize=(7.2, 2.9))
    y = 0
    yticks, ylabels = [], []
    for method, hit, lab in cells:
        for jdk, color in [("jdk21", NAVY), ("jdk25", ORANGE)]:
            vals = raw_iterations(jdk, method, hit)
            assert len(vals) == 10
            jitter = np.random.default_rng(7).normal(0, 0.05, len(vals))
            ax.scatter(vals, np.full(len(vals), y) + jitter, s=22, color=color, alpha=0.85)
            m = statistics.mean(vals)
            sd = statistics.stdev(vals)
            half = 3.250 * sd / math.sqrt(len(vals))
            ax.plot([m - half, m + half], [y, y], color=color, lw=2.2)
            ax.scatter([m], [y], s=55, color=color, marker="D", zorder=5)
            yticks.append(y)
            ylabels.append(f"{lab}, {'JDK 21' if jdk=='jdk21' else 'JDK 25'}")
            y += 1
        y += 0.6
    ax.set_yticks(yticks)
    ax.set_yticklabels(ylabels, fontsize=7.4)
    ax.set_xlabel("Iteration mean (ns/op); diamond = cell mean, bar = 99% CI")
    ax.set_title("Iteration-level separation in key cells", loc="left")
    ax.grid(axis="x", color="#e5e5e5", lw=0.6)
    save(fig, "fig13.png")


# ---------------------------------------------------------------- Fig.14
def javap_snippet(method, max_lines=14):
    lines = open(os.path.join(DATA, "javap_dispatchbench.txt")).read().splitlines()
    start = None
    for i, ln in enumerate(lines):
        if f"public int {method}();" in ln:
            start = i
            break
    assert start is not None, method
    body = []
    for ln in lines[start + 2:]:
        if ln.strip().startswith("public int") or (ln.strip() == "" and body):
            break
        body.append(ln.rstrip())
        if len(body) >= 40:
            break
    # keep the dispatch-relevant window
    keep = []
    for ln in body:
        s = ln.strip()
        if any(k in s for k in ("invokedynamic", "instanceof", "checkcast", "typeSwitch", "lookupswitch", "tableswitch")):
            keep.append(s)
    return keep[:max_lines]


def fig14():
    sw = javap_snippet("switchSealed32")
    ip = javap_snippet("instanceofPatternOpen32", max_lines=10)
    assert any("typeSwitch" in s for s in sw), sw
    assert any("instanceof" in s for s in ip), ip

    def short(line):
        s = " ".join(line.split())
        if "//" in s:
            code = s.split("//")[0].strip()
            tok = s.split("//")[1].strip().split()[-1]
            tok = tok.split("/")[-1] if len(tok) > 20 else tok
            s = code + "  // " + tok
        if len(s) > 56:
            s = s[:53].rsplit(" ", 1)[0] + " ..."
        return s

    fig, axes = plt.subplots(2, 1, figsize=(7.2, 3.4))
    for ax, title, lines in [
        (axes[0], "switchSealed32: invokedynamic typeSwitch + tableswitch", sw),
        (axes[1], "instanceofPatternOpen32: instanceof / checkcast sequence (first branches)", ip),
    ]:
        ax.axis("off")
        ax.set_title(title, loc="left", fontsize=8.6, color=NAVY)
        text = "\n".join(short(ln) for ln in lines)
        ax.text(0.01, 0.98, text, transform=ax.transAxes, va="top", ha="left",
                fontsize=6.2, family="DejaVu Sans Mono",
                bbox=dict(boxstyle="round,pad=0.4", fc="#f7f9fb", ec=GRAYBLUE))
    fig.text(0.5, 0.01, "Same javac-21 bytecode on both runtimes; cross-JDK differences are runtime (JIT / bootstrap) effects.",
             ha="center", fontsize=7.4, color=BRICK)
    save(fig, "fig14.png")


# ---------------------------------------------------------------- Fig.15
def fig15():
    # JDK 21 face: rows = strategy pairs, cols = N x hit (null=0)
    strats = ["instanceofPattern/open", "instanceofPattern/sealed", "switch/open", "switch/sealed",
              "traditional/open", "traditional/sealed", "virtual/open", "virtual/sealed",
              "visitor/open", "visitor/sealed"]
    pairs = [(strats[i], strats[j]) for i in range(len(strats)) for j in range(i + 1, len(strats))]
    cols = [(n, h) for n in NS for h in HITS + ["UNIFORM"]]
    comp = {}
    for r in COMPS:
        if r["jdk"] == "jdk21" and int(r["nullPct"]) == 0:
            comp[(int(r["N"]), r["hit"], r["A"], r["B"])] = r
    mat = np.zeros((len(pairs), len(cols)))
    for i, (a, b) in enumerate(pairs):
        for j, (n, h) in enumerate(cols):
            r = comp.get((n, h, a, b)) or comp.get((n, h, b, a))
            if r is None:
                mat[i, j] = np.nan
            elif r["gate"] != "INTERPRETABLE":
                mat[i, j] = 0
            else:
                mat[i, j] = 1 if r["faster"] == a else -1
    fig, ax = plt.subplots(figsize=(7.2, 6.6))
    cmap = matplotlib.colors.ListedColormap([BRICK, "#e8e8e8", NAVY])
    cmap.set_bad("white")
    ax.pcolormesh(np.arange(len(cols) + 1), np.arange(len(pairs) + 1), mat,
                  cmap=cmap, vmin=-1, vmax=1, edgecolors="white", linewidths=0.4)
    ax.invert_yaxis()
    ax.set_xticks([i + 0.5 for i in range(len(cols))])
    ax.set_xticklabels([f"N={n}\n{h}" for n, h in cols], fontsize=6.2)
    ax.set_yticks([i + 0.5 for i in range(len(pairs))])
    short = lambda t: t.replace("instanceofPattern", "pattern").replace("traditional", "trad.")
    ax.set_yticklabels([f"{short(a)} vs {short(b)}" for a, b in pairs], fontsize=5.4)
    ax.tick_params(length=0)
    ax.set_title("Interpretable-difference map, JDK 21 (null=0); blue = row strategy faster, red = column strategy faster",
                 loc="left", fontsize=8.2)
    save(fig, "fig15.png")


# ---------------------------------------------------------------- Fig.16
def fig16():
    fig, ax = plt.subplots(figsize=(3.8, 2.9))
    for s in ["instanceofPattern", "traditional", "switch", "virtual", "visitor"]:
        sub = [r for r in CROSS if r["strategy"] == s]
        xs = [math.log2(float(r["ratio25_21"])) for r in sub]
        ys = [float(r["cohen_d"]) for r in sub]
        ax.scatter(xs, ys, s=20, color=STRAT_COLOR[s], marker=STRAT_MARKER[s],
                   label=STRAT_LABEL[s], alpha=0.85)
    ax.axhspan(-50, 50, color="#f2f2f2", zorder=0)
    ax.axhline(50, color=WARMGRAY, lw=0.8, ls="--")
    ax.axhline(-50, color=WARMGRAY, lw=0.8, ls="--")
    ax.text(0.45, 290, "|d| > 50: saturated\n(low iteration SD)", fontsize=7, color="#555555")
    ax.axvline(0, color=WARMGRAY, lw=0.9)
    ax.set_xlabel("log2(JDK 25 / JDK 21 mean ratio)")
    ax.set_ylabel("Cohen's d")
    ax.set_title("Effect size vs mean ratio (202 cells)", loc="left")
    ax.legend(frameon=False, fontsize=6.8)
    ax.grid(color="#e5e5e5", lw=0.6)
    save(fig, "fig16.png")


def main():
    assertions()
    fig01(); fig02(); fig03(); fig04(); fig05(); fig06(); fig07(); fig08()
    fig09(); fig10(); fig11(); fig12(); fig13(); fig14(); fig15(); fig16()
    print("ALL 16 FIGURES RENDERED")


if __name__ == "__main__":
    main()
