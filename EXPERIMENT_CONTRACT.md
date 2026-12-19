# EXPERIMENT_CONTRACT — JOT 线：跨 JDK 模式匹配派发性能

- 目标刊：Journal of Object Technology (JOT)
- 冻结时间：2026-12-19 01:05 Asia/Shanghai（实验运行前冻结；冻结后如需改动，须在本文件追加变更记录并说明理由，原始冻结条文不删改）
- 执行者：JOT 线实验执行者（Muse subagent）
- 重建依据：Instinct 旧 JMH 原始输出未定位（Google Drive 未连接，华硕机与本机均无，见协调协议「材料定位结论」）。旧数字不恢复、不引用。本实验从零重做，全部数字只来自本轮 JMH 原始 JSON 输出。

## 1. 研究问题

RQ1（派发方式）：在相同类型层级、相同命中分布下，六种派发方式的单次派发耗时（ns/op）差异有多大？差异随分支数（4/8/16/32）如何变化？

RQ2（命中位置）：对链式派发（instanceof 链、传统 instanceof+强转链），命中位置（首/中/尾）造成的耗时梯度有多大？switch 模式匹配与虚方法派发是否对命中位置不敏感？

RQ3（跨 JDK）：同一字节码（javac 21 编译）在 JDK 21 与 JDK 25 运行时上的派发耗时差异方向与幅度如何？是否存在某个派发方式在新版 JDK 上相对改善/退化？

RQ4（null 与层级封闭性）：10% null 输入对各派发方式的耗时影响如何？sealed 层级与普通（open）层级下同一派发方式的耗时是否不同？

## 2. 派发方式（处理组，共 6 种）

1. `instanceofPattern`：instanceof 模式匹配链（JEP 394），逐分支 `if (x instanceof T t) return t.f;`
2. `switchSealed`：switch 模式匹配（JEP 441）作用于 sealed 层级（JEP 409），穷尽分支、无 default，含 `case null`。
3. `switchOpen`：switch 模式匹配作用于非 sealed 层级，含 `default` 与 `case null`。
4. `traditionalCast`：传统 instanceof + 强转链，逐分支 `if (x instanceof T) return ((T) x).f;`
5. `virtual`：虚方法派发（多态）基线，接口方法 `op()` 各子类实现，调用点 `x.op()`（null 先行判空）。
6. `visitor`：访问者模式（双重派发），`x.accept(visitor)`，每类型一个 visit 方法（null 先行判空）。

另设 `loadOnly` 对照基准：只做数组加载与游标推进并返回元素标识派生值，用于估计输入供给开销下限，不计入六种派发的比较结论，只作效度参照。

## 3. 实验变量与矩阵

- 分支数 N：4 / 8 / 16 / 32（每种派发方式按 N 生成独立基准方法，分支数由生成代码固定，不用循环模拟）。
- 命中位置：FIRST（第 0 分支）/ MIDDLE（第 N/2 分支）/ LAST（第 N-1 分支）/ UNIFORM（1024 元素数组内各类型等频、种子洗牌）。
- null 比例：0%（主矩阵全量）与 10%（次矩阵：仅 N=4 与 N=32、位置 LAST 与 UNIFORM，以极端规模测 null 效应，控制总时长；种子固定，实际实现比例由种子决定并在报告中按生成逻辑说明）。
- 层级封闭性：sealed 与 open 各一套。适用关系冻结如下：
  - `switchSealed` 只跑 sealed；`switchOpen` 只跑 open；
  - `instanceofPattern`、`traditionalCast`、`virtual`、`visitor` 在 sealed 与 open 上各跑一套。
  - sealed 层级按 N 分别生成（S4/S8/S16/S32 各自 permits 对应数量子类型，保证 switch 穷尽性）；open 层级共用 32 个子类型，N 分支方法只写前 N 个分支。
- 输入供给：`@State(Scope.Thread)` 预生成 1024 元素数组，游标 `cursor++ & 1023` 循环取元素。该开销对所有处理组相同；`loadOnly` 给出其下限估计。每个子类型实例字段 `f` 为类型序号派生值，分支返回 `f` 派生结果，防止死代码消除；基准方法返回 int 由 JMH 消费。
- 组合数：处理组合 10（2+1+1+2+2+2）× 主矩阵（N 4 档 × 位置 4 档 = 16）= 160；次矩阵 10 ×（N 2 档 × 位置 2 档）= 40；`loadOnly` 2（UNIFORM、null 0/10%）。每 JDK 202 个基准组合，JDK 21 与 25 各跑全矩阵。

## 4. JMH 配置（冻结）

- JMH 版本：1.37（华硕机离线 .m2 实测：jmh-core 1.37、jmh-generator-annprocess 1.37、jopt-simple 5.0.4、commons-math3 3.6.1）。
- 编译：javac 21（Temurin，实测版本记录于 PHASE1_REPORT）编译一次，class 文件版本 65；同一字节码在 JDK 21 与 JDK 25 运行时各跑全矩阵。理由：隔离运行时 JIT 差异，排除 javac 版本混杂。javac 25 字节码差异列为效度威胁，不做次级矩阵（时长预算）。
- 模式：AverageTime，单位 ns/op。预热 3 轮 × 1s，测量 5 轮 × 1s，forks 2。理由：202 组合 × 2 JDK 的总时长预算（单组合约 20s 量级含 fork 开销）；JMH 报告 99.9% 置信区间，本实验另行自原始迭代数据计算 99% CI 与效应量。
- GC profiler：全矩阵不启用 `-prof gc`（避免 profiler 开销污染主结果）；分配行为由设计保证为零分配（预生成数组、无装箱），报告中以设计论证说明，不测 gc 指标。
- JVM 参数：除 JMH 默认外不加额外调优参数（不设 -XX 优化开关），代表默认部署。堆大小用 JMH fork 默认。
- 机器与隔离：华硕机（HEXIO ONE）sqj-job 瞬时服务，AllowedCPUs=0-3、CPUQuota=400%、MemoryMax=6GiB、PrivateNetwork=yes；重活走 HEAVY_LOCK 串行（mkdir 抢锁，等待记录入日志）。运行前后记录 uptime/load 与 JDK 版本。测量期间 instinct 账号不并发其他会话（协调协议诚实边界：无 PID 命名空间）。
- 原始输出：JMH `-rf json` 全量保存（每 JDK 一份主 JSON），另存控制台日志、环境记录（java -version、uname、uptime、JMH 版本、命令行）。

## 5. 判定门槛（跑前冻结）

- 可解释信号：两个处理组在同一 (N, 位置, null, JDK) 单元下的均值差同时满足：(a) 相对差 ≥ 5%；(b) 99% 置信区间不重叠（以 JMH 迭代级数据计算）；(c) 绝对差 ≥ 0.5 ns/op（低于此视为测量噪声量级，不作实质解释）。三条全满足才记为可解释差异。
- 跨 JDK 效应：报告 JDK25/JDK21 均值比与差值，并给 Cohen's d（以迭代级数据合并标准差计）；|d| < 0.2 记为可忽略，0.2–0.5 小，0.5–0.8 中，>0.8 大。只报显著性不报效应量视为不合格报告。
- 位置梯度：链式派发记 FIRST→LAST 的相对增幅；增幅 ≥ 20% 且满足可解释信号三条，记为位置敏感。
- 阴性结果：若主矩阵多数单元不满足可解释信号三条，结论如实写「在当前测量精度下各派发方式无可解释差异」，并按 PHASE1_REPORT 去向建议走负结果短文或搁置，不凑结论。
- 不预设方向：不预判 switch 一定快于链式、JDK 25 一定快于 21；结果与预期相反时如实报告并讨论机制（invokedynamic typeSwitch、内联缓存、分支预测等只作解释性讨论，须标明为推测或以字节码/汇编证据支撑，证据不足时不下机制结论）。

## 6. 效度威胁（预登记）

- 内部效度：单机单架构（x86-64）；游标+数组加载开销与派发同量级，可能稀释相对差（以 loadOnly 与绝对差门槛对冲）；单态/多态调用点状态随位置参数变化（FIRST/LAST 为单态命中、UNIFORM 为多态），该差异本身是研究对象的一部分，报告中须区分「分支位置效应」与「调用点多态性效应」不可完全分离这一限制。
- 构造效度：合成微基准只测派发本身，不含真实业务负载、缓存压力与 GC 压力；结论外推边界须写明。
- 外部效度：仅 Temurin HotSpot 两版本；其他 JVM（GraalVM、OpenJ9）不在范围。
- 编译效度：javac 21 字节码在两运行时运行；javac 25 可能生成不同 invokedynamic 引导参数，未测，列限制。

## 7. 退出条件

- 全矩阵两 JDK 均完成且 JSON 完整（组合数与 §3 一致、每组合有迭代级数据）→ 进入分析与报告。
- 任一 JDK 矩阵因机器/锁/工具链问题无法完成 → 报告中写明未完成部分与原因，已完成部分照实分析，不以单 JDK 结果冒充跨 JDK 结论。
- 若主结果为阴性且无可解释信号 → PHASE1_REPORT 给出负结果短文或搁置建议，图数按实际证据缩减并写明理由。

## 8. 交付物

本地 ~/workspace/papers-publication/handoff_lines/jot/：
- EXPERIMENT_CONTRACT.md（本文件）
- src/：生成器脚本产出的 JMH 项目源码（生成器本身存 scripts/，可复现）
- data/：JMH 原始 JSON 全量、环境记录、分析产出 CSV
- PHASE1_REPORT.md、FIGURE_BRIEF.md（15–18 图，阴性时按证据缩减并写明）、LITERATURE_CHECK.md（45+ 逐条核真）

纪律：数字只来自 JMH 原始输出；不恢复旧数字；本地写入回读验数；不投稿。

## 变更记录

- （冻结后变更在此追加，含时间与理由）
