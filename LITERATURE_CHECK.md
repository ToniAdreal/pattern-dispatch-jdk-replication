# LITERATURE_CHECK — JOT 线参考文献核真

核验日期：2026-12-19。核验方式：学术文献逐条经 Crossref API 核对（DOI 直查或题名+作者检索后以返回题名比对，原始返回存 data/lit_*.json）；JEP 与 JMH 经 OpenJDK 官方页核对（openjdk.org，394/406/441 全文亲读，其余题名抓取核对）。核不到或题名比对不合者不计入下表（候选与淘汰记录见 data/lit_crossref_raw.json 等原始文件）。

## A. Java 语言规范与官方设计文档（JEP 与工具）

1. OpenJDK. JEP 359: Records (Preview). JDK 14 预览. https://openjdk.org/jeps/359 （核验：OpenJDK 官方 JEP 页）
2. OpenJDK. JEP 361: Switch Expressions. JDK 14 定版. https://openjdk.org/jeps/361 （核验：OpenJDK 官方 JEP 页）
3. OpenJDK. JEP 394: Pattern Matching for instanceof. JDK 16 定版. https://openjdk.org/jeps/394 （核验：OpenJDK 官方 JEP 页）
4. OpenJDK. JEP 406: Pattern Matching for switch (Preview). JDK 17 预览. https://openjdk.org/jeps/406 （核验：OpenJDK 官方 JEP 页）
5. OpenJDK. JEP 409: Sealed Classes. JDK 17 定版. https://openjdk.org/jeps/409 （核验：OpenJDK 官方 JEP 页）
6. OpenJDK. JEP 420: Pattern Matching for switch (Second Preview). JDK 18 预览. https://openjdk.org/jeps/420 （核验：OpenJDK 官方 JEP 页）
7. OpenJDK. JEP 427: Pattern Matching for switch (Third Preview). JDK 19 预览. https://openjdk.org/jeps/427 （核验：OpenJDK 官方 JEP 页）
8. OpenJDK. JEP 433: Pattern Matching for switch (Fourth Preview). JDK 20 预览. https://openjdk.org/jeps/433 （核验：OpenJDK 官方 JEP 页）
9. OpenJDK. JEP 440: Record Patterns. JDK 21 定版. https://openjdk.org/jeps/440 （核验：OpenJDK 官方 JEP 页）
10. OpenJDK. JEP 441: Pattern Matching for switch. JDK 21 定版. https://openjdk.org/jeps/441 （核验：OpenJDK 官方 JEP 页）
11. OpenJDK. JEP 443: Unnamed Patterns and Variables (Preview). JDK 21 预览. https://openjdk.org/jeps/443 （核验：OpenJDK 官方 JEP 页）
12. OpenJDK. JEP 455: Primitive Types in Patterns, instanceof, and switch (Preview). JDK 23 预览. https://openjdk.org/jeps/455 （核验：OpenJDK 官方 JEP 页）
13. OpenJDK Code Tools. JMH: Java Microbenchmark Harness. https://openjdk.org/projects/code-tools/jmh/ （核验：OpenJDK 官方项目页；本实验用 1.37 版，版本以华硕机 .m2 实测为准）

## B. 性能测量与微基准方法学

14. Georges, Buytaert, Eeckhout. Statistically rigorous java performance evaluation. Proceedings of the 22nd annual ACM SIGPLAN conference on Object-oriented programming systems, languages and applications, 57-76, 2007. DOI: 10.1145/1297027.1297033 （核验：Crossref API）
15. Blackburn, McKinley, Garner, Hoffmann, Khan, Bentzur, Diwan, Feinberg. Wake up and smell the coffee. Communications of the ACM 51, 83-89, 2008. DOI: 10.1145/1378704.1378723 （核验：Crossref API）
16. Mytkowicz, Diwan, Hauswirth, Sweeney. Producing wrong data without doing anything obviously wrong!. ACM SIGPLAN Notices 44, 265-276, 2009. DOI: 10.1145/1508284.1508275 （核验：Crossref API）
17. Kalibera, Jones. Rigorous benchmarking in reasonable time. Proceedings of the 2013 international symposium on memory management, 63-74, 2013. DOI: 10.1145/2491894.2464160 （核验：Crossref API）
18. Barrett, Bolz-Tereick, Killick, Mount, Tratt. Virtual machine warmup blows hot and cold. Proceedings of the ACM on Programming Languages 1, 1-27, 2017. DOI: 10.1145/3133876 （核验：Crossref API）
19. Laaber, Scheuner, Leitner. Software microbenchmarking in the cloud. How bad is it really?. Empirical Software Engineering 24, 2469-2508, 2019. DOI: 10.1007/s10664-019-09681-1 （核验：Crossref API）
20. Blackburn, Garner, Hoffmann, Khang, McKinley, Bentzur, Diwan, Feinberg. The DaCapo benchmarks. Proceedings of the 21st annual ACM SIGPLAN conference on Object-oriented programming systems, languages, and applications, 169-190, 2006. DOI: 10.1145/1167473.1167488 （核验：Crossref API）

## C. 方法派发、内联与 JIT 优化

21. Deutsch, Schiffman. Efficient implementation of the smalltalk-80 system. Proceedings of the 11th ACM SIGACT-SIGPLAN symposium on Principles of programming languages  - POPL '84, 297-302, 1984. DOI: 10.1145/800017.800542 （核验：Crossref API）
22. Chambers, Ungar. Customization: optimizing compiler technology for SELF, a dynamically-typed object-oriented programming language. ACM SIGPLAN Notices 24, 146-160, 1989. DOI: 10.1145/74818.74831 （核验：Crossref API）
23. Kiczales, Rodriguez. Efficient method dispatch in PCL. Proceedings of the 1990 ACM conference on LISP and functional programming, 99-105, 1990. DOI: 10.1145/91556.91600 （核验：Crossref API）
24. Chambers, Ungar, Lee. An efficient implementation of SELF, a dynamically-typed object-oriented language based on prototypes. Lisp and Symbolic Computation 4, 243-281, 1991. DOI: 10.1007/bf01806108 （核验：Crossref API）
25. Hölzle, Chambers, Ungar. Optimizing dynamically-typed object-oriented languages with polymorphic inline caches. Lecture Notes in Computer Science, 21-38, 1991（ECOOP'91，LNCS 512；Crossref 未返回年份，据会议届次）. DOI: 10.1007/bfb0057013 （核验：Crossref API）
26. Hölzle, Ungar. A third-generation SELF implementation. Proceedings of the ninth annual conference on Object-oriented programming systems, language, and applications  - OOPSLA '94, 229-243, 1994. DOI: 10.1145/191080.191116 （核验：Crossref API）
27. Hölzle, Ungar. Optimizing dynamically-dispatched calls with run-time type feedback. ACM SIGPLAN Notices 29, 326-336, 1994. DOI: 10.1145/773473.178478 （核验：Crossref API）
28. Grove, Dean, Garrett, Chambers. Profile-guided receiver class prediction. ACM SIGPLAN Notices 30, 108-123, 1995. DOI: 10.1145/217839.217848 （核验：Crossref API）
29. Agesen. Constraint-based type inference and parametric polymorphism. Lecture Notes in Computer Science, 78-100, 1994. DOI: 10.1007/3-540-58485-4_34 （核验：Crossref API）
30. Click, Paleczny. A simple graph-based intermediate representation. ACM SIGPLAN Notices 30, 35-49, 1995. DOI: 10.1145/202530.202534 （核验：Crossref API）
31. Dean, Grove, Chambers. Optimization of Object-Oriented Programs Using Static Class Hierarchy Analysis. Lecture Notes in Computer Science, 77-101, 1995（ECOOP'95，LNCS 952；Crossref 未返回年份，据会议届次）. DOI: 10.1007/3-540-49538-x_5 （核验：Crossref API）
32. Bacon, Sweeney. Fast static analysis of C++ virtual function calls. ACM SIGPLAN Notices 31, 324-341, 1996. DOI: 10.1145/236338.236371 （核验：Crossref API）
33. Aigner, Hölzle. Eliminating virtual function calls in C++ programs. Lecture Notes in Computer Science, 142-166, 1996. DOI: 10.1007/bfb0053060 （核验：Crossref API）
34. Detlefs, Agesen. Inlining of Virtual Methods. Lecture Notes in Computer Science, 258-277, 1999. DOI: 10.1007/3-540-48743-3_12 （核验：Crossref API）
35. Ishizaki, Kawahito, Yasue, Takeuchi, Ogasawara, Suganuma, Onodera, Komatsu. Design, implementation, and evaluation of optimizations in a just-in-time compiler. Proceedings of the ACM 1999 conference on Java Grande, 119-128, 1999. DOI: 10.1145/304065.304111 （核验：Crossref API）
36. Choi, Gupta, Serrano, Sreedhar, Midkiff. Escape analysis for Java. ACM SIGPLAN Notices 34, 1-19, 1999. DOI: 10.1145/320385.320386 （核验：Crossref API）
37. Blanchet. Escape analysis for object-oriented languages. ACM SIGPLAN Notices 34, 20-34, 1999. DOI: 10.1145/320385.320387 （核验：Crossref API）
38. Roth, Moshovos, Sohi. Improving virtual function call target prediction via dependence-based pre-computation. Proceedings of the 13th international conference on Supercomputing, 356-364, 1999. DOI: 10.1145/305138.305213 （核验：Crossref API）
39. Ishizaki, Kawahito, Yasue, Komatsu, Nakatani. A study of devirtualization techniques for a Java Just-In-Time compiler. ACM SIGPLAN Notices 35, 294-310, 2000. DOI: 10.1145/354222.353191 （核验：Crossref API）
40. Grove, Chambers. A framework for call graph construction algorithms. ACM Transactions on Programming Languages and Systems 23, 685-746, 2001. DOI: 10.1145/506315.506316 （核验：Crossref API）
41. Click, Rose. Fast subtype checking in the HotSpot JVM. Proceedings of the ACM SIGPLAN 2002 conference on Programming language design and implementation (PLDI '02) / ACM SIGPLAN Notices, 2002. DOI: 10.1145/583810.583821 （核验：Crossref API）
42. Ertl, Gregg. Optimizing indirect branch prediction accuracy in virtual machine interpreters. ACM SIGPLAN Notices 38, 278-288, 2003. DOI: 10.1145/780822.781162 （核验：Crossref API）
43. Arnold, Fink, Grove, Hind, Sweeney. A Survey of Adaptive Optimization in Virtual Machines. Proceedings of the IEEE 93, 449-466, 2005. DOI: 10.1109/jproc.2004.840305 （核验：Crossref API）
44. Arnold, Grove. Collecting and Exploiting High-Accuracy Call Graph Profiles in Virtual Machines. International Symposium on Code Generation and Optimization, 51-62, 2005（CGO'05；Crossref 未返回年份，据 DOI 与会议届次）. DOI: 10.1109/cgo.2005.9 （核验：Crossref API）
45. Kotzmann, Wimmer, Mössenböck, Rodriguez, Russell, Cox. Design of the Java HotSpot™ client compiler for Java 6. ACM Transactions on Architecture and Code Optimization 5, 1-32, 2008. DOI: 10.1145/1369396.1370017 （核验：Crossref API）
46. Rose. Bytecodes meet combinators. Proceedings of the Third Workshop on Virtual Machines and Intermediate Languages, 1-11, 2009. DOI: 10.1145/1711506.1711508 （核验：Crossref API）
47. Brunthaler. Inline Caching Meets Quickening. Lecture Notes in Computer Science, 429-451, 2010. DOI: 10.1007/978-3-642-14107-2_21 （核验：Crossref API）
48. Arnold, Fink, Grove, Hind, Sweeney. Adaptive optimization in the Jalapeno JVM. ACM SIGPLAN Notices 46, 65-83, 2011（ACM SIGPLAN Notices 重印版；原刊 OOPSLA 2000）. DOI: 10.1145/1988042.1988048 （核验：Crossref API）
49. Duboscq, Würthinger, Stadler, Wimmer, Simon, Mössenböck. An intermediate representation for speculative optimizations in a dynamic compiler. Proceedings of the 7th ACM workshop on Virtual machines and intermediate languages, 1-10, 2013. DOI: 10.1145/2542142.2542143 （核验：Crossref API）
50. Menard, Seaton, Daloze. Specializing ropes for ruby. Proceedings of the 15th International Conference on Managed Languages &amp; Runtimes - ManLang '18, 1-7, 2018. DOI: 10.1145/3237009.3237026 （核验：Crossref API）
51. Fors, Hedin. Visual Instance Inlining and Specialization. Proceedings of the 1st International Workshop on Real World Domain Specific Languages, 1-10, 2016. DOI: 10.1145/2889420.2889423 （核验：Crossref API）
52. Chambers, Ungar. Efficient implementation of object-oriented programming languages (abstract). Addendum to the proceedings on Object-oriented programming systems, languages, and applications (Addendum)  - OOPSLA '92, 224, 1992. DOI: 10.1145/157709.157785 （核验：Crossref API）

## D. 模式匹配编译与表达式问题

53. Sestoft. ML pattern match compilation and partial evaluation. Lecture Notes in Computer Science, 446-464, 1996. DOI: 10.1007/3-540-61580-6_22 （核验：Crossref API）
54. Forax, Roussel. Recursive Types and Pattern-Matching in Java. Lecture Notes in Computer Science, 147-164, 2000. DOI: 10.1007/3-540-40048-6_12 （核验：Crossref API）
55. Lämmel, Jones. Scrap your boilerplate. ACM SIGPLAN Notices 38, 26-37, 2003. DOI: 10.1145/640136.604179 （核验：Crossref API）
56. Torgersen. The Expression Problem Revisited. Lecture Notes in Computer Science, 123-146, 2004. DOI: 10.1007/978-3-540-24851-4_6 （核验：Crossref API）
57. Maranget. Compiling pattern matching to good decision trees. Proceedings of the 2008 ACM SIGPLAN workshop on ML, 35-46, 2008. DOI: 10.1145/1411304.1411311 （核验：Crossref API）
58. SWIERSTRA. Data types à la carte. Journal of Functional Programming 18, 423-436, 2008. DOI: 10.1017/s0956796808006758 （核验：Crossref API）
59. Oliveira, Cook. Extensibility for the Masses. Lecture Notes in Computer Science, 2-27, 2012. DOI: 10.1007/978-3-642-31057-7_2 （核验：Crossref API）

## E. 访问者、密封与类型检查

60. Grogono, Bennett. Polymorphism and type checking in object-oriented languages. ACM SIGPLAN Notices 24, 109-115, 1989. DOI: 10.1145/71605.71614 （核验：Crossref API）
61. Palsberg, Jay. The essence of the Visitor pattern. Proceedings. The Twenty-Second Annual International Computer Software and Applications Conference (Compsac '98) (Cat. No.98CB 36241), 9-15, 1998（COMPSAC'98；Crossref 未返回年份，据 DOI 与会议届次）. DOI: 10.1109/cmpsac.1998.716629 （核验：Crossref API）
62. Zaks, Feldman, Aizikowitz. Sealed calls in Java packages. ACM SIGPLAN Notices 35, 83-92, 2000. DOI: 10.1145/354222.353177 （核验：Crossref API）
63. Leroy. Java Bytecode Verification: Algorithms and Formalizations. Journal of Automated Reasoning 30, 235-269, 2003. DOI: 10.1023/a:1025055424017 （核验：Crossref API）

## 计数

已核实计入：63 条（JEP 12 条 + JMH 工具 1 条 + 学术文献 50 条）。下限 45 条已满足。

## 未核实/淘汰说明（不计入）

- The Java HotSpot Server Compiler（Paleczny et al.）：Crossref 多轮检索未返回题名相合记录，暂不计入；HotSpot 编译器背景以 Kotzmann et al. 2008（client compiler）与 Click & Rose 2002 覆盖。
- One VM to Rule Them All（Würthinger et al., OOPSLA 2013）、Specializing Dynamic Techniques for Implementing the Ruby Programming Language（Seaton et al., DLS 2015）、Practical Partial Evaluation（Würthinger et al., PLDI 2017）、Debugging Optimized Code with Dynamic Deoptimization（Hölzle et al., PLDI 1992）：Crossref 检索返回空或 429，未取得可比对元数据，不计入；Graal/Truffle 背景以 Duboscq et al. 2013 与 Menard et al. 2018 覆盖。
- Pattern Matching for Java（Goetz 设计文档）：非 Crossref 索引文献，以 JEP 394/406/441 官方页覆盖其内容，不单列。
- Empirical study of pattern matching in Java：多轮检索未找到题名相合的同行评审文献；本研究与近作的关系在 PHASE1_REPORT 中以 JEP 441 的 O(n)/O(1) 主张与模式匹配编译文献（Maranget 2008、Sestoft 1996）定位，不虚构近作。
