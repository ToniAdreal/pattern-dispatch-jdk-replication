# PHASE1_REPORT — JOT 线：跨 JDK 模式匹配派发性能

- 目标刊：Journal of Object Technology
- 报告日期：2026-12-19（Asia/Shanghai）
- 合同：EXPERIMENT_CONTRACT.md（2026-12-19 01:05 冻结，运行前冻结，冻结后无变更）
- 数据：data/jmh_jdk21_{primary,secondary,loadonly}.json、data/jmh_jdk25_{primary,secondary,loadonly}.json（JMH 1.37 原始 JSON 全量保存，md5 见 data/env_record.txt 与文末清单）；分析产出 data/results_long.csv、data/comparisons.csv、data/crossjdk.csv、data/summary.txt（scripts/analyze.py 自原始 JSON 计算）。旧 JMH 数字不恢复、不引用。

## 1. 执行概况（与合同一致性）

- 矩阵完整：JDK 21 与 JDK 25 各 202 个组合（主矩阵 160 + 次矩阵 40 + loadOnly 2），共 404 组合，每组合 2 forks × 5 测量迭代，原始迭代数据齐全。合同退出条件「全矩阵两 JDK 均完成」已满足。
- 环境（data/env_record.txt 实测）：Temurin JDK 21.0.13.1+2 与 25.0.5.1+2；javac 21.0.13.1 编译一次（class 版本 65），同一字节码两运行时运行；JMH 1.37；AMD Ryzen 7 4800H，12 GiB 内存，Linux 6.18.58.1-microsoft-standard-WSL2 x86_64（WSL2 环境，见效度威胁）；sqj-job 隔离（AllowedCPUs=0-3、6 GiB、PrivateNetwork）；HEAVY_LOCK 串行（02:58:11 获取，04:55:23 释放；等待与陈旧锁处置记录在 logs/master.log）。运行窗 2026-12-19 02:58–04:55（Asia/Shanghai），起止 load average 0.27/0.65/2.18 与 1.12/1.12/1.09。
- 判定门槛按合同 §5 执行：可解释差异 = 相对差 ≥5% 且 99% CI 不重叠且绝对差 ≥0.5 ns/op；跨 JDK 报均值比与 Cohen's d。全部两两比较 1800 对中 567 对满足可解释门槛。
- 字节码证据：data/javap_dispatchbench.txt。switch 方法编译为 invokedynamic `typeSwitch`（SwitchBootstraps），instanceof 链为逐个 instanceof/checkcast 序列，两 JDK 运行同一字节码，跨 JDK 差异来自运行时（JIT 与 invokedynamic 引导/内联策略），非 javac 差异。

## 2. 冻结数字与判定结论

以下均值单位 ns/op，括号内为 99% CI（迭代级 t 区间，n=10）。完整表见 data/results_long.csv。

### 2.1 RQ1 派发方式差异：单态命中时多数方式挤在 1.1–1.2 ns，差异主要来自多态与位置

- 单态命中（FIRST/MIDDLE/LAST，null=0）：除下述例外，六种派发在两 JDK 上均落在约 1.11–1.20 ns（visitor 约 1.32–1.36 ns，双重派发代价约 +0.18 ns，相对 virtual 约 +15%）。switch 在 JDK 21 单态下最快一档（1.11–1.12 ns），与 virtual、sealed 链的差 <0.1 ns，未过 0.5 ns 绝对门槛，不作实质排序结论。
- 传统 instanceof+强转链与 instanceof 模式链：同层级同单元 80 对比较中 0 对满足可解释门槛。判定：模式匹配 instanceof 相对传统写法无可测性能代价（强转被 JIT 消除，与 JEP 394 的语义等价预期一致）。
- 多态命中（UNIFORM）下排序翻转且差距拉大：JDK 21、N=32 时 sealed 模式链 7.16 < open 模式链 7.38 < switch/open 9.45 < switch/sealed 10.17 < virtual/open 12.83 < visitor/open 13.71。N=4 时 open 模式链 1.34 最快，switch/sealed 2.64，virtual/open 11.27。判定：多态调用点上链式派发优于 switch 与虚派发，且差距随 N 增长；JEP 441 所述 switch 的 O(1) 优化潜力在多态 typeSwitch 上未兑现（switch UNIFORM 随 N 近线性增长：sealed 2.64→4.03→5.39→10.17）。

### 2.2 RQ2 命中位置：JDK 21 的 open 链位置敏感，sealed 链与 JDK 25 的 open 链不敏感

- JDK 21 open 模式链 N=32：FIRST 1.173 → MIDDLE 2.872 → LAST 4.935（+320.6%，过位置敏感门槛）；N=16：1.18→2.67（+127.3%）；传统 open 链同型。判定：JDK 21 open 链呈线性位置梯度。
- JDK 21 sealed 模式链 N=32：FIRST 1.172 → MIDDLE 1.171 → LAST 1.180（+0.6%），位置不敏感；但 UNIFORM 7.16，与 open 链 UNIFORM 7.38 接近。判定：sealed 的位置免疫只出现在单态命中下，是「sealed × 单态」交互，不是 sealed 本身的无条件优势。
- switch、virtual、visitor 在两 JDK 上单态位置梯度均 <5%（位置不敏感），但 switch 在 JDK 25、N=32 出现整体抬升（见 2.3）。

### 2.3 RQ3 跨 JDK：两处方向相反的大效应（本研究主信号）

- 效应一（JDK 25 改善 open 链）：open 模式链 N=32 LAST 由 JDK 21 的 4.935 降至 JDK 25 的 1.155（比 0.234，d=-61.6）；MIDDLE 2.872→1.160（比 0.404）；N=16 LAST 2.672→1.176（比 0.440）。JDK 25 的 open 链单态位置梯度消失（FIRST 1.164 → LAST 1.155）。判定：JDK 25 把 JDK 21 中 sealed 链独有的单态位置免疫扩展到了 open 链（机制为推测，见 §4）。
- 效应二（JDK 25 的 switch 32 分支回归）：switch/sealed N=32 FIRST 由 1.160 升至 4.561（比 3.93，d=+163.7），LAST 1.172→4.548；switch/open N=32 同型（1.122→4.569，比 4.07）。N≤16 的 switch 单态无此抬升（比 0.98–1.05）。判定：JDK 25 的 typeSwitch 在 32 分支时单态派发退化约 4 倍，呈分支数阈值型回归（16 与 32 之间），机制待汇编级证据（见 §4 与去向）。
- 次级跨 JDK 差异：sealed 链 UNIFORM 在 JDK 25 更慢（N=32：7.156→9.234，比 1.29；N=4：1.621→2.289，比 1.41）；switch/sealed UNIFORM N=32：10.172→13.407（比 1.32）。open 链 UNIFORM 略快（7.376→6.869，比 0.93）。virtual/visitor UNIFORM 两 JDK 同量级（12.8–13.7）。
- Cohen's d 在多处取极端值（|d|>50），源于迭代级标准差极小（单态单元 SD 约 0.01 ns 量级）；d 在此饱和，跨 JDK 解释以均值比与绝对差为主，d 仅作方向与量级带参考。按合同 d 分带：202 对跨 JDK 比较中 large 156、medium 17、small 17、negligible 12。

### 2.4 RQ4 null 与层级封闭性

- null=10%（次矩阵 N=4/32、LAST/UNIFORM）：方向因方式而异。virtual/visitor UNIFORM 普遍变快（JDK 21 virtual/open N=32：12.826→11.25，-12.3%；JDK 25：13.217→11.638），null 短路避开巨多态调用。小 N 链与 switch 的 UNIFORM 反而变慢（JDK 21 open 模式链 N=4 UNIFORM：1.342→1.662，+23.9%；switch/sealed N=4 UNIFORM：2.636→3.254，+23.4%），与分支预测扰动解释相容（推测）。单态 LAST 多数略变快（null 的 instanceof 快速失败），JDK 25 switch/sealed N=32 LAST 例外（4.548→4.585，+0.8%，未过门槛）。
- sealed 对 open（同方式同单元）：JDK 21 链式派发 sealed 在 LAST/MIDDLE 大幅占优（N=32 LAST：1.180 vs 4.935，-76.1%），UNIFORM 近乎持平（-3.0%）；JDK 25 该差距消失（open 链已免疫）。switch 的 sealed 与 open 在两 JDK 上差异均小（多在 ±8% 内，JDK 25 N=32 两者同处 4.55 档）。
- loadOnly 对照：JDK 21 UNIFORM null=0 为 2.325 ns，高于多数单态派发（1.11–1.20 ns）。原因是 loadOnly 含 `getClass().hashCode()`（identity hash），并非纯加载下限；它证明的是「数组加载+游标」成本低于 1.11 ns（被单态派发总成本包住），不作下限引用。此为设计事后发现，写入效度威胁，不影响六种派发之间的比较（输入供给对所有组相同）。

### 2.5 判定汇总（对合同研究问题）

- RQ1：支持「派发方式差异主要由调用点多态性与分支数驱动，单态下差异多不可解释」。可解释差异 567/1800 对，集中在 UNIFORM 与位置梯度单元。
- RQ2：支持「链式派发位置敏感」仅限 JDK 21 open 层级；sealed 链（两 JDK）与 JDK 25 open 链位置免疫。原假设须按 JDK×层级条件化表述。
- RQ3：支持「跨 JDK 存在方向相反的大效应」：open 链单态大幅改善、switch 32 分支单态大幅回归、sealed 多态小幅退化。非单调升级叙事。
- RQ4：null 效应方向因方式而异（短路收益 vs 预测扰动）；sealed 优势是条件性的（单态、且在 JDK 25 被 open 追平）。

## 3. 与近作/官方主张的关系

- JEP 441 称 if-else 链「absent compiler heroics 为 O(n)，switch 更可能 O(1)」。本数据给出条件化修正：单态下 JDK 21 sealed 链与 JDK 25 open 链均呈 O(1) 式平坦（compiler heroics 已发生）；多态下 switch 的 typeSwitch 随分支数近线性增长且慢于链式派发，O(1) 未兑现。论文定位为对 JEP 441 优化主张的实证边界测定。
- 模式匹配编译文献（Maranget 2008 决策树、Sestoft 1996）讨论的是编译期决策结构；本研究测的是 JVM 运行时 typeSwitch 与 instanceof 链在 JIT 下的实际派发成本，互补而非重复。
- 虚派发多态悬崖（单态 1.15 → 多态 12.8）与内联缓存/去虚化文献（Hölzle et al. PIC、Detlefs & Agesen 内联、Grove et al. 接收者类预测）的经典预期一致，量级在本合成设置下约 11 倍。
- 未检索到题名相合的「Java 模式匹配派发性能」同行评审近作（见 LITERATURE_CHECK 淘汰说明），本研究的新颖性主张限于：同一字节码跨 JDK 21/25、sealed×单态交互、switch 32 分支阈值回归三点，均以本数据为据，不声称与未检索到的工作比较。

## 4. 机制讨论（推测与证据边界）

- 已证：switch 字节码为 invokedynamic typeSwitch（data/javap_dispatchbench.txt）；两 JDK 同字节码。链式为 instanceof 序列。
- 推测一：JDK 21 sealed 链的单态平坦源于 JIT 对封闭层级的类层次分析（CHA）加单态类型画像下的分支折叠/类指针比较优化；多态画像下折叠失效，退回线性扫描加分支误预测。JDK 25 把同类优化推广到 open 链（可能经由更强的 instanceof 链优化或类型画像利用）。
- 推测二：JDK 25 switch N=32 的 4.55 ns 平台（单态与多态同档抬升、与命中位置无关）提示 typeSwitch 在分支数超过某阈值后切换到不同的查找策略（如放弃单态内联缓存式特化、转入通用查找路径）。阈值位于 16 与 32 之间，精确阈值未测。
- 上述机制均未获汇编级证据（本轮未跑 PrintAssembly/PrintInlining）。成稿前须补：两 JDK 对 instanceofPatternOpen32 LAST、switchSealed32 FIRST 的内联日志与（若 hsdis 可用）汇编对照；补证前正文机制段落只能以推测语气呈现。补证需再走 HEAVY_LOCK 短跑（约分钟级），列入去向。

## 5. 效度威胁

- 内部效度：单机单架构（x86-64，WSL2 内核）；WSL2 的计时与调度噪声可能抬高绝对值，相对比较在同机同窗内完成。输入供给（1024 数组+游标）与派发同量级，单态总成本约 1.1 ns 中供给占比未知（loadOnly 设计缺陷见 2.4），相对差在单态单元被稀释，合同的 0.5 ns 绝对门槛已对冲。FIRST/LAST 为单态画像、UNIFORM 为多态画像，「位置效应」与「画像效应」不可完全分离，正文须明示。
- 构造效度：合成微基准只测派发本身，分支体仅字段读取加常数；真实负载含缓存压力、GC 与业务逻辑，结论外推限于派发机制本身。所有子类为 final 类且字段为 final int，利于 JIT 特化，真实代码中非 final 子类可能不同。
- 外部效度：仅 Temurin HotSpot 21.0.13.1 与 25.0.5.1；GraalVM、OpenJ9 未测。javac 25 字节码未测（同字节码设计隔离运行时差异，代价是 javac 侧变化不在结论内）。
- 统计效度：每组合 10 个迭代值（2 forks×5），99% CI 以 t 分布计算；迭代间独立性由 JMH fork 结构近似。Cohen's d 在低方差单元饱和，已改以比值与绝对差为主解释。
- 机器噪声：运行窗内 load average 起止 0.27→1.12（4 核隔离集外负载），隔离集内无其他重活（HEAVY_LOCK 串行，IST 线在窗外等待，见 logs/master.log）。未做 CPU 频率锁定，频率漂移可能影响跨时段绝对值；两 JDK 矩阵顺序固定（21 后 25），顺序效应无法排除，列为限制。后续若补跑，建议交错顺序或重复一轮 JDK 21 尾部校验。

## 6. 去向建议

- 建议：成稿（JOT）。理由：主信号强且可解释（open 链跨 JDK 位置免疫、switch 32 分支阈值回归、sealed×单态交互、多态排序翻转），全部过冻结门槛，非阴性结果。
- 成稿前必补两项：(1) 机制补证短跑（PrintInlining + 可用时 PrintAssembly，锁定四个关键单元：JDK21/25 × instanceofPatternOpen32 LAST、switchSealed32 FIRST），走 HEAVY_LOCK；(2) switch 阈值细化（N=20/24/28 单态 switch，定位 16–32 间阈值），同批短跑。两项均不改变主矩阵结论，只补机制与阈值精度。
- 若补证显示 switch 32 抬升源于本机特异因素（如 WSL2 计时伪影），则降级为负结果短文并如实报告；当前证据（同机同窗、N≤16 正常、两层级 switch 同型、CI 极窄）不支持伪影解释，但保留该退出路径。
- 图件：FIGURE_BRIEF.md 列 16 图（前 2 张框架图+逻辑图），数据图全部可由 data/results_long.csv 与 data/crossjdk.csv 渲染。

## 7. 文件清单与验数

- EXPERIMENT_CONTRACT.md（冻结合同）
- src/jot/bench/Types.java、src/jot/bench/DispatchBench.java（scripts/gen_sources.py 生成，md5 与华硕机一致：DispatchBench b6935c4bb8fa8e994f87c9b59aa9974c）
- scripts/gen_sources.py、scripts/analyze.py、scripts/build_literature.py、scripts/lit_verify*.py、scripts/master.sh、scripts/job.sh
- data/jmh_jdk21_primary.json（md5 bcf8fa145fa2723117a5e135e62388c2）、data/jmh_jdk21_secondary.json（e23eca17bc6927e2c599c0d8ff3fcc07）、data/jmh_jdk21_loadonly.json（a5fcbdd400ecc069c49053971682fd83）、data/jmh_jdk25_primary.json（feda6de9abd5dec88948a66893a3fa84）、data/jmh_jdk25_secondary.json（29bce068a1079825b2e6409ef30644f2）、data/jmh_jdk25_loadonly.json（56ac093262f9cba07d157e940015294b）、data/smoke.json（验证用，不入分析）、data/env_record.txt、data/javap_dispatchbench.txt、data/results_long.csv、data/comparisons.csv、data/crossjdk.csv、data/summary.txt、data/lit_*.json（文献核验原始返回）
- logs/run.log（19195 行）、logs/master.log
- PHASE1_REPORT.md（本文件）、FIGURE_BRIEF.md、LITERATURE_CHECK.md（63 条核实）

不投稿。成稿与补证待用户/协调员确认后推进。
