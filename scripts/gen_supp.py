#!/usr/bin/env python3
"""Generate supplementary JMH sources for JOT threshold refinement.
New sealed hierarchies T20/T24/T28 + switch benchmarks for N in {16,20,24,28,32}.
Frozen main sources (src/) are NOT touched; output goes to src_supp/."""
import os

SIZES = [16, 20, 24, 28, 32]
NEW_SEALED = [20, 24, 28]
OUT = os.path.join(os.path.dirname(__file__), "..", "src_supp", "jot", "bench")
os.makedirs(OUT, exist_ok=True)

def types_java():
    s = ["package jot.bench;", ""]
    for n in NEW_SEALED:
        permits = ", ".join(f"T{n}_{i}" for i in range(n))
        s.append(f"sealed interface T{n} permits {permits} {{")
        s.append("    int op();")
        s.append("}")
        for i in range(n):
            s.append(f"final class T{n}_{i} implements T{n} {{")
            s.append("    final int f;")
            s.append(f"    T{n}_{i}(int f) {{ this.f = f; }}")
            s.append(f"    public int op() {{ return f + {i}; }}")
            s.append("}")
        s.append("")
    return "\n".join(s) + "\n"

def bench_java():
    s = ["package jot.bench;", "",
         "import org.openjdk.jmh.annotations.*;",
         "import java.util.concurrent.TimeUnit;", "",
         "@BenchmarkMode(Mode.AverageTime)",
         "@OutputTimeUnit(TimeUnit.NANOSECONDS)",
         "@State(Scope.Thread)",
         "public class SuppBench {", "",
         '    @Param({"FIRST", "LAST"})',
         "    public String hit;", "",
         "    int cursor;"]
    for n in SIZES:
        s.append(f"    Object[] openArr{n};")
        s.append(f"    Object[] sealedArr{n};")
    s += ["",
          "    @Setup(Level.Trial)",
          "    public void setup() {"]
    for n in SIZES:
        s.append(f"        openArr{n} = buildOpen({n});")
        s.append(f"        sealedArr{n} = buildSealed({n});")
    s += ["    }", "",
          "    private int hitIndex(int n) {",
          '        return "FIRST".equals(hit) ? 0 : n - 1;',
          "    }", "",
          "    private Object[] buildOpen(int n) {",
          "        Object[] arr = new Object[1024];",
          "        Object v = makeOpen(hitIndex(n));",
          "        for (int i = 0; i < arr.length; i++) arr[i] = v;",
          "        return arr;",
          "    }", "",
          "    private Object[] buildSealed(int n) {",
          "        Object[] arr = new Object[1024];",
          "        Object v = makeSealed(n, hitIndex(n));",
          "        for (int i = 0; i < arr.length; i++) arr[i] = v;",
          "        return arr;",
          "    }", "",
          "    private static Open makeOpen(int i) {",
          "        return switch (i) {"]
    for i in range(32):
        s.append(f"            case {i} -> new O{i}({i * 7 + 1});")
    s += ["            default -> throw new IllegalArgumentException();",
          "        };",
          "    }", "",
          "    private static Object makeSealed(int n, int i) {"]
    for n in [16, 32]:
        s.append(f"        if (n == {n}) return switch (i) {{")
        for i in range(n):
            s.append(f"            case {i} -> new S{n}_{i}({i * 7 + 1});")
        s.append("            default -> throw new IllegalArgumentException();")
        s.append("        };")
    for n in NEW_SEALED:
        s.append(f"        if (n == {n}) return switch (i) {{")
        for i in range(n):
            s.append(f"            case {i} -> new T{n}_{i}({i * 7 + 1});")
        s.append("            default -> throw new IllegalArgumentException();")
        s.append("        };")
    s += ["        throw new IllegalArgumentException();",
          "    }", ""]

    def sealed_type(n):
        return f"S{n}" if n in (16, 32) else f"T{n}"
    def sealed_cls(n, i):
        return f"S{n}_{i}" if n in (16, 32) else f"T{n}_{i}"

    for n in SIZES:
        st = sealed_type(n)
        s += [f"    @Benchmark public int switchSealed{n}() {{",
              f"        {st} x = ({st}) sealedArr{n}[cursor++ & 1023];",
              "        return switch (x) {"]
        for i in range(n):
            s.append(f"            case {sealed_cls(n, i)} o -> o.f + {i};")
        s += ["            case null -> -1;", "        };", "    }", ""]
        s += [f"    @Benchmark public int switchOpen{n}() {{",
              f"        Object x = openArr{n}[cursor++ & 1023];",
              "        return switch (x) {"]
        for i in range(n):
            s.append(f"            case O{i} o -> o.f + {i};")
        s += ["            case null -> -1;", "            default -> -1;", "        };", "    }", ""]
    s += ["}", ""]
    return "\n".join(s)

with open(os.path.join(OUT, "SuppTypes.java"), "w") as f:
    f.write(types_java())
with open(os.path.join(OUT, "SuppBench.java"), "w") as f:
    f.write(bench_java())
print("generated", os.listdir(OUT))
