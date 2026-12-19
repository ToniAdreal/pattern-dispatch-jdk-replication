#!/usr/bin/env python3
"""Generate JMH sources for JOT dispatch benchmark. Deterministic, no randomness here.
Matrix frozen in EXPERIMENT_CONTRACT.md (2026-12-19)."""
import os

SIZES = [4, 8, 16, 32]
OUT = os.path.join(os.path.dirname(__file__), "..", "src", "jot", "bench")
os.makedirs(OUT, exist_ok=True)

def types_java():
    s = ["package jot.bench;", ""]
    # ---- open hierarchy ----
    s.append("interface Open {")
    s.append("    int op();")
    for n in SIZES:
        s.append(f"    int accept(OpenVisitor{n} v);")
    s.append("}")
    s.append("")
    for n in SIZES:
        s.append(f"interface OpenVisitor{n} {{")
        for i in range(n):
            s.append(f"    int visit{i}(O{i} o);")
        s.append("    default int visitOther() { return -1; }")
        s.append("}")
        s.append(f"final class OpenVisitorImpl{n} implements OpenVisitor{n} {{")
        for i in range(n):
            s.append(f"    public int visit{i}(O{i} o) {{ return o.f + {i}; }}")
        s.append("}")
        s.append("")
    for i in range(32):
        s.append(f"final class O{i} implements Open {{")
        s.append("    final int f;")
        s.append(f"    O{i}(int f) {{ this.f = f; }}")
        s.append(f"    public int op() {{ return f + {i}; }}")
        for n in SIZES:
            if i < n:
                s.append(f"    public int accept(OpenVisitor{n} v) {{ return v.visit{i}(this); }}")
            else:
                s.append(f"    public int accept(OpenVisitor{n} v) {{ return v.visitOther(); }}")
        s.append("}")
    s.append("")
    # ---- sealed hierarchies per size ----
    for n in SIZES:
        permits = ", ".join(f"S{n}_{i}" for i in range(n))
        s.append(f"sealed interface S{n} permits {permits} {{")
        s.append("    int op();")
        s.append(f"    int accept(S{n}Visitor v);")
        s.append("}")
        s.append(f"interface S{n}Visitor {{")
        for i in range(n):
            s.append(f"    int visit{i}(S{n}_{i} o);")
        s.append("}")
        s.append(f"final class S{n}VisitorImpl implements S{n}Visitor {{")
        for i in range(n):
            s.append(f"    public int visit{i}(S{n}_{i} o) {{ return o.f + {i}; }}")
        s.append("}")
        for i in range(n):
            s.append(f"final class S{n}_{i} implements S{n} {{")
            s.append("    final int f;")
            s.append(f"    S{n}_{i}(int f) {{ this.f = f; }}")
            s.append(f"    public int op() {{ return f + {i}; }}")
            s.append(f"    public int accept(S{n}Visitor v) {{ return v.visit{i}(this); }}")
            s.append("}")
        s.append("")
    return "\n".join(s) + "\n"

def bench_java():
    s = ["package jot.bench;", "",
         "import org.openjdk.jmh.annotations.*;",
         "import java.util.Random;",
         "import java.util.concurrent.TimeUnit;", "",
         "@BenchmarkMode(Mode.AverageTime)",
         "@OutputTimeUnit(TimeUnit.NANOSECONDS)",
         "@State(Scope.Thread)",
         "public class DispatchBench {", "",
         '    @Param({"FIRST", "MIDDLE", "LAST", "UNIFORM"})',
         "    public String hit;", "",
         '    @Param({"0", "10"})',
         "    public int nullPct;", "",
         "    int cursor;"]
    for n in SIZES:
        s.append(f"    Object[] openArr{n};")
        s.append(f"    Object[] sealedArr{n};")
        s.append(f"    final OpenVisitor{n} openVisitor{n} = new OpenVisitorImpl{n}();")
        s.append(f"    final S{n}Visitor sealedVisitor{n} = new S{n}VisitorImpl();")
    s += ["",
          "    @Setup(Level.Trial)",
          "    public void setup() {"]
    for n in SIZES:
        s.append(f"        openArr{n} = buildOpen({n});")
        s.append(f"        sealedArr{n} = buildSealed({n});")
    s += ["    }", "",
          "    private int hitIndex(int n) {",
          '        return switch (hit) { case "FIRST" -> 0; case "MIDDLE" -> n / 2; case "LAST" -> n - 1; default -> -1; };',
          "    }", "",
          "    private Object[] buildOpen(int n) {",
          "        Object[] pool = new Object[n];",
          "        for (int i = 0; i < n; i++) pool[i] = makeOpen(i);",
          "        return fill(pool, n);",
          "    }", "",
          "    private Object[] buildSealed(int n) {",
          "        Object[] pool = new Object[n];",
          "        for (int i = 0; i < n; i++) pool[i] = makeSealed(n, i);",
          "        return fill(pool, n);",
          "    }", "",
          "    private Object[] fill(Object[] pool, int n) {",
          "        Object[] arr = new Object[1024];",
          "        int h = hitIndex(n);",
          "        if (h >= 0) {",
          "            for (int i = 0; i < arr.length; i++) arr[i] = pool[h];",
          "        } else {",
          "            for (int i = 0; i < arr.length; i++) arr[i] = pool[i % n];",
          "            Random rnd = new Random(42L);",
          "            for (int i = arr.length - 1; i > 0; i--) {",
          "                int j = rnd.nextInt(i + 1);",
          "                Object t = arr[i]; arr[i] = arr[j]; arr[j] = t;",
          "            }",
          "        }",
          "        if (nullPct > 0) {",
          "            Random rnd = new Random(12345L);",
          "            for (int i = 0; i < arr.length; i++) if (rnd.nextInt(100) < nullPct) arr[i] = null;",
          "        }",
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
    for n in SIZES:
        s.append(f"        if (n == {n}) return switch (i) {{")
        for i in range(n):
            s.append(f"            case {i} -> new S{n}_{i}({i * 7 + 1});")
        s.append("            default -> throw new IllegalArgumentException();")
        s.append("        };")
    s += ["        throw new IllegalArgumentException();",
          "    }", ""]

    for n in SIZES:
        # instanceof pattern, open
        s += [f"    @Benchmark public int instanceofPatternOpen{n}() {{",
              f"        Object x = openArr{n}[cursor++ & 1023];"]
        for i in range(n):
            s.append(f"        if (x instanceof O{i} o) return o.f + {i};")
        s += ["        return -1;", "    }", ""]
        # instanceof pattern, sealed
        s += [f"    @Benchmark public int instanceofPatternSealed{n}() {{",
              f"        S{n} x = (S{n}) sealedArr{n}[cursor++ & 1023];"]
        for i in range(n):
            s.append(f"        if (x instanceof S{n}_{i} o) return o.f + {i};")
        s += ["        return -1;", "    }", ""]
        # switch sealed (exhaustive)
        s += [f"    @Benchmark public int switchSealed{n}() {{",
              f"        S{n} x = (S{n}) sealedArr{n}[cursor++ & 1023];",
              "        return switch (x) {"]
        for i in range(n):
            s.append(f"            case S{n}_{i} o -> o.f + {i};")
        s += ["            case null -> -1;", "        };", "    }", ""]
        # switch open (default)
        s += [f"    @Benchmark public int switchOpen{n}() {{",
              f"        Object x = openArr{n}[cursor++ & 1023];",
              "        return switch (x) {"]
        for i in range(n):
            s.append(f"            case O{i} o -> o.f + {i};")
        s += ["            case null -> -1;", "            default -> -1;", "        };", "    }", ""]
        # traditional cast, open
        s += [f"    @Benchmark public int traditionalOpen{n}() {{",
              f"        Object x = openArr{n}[cursor++ & 1023];"]
        for i in range(n):
            s.append(f"        if (x instanceof O{i}) return ((O{i}) x).f + {i};")
        s += ["        return -1;", "    }", ""]
        # traditional cast, sealed
        s += [f"    @Benchmark public int traditionalSealed{n}() {{",
              f"        S{n} x = (S{n}) sealedArr{n}[cursor++ & 1023];"]
        for i in range(n):
            s.append(f"        if (x instanceof S{n}_{i}) return ((S{n}_{i}) x).f + {i};")
        s += ["        return -1;", "    }", ""]
        # virtual open
        s += [f"    @Benchmark public int virtualOpen{n}() {{",
              f"        Open x = (Open) openArr{n}[cursor++ & 1023];",
              "        return x == null ? -1 : x.op();", "    }", ""]
        # virtual sealed
        s += [f"    @Benchmark public int virtualSealed{n}() {{",
              f"        S{n} x = (S{n}) sealedArr{n}[cursor++ & 1023];",
              "        return x == null ? -1 : x.op();", "    }", ""]
        # visitor open
        s += [f"    @Benchmark public int visitorOpen{n}() {{",
              f"        Open x = (Open) openArr{n}[cursor++ & 1023];",
              f"        return x == null ? -1 : x.accept(openVisitor{n});", "    }", ""]
        # visitor sealed
        s += [f"    @Benchmark public int visitorSealed{n}() {{",
              f"        S{n} x = (S{n}) sealedArr{n}[cursor++ & 1023];",
              f"        return x == null ? -1 : x.accept(sealedVisitor{n});", "    }", ""]

    s += ["    @Benchmark public int loadOnly() {",
          "        Object x = openArr32[cursor++ & 1023];",
          "        return x == null ? -1 : x.getClass().hashCode() & 1;",
          "    }", "}", ""]
    return "\n".join(s)

with open(os.path.join(OUT, "Types.java"), "w") as f:
    f.write(types_java())
with open(os.path.join(OUT, "DispatchBench.java"), "w") as f:
    f.write(bench_java())
print("generated", os.listdir(OUT))
