package jot.bench;

import org.openjdk.jmh.annotations.*;
import java.util.concurrent.TimeUnit;

@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.NANOSECONDS)
@State(Scope.Thread)
public class SuppBench {

    @Param({"FIRST", "LAST"})
    public String hit;

    int cursor;
    Object[] openArr16;
    Object[] sealedArr16;
    Object[] openArr20;
    Object[] sealedArr20;
    Object[] openArr24;
    Object[] sealedArr24;
    Object[] openArr28;
    Object[] sealedArr28;
    Object[] openArr32;
    Object[] sealedArr32;

    @Setup(Level.Trial)
    public void setup() {
        openArr16 = buildOpen(16);
        sealedArr16 = buildSealed(16);
        openArr20 = buildOpen(20);
        sealedArr20 = buildSealed(20);
        openArr24 = buildOpen(24);
        sealedArr24 = buildSealed(24);
        openArr28 = buildOpen(28);
        sealedArr28 = buildSealed(28);
        openArr32 = buildOpen(32);
        sealedArr32 = buildSealed(32);
    }

    private int hitIndex(int n) {
        return "FIRST".equals(hit) ? 0 : n - 1;
    }

    private Object[] buildOpen(int n) {
        Object[] arr = new Object[1024];
        Object v = makeOpen(hitIndex(n));
        for (int i = 0; i < arr.length; i++) arr[i] = v;
        return arr;
    }

    private Object[] buildSealed(int n) {
        Object[] arr = new Object[1024];
        Object v = makeSealed(n, hitIndex(n));
        for (int i = 0; i < arr.length; i++) arr[i] = v;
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
        if (n == 20) return switch (i) {
            case 0 -> new T20_0(1);
            case 1 -> new T20_1(8);
            case 2 -> new T20_2(15);
            case 3 -> new T20_3(22);
            case 4 -> new T20_4(29);
            case 5 -> new T20_5(36);
            case 6 -> new T20_6(43);
            case 7 -> new T20_7(50);
            case 8 -> new T20_8(57);
            case 9 -> new T20_9(64);
            case 10 -> new T20_10(71);
            case 11 -> new T20_11(78);
            case 12 -> new T20_12(85);
            case 13 -> new T20_13(92);
            case 14 -> new T20_14(99);
            case 15 -> new T20_15(106);
            case 16 -> new T20_16(113);
            case 17 -> new T20_17(120);
            case 18 -> new T20_18(127);
            case 19 -> new T20_19(134);
            default -> throw new IllegalArgumentException();
        };
        if (n == 24) return switch (i) {
            case 0 -> new T24_0(1);
            case 1 -> new T24_1(8);
            case 2 -> new T24_2(15);
            case 3 -> new T24_3(22);
            case 4 -> new T24_4(29);
            case 5 -> new T24_5(36);
            case 6 -> new T24_6(43);
            case 7 -> new T24_7(50);
            case 8 -> new T24_8(57);
            case 9 -> new T24_9(64);
            case 10 -> new T24_10(71);
            case 11 -> new T24_11(78);
            case 12 -> new T24_12(85);
            case 13 -> new T24_13(92);
            case 14 -> new T24_14(99);
            case 15 -> new T24_15(106);
            case 16 -> new T24_16(113);
            case 17 -> new T24_17(120);
            case 18 -> new T24_18(127);
            case 19 -> new T24_19(134);
            case 20 -> new T24_20(141);
            case 21 -> new T24_21(148);
            case 22 -> new T24_22(155);
            case 23 -> new T24_23(162);
            default -> throw new IllegalArgumentException();
        };
        if (n == 28) return switch (i) {
            case 0 -> new T28_0(1);
            case 1 -> new T28_1(8);
            case 2 -> new T28_2(15);
            case 3 -> new T28_3(22);
            case 4 -> new T28_4(29);
            case 5 -> new T28_5(36);
            case 6 -> new T28_6(43);
            case 7 -> new T28_7(50);
            case 8 -> new T28_8(57);
            case 9 -> new T28_9(64);
            case 10 -> new T28_10(71);
            case 11 -> new T28_11(78);
            case 12 -> new T28_12(85);
            case 13 -> new T28_13(92);
            case 14 -> new T28_14(99);
            case 15 -> new T28_15(106);
            case 16 -> new T28_16(113);
            case 17 -> new T28_17(120);
            case 18 -> new T28_18(127);
            case 19 -> new T28_19(134);
            case 20 -> new T28_20(141);
            case 21 -> new T28_21(148);
            case 22 -> new T28_22(155);
            case 23 -> new T28_23(162);
            case 24 -> new T28_24(169);
            case 25 -> new T28_25(176);
            case 26 -> new T28_26(183);
            case 27 -> new T28_27(190);
            default -> throw new IllegalArgumentException();
        };
        throw new IllegalArgumentException();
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

    @Benchmark public int switchSealed20() {
        T20 x = (T20) sealedArr20[cursor++ & 1023];
        return switch (x) {
            case T20_0 o -> o.f + 0;
            case T20_1 o -> o.f + 1;
            case T20_2 o -> o.f + 2;
            case T20_3 o -> o.f + 3;
            case T20_4 o -> o.f + 4;
            case T20_5 o -> o.f + 5;
            case T20_6 o -> o.f + 6;
            case T20_7 o -> o.f + 7;
            case T20_8 o -> o.f + 8;
            case T20_9 o -> o.f + 9;
            case T20_10 o -> o.f + 10;
            case T20_11 o -> o.f + 11;
            case T20_12 o -> o.f + 12;
            case T20_13 o -> o.f + 13;
            case T20_14 o -> o.f + 14;
            case T20_15 o -> o.f + 15;
            case T20_16 o -> o.f + 16;
            case T20_17 o -> o.f + 17;
            case T20_18 o -> o.f + 18;
            case T20_19 o -> o.f + 19;
            case null -> -1;
        };
    }

    @Benchmark public int switchOpen20() {
        Object x = openArr20[cursor++ & 1023];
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
            case null -> -1;
            default -> -1;
        };
    }

    @Benchmark public int switchSealed24() {
        T24 x = (T24) sealedArr24[cursor++ & 1023];
        return switch (x) {
            case T24_0 o -> o.f + 0;
            case T24_1 o -> o.f + 1;
            case T24_2 o -> o.f + 2;
            case T24_3 o -> o.f + 3;
            case T24_4 o -> o.f + 4;
            case T24_5 o -> o.f + 5;
            case T24_6 o -> o.f + 6;
            case T24_7 o -> o.f + 7;
            case T24_8 o -> o.f + 8;
            case T24_9 o -> o.f + 9;
            case T24_10 o -> o.f + 10;
            case T24_11 o -> o.f + 11;
            case T24_12 o -> o.f + 12;
            case T24_13 o -> o.f + 13;
            case T24_14 o -> o.f + 14;
            case T24_15 o -> o.f + 15;
            case T24_16 o -> o.f + 16;
            case T24_17 o -> o.f + 17;
            case T24_18 o -> o.f + 18;
            case T24_19 o -> o.f + 19;
            case T24_20 o -> o.f + 20;
            case T24_21 o -> o.f + 21;
            case T24_22 o -> o.f + 22;
            case T24_23 o -> o.f + 23;
            case null -> -1;
        };
    }

    @Benchmark public int switchOpen24() {
        Object x = openArr24[cursor++ & 1023];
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
            case null -> -1;
            default -> -1;
        };
    }

    @Benchmark public int switchSealed28() {
        T28 x = (T28) sealedArr28[cursor++ & 1023];
        return switch (x) {
            case T28_0 o -> o.f + 0;
            case T28_1 o -> o.f + 1;
            case T28_2 o -> o.f + 2;
            case T28_3 o -> o.f + 3;
            case T28_4 o -> o.f + 4;
            case T28_5 o -> o.f + 5;
            case T28_6 o -> o.f + 6;
            case T28_7 o -> o.f + 7;
            case T28_8 o -> o.f + 8;
            case T28_9 o -> o.f + 9;
            case T28_10 o -> o.f + 10;
            case T28_11 o -> o.f + 11;
            case T28_12 o -> o.f + 12;
            case T28_13 o -> o.f + 13;
            case T28_14 o -> o.f + 14;
            case T28_15 o -> o.f + 15;
            case T28_16 o -> o.f + 16;
            case T28_17 o -> o.f + 17;
            case T28_18 o -> o.f + 18;
            case T28_19 o -> o.f + 19;
            case T28_20 o -> o.f + 20;
            case T28_21 o -> o.f + 21;
            case T28_22 o -> o.f + 22;
            case T28_23 o -> o.f + 23;
            case T28_24 o -> o.f + 24;
            case T28_25 o -> o.f + 25;
            case T28_26 o -> o.f + 26;
            case T28_27 o -> o.f + 27;
            case null -> -1;
        };
    }

    @Benchmark public int switchOpen28() {
        Object x = openArr28[cursor++ & 1023];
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
            case null -> -1;
            default -> -1;
        };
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

}
