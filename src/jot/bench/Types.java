package jot.bench;

interface Open {
    int op();
    int accept(OpenVisitor4 v);
    int accept(OpenVisitor8 v);
    int accept(OpenVisitor16 v);
    int accept(OpenVisitor32 v);
}

interface OpenVisitor4 {
    int visit0(O0 o);
    int visit1(O1 o);
    int visit2(O2 o);
    int visit3(O3 o);
    default int visitOther() { return -1; }
}
final class OpenVisitorImpl4 implements OpenVisitor4 {
    public int visit0(O0 o) { return o.f + 0; }
    public int visit1(O1 o) { return o.f + 1; }
    public int visit2(O2 o) { return o.f + 2; }
    public int visit3(O3 o) { return o.f + 3; }
}

interface OpenVisitor8 {
    int visit0(O0 o);
    int visit1(O1 o);
    int visit2(O2 o);
    int visit3(O3 o);
    int visit4(O4 o);
    int visit5(O5 o);
    int visit6(O6 o);
    int visit7(O7 o);
    default int visitOther() { return -1; }
}
final class OpenVisitorImpl8 implements OpenVisitor8 {
    public int visit0(O0 o) { return o.f + 0; }
    public int visit1(O1 o) { return o.f + 1; }
    public int visit2(O2 o) { return o.f + 2; }
    public int visit3(O3 o) { return o.f + 3; }
    public int visit4(O4 o) { return o.f + 4; }
    public int visit5(O5 o) { return o.f + 5; }
    public int visit6(O6 o) { return o.f + 6; }
    public int visit7(O7 o) { return o.f + 7; }
}

interface OpenVisitor16 {
    int visit0(O0 o);
    int visit1(O1 o);
    int visit2(O2 o);
    int visit3(O3 o);
    int visit4(O4 o);
    int visit5(O5 o);
    int visit6(O6 o);
    int visit7(O7 o);
    int visit8(O8 o);
    int visit9(O9 o);
    int visit10(O10 o);
    int visit11(O11 o);
    int visit12(O12 o);
    int visit13(O13 o);
    int visit14(O14 o);
    int visit15(O15 o);
    default int visitOther() { return -1; }
}
final class OpenVisitorImpl16 implements OpenVisitor16 {
    public int visit0(O0 o) { return o.f + 0; }
    public int visit1(O1 o) { return o.f + 1; }
    public int visit2(O2 o) { return o.f + 2; }
    public int visit3(O3 o) { return o.f + 3; }
    public int visit4(O4 o) { return o.f + 4; }
    public int visit5(O5 o) { return o.f + 5; }
    public int visit6(O6 o) { return o.f + 6; }
    public int visit7(O7 o) { return o.f + 7; }
    public int visit8(O8 o) { return o.f + 8; }
    public int visit9(O9 o) { return o.f + 9; }
    public int visit10(O10 o) { return o.f + 10; }
    public int visit11(O11 o) { return o.f + 11; }
    public int visit12(O12 o) { return o.f + 12; }
    public int visit13(O13 o) { return o.f + 13; }
    public int visit14(O14 o) { return o.f + 14; }
    public int visit15(O15 o) { return o.f + 15; }
}

interface OpenVisitor32 {
    int visit0(O0 o);
    int visit1(O1 o);
    int visit2(O2 o);
    int visit3(O3 o);
    int visit4(O4 o);
    int visit5(O5 o);
    int visit6(O6 o);
    int visit7(O7 o);
    int visit8(O8 o);
    int visit9(O9 o);
    int visit10(O10 o);
    int visit11(O11 o);
    int visit12(O12 o);
    int visit13(O13 o);
    int visit14(O14 o);
    int visit15(O15 o);
    int visit16(O16 o);
    int visit17(O17 o);
    int visit18(O18 o);
    int visit19(O19 o);
    int visit20(O20 o);
    int visit21(O21 o);
    int visit22(O22 o);
    int visit23(O23 o);
    int visit24(O24 o);
    int visit25(O25 o);
    int visit26(O26 o);
    int visit27(O27 o);
    int visit28(O28 o);
    int visit29(O29 o);
    int visit30(O30 o);
    int visit31(O31 o);
    default int visitOther() { return -1; }
}
final class OpenVisitorImpl32 implements OpenVisitor32 {
    public int visit0(O0 o) { return o.f + 0; }
    public int visit1(O1 o) { return o.f + 1; }
    public int visit2(O2 o) { return o.f + 2; }
    public int visit3(O3 o) { return o.f + 3; }
    public int visit4(O4 o) { return o.f + 4; }
    public int visit5(O5 o) { return o.f + 5; }
    public int visit6(O6 o) { return o.f + 6; }
    public int visit7(O7 o) { return o.f + 7; }
    public int visit8(O8 o) { return o.f + 8; }
    public int visit9(O9 o) { return o.f + 9; }
    public int visit10(O10 o) { return o.f + 10; }
    public int visit11(O11 o) { return o.f + 11; }
    public int visit12(O12 o) { return o.f + 12; }
    public int visit13(O13 o) { return o.f + 13; }
    public int visit14(O14 o) { return o.f + 14; }
    public int visit15(O15 o) { return o.f + 15; }
    public int visit16(O16 o) { return o.f + 16; }
    public int visit17(O17 o) { return o.f + 17; }
    public int visit18(O18 o) { return o.f + 18; }
    public int visit19(O19 o) { return o.f + 19; }
    public int visit20(O20 o) { return o.f + 20; }
    public int visit21(O21 o) { return o.f + 21; }
    public int visit22(O22 o) { return o.f + 22; }
    public int visit23(O23 o) { return o.f + 23; }
    public int visit24(O24 o) { return o.f + 24; }
    public int visit25(O25 o) { return o.f + 25; }
    public int visit26(O26 o) { return o.f + 26; }
    public int visit27(O27 o) { return o.f + 27; }
    public int visit28(O28 o) { return o.f + 28; }
    public int visit29(O29 o) { return o.f + 29; }
    public int visit30(O30 o) { return o.f + 30; }
    public int visit31(O31 o) { return o.f + 31; }
}

final class O0 implements Open {
    final int f;
    O0(int f) { this.f = f; }
    public int op() { return f + 0; }
    public int accept(OpenVisitor4 v) { return v.visit0(this); }
    public int accept(OpenVisitor8 v) { return v.visit0(this); }
    public int accept(OpenVisitor16 v) { return v.visit0(this); }
    public int accept(OpenVisitor32 v) { return v.visit0(this); }
}
final class O1 implements Open {
    final int f;
    O1(int f) { this.f = f; }
    public int op() { return f + 1; }
    public int accept(OpenVisitor4 v) { return v.visit1(this); }
    public int accept(OpenVisitor8 v) { return v.visit1(this); }
    public int accept(OpenVisitor16 v) { return v.visit1(this); }
    public int accept(OpenVisitor32 v) { return v.visit1(this); }
}
final class O2 implements Open {
    final int f;
    O2(int f) { this.f = f; }
    public int op() { return f + 2; }
    public int accept(OpenVisitor4 v) { return v.visit2(this); }
    public int accept(OpenVisitor8 v) { return v.visit2(this); }
    public int accept(OpenVisitor16 v) { return v.visit2(this); }
    public int accept(OpenVisitor32 v) { return v.visit2(this); }
}
final class O3 implements Open {
    final int f;
    O3(int f) { this.f = f; }
    public int op() { return f + 3; }
    public int accept(OpenVisitor4 v) { return v.visit3(this); }
    public int accept(OpenVisitor8 v) { return v.visit3(this); }
    public int accept(OpenVisitor16 v) { return v.visit3(this); }
    public int accept(OpenVisitor32 v) { return v.visit3(this); }
}
final class O4 implements Open {
    final int f;
    O4(int f) { this.f = f; }
    public int op() { return f + 4; }
    public int accept(OpenVisitor4 v) { return v.visitOther(); }
    public int accept(OpenVisitor8 v) { return v.visit4(this); }
    public int accept(OpenVisitor16 v) { return v.visit4(this); }
    public int accept(OpenVisitor32 v) { return v.visit4(this); }
}
final class O5 implements Open {
    final int f;
    O5(int f) { this.f = f; }
    public int op() { return f + 5; }
    public int accept(OpenVisitor4 v) { return v.visitOther(); }
    public int accept(OpenVisitor8 v) { return v.visit5(this); }
    public int accept(OpenVisitor16 v) { return v.visit5(this); }
    public int accept(OpenVisitor32 v) { return v.visit5(this); }
}
final class O6 implements Open {
    final int f;
    O6(int f) { this.f = f; }
    public int op() { return f + 6; }
    public int accept(OpenVisitor4 v) { return v.visitOther(); }
    public int accept(OpenVisitor8 v) { return v.visit6(this); }
    public int accept(OpenVisitor16 v) { return v.visit6(this); }
    public int accept(OpenVisitor32 v) { return v.visit6(this); }
}
final class O7 implements Open {
    final int f;
    O7(int f) { this.f = f; }
    public int op() { return f + 7; }
    public int accept(OpenVisitor4 v) { return v.visitOther(); }
    public int accept(OpenVisitor8 v) { return v.visit7(this); }
    public int accept(OpenVisitor16 v) { return v.visit7(this); }
    public int accept(OpenVisitor32 v) { return v.visit7(this); }
}
final class O8 implements Open {
    final int f;
    O8(int f) { this.f = f; }
    public int op() { return f + 8; }
    public int accept(OpenVisitor4 v) { return v.visitOther(); }
    public int accept(OpenVisitor8 v) { return v.visitOther(); }
    public int accept(OpenVisitor16 v) { return v.visit8(this); }
    public int accept(OpenVisitor32 v) { return v.visit8(this); }
}
final class O9 implements Open {
    final int f;
    O9(int f) { this.f = f; }
    public int op() { return f + 9; }
    public int accept(OpenVisitor4 v) { return v.visitOther(); }
    public int accept(OpenVisitor8 v) { return v.visitOther(); }
    public int accept(OpenVisitor16 v) { return v.visit9(this); }
    public int accept(OpenVisitor32 v) { return v.visit9(this); }
}
final class O10 implements Open {
    final int f;
    O10(int f) { this.f = f; }
    public int op() { return f + 10; }
    public int accept(OpenVisitor4 v) { return v.visitOther(); }
    public int accept(OpenVisitor8 v) { return v.visitOther(); }
    public int accept(OpenVisitor16 v) { return v.visit10(this); }
    public int accept(OpenVisitor32 v) { return v.visit10(this); }
}
final class O11 implements Open {
    final int f;
    O11(int f) { this.f = f; }
    public int op() { return f + 11; }
    public int accept(OpenVisitor4 v) { return v.visitOther(); }
    public int accept(OpenVisitor8 v) { return v.visitOther(); }
    public int accept(OpenVisitor16 v) { return v.visit11(this); }
    public int accept(OpenVisitor32 v) { return v.visit11(this); }
}
final class O12 implements Open {
    final int f;
    O12(int f) { this.f = f; }
    public int op() { return f + 12; }
    public int accept(OpenVisitor4 v) { return v.visitOther(); }
    public int accept(OpenVisitor8 v) { return v.visitOther(); }
    public int accept(OpenVisitor16 v) { return v.visit12(this); }
    public int accept(OpenVisitor32 v) { return v.visit12(this); }
}
final class O13 implements Open {
    final int f;
    O13(int f) { this.f = f; }
    public int op() { return f + 13; }
    public int accept(OpenVisitor4 v) { return v.visitOther(); }
    public int accept(OpenVisitor8 v) { return v.visitOther(); }
    public int accept(OpenVisitor16 v) { return v.visit13(this); }
    public int accept(OpenVisitor32 v) { return v.visit13(this); }
}
final class O14 implements Open {
    final int f;
    O14(int f) { this.f = f; }
    public int op() { return f + 14; }
    public int accept(OpenVisitor4 v) { return v.visitOther(); }
    public int accept(OpenVisitor8 v) { return v.visitOther(); }
    public int accept(OpenVisitor16 v) { return v.visit14(this); }
    public int accept(OpenVisitor32 v) { return v.visit14(this); }
}
final class O15 implements Open {
    final int f;
    O15(int f) { this.f = f; }
    public int op() { return f + 15; }
    public int accept(OpenVisitor4 v) { return v.visitOther(); }
    public int accept(OpenVisitor8 v) { return v.visitOther(); }
    public int accept(OpenVisitor16 v) { return v.visit15(this); }
    public int accept(OpenVisitor32 v) { return v.visit15(this); }
}
final class O16 implements Open {
    final int f;
    O16(int f) { this.f = f; }
    public int op() { return f + 16; }
    public int accept(OpenVisitor4 v) { return v.visitOther(); }
    public int accept(OpenVisitor8 v) { return v.visitOther(); }
    public int accept(OpenVisitor16 v) { return v.visitOther(); }
    public int accept(OpenVisitor32 v) { return v.visit16(this); }
}
final class O17 implements Open {
    final int f;
    O17(int f) { this.f = f; }
    public int op() { return f + 17; }
    public int accept(OpenVisitor4 v) { return v.visitOther(); }
    public int accept(OpenVisitor8 v) { return v.visitOther(); }
    public int accept(OpenVisitor16 v) { return v.visitOther(); }
    public int accept(OpenVisitor32 v) { return v.visit17(this); }
}
final class O18 implements Open {
    final int f;
    O18(int f) { this.f = f; }
    public int op() { return f + 18; }
    public int accept(OpenVisitor4 v) { return v.visitOther(); }
    public int accept(OpenVisitor8 v) { return v.visitOther(); }
    public int accept(OpenVisitor16 v) { return v.visitOther(); }
    public int accept(OpenVisitor32 v) { return v.visit18(this); }
}
final class O19 implements Open {
    final int f;
    O19(int f) { this.f = f; }
    public int op() { return f + 19; }
    public int accept(OpenVisitor4 v) { return v.visitOther(); }
    public int accept(OpenVisitor8 v) { return v.visitOther(); }
    public int accept(OpenVisitor16 v) { return v.visitOther(); }
    public int accept(OpenVisitor32 v) { return v.visit19(this); }
}
final class O20 implements Open {
    final int f;
    O20(int f) { this.f = f; }
    public int op() { return f + 20; }
    public int accept(OpenVisitor4 v) { return v.visitOther(); }
    public int accept(OpenVisitor8 v) { return v.visitOther(); }
    public int accept(OpenVisitor16 v) { return v.visitOther(); }
    public int accept(OpenVisitor32 v) { return v.visit20(this); }
}
final class O21 implements Open {
    final int f;
    O21(int f) { this.f = f; }
    public int op() { return f + 21; }
    public int accept(OpenVisitor4 v) { return v.visitOther(); }
    public int accept(OpenVisitor8 v) { return v.visitOther(); }
    public int accept(OpenVisitor16 v) { return v.visitOther(); }
    public int accept(OpenVisitor32 v) { return v.visit21(this); }
}
final class O22 implements Open {
    final int f;
    O22(int f) { this.f = f; }
    public int op() { return f + 22; }
    public int accept(OpenVisitor4 v) { return v.visitOther(); }
    public int accept(OpenVisitor8 v) { return v.visitOther(); }
    public int accept(OpenVisitor16 v) { return v.visitOther(); }
    public int accept(OpenVisitor32 v) { return v.visit22(this); }
}
final class O23 implements Open {
    final int f;
    O23(int f) { this.f = f; }
    public int op() { return f + 23; }
    public int accept(OpenVisitor4 v) { return v.visitOther(); }
    public int accept(OpenVisitor8 v) { return v.visitOther(); }
    public int accept(OpenVisitor16 v) { return v.visitOther(); }
    public int accept(OpenVisitor32 v) { return v.visit23(this); }
}
final class O24 implements Open {
    final int f;
    O24(int f) { this.f = f; }
    public int op() { return f + 24; }
    public int accept(OpenVisitor4 v) { return v.visitOther(); }
    public int accept(OpenVisitor8 v) { return v.visitOther(); }
    public int accept(OpenVisitor16 v) { return v.visitOther(); }
    public int accept(OpenVisitor32 v) { return v.visit24(this); }
}
final class O25 implements Open {
    final int f;
    O25(int f) { this.f = f; }
    public int op() { return f + 25; }
    public int accept(OpenVisitor4 v) { return v.visitOther(); }
    public int accept(OpenVisitor8 v) { return v.visitOther(); }
    public int accept(OpenVisitor16 v) { return v.visitOther(); }
    public int accept(OpenVisitor32 v) { return v.visit25(this); }
}
final class O26 implements Open {
    final int f;
    O26(int f) { this.f = f; }
    public int op() { return f + 26; }
    public int accept(OpenVisitor4 v) { return v.visitOther(); }
    public int accept(OpenVisitor8 v) { return v.visitOther(); }
    public int accept(OpenVisitor16 v) { return v.visitOther(); }
    public int accept(OpenVisitor32 v) { return v.visit26(this); }
}
final class O27 implements Open {
    final int f;
    O27(int f) { this.f = f; }
    public int op() { return f + 27; }
    public int accept(OpenVisitor4 v) { return v.visitOther(); }
    public int accept(OpenVisitor8 v) { return v.visitOther(); }
    public int accept(OpenVisitor16 v) { return v.visitOther(); }
    public int accept(OpenVisitor32 v) { return v.visit27(this); }
}
final class O28 implements Open {
    final int f;
    O28(int f) { this.f = f; }
    public int op() { return f + 28; }
    public int accept(OpenVisitor4 v) { return v.visitOther(); }
    public int accept(OpenVisitor8 v) { return v.visitOther(); }
    public int accept(OpenVisitor16 v) { return v.visitOther(); }
    public int accept(OpenVisitor32 v) { return v.visit28(this); }
}
final class O29 implements Open {
    final int f;
    O29(int f) { this.f = f; }
    public int op() { return f + 29; }
    public int accept(OpenVisitor4 v) { return v.visitOther(); }
    public int accept(OpenVisitor8 v) { return v.visitOther(); }
    public int accept(OpenVisitor16 v) { return v.visitOther(); }
    public int accept(OpenVisitor32 v) { return v.visit29(this); }
}
final class O30 implements Open {
    final int f;
    O30(int f) { this.f = f; }
    public int op() { return f + 30; }
    public int accept(OpenVisitor4 v) { return v.visitOther(); }
    public int accept(OpenVisitor8 v) { return v.visitOther(); }
    public int accept(OpenVisitor16 v) { return v.visitOther(); }
    public int accept(OpenVisitor32 v) { return v.visit30(this); }
}
final class O31 implements Open {
    final int f;
    O31(int f) { this.f = f; }
    public int op() { return f + 31; }
    public int accept(OpenVisitor4 v) { return v.visitOther(); }
    public int accept(OpenVisitor8 v) { return v.visitOther(); }
    public int accept(OpenVisitor16 v) { return v.visitOther(); }
    public int accept(OpenVisitor32 v) { return v.visit31(this); }
}

sealed interface S4 permits S4_0, S4_1, S4_2, S4_3 {
    int op();
    int accept(S4Visitor v);
}
interface S4Visitor {
    int visit0(S4_0 o);
    int visit1(S4_1 o);
    int visit2(S4_2 o);
    int visit3(S4_3 o);
}
final class S4VisitorImpl implements S4Visitor {
    public int visit0(S4_0 o) { return o.f + 0; }
    public int visit1(S4_1 o) { return o.f + 1; }
    public int visit2(S4_2 o) { return o.f + 2; }
    public int visit3(S4_3 o) { return o.f + 3; }
}
final class S4_0 implements S4 {
    final int f;
    S4_0(int f) { this.f = f; }
    public int op() { return f + 0; }
    public int accept(S4Visitor v) { return v.visit0(this); }
}
final class S4_1 implements S4 {
    final int f;
    S4_1(int f) { this.f = f; }
    public int op() { return f + 1; }
    public int accept(S4Visitor v) { return v.visit1(this); }
}
final class S4_2 implements S4 {
    final int f;
    S4_2(int f) { this.f = f; }
    public int op() { return f + 2; }
    public int accept(S4Visitor v) { return v.visit2(this); }
}
final class S4_3 implements S4 {
    final int f;
    S4_3(int f) { this.f = f; }
    public int op() { return f + 3; }
    public int accept(S4Visitor v) { return v.visit3(this); }
}

sealed interface S8 permits S8_0, S8_1, S8_2, S8_3, S8_4, S8_5, S8_6, S8_7 {
    int op();
    int accept(S8Visitor v);
}
interface S8Visitor {
    int visit0(S8_0 o);
    int visit1(S8_1 o);
    int visit2(S8_2 o);
    int visit3(S8_3 o);
    int visit4(S8_4 o);
    int visit5(S8_5 o);
    int visit6(S8_6 o);
    int visit7(S8_7 o);
}
final class S8VisitorImpl implements S8Visitor {
    public int visit0(S8_0 o) { return o.f + 0; }
    public int visit1(S8_1 o) { return o.f + 1; }
    public int visit2(S8_2 o) { return o.f + 2; }
    public int visit3(S8_3 o) { return o.f + 3; }
    public int visit4(S8_4 o) { return o.f + 4; }
    public int visit5(S8_5 o) { return o.f + 5; }
    public int visit6(S8_6 o) { return o.f + 6; }
    public int visit7(S8_7 o) { return o.f + 7; }
}
final class S8_0 implements S8 {
    final int f;
    S8_0(int f) { this.f = f; }
    public int op() { return f + 0; }
    public int accept(S8Visitor v) { return v.visit0(this); }
}
final class S8_1 implements S8 {
    final int f;
    S8_1(int f) { this.f = f; }
    public int op() { return f + 1; }
    public int accept(S8Visitor v) { return v.visit1(this); }
}
final class S8_2 implements S8 {
    final int f;
    S8_2(int f) { this.f = f; }
    public int op() { return f + 2; }
    public int accept(S8Visitor v) { return v.visit2(this); }
}
final class S8_3 implements S8 {
    final int f;
    S8_3(int f) { this.f = f; }
    public int op() { return f + 3; }
    public int accept(S8Visitor v) { return v.visit3(this); }
}
final class S8_4 implements S8 {
    final int f;
    S8_4(int f) { this.f = f; }
    public int op() { return f + 4; }
    public int accept(S8Visitor v) { return v.visit4(this); }
}
final class S8_5 implements S8 {
    final int f;
    S8_5(int f) { this.f = f; }
    public int op() { return f + 5; }
    public int accept(S8Visitor v) { return v.visit5(this); }
}
final class S8_6 implements S8 {
    final int f;
    S8_6(int f) { this.f = f; }
    public int op() { return f + 6; }
    public int accept(S8Visitor v) { return v.visit6(this); }
}
final class S8_7 implements S8 {
    final int f;
    S8_7(int f) { this.f = f; }
    public int op() { return f + 7; }
    public int accept(S8Visitor v) { return v.visit7(this); }
}

sealed interface S16 permits S16_0, S16_1, S16_2, S16_3, S16_4, S16_5, S16_6, S16_7, S16_8, S16_9, S16_10, S16_11, S16_12, S16_13, S16_14, S16_15 {
    int op();
    int accept(S16Visitor v);
}
interface S16Visitor {
    int visit0(S16_0 o);
    int visit1(S16_1 o);
    int visit2(S16_2 o);
    int visit3(S16_3 o);
    int visit4(S16_4 o);
    int visit5(S16_5 o);
    int visit6(S16_6 o);
    int visit7(S16_7 o);
    int visit8(S16_8 o);
    int visit9(S16_9 o);
    int visit10(S16_10 o);
    int visit11(S16_11 o);
    int visit12(S16_12 o);
    int visit13(S16_13 o);
    int visit14(S16_14 o);
    int visit15(S16_15 o);
}
final class S16VisitorImpl implements S16Visitor {
    public int visit0(S16_0 o) { return o.f + 0; }
    public int visit1(S16_1 o) { return o.f + 1; }
    public int visit2(S16_2 o) { return o.f + 2; }
    public int visit3(S16_3 o) { return o.f + 3; }
    public int visit4(S16_4 o) { return o.f + 4; }
    public int visit5(S16_5 o) { return o.f + 5; }
    public int visit6(S16_6 o) { return o.f + 6; }
    public int visit7(S16_7 o) { return o.f + 7; }
    public int visit8(S16_8 o) { return o.f + 8; }
    public int visit9(S16_9 o) { return o.f + 9; }
    public int visit10(S16_10 o) { return o.f + 10; }
    public int visit11(S16_11 o) { return o.f + 11; }
    public int visit12(S16_12 o) { return o.f + 12; }
    public int visit13(S16_13 o) { return o.f + 13; }
    public int visit14(S16_14 o) { return o.f + 14; }
    public int visit15(S16_15 o) { return o.f + 15; }
}
final class S16_0 implements S16 {
    final int f;
    S16_0(int f) { this.f = f; }
    public int op() { return f + 0; }
    public int accept(S16Visitor v) { return v.visit0(this); }
}
final class S16_1 implements S16 {
    final int f;
    S16_1(int f) { this.f = f; }
    public int op() { return f + 1; }
    public int accept(S16Visitor v) { return v.visit1(this); }
}
final class S16_2 implements S16 {
    final int f;
    S16_2(int f) { this.f = f; }
    public int op() { return f + 2; }
    public int accept(S16Visitor v) { return v.visit2(this); }
}
final class S16_3 implements S16 {
    final int f;
    S16_3(int f) { this.f = f; }
    public int op() { return f + 3; }
    public int accept(S16Visitor v) { return v.visit3(this); }
}
final class S16_4 implements S16 {
    final int f;
    S16_4(int f) { this.f = f; }
    public int op() { return f + 4; }
    public int accept(S16Visitor v) { return v.visit4(this); }
}
final class S16_5 implements S16 {
    final int f;
    S16_5(int f) { this.f = f; }
    public int op() { return f + 5; }
    public int accept(S16Visitor v) { return v.visit5(this); }
}
final class S16_6 implements S16 {
    final int f;
    S16_6(int f) { this.f = f; }
    public int op() { return f + 6; }
    public int accept(S16Visitor v) { return v.visit6(this); }
}
final class S16_7 implements S16 {
    final int f;
    S16_7(int f) { this.f = f; }
    public int op() { return f + 7; }
    public int accept(S16Visitor v) { return v.visit7(this); }
}
final class S16_8 implements S16 {
    final int f;
    S16_8(int f) { this.f = f; }
    public int op() { return f + 8; }
    public int accept(S16Visitor v) { return v.visit8(this); }
}
final class S16_9 implements S16 {
    final int f;
    S16_9(int f) { this.f = f; }
    public int op() { return f + 9; }
    public int accept(S16Visitor v) { return v.visit9(this); }
}
final class S16_10 implements S16 {
    final int f;
    S16_10(int f) { this.f = f; }
    public int op() { return f + 10; }
    public int accept(S16Visitor v) { return v.visit10(this); }
}
final class S16_11 implements S16 {
    final int f;
    S16_11(int f) { this.f = f; }
    public int op() { return f + 11; }
    public int accept(S16Visitor v) { return v.visit11(this); }
}
final class S16_12 implements S16 {
    final int f;
    S16_12(int f) { this.f = f; }
    public int op() { return f + 12; }
    public int accept(S16Visitor v) { return v.visit12(this); }
}
final class S16_13 implements S16 {
    final int f;
    S16_13(int f) { this.f = f; }
    public int op() { return f + 13; }
    public int accept(S16Visitor v) { return v.visit13(this); }
}
final class S16_14 implements S16 {
    final int f;
    S16_14(int f) { this.f = f; }
    public int op() { return f + 14; }
    public int accept(S16Visitor v) { return v.visit14(this); }
}
final class S16_15 implements S16 {
    final int f;
    S16_15(int f) { this.f = f; }
    public int op() { return f + 15; }
    public int accept(S16Visitor v) { return v.visit15(this); }
}

sealed interface S32 permits S32_0, S32_1, S32_2, S32_3, S32_4, S32_5, S32_6, S32_7, S32_8, S32_9, S32_10, S32_11, S32_12, S32_13, S32_14, S32_15, S32_16, S32_17, S32_18, S32_19, S32_20, S32_21, S32_22, S32_23, S32_24, S32_25, S32_26, S32_27, S32_28, S32_29, S32_30, S32_31 {
    int op();
    int accept(S32Visitor v);
}
interface S32Visitor {
    int visit0(S32_0 o);
    int visit1(S32_1 o);
    int visit2(S32_2 o);
    int visit3(S32_3 o);
    int visit4(S32_4 o);
    int visit5(S32_5 o);
    int visit6(S32_6 o);
    int visit7(S32_7 o);
    int visit8(S32_8 o);
    int visit9(S32_9 o);
    int visit10(S32_10 o);
    int visit11(S32_11 o);
    int visit12(S32_12 o);
    int visit13(S32_13 o);
    int visit14(S32_14 o);
    int visit15(S32_15 o);
    int visit16(S32_16 o);
    int visit17(S32_17 o);
    int visit18(S32_18 o);
    int visit19(S32_19 o);
    int visit20(S32_20 o);
    int visit21(S32_21 o);
    int visit22(S32_22 o);
    int visit23(S32_23 o);
    int visit24(S32_24 o);
    int visit25(S32_25 o);
    int visit26(S32_26 o);
    int visit27(S32_27 o);
    int visit28(S32_28 o);
    int visit29(S32_29 o);
    int visit30(S32_30 o);
    int visit31(S32_31 o);
}
final class S32VisitorImpl implements S32Visitor {
    public int visit0(S32_0 o) { return o.f + 0; }
    public int visit1(S32_1 o) { return o.f + 1; }
    public int visit2(S32_2 o) { return o.f + 2; }
    public int visit3(S32_3 o) { return o.f + 3; }
    public int visit4(S32_4 o) { return o.f + 4; }
    public int visit5(S32_5 o) { return o.f + 5; }
    public int visit6(S32_6 o) { return o.f + 6; }
    public int visit7(S32_7 o) { return o.f + 7; }
    public int visit8(S32_8 o) { return o.f + 8; }
    public int visit9(S32_9 o) { return o.f + 9; }
    public int visit10(S32_10 o) { return o.f + 10; }
    public int visit11(S32_11 o) { return o.f + 11; }
    public int visit12(S32_12 o) { return o.f + 12; }
    public int visit13(S32_13 o) { return o.f + 13; }
    public int visit14(S32_14 o) { return o.f + 14; }
    public int visit15(S32_15 o) { return o.f + 15; }
    public int visit16(S32_16 o) { return o.f + 16; }
    public int visit17(S32_17 o) { return o.f + 17; }
    public int visit18(S32_18 o) { return o.f + 18; }
    public int visit19(S32_19 o) { return o.f + 19; }
    public int visit20(S32_20 o) { return o.f + 20; }
    public int visit21(S32_21 o) { return o.f + 21; }
    public int visit22(S32_22 o) { return o.f + 22; }
    public int visit23(S32_23 o) { return o.f + 23; }
    public int visit24(S32_24 o) { return o.f + 24; }
    public int visit25(S32_25 o) { return o.f + 25; }
    public int visit26(S32_26 o) { return o.f + 26; }
    public int visit27(S32_27 o) { return o.f + 27; }
    public int visit28(S32_28 o) { return o.f + 28; }
    public int visit29(S32_29 o) { return o.f + 29; }
    public int visit30(S32_30 o) { return o.f + 30; }
    public int visit31(S32_31 o) { return o.f + 31; }
}
final class S32_0 implements S32 {
    final int f;
    S32_0(int f) { this.f = f; }
    public int op() { return f + 0; }
    public int accept(S32Visitor v) { return v.visit0(this); }
}
final class S32_1 implements S32 {
    final int f;
    S32_1(int f) { this.f = f; }
    public int op() { return f + 1; }
    public int accept(S32Visitor v) { return v.visit1(this); }
}
final class S32_2 implements S32 {
    final int f;
    S32_2(int f) { this.f = f; }
    public int op() { return f + 2; }
    public int accept(S32Visitor v) { return v.visit2(this); }
}
final class S32_3 implements S32 {
    final int f;
    S32_3(int f) { this.f = f; }
    public int op() { return f + 3; }
    public int accept(S32Visitor v) { return v.visit3(this); }
}
final class S32_4 implements S32 {
    final int f;
    S32_4(int f) { this.f = f; }
    public int op() { return f + 4; }
    public int accept(S32Visitor v) { return v.visit4(this); }
}
final class S32_5 implements S32 {
    final int f;
    S32_5(int f) { this.f = f; }
    public int op() { return f + 5; }
    public int accept(S32Visitor v) { return v.visit5(this); }
}
final class S32_6 implements S32 {
    final int f;
    S32_6(int f) { this.f = f; }
    public int op() { return f + 6; }
    public int accept(S32Visitor v) { return v.visit6(this); }
}
final class S32_7 implements S32 {
    final int f;
    S32_7(int f) { this.f = f; }
    public int op() { return f + 7; }
    public int accept(S32Visitor v) { return v.visit7(this); }
}
final class S32_8 implements S32 {
    final int f;
    S32_8(int f) { this.f = f; }
    public int op() { return f + 8; }
    public int accept(S32Visitor v) { return v.visit8(this); }
}
final class S32_9 implements S32 {
    final int f;
    S32_9(int f) { this.f = f; }
    public int op() { return f + 9; }
    public int accept(S32Visitor v) { return v.visit9(this); }
}
final class S32_10 implements S32 {
    final int f;
    S32_10(int f) { this.f = f; }
    public int op() { return f + 10; }
    public int accept(S32Visitor v) { return v.visit10(this); }
}
final class S32_11 implements S32 {
    final int f;
    S32_11(int f) { this.f = f; }
    public int op() { return f + 11; }
    public int accept(S32Visitor v) { return v.visit11(this); }
}
final class S32_12 implements S32 {
    final int f;
    S32_12(int f) { this.f = f; }
    public int op() { return f + 12; }
    public int accept(S32Visitor v) { return v.visit12(this); }
}
final class S32_13 implements S32 {
    final int f;
    S32_13(int f) { this.f = f; }
    public int op() { return f + 13; }
    public int accept(S32Visitor v) { return v.visit13(this); }
}
final class S32_14 implements S32 {
    final int f;
    S32_14(int f) { this.f = f; }
    public int op() { return f + 14; }
    public int accept(S32Visitor v) { return v.visit14(this); }
}
final class S32_15 implements S32 {
    final int f;
    S32_15(int f) { this.f = f; }
    public int op() { return f + 15; }
    public int accept(S32Visitor v) { return v.visit15(this); }
}
final class S32_16 implements S32 {
    final int f;
    S32_16(int f) { this.f = f; }
    public int op() { return f + 16; }
    public int accept(S32Visitor v) { return v.visit16(this); }
}
final class S32_17 implements S32 {
    final int f;
    S32_17(int f) { this.f = f; }
    public int op() { return f + 17; }
    public int accept(S32Visitor v) { return v.visit17(this); }
}
final class S32_18 implements S32 {
    final int f;
    S32_18(int f) { this.f = f; }
    public int op() { return f + 18; }
    public int accept(S32Visitor v) { return v.visit18(this); }
}
final class S32_19 implements S32 {
    final int f;
    S32_19(int f) { this.f = f; }
    public int op() { return f + 19; }
    public int accept(S32Visitor v) { return v.visit19(this); }
}
final class S32_20 implements S32 {
    final int f;
    S32_20(int f) { this.f = f; }
    public int op() { return f + 20; }
    public int accept(S32Visitor v) { return v.visit20(this); }
}
final class S32_21 implements S32 {
    final int f;
    S32_21(int f) { this.f = f; }
    public int op() { return f + 21; }
    public int accept(S32Visitor v) { return v.visit21(this); }
}
final class S32_22 implements S32 {
    final int f;
    S32_22(int f) { this.f = f; }
    public int op() { return f + 22; }
    public int accept(S32Visitor v) { return v.visit22(this); }
}
final class S32_23 implements S32 {
    final int f;
    S32_23(int f) { this.f = f; }
    public int op() { return f + 23; }
    public int accept(S32Visitor v) { return v.visit23(this); }
}
final class S32_24 implements S32 {
    final int f;
    S32_24(int f) { this.f = f; }
    public int op() { return f + 24; }
    public int accept(S32Visitor v) { return v.visit24(this); }
}
final class S32_25 implements S32 {
    final int f;
    S32_25(int f) { this.f = f; }
    public int op() { return f + 25; }
    public int accept(S32Visitor v) { return v.visit25(this); }
}
final class S32_26 implements S32 {
    final int f;
    S32_26(int f) { this.f = f; }
    public int op() { return f + 26; }
    public int accept(S32Visitor v) { return v.visit26(this); }
}
final class S32_27 implements S32 {
    final int f;
    S32_27(int f) { this.f = f; }
    public int op() { return f + 27; }
    public int accept(S32Visitor v) { return v.visit27(this); }
}
final class S32_28 implements S32 {
    final int f;
    S32_28(int f) { this.f = f; }
    public int op() { return f + 28; }
    public int accept(S32Visitor v) { return v.visit28(this); }
}
final class S32_29 implements S32 {
    final int f;
    S32_29(int f) { this.f = f; }
    public int op() { return f + 29; }
    public int accept(S32Visitor v) { return v.visit29(this); }
}
final class S32_30 implements S32 {
    final int f;
    S32_30(int f) { this.f = f; }
    public int op() { return f + 30; }
    public int accept(S32Visitor v) { return v.visit30(this); }
}
final class S32_31 implements S32 {
    final int f;
    S32_31(int f) { this.f = f; }
    public int op() { return f + 31; }
    public int accept(S32Visitor v) { return v.visit31(this); }
}

