# SUPPLEMENTARY_REPORT — JOT 线补证短跑（成稿前必补两项）

- 线别：JOT（跨 JDK 模式匹配派发性能），目标刊 Journal of Object Technology。
- 依据：PHASE1_REPORT.md §4、§6 两项必补：(1) 机制补证（PrintInlining + 可用时 PrintAssembly，四个关键单元）；(2) switch 阈值细化（N=20/24/28 单态 switch）。
- 运行：华硕机 sqj-job 隔离（AllowedCPUs=0-3、MemoryMax 6 GiB、PrivateNetwork）+ HEAVY_LOCK 串行；补证窗 2026-12-19 06:33–06:46 CST（阈值+机制），06:56 CST（阈值机制加跑 N=20/24/28）。JDK 顺序与主矩阵相反（补证先 25 后 21），对冲主矩阵顺序效应。
- 冻结纪律：主矩阵文件只读。补证前后主矩阵 md5 一致（jmh_jdk21_primary bcf8fa14、jmh_jdk25_primary feda6de9、secondary e23eca17/29bce068，见 data/supplementary/env_supp.txt 前后对照）。补证数据全部落 data/supplementary/，不回改冻结结果。
- hsdis：两 JDK 均无 hsdis 动态库（find 无结果，记录于 env_supp.txt），PrintAssembly 不可用。机制证据以 PrintInlining + LogCompilation（内联树、nmethod 尺寸、分支画像）为准，汇编级确认缺失如实标注，不以推测冒充汇编证据。

## 1. 阈值细化结果（N=16/20/24/28/32 同窗锚点）

方法：新基准类 SuppBench（src_supp/，javac 21 编译，class 65；sealed 层级 N=16/32 复用冻结 S16/S32，N=20/24/28 新生成 T20/T24/T28），switchSealed 与 switchOpen 各 5 档 N × FIRST/LAST，null=0，JMH 配置与主矩阵一致（2 forks × 3 预热 × 5 测量，1s/1s）。判定沿用合同 §5 可解释门槛（相对差 ≥5%、99% CI 不重叠、绝对差 ≥0.5 ns/op）。原始 JSON：data/supplementary/jmh_jdk{21,25}_threshold.json；汇总：data/supplementary/threshold_summary.txt（scripts_supp/analyze_supp.py 自原始迭代数据计算，99% CI 用 t=3.250、n=10）。

| 单元 | N=16 | N=20 | N=24 | N=28 | N=32 |
|---|---|---|---|---|---|
| switchSealed FIRST（JDK25/JDK21 比） | 1.017 正常 | 1.011 正常 | 2.440 抬升 | 2.411 抬升 | 2.463 抬升 |
| switchSealed LAST | 0.983 正常 | 0.977 正常 | 2.275 抬升 | 2.504 抬升 | 2.285 抬升 |
| switchOpen FIRST | 1.040 正常 | 1.044 正常 | 2.501 抬升 | 2.503 抬升 | 2.504 抬升 |
| switchOpen LAST | 0.982 正常 | 0.982 正常 | 2.309 抬升 | 2.505 抬升 | 2.499 抬升 |

- 阈值定位：四个 strat×hit 单元首个抬升均为 N=24，N=20 全部正常。JDK 25 typeSwitch 单态退化的分支数阈值位于 20 与 24 之间（20 正常、24 起抬升）。
- 平台复现：JDK 25 抬升档 4.44–4.50 ns/op，与主矩阵冻结值（switchSealed32 FIRST 4.561、LAST 4.548、switchOpen32 FIRST 4.569）偏差 −1.4% 至 −1.8%，跨窗复现。
- 锚点水平差说明：补证窗 JDK 21 锚点（1.79–1.96 ns）高于主矩阵（1.12–1.17 ns，+57% 至 +67%）。SuppBench 与 DispatchBench 代码形态不同（基准类规模、setup 构造），绝对水平不可跨窗直接比较；阈值判定只用补证窗内同代码两 JDK 对照（N≤20 时 JDK25≈JDK21、N≥24 时 JDK25 抬升至与主矩阵一致的平台），结论不受水平差影响。成稿引用补证数字时须标注同窗对照口径，不与主矩阵绝对值混排。

## 2. 机制补证结果

方法：四个关键单元（JDK21/25 × instanceofPatternOpen32 LAST、switchSealed32 FIRST）加 switchSealed16 FIRST 对照对，及 JDK25 switchSealed20/24/28 FIRST 阈值机制加跑。每单元 JMH 单基准（1 fork，3 预热 × 3 测量）带 -XX:+PrintInlining -XX:+PrintCompilation -XX:+LogCompilation。原始日志：data/supplementary/mech/console_*.log、logcomp_*.xml、jmh_*.json；解析产出 mech_extract.txt、mech_extract2.txt、mech_extract3.txt、mech_extract4.txt（scripts_supp/analyze_mech*.py）。

### 2.1 switch 阈值机制：typeSwitch 生成方法跨过热内联尺寸上限

JDK 25 运行时为每个 typeSwitch 调用点生成隐藏类方法 `DispatchBench$$TypeSwitch.typeSwitch(Object,int)`（JDK 21 无此隐藏类，走 SwitchBootstraps 的 MethodHandle 组合树，C2 解析含 invokeBasic/linkToStatic 链）。该生成方法字节数随分支数线性增长（每分支约 14 字节）：

| N | typeSwitch 字节数 | 调用方 C2 内联结果 | 机制跑结果（ns/op） |
|---|---|---|---|
| 16 | 249 | 无内联失败记录 | 1.825 |
| 20 | 305 | 无内联失败记录 | 1.857 |
| 24 | 361 | inline_fail: hot method too big | 4.488 |
| 28 | 417 | inline_fail: hot method too big | 4.469 |
| 32 | 473 | inline_fail: hot method too big | 4.691 |

- N=24 起生成方法（361 字节）超过 HotSpot 热方法内联尺寸上限（FreqInlineSize 默认 325 字节，305 与 361 恰好夹住该值），C2 不再把 typeSwitch 内联进调用方，派发退到独立编译的通用 typeSwitch 方法（C2 nmethod 480 字节）加调用开销，形成约 4.49 ns 平台且与命中位置无关。
- 证据等级：内联失败原因（hot method too big）、生成方法字节数、调用方 C2 nmethod 尺寸（N≤20 时 520 字节、N≥24 时 592 字节）均直接来自 LogCompilation；「325 字节上限」为 HotSpot 默认参数的对应解释，字节数序列与失败起点的一致性支持该解释，但本补证未改动该参数做因果验证，正文应表述为与内联尺寸上限一致的机制证据，不声称为参数级因果证明。
- JDK 21 对照：switchSealed32 的 C2 解析以 invokeBasic×12、invoke×8、linkToStatic×6 的 LambdaForm 组合链完成派发并被内联吸收（C2 nmethod 960 字节），无独立 typeSwitch 方法、无尺寸悬崖，与 JDK 21 单态 switch 无抬升一致。

### 2.2 open 链位置免疫机制：JDK 25 的 C2 代码尺寸证据

instanceofPatternOpen32 LAST 的 C2 nmethod 尺寸：JDK 21 为 3160 字节，JDK 25 为 528 字节（约 1/6）。两 JDK 的 C2 解析均含 32 个分支节点，分支画像同为单态 LAST 形态；尺寸差表明 JDK 25 的 C2 在单态类型画像下把 instanceof 链大幅折叠（类指针比较/分支消除），JDK 21 的 C2 保留了近线性扫描代码。与 PHASE1 推测一一致：JDK 25 把 JDK 21 sealed 链独有的单态折叠推广到 open 链。证据边界：无 hsdis 汇编，折叠的具体指令形态未直接观测；尺寸证据加画像证据支持「折叠发生」，正文机制段可由推测语气升级为有编译日志支撑的机制陈述，但不写具体指令级断言。

### 2.3 伪影排除（PHASE1 §6 退出路径核查）

switch 32 抬升非 WSL2 计时伪影，四条独立证据：(1) 补证窗 JDK 顺序反转（25 先于 21）后平台仍复现（4.49 vs 主矩阵 4.56）；(2) 同窗内 N≤20 完全正常、N≥24 阶跃抬升，伪影无法产生分支数阶跃；(3) LogCompilation 给出与阶跃点精确对齐的内联失败记录与字节数序列；(4) sealed 与 open 两层级同型。降级为负结果短文的退出路径不触发，主结论维持。

## 3. 与主结论的一致性判定

- 主结论一（JDK 25 open 链单态位置免疫）：机制补证支持（C2 尺寸 528 vs 3160），结论维持且机制段可升级表述。
- 主结论二（JDK 25 switch 32 分支阈值回归）：阈值精确定位为 20 与 24 之间，机制为生成 typeSwitch 方法跨过热内联尺寸上限后失去内联；「32 分支回归」表述在成稿中更新为「24 分支起回归（阈值在 20–24 之间）」，主矩阵 32 分支数字不变。
- 主结论三（sealed×单态交互、多态排序翻转、模式链对传统链无代价）：补证未触及，维持冻结表述。
- 成稿动作：Fig.5（switch 分支数阈值回归）按补证数据重绘为 N=4/8/16/20/24/28/32 曲线（主矩阵 4/8/16/32 加补证 20/24/28，标注同窗对照口径）；机制节引用本报告 §2 证据并保留 FreqInlineSize 对应解释的证据等级标注；效度威胁中顺序效应一条可标注补证窗顺序反转后结论不变。

## 4. 文件清单与验数

- scripts_supp/gen_supp.py、analyze_supp.py、analyze_mech.py、analyze_mech2.py、analyze_mech3.py、analyze_mech4.py、supp_job.sh、supp_master.sh、supp2_job.sh、supp2_master.sh
- src_supp/jot/bench/SuppTypes.java、SuppBench.java（gen_supp.py 生成）
- data/supplementary/jmh_jdk21_threshold.json、jmh_jdk25_threshold.json、threshold_summary.txt、env_supp.txt、javap_suppbench.txt、smoke_supp.json
- data/supplementary/mech/：9 个单元 ×（console_*.log、logcomp_*.xml、jmh_*.json）共 27 文件，加 mech_extract.txt、mech_extract2.txt、mech_extract3.txt、mech_extract4.txt
- supp_run.log、supp_master.log、supp2_run.log、supp2_master.log
- 主矩阵 md5 补证前后一致（见 env_supp.txt）；本地 data/jmh_jdk21_primary.json bcf8fa14、jmh_jdk25_primary.json feda6de9、results_long.csv aadcae4e 与 PHASE1 清单一致。

不投稿。成稿按 PHASE1 §6 去向推进，补证结论并入正文。
