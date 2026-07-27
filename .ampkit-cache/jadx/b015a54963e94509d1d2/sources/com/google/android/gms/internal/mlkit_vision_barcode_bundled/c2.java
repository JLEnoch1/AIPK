package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import defpackage.p26;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class c2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final k2 f10781a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f10782b = 0;

    static {
        int i = t1.d;
        f10781a = new m2();
    }

    public static void A(int i, List list, x2 x2Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        x2Var.p(i, list, z);
    }

    public static void B(int i, List list, x2 x2Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        x2Var.h(i, list, z);
    }

    public static void C(int i, List list, x2 x2Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        x2Var.E(i, list, z);
    }

    public static void D(int i, List list, x2 x2Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        x2Var.u(i, list, z);
    }

    public static void E(int i, List list, x2 x2Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        x2Var.g(i, list, z);
    }

    public static void a(int i, List list, x2 x2Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        x2Var.B(i, list, z);
    }

    public static void b(int i, List list, x2 x2Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        x2Var.G(i, list, z);
    }

    public static void c(int i, List list, x2 x2Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        x2Var.w(i, list, z);
    }

    public static void d(int i, List list, x2 x2Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        x2Var.m(i, list, z);
    }

    static boolean e(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    static int f(List list) {
        int iB;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof y0) {
            y0 y0Var = (y0) list;
            iB = 0;
            while (i < size) {
                iB += g0.b(y0Var.c(i));
                i++;
            }
        } else {
            iB = 0;
            while (i < size) {
                iB += g0.b(((Integer) list.get(i)).intValue());
                i++;
            }
        }
        return iB;
    }

    static int g(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (g0.a(i << 3) + 4);
    }

    static int h(List list) {
        return list.size() * 4;
    }

    static int i(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (g0.a(i << 3) + 8);
    }

    static int j(List list) {
        return list.size() * 8;
    }

    static int k(List list) {
        int iB;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof y0) {
            y0 y0Var = (y0) list;
            iB = 0;
            while (i < size) {
                iB += g0.b(y0Var.c(i));
                i++;
            }
        } else {
            iB = 0;
            while (i < size) {
                iB += g0.b(((Integer) list.get(i)).intValue());
                i++;
            }
        }
        return iB;
    }

    static int l(List list) {
        int iB;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof g1) {
            g1 g1Var = (g1) list;
            iB = 0;
            while (i < size) {
                iB += g0.b(g1Var.c(i));
                i++;
            }
        } else {
            iB = 0;
            while (i < size) {
                iB += g0.b(((Long) list.get(i)).longValue());
                i++;
            }
        }
        return iB;
    }

    static int m(int i, Object obj, a2 a2Var) {
        int i2 = i << 3;
        if (!(obj instanceof c1)) {
            return g0.a(i2) + g0.B((p26) obj, a2Var);
        }
        int iA = g0.a(i2);
        int iA2 = ((c1) obj).a();
        return iA + g0.a(iA2) + iA2;
    }

    static int n(List list) {
        int iA;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof y0) {
            y0 y0Var = (y0) list;
            iA = 0;
            while (i < size) {
                int iC = y0Var.c(i);
                iA += g0.a((iC >> 31) ^ (iC + iC));
                i++;
            }
        } else {
            iA = 0;
            while (i < size) {
                int iIntValue = ((Integer) list.get(i)).intValue();
                iA += g0.a((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i++;
            }
        }
        return iA;
    }

    static int o(List list) {
        int iB;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof g1) {
            g1 g1Var = (g1) list;
            iB = 0;
            while (i < size) {
                long jC = g1Var.c(i);
                iB += g0.b((jC >> 63) ^ (jC + jC));
                i++;
            }
        } else {
            iB = 0;
            while (i < size) {
                long jLongValue = ((Long) list.get(i)).longValue();
                iB += g0.b((jLongValue >> 63) ^ (jLongValue + jLongValue));
                i++;
            }
        }
        return iB;
    }

    static int p(List list) {
        int iA;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof y0) {
            y0 y0Var = (y0) list;
            iA = 0;
            while (i < size) {
                iA += g0.a(y0Var.c(i));
                i++;
            }
        } else {
            iA = 0;
            while (i < size) {
                iA += g0.a(((Integer) list.get(i)).intValue());
                i++;
            }
        }
        return iA;
    }

    static int q(List list) {
        int iB;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof g1) {
            g1 g1Var = (g1) list;
            iB = 0;
            while (i < size) {
                iB += g0.b(g1Var.c(i));
                i++;
            }
        } else {
            iB = 0;
            while (i < size) {
                iB += g0.b(((Long) list.get(i)).longValue());
                i++;
            }
        }
        return iB;
    }

    public static k2 r() {
        return f10781a;
    }

    static Object s(Object obj, int i, int i2, Object obj2, k2 k2Var) {
        Object obj3 = obj2;
        if (obj2 == null) {
            x0 x0Var = (x0) obj;
            l2 l2Var = x0Var.zzc;
            obj3 = l2Var;
            if (l2Var == l2.c()) {
                l2 l2VarF = l2.f();
                x0Var.zzc = l2VarF;
                obj3 = l2VarF;
            }
        }
        ((l2) obj3).j(i << 3, Long.valueOf(i2));
        return obj3;
    }

    static void t(l0 l0Var, Object obj, Object obj2) {
        o0 o0Var = ((u0) obj2).zzb;
        if (o0Var.f10831a.isEmpty()) {
            return;
        }
        ((u0) obj).G().h(o0Var);
    }

    static void u(k2 k2Var, Object obj, Object obj2) {
        x0 x0Var = (x0) obj;
        l2 l2VarE = x0Var.zzc;
        l2 l2Var = ((x0) obj2).zzc;
        if (!l2.c().equals(l2Var)) {
            if (l2.c().equals(l2VarE)) {
                l2VarE = l2.e(l2VarE, l2Var);
            } else {
                l2VarE.d(l2Var);
            }
        }
        x0Var.zzc = l2VarE;
    }

    public static void v(int i, List list, x2 x2Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        x2Var.f(i, list, z);
    }

    public static void w(int i, List list, x2 x2Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        x2Var.H(i, list, z);
    }

    public static void x(int i, List list, x2 x2Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        x2Var.A(i, list, z);
    }

    public static void y(int i, List list, x2 x2Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        x2Var.x(i, list, z);
    }

    public static void z(int i, List list, x2 x2Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        x2Var.n(i, list, z);
    }
}
