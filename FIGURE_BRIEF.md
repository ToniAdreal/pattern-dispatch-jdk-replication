# FIGURE_BRIEF — JOT 线：跨 JDK 模式匹配派发性能（16 图）

通用规则（每图适用）：参考图由 ChatGPT「图片生成器」出（指令须含「图片生成器」一词、High 档位、逐张输出），参考图只定版式与视觉风格，数据一律由脚本自冻结结果（data/results_long.csv、data/crossjdk.csv、data/comparisons.csv）渲染，绝不从生成图取数；图注写明数据来源文件与过滤条件。误差线为 99% CI（ci99_lo/ci99_hi 字段）。两 JDK 配色全局一致（JDK 21 深蓝、JDK 25 橙红），六种派发方式标记全局一致。所有数值图 y 轴为 ns/op（对数轴须在图注标明）。

## Fig.1 系统框架图（无数据，版式图）

- 标题：Experimental system: one bytecode, two runtimes
- 图型：系统框架图（流水线框图）
- 内容：源码生成器（scripts/gen_sources.py）→ javac 21 编译（class 65）→ 同一字节码 → JMH 1.37 在 JDK 21 / JDK 25 各跑 202 组合 → 原始 JSON → analyze.py → 冻结表与判定门槛。侧栏标注隔离条件（sqj-job 0-3 核、HEAVY_LOCK、Temurin 版本）。
- 数据源：无（结构图）；版本号取 data/env_record.txt。
- 正文引用：实验设置节首图。

## Fig.2 研究逻辑图（无数据，版式图）

- 标题：Dispatch strategies and the factors that modulate them
- 图型：研究逻辑图（因素×方式矩阵示意）
- 内容：六种派发方式（instanceof 模式链、switch/sealed、switch/open、传统强转链、虚派发、visitor）的代码形态小图，交叉因素轴：分支数 N（4/8/16/32）、命中位置（FIRST/MIDDLE/LAST/UNIFORM）、null（0/10%）、层级（sealed/open）、JDK（21/25）；标注 RQ1–RQ4 对应关系。
- 数据源：无（结构图）；代码形态取 src/jot/bench/DispatchBench.java。
- 正文引用：研究问题与设计节。

## Fig.3 单态位置梯度（JDK 21，open 对 sealed 链）

- 图型：折线图（x=命中位置 FIRST/MIDDLE/LAST，y=ns/op，线=instanceofPattern open/sealed × N=16/32）
- 数据源：data/results_long.csv，过滤 jdk=jdk21、strategy=instanceofPattern、nullPct=0、N∈{16,32}，字段 mean_ns、ci99_lo、ci99_hi。
- 结论：open 链线性爬升（N=32：1.173→2.872→4.935），sealed 链平坦（1.172→1.171→1.180）。
- 正文引用：RQ2 结果段。

## Fig.4 跨 JDK 位置梯度消失（open 链 N=32）

- 图型：折线图（x=命中位置，线=JDK 21/25 的 instanceofPatternOpen32 与 traditionalOpen32）
- 数据源：data/results_long.csv，过滤 method∈{instanceofPatternOpen32, traditionalOpen32}、nullPct=0。
- 结论：JDK 21 的位置梯度在 JDK 25 消失（LAST 4.935→1.155，比 0.234）。
- 正文引用：RQ3 效应一段。

## Fig.5 switch 分支数阈值回归（单态）

- 图型：折线图（x=N 4/8/16/32，y=ns/op，线=switchSealed 与 switchOpen × JDK 21/25，命中取 LAST）
- 数据源：data/results_long.csv，过滤 strategy=switch、hit=LAST、nullPct=0。
- 结论：JDK 25 在 N=32 跳升至约 4.55 ns（sealed 1.172→4.548，open 1.117→4.544），N≤16 两 JDK 重合。
- 正文引用：RQ3 效应二段。

## Fig.6 多态（UNIFORM）缩放曲线

- 图型：折线图（x=N，y=ns/op 对数轴，线=六种方式的代表层级，JDK 21）
- 数据源：data/results_long.csv，过滤 jdk=jdk21、hit=UNIFORM、nullPct=0、hierarchy 取各方式主层级（switch 取 sealed，其余取 open，图注标明）。
- 结论：virtual/visitor 约 11–14 ns 平台（巨多态悬崖），switch 随 N 增长并超过链式（N=32：switch/sealed 10.17 vs 链 7.16）。
- 正文引用：RQ1 多态段。

## Fig.7 多态缩放跨 JDK 对照

- 图型：折线图（同 Fig.6，JDK 25），与 Fig.6 同轴同色并排或叠加虚线
- 数据源：data/results_long.csv，过滤 jdk=jdk25、hit=UNIFORM、nullPct=0。
- 结论：sealed 链与 switch/sealed 多态退化（N=32：9.23、13.41），open 链略改善（6.87）。
- 正文引用：RQ3 次级差异段。

## Fig.8 单态对多态落差（巨多态悬崖）

- 图型：分组柱状图（x=六种方式，柱=FIRST 与 UNIFORM，N=32，JDK 21；标注落差倍数）
- 数据源：data/results_long.csv，过滤 jdk=jdk21、N=32、nullPct=0、hit∈{FIRST,UNIFORM}。
- 结论：virtual 1.149→12.826（约 11 倍），visitor 1.349→13.714；链式与 switch 落差小一个量级。
- 正文引用：RQ1 段。

## Fig.9 传统强转链对模式链等价性

- 图型：散点图（x=traditional 均值，y=instanceofPattern 均值，每点一个同层级同单元，两 JDK 分面，y=x 参考线）
- 数据源：data/results_long.csv 配对（strategy∈{traditional, instanceofPattern}，同 jdk/hierarchy/N/hit/nullPct）。
- 结论：80 对全部落在 y=x 附近，0 对过可解释门槛。
- 正文引用：RQ1 等价性段。

## Fig.10 sealed 对 open 差值热力图

- 图型：热力图（行=方式×N，列=命中位置，色=sealed 相对 open 的百分比差，JDK 21 与 25 两面）
- 数据源：data/results_long.csv 计算 (sealed-open)/open，nullPct=0。
- 结论：JDK 21 链式 LAST/MIDDLE 深蓝区（-76% 至 -28%），UNIFORM 近零；JDK 25 全面近零（switch N=32 两层级同高）。
- 正文引用：RQ4 层级段。

## Fig.11 跨 JDK 比值全景

- 图型：条形图或点图（x=组合按方式分组，y=JDK25/JDK21 均值比，对数轴，1.0 参考线，标出 switch32 与 openChain LAST 两簇）
- 数据源：data/crossjdk.csv，字段 ratio25_21、strategy、N、hit。
- 结论：比值分布呈三簇：约 0.23–0.44（open 链单态改善）、约 1.0（多数单态）、约 3.9–4.1（switch 32 回归）。
- 正文引用：RQ3 总览段。

## Fig.12 null 效应

- 图型：分组柱状图（x=方式×N（4/32），柱=null 0% 与 10%，hit=UNIFORM，JDK 21；JDK 25 同图小面）
- 数据源：data/results_long.csv，过滤 hit=UNIFORM、N∈{4,32}。
- 结论：virtual/visitor 变快约 10–13%，小 N 链与 switch/sealed 变慢约 23%。
- 正文引用：RQ4 null 段。

## Fig.13 迭代级分布（关键单元小提琴/条带图）

- 图型：条带图（每组合 10 个迭代点 + 均值与 99% CI，选 6 个关键组合：instanceofPatternOpen32 LAST 两 JDK、switchSealed32 FIRST 两 JDK、virtualOpen32 UNIFORM 两 JDK）
- 数据源：data/jmh_jdk21_primary.json 与 data/jmh_jdk25_primary.json 的 primaryMetric.rawData。
- 结论：关键效应的迭代级分离无重叠，排除单迭代噪声解释。
- 正文引用：结果可信度段。

## Fig.14 字节码形态对照（证据图）

- 图型：代码/字节码对照图（左：switchSealed32 的 invokedynamic typeSwitch 摘录；右：instanceofPatternOpen32 的 instanceof 序列摘录，标注同字节码两运行时）
- 数据源：data/javap_dispatchbench.txt（javap -c 输出摘录）。
- 结论：跨 JDK 差异来自运行时而非编译产物。
- 正文引用：机制讨论段。

## Fig.15 判定门槛总览（可解释差异地图）

- 图型：矩阵热力图（行=方式对，列=N×命中位置，色=过门槛与否及方向，JDK 21 面）
- 数据源：data/comparisons.csv，字段 gate、faster、rel_diff。
- 结论：567/1800 对过门槛，集中于 UNIFORM 与 open 链位置单元；单态小 N 单元大面积不过门槛。
- 正文引用：结果总览段。

## Fig.16 效应量与比值关系（统计说明图）

- 图型：散点图（x=跨 JDK 均值比对数，y=Cohen's d，点=202 对跨 JDK 比较，标注 d 饱和区）
- 数据源：data/crossjdk.csv，字段 ratio25_21、cohen_d。
- 结论：低方差单元 d 饱和（|d|>50），故正文以比值与绝对差为主解释，d 作分带参考。
- 正文引用：方法与统计段。

## 图数说明

16 图均有独立数据支撑（Fig.1–2 结构图，Fig.3–16 数据/证据图），无凑图。机制补证（PrintInlining/汇编）完成后再决定是否增 Fig.17（内联决策对照），不预先占用图号。
