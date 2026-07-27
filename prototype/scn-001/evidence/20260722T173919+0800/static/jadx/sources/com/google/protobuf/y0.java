package com.google.protobuf;

import com.google.protobuf.t;
import com.google.protobuf.x;
import defpackage.du1;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
final class y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Class<?> f11783a = B();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c1<?, ?> f11784b = C(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final c1<?, ?> f11785c = C(true);
    private static final c1<?, ?> d = new e1();

    static <UT, UB> UB A(int i, List<Integer> list, x.e eVar, UB ub, c1<UT, UB> c1Var) {
        if (eVar == null) {
            return ub;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                int iIntValue = list.get(i3).intValue();
                if (eVar.a(iIntValue)) {
                    if (i3 != i2) {
                        list.set(i2, Integer.valueOf(iIntValue));
                    }
                    i2++;
                } else {
                    ub = (UB) L(i, iIntValue, ub, c1Var);
                }
            }
            if (i2 != size) {
                list.subList(i2, size).clear();
            }
        } else {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue2 = it.next().intValue();
                if (!eVar.a(iIntValue2)) {
                    ub = (UB) L(i, iIntValue2, ub, c1Var);
                    it.remove();
                }
            }
        }
        return ub;
    }

    private static Class<?> B() {
        try {
            return Class.forName("com.google.protobuf.GeneratedMessageV3");
        } catch (Throwable unused) {
            return null;
        }
    }

    private static c1<?, ?> C(boolean z) {
        try {
            Class<?> clsD = D();
            if (clsD == null) {
                return null;
            }
            return (c1) clsD.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Class<?> D() {
        try {
            return Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            return null;
        }
    }

    static <T, FT extends t.b<FT>> void E(p<FT> pVar, T t, T t2) {
        t<T> tVarC = pVar.c(t2);
        if (tVarC.n()) {
            return;
        }
        pVar.d(t).u(tVarC);
    }

    static <T> void F(f0 f0Var, T t, T t2, long j) {
        f1.T(t, j, f0Var.a(f1.E(t, j), f1.E(t2, j)));
    }

    static <T, UT, UB> void G(c1<UT, UB> c1Var, T t, T t2) {
        c1Var.p(t, c1Var.k(c1Var.g(t), c1Var.g(t2)));
    }

    public static c1<?, ?> H() {
        return f11784b;
    }

    public static c1<?, ?> I() {
        return f11785c;
    }

    public static void J(Class<?> cls) {
        Class<?> cls2;
        if (!GeneratedMessageLite.class.isAssignableFrom(cls) && (cls2 = f11783a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    static boolean K(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    static <UT, UB> UB L(int i, int i2, UB ub, c1<UT, UB> c1Var) {
        if (ub == null) {
            ub = c1Var.n();
        }
        c1Var.e(ub, i, i2);
        return ub;
    }

    public static c1<?, ?> M() {
        return d;
    }

    public static void N(int i, List<Boolean> list, Writer writer, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.F(i, list, z);
    }

    public static void O(int i, List<ByteString> list, Writer writer) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.O(i, list);
    }

    public static void P(int i, List<Double> list, Writer writer, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.M(i, list, z);
    }

    public static void Q(int i, List<Integer> list, Writer writer, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.q(i, list, z);
    }

    public static void R(int i, List<Integer> list, Writer writer, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.m(i, list, z);
    }

    public static void S(int i, List<Long> list, Writer writer, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.D(i, list, z);
    }

    public static void T(int i, List<Float> list, Writer writer, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.b(i, list, z);
    }

    public static void U(int i, List<?> list, Writer writer, w0 w0Var) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.r(i, list, w0Var);
    }

    public static void V(int i, List<Integer> list, Writer writer, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.h(i, list, z);
    }

    public static void W(int i, List<Long> list, Writer writer, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.L(i, list, z);
    }

    public static void X(int i, List<?> list, Writer writer, w0 w0Var) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.a(i, list, w0Var);
    }

    public static void Y(int i, List<Integer> list, Writer writer, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.E(i, list, z);
    }

    public static void Z(int i, List<Long> list, Writer writer, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.u(i, list, z);
    }

    static int a(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z ? CodedOutputStream.V(i) + CodedOutputStream.D(size) : size * CodedOutputStream.e(i, true);
    }

    public static void a0(int i, List<Integer> list, Writer writer, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.J(i, list, z);
    }

    static int b(List<?> list) {
        return list.size();
    }

    public static void b0(int i, List<Long> list, Writer writer, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.o(i, list, z);
    }

    static int c(int i, List<ByteString> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iV = size * CodedOutputStream.V(i);
        for (int i2 = 0; i2 < list.size(); i2++) {
            iV += CodedOutputStream.i(list.get(i2));
        }
        return iV;
    }

    public static void c0(int i, List<String> list, Writer writer) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.e(i, list);
    }

    static int d(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iE = e(list);
        return z ? CodedOutputStream.V(i) + CodedOutputStream.D(iE) : iE + (size * CodedOutputStream.V(i));
    }

    public static void d0(int i, List<Integer> list, Writer writer, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.n(i, list, z);
    }

    static int e(List<Integer> list) {
        int iM;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof w) {
            w wVar = (w) list;
            iM = 0;
            while (i < size) {
                iM += CodedOutputStream.m(wVar.l(i));
                i++;
            }
        } else {
            iM = 0;
            while (i < size) {
                iM += CodedOutputStream.m(list.get(i).intValue());
                i++;
            }
        }
        return iM;
    }

    public static void e0(int i, List<Long> list, Writer writer, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.v(i, list, z);
    }

    static int f(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z ? CodedOutputStream.V(i) + CodedOutputStream.D(size * 4) : size * CodedOutputStream.n(i, 0);
    }

    static int g(List<?> list) {
        return list.size() * 4;
    }

    static int h(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z ? CodedOutputStream.V(i) + CodedOutputStream.D(size * 8) : size * CodedOutputStream.p(i, 0L);
    }

    static int i(List<?> list) {
        return list.size() * 8;
    }

    static int j(int i, List<k0> list, w0 w0Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iT = 0;
        for (int i2 = 0; i2 < size; i2++) {
            iT += CodedOutputStream.t(i, list.get(i2), w0Var);
        }
        return iT;
    }

    static int k(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iL = l(list);
        return z ? CodedOutputStream.V(i) + CodedOutputStream.D(iL) : iL + (size * CodedOutputStream.V(i));
    }

    static int l(List<Integer> list) {
        int iX;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof w) {
            w wVar = (w) list;
            iX = 0;
            while (i < size) {
                iX += CodedOutputStream.x(wVar.l(i));
                i++;
            }
        } else {
            iX = 0;
            while (i < size) {
                iX += CodedOutputStream.x(list.get(i).intValue());
                i++;
            }
        }
        return iX;
    }

    static int m(int i, List<Long> list, boolean z) {
        if (list.size() == 0) {
            return 0;
        }
        int iN = n(list);
        return z ? CodedOutputStream.V(i) + CodedOutputStream.D(iN) : iN + (list.size() * CodedOutputStream.V(i));
    }

    static int n(List<Long> list) {
        int iZ;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof c0) {
            c0 c0Var = (c0) list;
            iZ = 0;
            while (i < size) {
                iZ += CodedOutputStream.z(c0Var.l(i));
                i++;
            }
        } else {
            iZ = 0;
            while (i < size) {
                iZ += CodedOutputStream.z(list.get(i).longValue());
                i++;
            }
        }
        return iZ;
    }

    static int o(int i, Object obj, w0 w0Var) {
        return obj instanceof z ? CodedOutputStream.B(i, (z) obj) : CodedOutputStream.G(i, (k0) obj, w0Var);
    }

    static int p(int i, List<?> list, w0 w0Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iV = CodedOutputStream.V(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            iV += obj instanceof z ? CodedOutputStream.C((z) obj) : CodedOutputStream.I((k0) obj, w0Var);
        }
        return iV;
    }

    static int q(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iR = r(list);
        return z ? CodedOutputStream.V(i) + CodedOutputStream.D(iR) : iR + (size * CodedOutputStream.V(i));
    }

    static int r(List<Integer> list) {
        int iQ;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof w) {
            w wVar = (w) list;
            iQ = 0;
            while (i < size) {
                iQ += CodedOutputStream.Q(wVar.l(i));
                i++;
            }
        } else {
            iQ = 0;
            while (i < size) {
                iQ += CodedOutputStream.Q(list.get(i).intValue());
                i++;
            }
        }
        return iQ;
    }

    static int s(int i, List<Long> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iT = t(list);
        return z ? CodedOutputStream.V(i) + CodedOutputStream.D(iT) : iT + (size * CodedOutputStream.V(i));
    }

    static int t(List<Long> list) {
        int iS;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof c0) {
            c0 c0Var = (c0) list;
            iS = 0;
            while (i < size) {
                iS += CodedOutputStream.S(c0Var.l(i));
                i++;
            }
        } else {
            iS = 0;
            while (i < size) {
                iS += CodedOutputStream.S(list.get(i).longValue());
                i++;
            }
        }
        return iS;
    }

    static int u(int i, List<?> list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        int iV = CodedOutputStream.V(i) * size;
        if (list instanceof du1) {
            du1 du1Var = (du1) list;
            while (i2 < size) {
                Object objK0 = du1Var.k0(i2);
                iV += objK0 instanceof ByteString ? CodedOutputStream.i((ByteString) objK0) : CodedOutputStream.U((String) objK0);
                i2++;
            }
        } else {
            while (i2 < size) {
                Object obj = list.get(i2);
                iV += obj instanceof ByteString ? CodedOutputStream.i((ByteString) obj) : CodedOutputStream.U((String) obj);
                i2++;
            }
        }
        return iV;
    }

    static int v(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iW = w(list);
        return z ? CodedOutputStream.V(i) + CodedOutputStream.D(iW) : iW + (size * CodedOutputStream.V(i));
    }

    static int w(List<Integer> list) {
        int iX;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof w) {
            w wVar = (w) list;
            iX = 0;
            while (i < size) {
                iX += CodedOutputStream.X(wVar.l(i));
                i++;
            }
        } else {
            iX = 0;
            while (i < size) {
                iX += CodedOutputStream.X(list.get(i).intValue());
                i++;
            }
        }
        return iX;
    }

    static int x(int i, List<Long> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iY = y(list);
        return z ? CodedOutputStream.V(i) + CodedOutputStream.D(iY) : iY + (size * CodedOutputStream.V(i));
    }

    static int y(List<Long> list) {
        int iZ;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof c0) {
            c0 c0Var = (c0) list;
            iZ = 0;
            while (i < size) {
                iZ += CodedOutputStream.Z(c0Var.l(i));
                i++;
            }
        } else {
            iZ = 0;
            while (i < size) {
                iZ += CodedOutputStream.Z(list.get(i).longValue());
                i++;
            }
        }
        return iZ;
    }

    static <UT, UB> UB z(int i, List<Integer> list, x.d<?> dVar, UB ub, c1<UT, UB> c1Var) {
        if (dVar == null) {
            return ub;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                int iIntValue = list.get(i3).intValue();
                if (dVar.a(iIntValue) != null) {
                    if (i3 != i2) {
                        list.set(i2, Integer.valueOf(iIntValue));
                    }
                    i2++;
                } else {
                    ub = (UB) L(i, iIntValue, ub, c1Var);
                }
            }
            if (i2 != size) {
                list.subList(i2, size).clear();
            }
        } else {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue2 = it.next().intValue();
                if (dVar.a(iIntValue2) == null) {
                    ub = (UB) L(i, iIntValue2, ub, c1Var);
                    it.remove();
                }
            }
        }
        return ub;
    }
}
