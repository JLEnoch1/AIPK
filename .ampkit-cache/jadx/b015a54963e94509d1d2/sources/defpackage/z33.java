package defpackage;

import defpackage.a02;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes5.dex */
public class z33 extends y33 {
    public static int b(int i, int i2) {
        return i < i2 ? i2 : i;
    }

    public static long c(long j, long j2) {
        return j < j2 ? j2 : j;
    }

    public static int d(int i, int i2) {
        return i > i2 ? i2 : i;
    }

    public static long e(long j, long j2) {
        return j > j2 ? j2 : j;
    }

    public static int f(int i, int i2, int i3) {
        if (i2 <= i3) {
            return i < i2 ? i2 : i > i3 ? i3 : i;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i3 + " is less than minimum " + i2 + '.');
    }

    public static bm1 g(int i, int i2) {
        return bm1.d.a(i, i2, -1);
    }

    public static a02 h(a02 a02Var, long j) {
        pn1.f(a02Var, "<this>");
        y33.a(j > 0, Long.valueOf(j));
        a02.a aVar = a02.d;
        long jA = a02Var.a();
        long jC = a02Var.c();
        if (a02Var.e() <= 0) {
            j = -j;
        }
        return aVar.a(jA, jC, j);
    }

    public static em1 i(int i, int i2) {
        return i2 <= Integer.MIN_VALUE ? em1.e.a() : new em1(i, i2 - 1);
    }

    public static c02 j(long j, long j2) {
        return j2 <= Long.MIN_VALUE ? c02.e.a() : new c02(j, j2 - 1);
    }
}
