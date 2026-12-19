# Pattern-Matching Dispatch Across JDK 21 and JDK 25 — Replication Package

Replication package for the manuscript *How Java Dispatches Patterns: A Preregistered Cross-JDK Measurement of Pattern-Matching, Virtual, and Visitor Dispatch on JDK 21 and JDK 25* (Jiaxi Zhao, prepared for the Journal of Object Technology).

## Contents

- `data/` — frozen measurement data.
  - `results_long.csv` — 404 configurations (202 per runtime): strategy, hierarchy, branch count, receiver distribution, null share, mean ns/op, 99% CI, Cohen's d inputs.
  - `crossjdk.csv` — 202 matched cross-JDK cells with JDK 25/JDK 21 ratios and effect-size bands.
  - `comparisons.csv` — 1800 pairwise comparisons with preregistered interpretability gates (567 interpretable).
  - `jmh_jdk21_primary.json`, `jmh_jdk25_primary.json` — raw JMH output (iteration-level rawData).
  - `supplementary/` — threshold-window runs (N ∈ {16,20,24,28,32}) and `mech/` compilation-log extracts.
  - `javap_dispatchbench.txt`, `env_record.txt`, `summary.txt` — bytecode listing, environment record, summary.
- `scripts/` — `gen_sources.py` (benchmark source generation), `analyze.py` (main matrix analysis), `gen_supp.py` / `analyze_supp.py` (supplementary window).
- `src/`, `src_supp/` — generated benchmark sources (main and supplementary).
- `figures/` — `make_figures.py` renders all 16 figures from the frozen data and asserts the headline numbers before drawing; rendered PDFs included.
- `manuscript/` — LaTeX source (`jot_dispatch.tex`, `jot.cls`, `references.tex`, `appendix.tex`).
- Reports: `EXPERIMENT_CONTRACT.md` (preregistration), `PHASE1_REPORT.md` (main matrix), `SUPPLEMENTARY_REPORT.md` (threshold + mechanism), `LITERATURE_CHECK.md` (63 verified references), `FIGURE_BRIEF.md`, `JOURNAL_CHECK.md`.

## Reproduce the figures

```bash
python3 figures/make_figures.py   # asserts 404 combos, 4.935->1.155, ratio 3.93, threshold 20-24, plateau 4.44-4.50, 80/80 equivalence
```

## Reproduce the measurements

Requirements: Temurin JDK 21 and JDK 25, JMH 1.37, Maven. Compile the generated sources once with javac 21 (class-file version 65) and run the same bytecode on both runtimes with 2 forks, 5 warmup and 5 measurement iterations, average-time mode. See `EXPERIMENT_CONTRACT.md` for the full protocol and gates, and `data/env_record.txt` for the original environment (AMD Ryzen 7 4800H, WSL2, CPU-pinned isolation).

## Headline results

- Open `instanceof` chain, N=32, LAST: 4.935 ns/op (JDK 21) → 1.155 ns/op (JDK 25); position gradient disappears (folding-consistent, C2 body 528 vs 3160 bytes).
- `switch` pattern matching, N=32: JDK 25/JDK 21 ratio ≈ 3.93 monomorphic; threshold between 20 and 24 branches; generated `typeSwitch` method 361 bytes at N=24 vs HotSpot FreqInlineSize 325 bytes, `inline_fail: hot method too big` in logs; plateau 4.44–4.50 ns/op.
- Traditional cast chain ≡ pattern chain in 80/80 paired cells (0 interpretable differences).
- Monomorphic→polymorphic cliff: virtual dispatch ≈ 11× (1.149 → 12.826 ns/op at N=32, JDK 21).

## License

Data and code are released for research replication. Please cite the manuscript.
