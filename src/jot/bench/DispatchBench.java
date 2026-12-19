package jot.bench;

import org.openjdk.jmh.annotations.*;
import java.util.Random;
import java.util.concurrent.TimeUnit;

@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.NANOSECONDS)
@State(Scope.Thread)
public class DispatchBench {

    @Param({"FIRST", "MIDDLE", "LAST", "UNIFORM"})
    public String hit;

    @Param({"0", "10"})
    public int nullPct;

    int cursor;
    Object[] openArr4;
    Object[] sealedArr4;
    final OpenVisitor4 openVisitor4 = new OpenVisitorImpl4();
    final S4Visitor sealedVisitor4 = new S4VisitorImpl();
    Object[] openArr8;
    Object[] sealedArr8;
    final OpenVisitor8 openVisitor8 = new OpenVisitorImpl8();
    final S8Visitor sealedVisitor8 = new S8VisitorImpl();
    Object[] openArr16;
    Object[] sealedArr16;
    final OpenVisitor16 openVisitor16 = new OpenVisitorImpl16();
    final S16Visitor sealedVisitor16 = new S16VisitorImpl();
    Object[] openArr32;
    Object[] sealedArr32;
    final OpenVisitor32 openVisitor32 = new OpenVisitorImpl32();
    final S32Visitor sealedVisitor32 = new S32VisitorImpl();

    @Setup(Level.Trial)
    public void setup() {
        openArr4 = buildOpen(4);
        sealedArr4 = buildSealed(4);
        openArr8 = buildOpen(8);
        sealedArr8 = buildSealed(8);
        openArr16 = buildOpen(16);
        sealedArr16 = buildSealed(16);
        openArr32 = buildOpen(32);
        sealedArr32 = buildSealed(32);
    }

    private int hitIndex(int n) {
        return switch (hit) { case "FIRST" -> 0; case "MIDDLE" -> n / 2; case "LAST" -> n - 1; default -> -1; };
    }

    private Object[] buildOpen(int n) {
        Object[] pool = new Object[n];
        for (int i = 0; i < n; i++) pool[i] = makeOpen(i);
        return fill(pool, n);
    }

    private Object[] buildSealed(int n) {
        Object[] pool = new Object[n];
        for (int i = 0; i < n; i++) pool[i] = makeSealed(n, i);
        return fill(pool, n);
    }

    private Object[] fill(Object[] pool, int n) {
        Object[] arr = new Object[1024];
        int h = hitIndex(n);
        if (h >= 0) {
            for (int i = 0; i < arr.length; i++) arr[i] = pool[h];
        } else {
            for (int i = 0; i < arr.length; i++) arr[i] = pool[i % n];
            Random rnd = new Random(42L);
            for (int i = arr.length - 1; i > 0; i--) {
                int j = rnd.nextInt(i + 1);
                Object t = arr[i]; arr[i] = arr[j]; arr[j] = t;
            }
        }
        if (nullPct > 0) {
            Random rnd = new Random(12345L);
            for (int i = 0; i < arr.length; i++) if (rnd.nextInt(100) < nullPct) arr[i] = null;
        }
        return arr;
    }

    private static Open makeOpen(int i) {
        return switch (i) {
            case 0 -> new O0(1);
            case 1 -> new O1(8);
            case 2 -> new O2(15);
            case 3 -> new O3(22);
            case 4 -> new O4(29);
            case 5 -> new O5(36);
            case 6 -> new O6(43);
            case 7 -> new O7(50);
            case 8 -> new O8(57);
            case 9 -> new O9(64);
            case 10 -> new O10(71);
            case 11 -> new O11(78);
            case 12 -> new O12(85);
            case 13 -> new O13(92);
            case 14 -> new O14(99);
            case 15 -> new O15(106);
            case 16 -> new O16(113);
            case 17 -> new O17(120);
            case 18 -> new O18(127);
            case 19 -> new O19(134);
            case 20 -> new O20(141);
            case 21 -> new O21(148);
            case 22 -> new O22(155);
            case 23 -> new O23(162);
            case 24 -> new O24(169);
            case 25 -> new O25(176);
            case 26 -> new O26(183);
            case 27 -> new O27(190);
            case 28 -> new O28(197);
            case 29 -> new O29(204);
            case 30 -> new O30(211);
            case 31 -> new O31(218);
            default -> throw new IllegalArgumentException();
        };
    }

    private static Object makeSealed(int n, int i) {
        if (n == 4) return switch (i) {
            case 0 -> new S4_0(1);
            case 1 -> new S4_1(8);
            case 2 -> new S4_2(15);
            case 3 -> new S4_3(22);
            default -> throw new IllegalArgumentException();
        };
        if (n == 8) return switch (i) {
            case 0 -> new S8_0(1);
            case 1 -> new S8_1(8);
            case 2 -> new S8_2(15);
            case 3 -> new S8_3(22);
            case 4 -> new S8_4(29);
            case 5 -> new S8_5(36);
            case 6 -> new S8_6(43);
            case 7 -> new S8_7(50);
            default -> throw new IllegalArgumentException();
        };
        if (n == 16) return switch (i) {
            case 0 -> new S16_0(1);
            case 1 -> new S16_1(8);
            case 2 -> new S16_2(15);
            case 3 -> new S16_3(22);
            case 4 -> new S16_4(29);
            case 5 -> new S16_5(36);
            case 6 -> new S16_6(43);
            case 7 -> new S16_7(50);
            case 8 -> new S16_8(57);
            case 9 -> new S16_9(64);
            case 10 -> new S16_10(71);
            case 11 -> new S16_11(78);
            case 12 -> new S16_12(85);
            case 13 -> new S16_13(92);
            case 14 -> new S16_14(99);
            case 15 -> new S16_15(106);
            default -> throw new IllegalArgumentException();
        };
        if (n == 32) return switch (i) {
            case 0 -> new S32_0(1);
            case 1 -> new S32_1(8);
            case 2 -> new S32_2(15);
            case 3 -> new S32_3(22);
            case 4 -> new S32_4(29);
            case 5 -> new S32_5(36);
            case 6 -> new S32_6(43);
            case 7 -> new S32_7(50);
            case 8 -> new S32_8(57);
            case 9 -> new S32_9(64);
            case 10 -> new S32_10(71);
            case 11 -> new S32_11(78);
            case 12 -> new S32_12(85);
            case 13 -> new S32_13(92);
            case 14 -> new S32_14(99);
            case 15 -> new S32_15(106);
            case 16 -> new S32_16(113);
            case 17 -> new S32_17(120);
            case 18 -> new S32_18(127);
            case 19 -> new S32_19(134);
            case 20 -> new S32_20(141);
            case 21 -> new S32_21(148);
            case 22 -> new S32_22(155);
            case 23 -> new S32_23(162);
            case 24 -> new S32_24(169);
            case 25 -> new S32_25(176);
            case 26 -> new S32_26(183);
            case 27 -> new S32_27(190);
            case 28 -> new S32_28(197);
            case 29 -> new S32_29(204);
            case 30 -> new S32_30(211);
            case 31 -> new S32_31(218);
            default -> throw new IllegalArgumentException();
        };
        throw new IllegalArgumentException();
    }

    @Benchmark public int instanceofPatternOpen4() {
        Object x = openArr4[cursor++ & 1023];
        if (x instanceof O0 o) return o.f + 0;
        if (x instanceof O1 o) return o.f + 1;
        if (x instanceof O2 o) return o.f + 2;
        if (x instanceof O3 o) return o.f + 3;
        return -1;
    }

    @Benchmark public int instanceofPatternSealed4() {
        S4 x = (S4) sealedArr4[cursor++ & 1023];
        if (x instanceof S4_0 o) return o.f + 0;
        if (x instanceof S4_1 o) return o.f + 1;
        if (x instanceof S4_2 o) return o.f + 2;
        if (x instanceof S4_3 o) return o.f + 3;
        return -1;
    }

    @Benchmark public int switchSealed4() {
        S4 x = (S4) sealedArr4[cursor++ & 1023];
        return switch (x) {
            case S4_0 o -> o.f + 0;
            case S4_1 o -> o.f + 1;
            case S4_2 o -> o.f + 2;
            case S4_3 o -> o.f + 3;
            case null -> -1;
        };
    }

    @Benchmark public int switchOpen4() {
        Object x = openArr4[cursor++ & 1023];
        return switch (x) {
            case O0 o -> o.f + 0;
            case O1 o -> o.f + 1;
            case O2 o -> o.f + 2;
            case O3 o -> o.f + 3;
            case null -> -1;
            default -> -1;
        };
    }

    @Benchmark public int traditionalOpen4() {
        Object x = openArr4[cursor++ & 1023];
        if (x instanceof O0) return ((O0) x).f + 0;
        if (x instanceof O1) return ((O1) x).f + 1;
        if (x instanceof O2) return ((O2) x).f + 2;
        if (x instanceof O3) return ((O3) x).f + 3;
        return -1;
    }

    @Benchmark public int traditionalSealed4() {
        S4 x = (S4) sealedArr4[cursor++ & 1023];
        if (x instanceof S4_0) return ((S4_0) x).f + 0;
        if (x instanceof S4_1) return ((S4_1) x).f + 1;
        if (x instanceof S4_2) return ((S4_2) x).f + 2;
        if (x instanceof S4_3) return ((S4_3) x).f + 3;
        return -1;
    }

    @Benchmark public int virtualOpen4() {
        Open x = (Open) openArr4[cursor++ & 1023];
        return x == null ? -1 : x.op();
    }

    @Benchmark public int virtualSealed4() {
        S4 x = (S4) sealedArr4[cursor++ & 1023];
        return x == null ? -1 : x.op();
    }

    @Benchmark public int visitorOpen4() {
        Open x = (Open) openArr4[cursor++ & 1023];
        return x == null ? -1 : x.accept(openVisitor4);
    }

    @Benchmark public int visitorSealed4() {
        S4 x = (S4) sealedArr4[cursor++ & 1023];
        return x == null ? -1 : x.accept(sealedVisitor4);
    }

    @Benchmark public int instanceofPatternOpen8() {
        Object x = openArr8[cursor++ & 1023];
        if (x instanceof O0 o) return o.f + 0;
        if (x instanceof O1 o) return o.f + 1;
        if (x instanceof O2 o) return o.f + 2;
        if (x instanceof O3 o) return o.f + 3;
        if (x instanceof O4 o) return o.f + 4;
        if (x instanceof O5 o) return o.f + 5;
        if (x instanceof O6 o) return o.f + 6;
        if (x instanceof O7 o) return o.f + 7;
        return -1;
    }

    @Benchmark public int instanceofPatternSealed8() {
        S8 x = (S8) sealedArr8[cursor++ & 1023];
        if (x instanceof S8_0 o) return o.f + 0;
        if (x instanceof S8_1 o) return o.f + 1;
        if (x instanceof S8_2 o) return o.f + 2;
        if (x instanceof S8_3 o) return o.f + 3;
        if (x instanceof S8_4 o) return o.f + 4;
        if (x instanceof S8_5 o) return o.f + 5;
        if (x instanceof S8_6 o) return o.f + 6;
        if (x instanceof S8_7 o) return o.f + 7;
        return -1;
    }

    @Benchmark public int switchSealed8() {
        S8 x = (S8) sealedArr8[cursor++ & 1023];
        return switch (x) {
            case S8_0 o -> o.f + 0;
            case S8_1 o -> o.f + 1;
            case S8_2 o -> o.f + 2;
            case S8_3 o -> o.f + 3;
            case S8_4 o -> o.f + 4;
            case S8_5 o -> o.f + 5;
            case S8_6 o -> o.f + 6;
            case S8_7 o -> o.f + 7;
            case null -> -1;
        };
    }

    @Benchmark public int switchOpen8() {
        Object x = openArr8[cursor++ & 1023];
        return switch (x) {
            case O0 o -> o.f + 0;
            case O1 o -> o.f + 1;
            case O2 o -> o.f + 2;
            case O3 o -> o.f + 3;
            case O4 o -> o.f + 4;
            case O5 o -> o.f + 5;
            case O6 o -> o.f + 6;
            case O7 o -> o.f + 7;
            case null -> -1;
            default -> -1;
        };
    }

    @Benchmark public int traditionalOpen8() {
        Object x = openArr8[cursor++ & 1023];
        if (x instanceof O0) return ((O0) x).f + 0;
        if (x instanceof O1) return ((O1) x).f + 1;
        if (x instanceof O2) return ((O2) x).f + 2;
        if (x instanceof O3) return ((O3) x).f + 3;
        if (x instanceof O4) return ((O4) x).f + 4;
        if (x instanceof O5) return ((O5) x).f + 5;
        if (x instanceof O6) return ((O6) x).f + 6;
        if (x instanceof O7) return ((O7) x).f + 7;
        return -1;
    }

    @Benchmark public int traditionalSealed8() {
        S8 x = (S8) sealedArr8[cursor++ & 1023];
        if (x instanceof S8_0) return ((S8_0) x).f + 0;
        if (x instanceof S8_1) return ((S8_1) x).f + 1;
        if (x instanceof S8_2) return ((S8_2) x).f + 2;
        if (x instanceof S8_3) return ((S8_3) x).f + 3;
        if (x instanceof S8_4) return ((S8_4) x).f + 4;
        if (x instanceof S8_5) return ((S8_5) x).f + 5;
        if (x instanceof S8_6) return ((S8_6) x).f + 6;
        if (x instanceof S8_7) return ((S8_7) x).f + 7;
        return -1;
    }

    @Benchmark public int virtualOpen8() {
        Open x = (Open) openArr8[cursor++ & 1023];
        return x == null ? -1 : x.op();
    }

    @Benchmark public int virtualSealed8() {
        S8 x = (S8) sealedArr8[cursor++ & 1023];
        return x == null ? -1 : x.op();
    }

    @Benchmark public int visitorOpen8() {
        Open x = (Open) openArr8[cursor++ & 1023];
        return x == null ? -1 : x.accept(openVisitor8);
    }

    @Benchmark public int visitorSealed8() {
        S8 x = (S8) sealedArr8[cursor++ & 1023];
        return x == null ? -1 : x.accept(sealedVisitor8);
    }

    @Benchmark public int instanceofPatternOpen16() {
        Object x = openArr16[cursor++ & 1023];
        if (x instanceof O0 o) return o.f + 0;
        if (x instanceof O1 o) return o.f + 1;
        if (x instanceof O2 o) return o.f + 2;
        if (x instanceof O3 o) return o.f + 3;
        if (x instanceof O4 o) return o.f + 4;
        if (x instanceof O5 o) return o.f + 5;
        if (x instanceof O6 o) return o.f + 6;
        if (x instanceof O7 o) return o.f + 7;
        if (x instanceof O8 o) return o.f + 8;
        if (x instanceof O9 o) return o.f + 9;
        if (x instanceof O10 o) return o.f + 10;
        if (x instanceof O11 o) return o.f + 11;
        if (x instanceof O12 o) return o.f + 12;
        if (x instanceof O13 o) return o.f + 13;
        if (x instanceof O14 o) return o.f + 14;
        if (x instanceof O15 o) return o.f + 15;
        return -1;
    }

    @Benchmark public int instanceofPatternSealed16() {
        S16 x = (S16) sealedArr16[cursor++ & 1023];
        if (x instanceof S16_0 o) return o.f + 0;
        if (x instanceof S16_1 o) return o.f + 1;
        if (x instanceof S16_2 o) return o.f + 2;
        if (x instanceof S16_3 o) return o.f + 3;
        if (x instanceof S16_4 o) return o.f + 4;
        if (x instanceof S16_5 o) return o.f + 5;
        if (x instanceof S16_6 o) return o.f + 6;
        if (x instanceof S16_7 o) return o.f + 7;
        if (x instanceof S16_8 o) return o.f + 8;
        if (x instanceof S16_9 o) return o.f + 9;
        if (x instanceof S16_10 o) return o.f + 10;
        if (x instanceof S16_11 o) return o.f + 11;
        if (x instanceof S16_12 o) return o.f + 12;
        if (x instanceof S16_13 o) return o.f + 13;
        if (x instanceof S16_14 o) return o.f + 14;
        if (x instanceof S16_15 o) return o.f + 15;
        return -1;
    }

    @Benchmark public int switchSealed16() {
        S16 x = (S16) sealedArr16[cursor++ & 1023];
        return switch (x) {
            case S16_0 o -> o.f + 0;
            case S16_1 o -> o.f + 1;
            case S16_2 o -> o.f + 2;
            case S16_3 o -> o.f + 3;
            case S16_4 o -> o.f + 4;
            case S16_5 o -> o.f + 5;
            case S16_6 o -> o.f + 6;
            case S16_7 o -> o.f + 7;
            case S16_8 o -> o.f + 8;
            case S16_9 o -> o.f + 9;
            case S16_10 o -> o.f + 10;
            case S16_11 o -> o.f + 11;
            case S16_12 o -> o.f + 12;
            case S16_13 o -> o.f + 13;
            case S16_14 o -> o.f + 14;
            case S16_15 o -> o.f + 15;
            case null -> -1;
        };
    }

    @Benchmark public int switchOpen16() {
        Object x = openArr16[cursor++ & 1023];
        return switch (x) {
            case O0 o -> o.f + 0;
            case O1 o -> o.f + 1;
            case O2 o -> o.f + 2;
            case O3 o -> o.f + 3;
            case O4 o -> o.f + 4;
            case O5 o -> o.f + 5;
            case O6 o -> o.f + 6;
            case O7 o -> o.f + 7;
            case O8 o -> o.f + 8;
            case O9 o -> o.f + 9;
            case O10 o -> o.f + 10;
            case O11 o -> o.f + 11;
            case O12 o -> o.f + 12;
            case O13 o -> o.f + 13;
            case O14 o -> o.f + 14;
            case O15 o -> o.f + 15;
            case null -> -1;
            default -> -1;
        };
    }

    @Benchmark public int traditionalOpen16() {
        Object x = openArr16[cursor++ & 1023];
        if (x instanceof O0) return ((O0) x).f + 0;
        if (x instanceof O1) return ((O1) x).f + 1;
        if (x instanceof O2) return ((O2) x).f + 2;
        if (x instanceof O3) return ((O3) x).f + 3;
        if (x instanceof O4) return ((O4) x).f + 4;
        if (x instanceof O5) return ((O5) x).f + 5;
        if (x instanceof O6) return ((O6) x).f + 6;
        if (x instanceof O7) return ((O7) x).f + 7;
        if (x instanceof O8) return ((O8) x).f + 8;
        if (x instanceof O9) return ((O9) x).f + 9;
        if (x instanceof O10) return ((O10) x).f + 10;
        if (x instanceof O11) return ((O11) x).f + 11;
        if (x instanceof O12) return ((O12) x).f + 12;
        if (x instanceof O13) return ((O13) x).f + 13;
        if (x instanceof O14) return ((O14) x).f + 14;
        if (x instanceof O15) return ((O15) x).f + 15;
        return -1;
    }

    @Benchmark public int traditionalSealed16() {
        S16 x = (S16) sealedArr16[cursor++ & 1023];
        if (x instanceof S16_0) return ((S16_0) x).f + 0;
        if (x instanceof S16_1) return ((S16_1) x).f + 1;
        if (x instanceof S16_2) return ((S16_2) x).f + 2;
        if (x instanceof S16_3) return ((S16_3) x).f + 3;
        if (x instanceof S16_4) return ((S16_4) x).f + 4;
        if (x instanceof S16_5) return ((S16_5) x).f + 5;
        if (x instanceof S16_6) return ((S16_6) x).f + 6;
        if (x instanceof S16_7) return ((S16_7) x).f + 7;
        if (x instanceof S16_8) return ((S16_8) x).f + 8;
        if (x instanceof S16_9) return ((S16_9) x).f + 9;
        if (x instanceof S16_10) return ((S16_10) x).f + 10;
        if (x instanceof S16_11) return ((S16_11) x).f + 11;
        if (x instanceof S16_12) return ((S16_12) x).f + 12;
        if (x instanceof S16_13) return ((S16_13) x).f + 13;
        if (x instanceof S16_14) return ((S16_14) x).f + 14;
        if (x instanceof S16_15) return ((S16_15) x).f + 15;
        return -1;
    }

    @Benchmark public int virtualOpen16() {
        Open x = (Open) openArr16[cursor++ & 1023];
        return x == null ? -1 : x.op();
    }

    @Benchmark public int virtualSealed16() {
        S16 x = (S16) sealedArr16[cursor++ & 1023];
        return x == null ? -1 : x.op();
    }

    @Benchmark public int visitorOpen16() {
        Open x = (Open) openArr16[cursor++ & 1023];
        return x == null ? -1 : x.accept(openVisitor16);
    }

    @Benchmark public int visitorSealed16() {
        S16 x = (S16) sealedArr16[cursor++ & 1023];
        return x == null ? -1 : x.accept(sealedVisitor16);
    }

    @Benchmark public int instanceofPatternOpen32() {
        Object x = openArr32[cursor++ & 1023];
        if (x instanceof O0 o) return o.f + 0;
        if (x instanceof O1 o) return o.f + 1;
        if (x instanceof O2 o) return o.f + 2;
        if (x instanceof O3 o) return o.f + 3;
        if (x instanceof O4 o) return o.f + 4;
        if (x instanceof O5 o) return o.f + 5;
        if (x instanceof O6 o) return o.f + 6;
        if (x instanceof O7 o) return o.f + 7;
        if (x instanceof O8 o) return o.f + 8;
        if (x instanceof O9 o) return o.f + 9;
        if (x instanceof O10 o) return o.f + 10;
        if (x instanceof O11 o) return o.f + 11;
        if (x instanceof O12 o) return o.f + 12;
        if (x instanceof O13 o) return o.f + 13;
        if (x instanceof O14 o) return o.f + 14;
        if (x instanceof O15 o) return o.f + 15;
        if (x instanceof O16 o) return o.f + 16;
        if (x instanceof O17 o) return o.f + 17;
        if (x instanceof O18 o) return o.f + 18;
        if (x instanceof O19 o) return o.f + 19;
        if (x instanceof O20 o) return o.f + 20;
        if (x instanceof O21 o) return o.f + 21;
        if (x instanceof O22 o) return o.f + 22;
        if (x instanceof O23 o) return o.f + 23;
        if (x instanceof O24 o) return o.f + 24;
        if (x instanceof O25 o) return o.f + 25;
        if (x instanceof O26 o) return o.f + 26;
        if (x instanceof O27 o) return o.f + 27;
        if (x instanceof O28 o) return o.f + 28;
        if (x instanceof O29 o) return o.f + 29;
        if (x instanceof O30 o) return o.f + 30;
        if (x instanceof O31 o) return o.f + 31;
        return -1;
    }

    @Benchmark public int instanceofPatternSealed32() {
        S32 x = (S32) sealedArr32[cursor++ & 1023];
        if (x instanceof S32_0 o) return o.f + 0;
        if (x instanceof S32_1 o) return o.f + 1;
        if (x instanceof S32_2 o) return o.f + 2;
        if (x instanceof S32_3 o) return o.f + 3;
        if (x instanceof S32_4 o) return o.f + 4;
        if (x instanceof S32_5 o) return o.f + 5;
        if (x instanceof S32_6 o) return o.f + 6;
        if (x instanceof S32_7 o) return o.f + 7;
        if (x instanceof S32_8 o) return o.f + 8;
        if (x instanceof S32_9 o) return o.f + 9;
        if (x instanceof S32_10 o) return o.f + 10;
        if (x instanceof S32_11 o) return o.f + 11;
        if (x instanceof S32_12 o) return o.f + 12;
        if (x instanceof S32_13 o) return o.f + 13;
        if (x instanceof S32_14 o) return o.f + 14;
        if (x instanceof S32_15 o) return o.f + 15;
        if (x instanceof S32_16 o) return o.f + 16;
        if (x instanceof S32_17 o) return o.f + 17;
        if (x instanceof S32_18 o) return o.f + 18;
        if (x instanceof S32_19 o) return o.f + 19;
        if (x instanceof S32_20 o) return o.f + 20;
        if (x instanceof S32_21 o) return o.f + 21;
        if (x instanceof S32_22 o) return o.f + 22;
        if (x instanceof S32_23 o) return o.f + 23;
        if (x instanceof S32_24 o) return o.f + 24;
        if (x instanceof S32_25 o) return o.f + 25;
        if (x instanceof S32_26 o) return o.f + 26;
        if (x instanceof S32_27 o) return o.f + 27;
        if (x instanceof S32_28 o) return o.f + 28;
        if (x instanceof S32_29 o) return o.f + 29;
        if (x instanceof S32_30 o) return o.f + 30;
        if (x instanceof S32_31 o) return o.f + 31;
        return -1;
    }

    @Benchmark public int switchSealed32() {
        S32 x = (S32) sealedArr32[cursor++ & 1023];
        return switch (x) {
            case S32_0 o -> o.f + 0;
            case S32_1 o -> o.f + 1;
            case S32_2 o -> o.f + 2;
            case S32_3 o -> o.f + 3;
            case S32_4 o -> o.f + 4;
            case S32_5 o -> o.f + 5;
            case S32_6 o -> o.f + 6;
            case S32_7 o -> o.f + 7;
            case S32_8 o -> o.f + 8;
            case S32_9 o -> o.f + 9;
            case S32_10 o -> o.f + 10;
            case S32_11 o -> o.f + 11;
            case S32_12 o -> o.f + 12;
            case S32_13 o -> o.f + 13;
            case S32_14 o -> o.f + 14;
            case S32_15 o -> o.f + 15;
            case S32_16 o -> o.f + 16;
            case S32_17 o -> o.f + 17;
            case S32_18 o -> o.f + 18;
            case S32_19 o -> o.f + 19;
            case S32_20 o -> o.f + 20;
            case S32_21 o -> o.f + 21;
            case S32_22 o -> o.f + 22;
            case S32_23 o -> o.f + 23;
            case S32_24 o -> o.f + 24;
            case S32_25 o -> o.f + 25;
            case S32_26 o -> o.f + 26;
            case S32_27 o -> o.f + 27;
            case S32_28 o -> o.f + 28;
            case S32_29 o -> o.f + 29;
            case S32_30 o -> o.f + 30;
            case S32_31 o -> o.f + 31;
            case null -> -1;
        };
    }

    @Benchmark public int switchOpen32() {
        Object x = openArr32[cursor++ & 1023];
        return switch (x) {
            case O0 o -> o.f + 0;
            case O1 o -> o.f + 1;
            case O2 o -> o.f + 2;
            case O3 o -> o.f + 3;
            case O4 o -> o.f + 4;
            case O5 o -> o.f + 5;
            case O6 o -> o.f + 6;
            case O7 o -> o.f + 7;
            case O8 o -> o.f + 8;
            case O9 o -> o.f + 9;
            case O10 o -> o.f + 10;
            case O11 o -> o.f + 11;
            case O12 o -> o.f + 12;
            case O13 o -> o.f + 13;
            case O14 o -> o.f + 14;
            case O15 o -> o.f + 15;
            case O16 o -> o.f + 16;
            case O17 o -> o.f + 17;
            case O18 o -> o.f + 18;
            case O19 o -> o.f + 19;
            case O20 o -> o.f + 20;
            case O21 o -> o.f + 21;
            case O22 o -> o.f + 22;
            case O23 o -> o.f + 23;
            case O24 o -> o.f + 24;
            case O25 o -> o.f + 25;
            case O26 o -> o.f + 26;
            case O27 o -> o.f + 27;
            case O28 o -> o.f + 28;
            case O29 o -> o.f + 29;
            case O30 o -> o.f + 30;
            case O31 o -> o.f + 31;
            case null -> -1;
            default -> -1;
        };
    }

    @Benchmark public int traditionalOpen32() {
        Object x = openArr32[cursor++ & 1023];
        if (x instanceof O0) return ((O0) x).f + 0;
        if (x instanceof O1) return ((O1) x).f + 1;
        if (x instanceof O2) return ((O2) x).f + 2;
        if (x instanceof O3) return ((O3) x).f + 3;
        if (x instanceof O4) return ((O4) x).f + 4;
        if (x instanceof O5) return ((O5) x).f + 5;
        if (x instanceof O6) return ((O6) x).f + 6;
        if (x instanceof O7) return ((O7) x).f + 7;
        if (x instanceof O8) return ((O8) x).f + 8;
        if (x instanceof O9) return ((O9) x).f + 9;
        if (x instanceof O10) return ((O10) x).f + 10;
        if (x instanceof O11) return ((O11) x).f + 11;
        if (x instanceof O12) return ((O12) x).f + 12;
        if (x instanceof O13) return ((O13) x).f + 13;
        if (x instanceof O14) return ((O14) x).f + 14;
        if (x instanceof O15) return ((O15) x).f + 15;
        if (x instanceof O16) return ((O16) x).f + 16;
        if (x instanceof O17) return ((O17) x).f + 17;
        if (x instanceof O18) return ((O18) x).f + 18;
        if (x instanceof O19) return ((O19) x).f + 19;
        if (x instanceof O20) return ((O20) x).f + 20;
        if (x instanceof O21) return ((O21) x).f + 21;
        if (x instanceof O22) return ((O22) x).f + 22;
        if (x instanceof O23) return ((O23) x).f + 23;
        if (x instanceof O24) return ((O24) x).f + 24;
        if (x instanceof O25) return ((O25) x).f + 25;
        if (x instanceof O26) return ((O26) x).f + 26;
        if (x instanceof O27) return ((O27) x).f + 27;
        if (x instanceof O28) return ((O28) x).f + 28;
        if (x instanceof O29) return ((O29) x).f + 29;
        if (x instanceof O30) return ((O30) x).f + 30;
        if (x instanceof O31) return ((O31) x).f + 31;
        return -1;
    }

    @Benchmark public int traditionalSealed32() {
        S32 x = (S32) sealedArr32[cursor++ & 1023];
        if (x instanceof S32_0) return ((S32_0) x).f + 0;
        if (x instanceof S32_1) return ((S32_1) x).f + 1;
        if (x instanceof S32_2) return ((S32_2) x).f + 2;
        if (x instanceof S32_3) return ((S32_3) x).f + 3;
        if (x instanceof S32_4) return ((S32_4) x).f + 4;
        if (x instanceof S32_5) return ((S32_5) x).f + 5;
        if (x instanceof S32_6) return ((S32_6) x).f + 6;
        if (x instanceof S32_7) return ((S32_7) x).f + 7;
        if (x instanceof S32_8) return ((S32_8) x).f + 8;
        if (x instanceof S32_9) return ((S32_9) x).f + 9;
        if (x instanceof S32_10) return ((S32_10) x).f + 10;
        if (x instanceof S32_11) return ((S32_11) x).f + 11;
        if (x instanceof S32_12) return ((S32_12) x).f + 12;
        if (x instanceof S32_13) return ((S32_13) x).f + 13;
        if (x instanceof S32_14) return ((S32_14) x).f + 14;
        if (x instanceof S32_15) return ((S32_15) x).f + 15;
        if (x instanceof S32_16) return ((S32_16) x).f + 16;
        if (x instanceof S32_17) return ((S32_17) x).f + 17;
        if (x instanceof S32_18) return ((S32_18) x).f + 18;
        if (x instanceof S32_19) return ((S32_19) x).f + 19;
        if (x instanceof S32_20) return ((S32_20) x).f + 20;
        if (x instanceof S32_21) return ((S32_21) x).f + 21;
        if (x instanceof S32_22) return ((S32_22) x).f + 22;
        if (x instanceof S32_23) return ((S32_23) x).f + 23;
        if (x instanceof S32_24) return ((S32_24) x).f + 24;
        if (x instanceof S32_25) return ((S32_25) x).f + 25;
        if (x instanceof S32_26) return ((S32_26) x).f + 26;
        if (x instanceof S32_27) return ((S32_27) x).f + 27;
        if (x instanceof S32_28) return ((S32_28) x).f + 28;
        if (x instanceof S32_29) return ((S32_29) x).f + 29;
        if (x instanceof S32_30) return ((S32_30) x).f + 30;
        if (x instanceof S32_31) return ((S32_31) x).f + 31;
        return -1;
    }

    @Benchmark public int virtualOpen32() {
        Open x = (Open) openArr32[cursor++ & 1023];
        return x == null ? -1 : x.op();
    }

    @Benchmark public int virtualSealed32() {
        S32 x = (S32) sealedArr32[cursor++ & 1023];
        return x == null ? -1 : x.op();
    }

    @Benchmark public int visitorOpen32() {
        Open x = (Open) openArr32[cursor++ & 1023];
        return x == null ? -1 : x.accept(openVisitor32);
    }

    @Benchmark public int visitorSealed32() {
        S32 x = (S32) sealedArr32[cursor++ & 1023];
        return x == null ? -1 : x.accept(sealedVisitor32);
    }

    @Benchmark public int loadOnly() {
        Object x = openArr32[cursor++ & 1023];
        return x == null ? -1 : x.getClass().hashCode() & 1;
    }
}
