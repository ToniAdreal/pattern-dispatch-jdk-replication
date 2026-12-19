# JOURNAL_CHECK — JOT 线期刊核查

核查日期：2026-12-18（America/Los_Angeles）。核查来源：JOT 官方投稿页、JOT 官方站点开放获取页、JOT 模板说明（Overleaf 官方模板页与模板使用指南）。投稿前一周内须复读费用页与作者指南。

## 选定期刊：Journal of Object Technology (JOT)

- 出版方：AITO（Association Internationale pour les Technologies Objets），ISSN 1660-1769，2002 年创刊，连续出版（录用后立即上线并给 DOI）。
- 费用：钻石/铂金开放获取，作者与读者均免费，无 APC、无投稿费、无订阅费，文章以 Creative Commons 许可发布，作者保留版权。官方页表述："Free to publish. Free to read. Since 2002" 与 "JOT is open-access and completely free to both readers and authors (diamond model)"。零费用红线满足。
- Scope 契合：官方投稿页明列在 scope 主题含 programming languages and paradigms、compilers and virtual machines、software language engineering；欢迎 original research contributions 与 empirical studies。本稿为 Java 模式匹配派发的跨 JDK 实证测量，正面落在语言与虚拟机主题内。官方 scope clarification 强调研究软件如何被设计、构建、分析与维护，本稿测 JVM 运行时派发机制，契合。
- 投稿状态注意：官方投稿页当前显示 "This journal is not accepting submissions at this time." 本成稿为用户审阅稿，未投稿；正式投稿前必须复核投稿系统是否重开，或按官方页提示联系主编 editor@jot.fm 确认收稿状态。若投稿系统仍关闭，转备选刊。
- 格式：必须使用 JOT LaTeX 模板（jot.cls v2.5，2021-05-02），非该格式不予评审；无固定页数上限，典型 25–30 页；只上传 PDF。模板为两栏、Times 10pt，命令含 \documentclass[lineno]{jot}、\keywords{}、\articletype{}、\jotdetails{}。
- 模板获取实况（2026-12-18）：官方模板链接 http://www.jot.fm/templates/jot-latex-template.tar.gz 与 https://www.jot.fm/templates/jot.zip 均返回站点首页 HTML（SPA 回退），Overleaf 模板下载需登录会话，未能直接取得 jot.cls 文件。本成稿使用与官方类命令兼容的本地 jot.cls 等价版式（两栏 Times 10pt、同命令接口）排版作者版 PDF；投稿前须从官方渠道取得 jot.cls v2.5 原文件替换本地类并重编复核（正文源文件不需改动）。
- 摘要与关键词：模板以 abstract 环境与 \keywords{} 呈现；官方指南未给摘要词数上限，本稿摘要控制在约 200 词，关键词 6 个（首字母大写、逗号分隔，依模板说明）。
- 参考文献：官方清单要求可用时给参考文献 URL；本稿参考文献逐条带 DOI 或官方 URL（取自 LITERATURE_CHECK.md 已核实条目）。
- AI 披露：JOT 2026 年社论要求 LLM 相关投稿附 Engagement Disclosure（访问层级、交互量级与成本、模型版本、是否跨版本过渡），定位为方法透明度而非门槛；ECMFA 2027 征稿页转述 JOT 期望在参考文献前披露 AI 使用。本稿非 LLM 研究，但按期刊期望在参考文献前声明节写入定版 AI 披露一句；投稿时如系统另有 AI 披露字段，照实填写语言编辑与图件设计用途、数字来自冻结实验记录。
- 独占投稿：官方要求未在其他刊物发表或在投；扩展已发表会议稿须至少 30% 新材料并在 cover letter 列明。本稿为全新实验稿，无前身发表。

## 备选排序

1. Science of Computer Programming (Elsevier)：scope 含编程语言设计、实现与评估，订阅路线零费用；与本稿语言运行时实证契合度高。若 JOT 投稿系统持续关闭，第一备选。
2. Journal of Systems and Software (Elsevier)：软件系统实证契合，订阅路线零费用；语言运行时微基准的契合度次于 SCP，且同批已有稿件投向该刊，列第二备选。

## 本稿合规要点

- 文章类型：Research Article（实证研究）。
- 页数目标：JOT 典型 25–30 页，本稿两栏版式控制在该区间。
- 图件：16 图全部正文引用，图注写数据来源文件与过滤条件；Fig.5 按补证数据重绘并标注同窗对照口径。
- 声明：无经费、无利益冲突、数据可用性指向复现仓、AI 披露一句置于参考文献前。
- 投稿前复核项：投稿系统收稿状态、官方 jot.cls 原文件替换重编、费用页零费用复读、AI 披露字段口径。
