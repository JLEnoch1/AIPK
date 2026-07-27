package com.google.protobuf;

import com.google.protobuf.ByteString;
import com.google.protobuf.WireFormat;
import com.google.protobuf.Writer;
import com.google.protobuf.e;
import com.google.protobuf.e0;
import com.google.protobuf.x;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes4.dex */
final class m0<T> implements w0<T> {
    private static final int[] r = new int[0];
    private static final Unsafe s = f1.F();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f11738a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object[] f11739b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f11740c;
    private final int d;
    private final k0 e;
    private final boolean f;
    private final boolean g;
    private final boolean h;
    private final boolean i;
    private final int[] j;
    private final int k;
    private final int l;
    private final o0 m;
    private final b0 n;
    private final c1<?, ?> o;
    private final p<?> p;
    private final f0 q;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f11741a;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            f11741a = iArr;
            try {
                iArr[WireFormat.FieldType.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11741a[WireFormat.FieldType.BYTES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11741a[WireFormat.FieldType.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11741a[WireFormat.FieldType.FIXED32.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f11741a[WireFormat.FieldType.SFIXED32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f11741a[WireFormat.FieldType.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f11741a[WireFormat.FieldType.SFIXED64.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f11741a[WireFormat.FieldType.FLOAT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f11741a[WireFormat.FieldType.ENUM.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f11741a[WireFormat.FieldType.INT32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f11741a[WireFormat.FieldType.UINT32.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f11741a[WireFormat.FieldType.INT64.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f11741a[WireFormat.FieldType.UINT64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f11741a[WireFormat.FieldType.MESSAGE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f11741a[WireFormat.FieldType.SINT32.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f11741a[WireFormat.FieldType.SINT64.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f11741a[WireFormat.FieldType.STRING.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    private m0(int[] iArr, Object[] objArr, int i, int i2, k0 k0Var, boolean z, boolean z2, int[] iArr2, int i3, int i4, o0 o0Var, b0 b0Var, c1<?, ?> c1Var, p<?> pVar, f0 f0Var) {
        this.f11738a = iArr;
        this.f11739b = objArr;
        this.f11740c = i;
        this.d = i2;
        this.g = k0Var instanceof GeneratedMessageLite;
        this.h = z;
        this.f = pVar != null && pVar.e(k0Var);
        this.i = z2;
        this.j = iArr2;
        this.k = i3;
        this.l = i4;
        this.m = o0Var;
        this.n = b0Var;
        this.o = c1Var;
        this.p = pVar;
        this.e = k0Var;
        this.q = f0Var;
    }

    private static boolean A(int i) {
        return (i & 536870912) != 0;
    }

    private boolean B(T t, int i) {
        if (!this.h) {
            int iH0 = h0(i);
            return (f1.A(t, (long) (iH0 & 1048575)) & (1 << (iH0 >>> 20))) != 0;
        }
        int iS0 = s0(i);
        long jU = U(iS0);
        switch (r0(iS0)) {
            case 0:
                return f1.y(t, jU) != 0.0d;
            case 1:
                return f1.z(t, jU) != 0.0f;
            case 2:
                return f1.C(t, jU) != 0;
            case 3:
                return f1.C(t, jU) != 0;
            case 4:
                return f1.A(t, jU) != 0;
            case 5:
                return f1.C(t, jU) != 0;
            case 6:
                return f1.A(t, jU) != 0;
            case 7:
                return f1.r(t, jU);
            case 8:
                Object objE = f1.E(t, jU);
                if (objE instanceof String) {
                    return !((String) objE).isEmpty();
                }
                if (objE instanceof ByteString) {
                    return !ByteString.EMPTY.equals(objE);
                }
                throw new IllegalArgumentException();
            case 9:
                return f1.E(t, jU) != null;
            case 10:
                return !ByteString.EMPTY.equals(f1.E(t, jU));
            case 11:
                return f1.A(t, jU) != 0;
            case 12:
                return f1.A(t, jU) != 0;
            case 13:
                return f1.A(t, jU) != 0;
            case 14:
                return f1.C(t, jU) != 0;
            case 15:
                return f1.A(t, jU) != 0;
            case 16:
                return f1.C(t, jU) != 0;
            case 17:
                return f1.E(t, jU) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private boolean C(T t, int i, int i2, int i3) {
        return this.h ? B(t, i) : (i2 & i3) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean D(Object obj, int i, w0 w0Var) {
        return w0Var.d(f1.E(obj, U(i)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <N> boolean E(Object obj, int i, int i2) {
        List list = (List) f1.E(obj, U(i));
        if (list.isEmpty()) {
            return true;
        }
        w0 w0VarU = u(i2);
        for (int i3 = 0; i3 < list.size(); i3++) {
            if (!w0VarU.d(list.get(i3))) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [com.google.protobuf.w0] */
    private boolean F(T t, int i, int i2) {
        Map<?, ?> mapE = this.q.e(f1.E(t, U(i)));
        if (mapE.isEmpty()) {
            return true;
        }
        if (this.q.b(t(i2)).f11711c.getJavaType() != WireFormat.JavaType.MESSAGE) {
            return true;
        }
        ?? D = 0;
        for (Object obj : mapE.values()) {
            D = D;
            if (D == 0) {
                D = t0.a().d(obj.getClass());
            }
            if (!D.d(obj)) {
                return false;
            }
        }
        return true;
    }

    private boolean G(T t, T t2, int i) {
        long jH0 = h0(i) & 1048575;
        return f1.A(t, jH0) == f1.A(t2, jH0);
    }

    private boolean H(T t, int i, int i2) {
        return f1.A(t, (long) (h0(i2) & 1048575)) == i;
    }

    private static boolean I(int i) {
        return (i & 268435456) != 0;
    }

    private static List<?> J(Object obj, long j) {
        return (List) f1.E(obj, j);
    }

    private static <T> long K(T t, long j) {
        return f1.C(t, j);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0077, code lost:
    
        r0 = r16.k;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x007b, code lost:
    
        if (r0 >= r16.l) goto L359;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x007d, code lost:
    
        r13 = p(r19, r16.j[r0], r13, r17);
        r0 = r0 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:363:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0088, code lost:
    
        if (r13 == null) goto L363;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x008a, code lost:
    
        r17.o(r19, r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x008d, code lost:
    
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private <UT, UB, ET extends com.google.protobuf.t.b<ET>> void L(com.google.protobuf.c1<UT, UB> r17, com.google.protobuf.p<ET> r18, T r19, com.google.protobuf.v0 r20, com.google.protobuf.o r21) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1720
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.m0.L(com.google.protobuf.c1, com.google.protobuf.p, java.lang.Object, com.google.protobuf.v0, com.google.protobuf.o):void");
    }

    private final <K, V> void M(Object obj, int i, Object obj2, o oVar, v0 v0Var) throws IOException {
        long jU = U(s0(i));
        Object objE = f1.E(obj, jU);
        if (objE == null) {
            objE = this.q.d(obj2);
            f1.T(obj, jU, objE);
        } else if (this.q.h(objE)) {
            Object objD = this.q.d(obj2);
            this.q.a(objD, objE);
            f1.T(obj, jU, objD);
            objE = objD;
        }
        v0Var.p(this.q.c(objE), this.q.b(obj2), oVar);
    }

    private void N(T t, T t2, int i) {
        long jU = U(s0(i));
        if (B(t2, i)) {
            Object objE = f1.E(t, jU);
            Object objE2 = f1.E(t2, jU);
            if (objE != null && objE2 != null) {
                f1.T(t, jU, x.h(objE, objE2));
                n0(t, i);
            } else if (objE2 != null) {
                f1.T(t, jU, objE2);
                n0(t, i);
            }
        }
    }

    private void O(T t, T t2, int i) {
        int iS0 = s0(i);
        int iT = T(i);
        long jU = U(iS0);
        if (H(t2, iT, i)) {
            Object objE = f1.E(t, jU);
            Object objE2 = f1.E(t2, jU);
            if (objE != null && objE2 != null) {
                f1.T(t, jU, x.h(objE, objE2));
                o0(t, iT, i);
            } else if (objE2 != null) {
                f1.T(t, jU, objE2);
                o0(t, iT, i);
            }
        }
    }

    private void P(T t, T t2, int i) {
        int iS0 = s0(i);
        long jU = U(iS0);
        int iT = T(i);
        switch (r0(iS0)) {
            case 0:
                if (B(t2, i)) {
                    f1.P(t, jU, f1.y(t2, jU));
                    n0(t, i);
                }
                break;
            case 1:
                if (B(t2, i)) {
                    f1.Q(t, jU, f1.z(t2, jU));
                    n0(t, i);
                }
                break;
            case 2:
                if (B(t2, i)) {
                    f1.S(t, jU, f1.C(t2, jU));
                    n0(t, i);
                }
                break;
            case 3:
                if (B(t2, i)) {
                    f1.S(t, jU, f1.C(t2, jU));
                    n0(t, i);
                }
                break;
            case 4:
                if (B(t2, i)) {
                    f1.R(t, jU, f1.A(t2, jU));
                    n0(t, i);
                }
                break;
            case 5:
                if (B(t2, i)) {
                    f1.S(t, jU, f1.C(t2, jU));
                    n0(t, i);
                }
                break;
            case 6:
                if (B(t2, i)) {
                    f1.R(t, jU, f1.A(t2, jU));
                    n0(t, i);
                }
                break;
            case 7:
                if (B(t2, i)) {
                    f1.J(t, jU, f1.r(t2, jU));
                    n0(t, i);
                }
                break;
            case 8:
                if (B(t2, i)) {
                    f1.T(t, jU, f1.E(t2, jU));
                    n0(t, i);
                }
                break;
            case 9:
                N(t, t2, i);
                break;
            case 10:
                if (B(t2, i)) {
                    f1.T(t, jU, f1.E(t2, jU));
                    n0(t, i);
                }
                break;
            case 11:
                if (B(t2, i)) {
                    f1.R(t, jU, f1.A(t2, jU));
                    n0(t, i);
                }
                break;
            case 12:
                if (B(t2, i)) {
                    f1.R(t, jU, f1.A(t2, jU));
                    n0(t, i);
                }
                break;
            case 13:
                if (B(t2, i)) {
                    f1.R(t, jU, f1.A(t2, jU));
                    n0(t, i);
                }
                break;
            case 14:
                if (B(t2, i)) {
                    f1.S(t, jU, f1.C(t2, jU));
                    n0(t, i);
                }
                break;
            case 15:
                if (B(t2, i)) {
                    f1.R(t, jU, f1.A(t2, jU));
                    n0(t, i);
                }
                break;
            case 16:
                if (B(t2, i)) {
                    f1.S(t, jU, f1.C(t2, jU));
                    n0(t, i);
                }
                break;
            case 17:
                N(t, t2, i);
                break;
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case 49:
                this.n.d(t, t2, jU);
                break;
            case 50:
                y0.F(this.q, t, t2, jU);
                break;
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
                if (H(t2, iT, i)) {
                    f1.T(t, jU, f1.E(t2, jU));
                    o0(t, iT, i);
                }
                break;
            case 60:
                O(t, t2, i);
                break;
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
                if (H(t2, iT, i)) {
                    f1.T(t, jU, f1.E(t2, jU));
                    o0(t, iT, i);
                }
                break;
            case 68:
                O(t, t2, i);
                break;
        }
    }

    static <T> m0<T> Q(Class<T> cls, i0 i0Var, o0 o0Var, b0 b0Var, c1<?, ?> c1Var, p<?> pVar, f0 f0Var) {
        return i0Var instanceof u0 ? S((u0) i0Var, o0Var, b0Var, c1Var, pVar, f0Var) : R((a1) i0Var, o0Var, b0Var, c1Var, pVar, f0Var);
    }

    static <T> m0<T> R(a1 a1Var, o0 o0Var, b0 b0Var, c1<?, ?> c1Var, p<?> pVar, f0 f0Var) {
        int iF;
        int iF2;
        int i;
        boolean z = a1Var.c() == ProtoSyntax.PROTO3;
        s[] sVarArrE = a1Var.e();
        if (sVarArrE.length == 0) {
            iF = 0;
            iF2 = 0;
        } else {
            iF = sVarArrE[0].f();
            iF2 = sVarArrE[sVarArrE.length - 1].f();
        }
        int length = sVarArrE.length;
        int[] iArr = new int[length * 3];
        Object[] objArr = new Object[length * 2];
        int i2 = 0;
        int i3 = 0;
        for (s sVar : sVarArrE) {
            if (sVar.getType() == FieldType.MAP) {
                i2++;
            } else if (sVar.getType().id() >= 18 && sVar.getType().id() <= 49) {
                i3++;
            }
        }
        int[] iArr2 = i2 > 0 ? new int[i2] : null;
        int[] iArr3 = i3 > 0 ? new int[i3] : null;
        int[] iArrD = a1Var.d();
        if (iArrD == null) {
            iArrD = r;
        }
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        while (i4 < sVarArrE.length) {
            s sVar2 = sVarArrE[i4];
            int iF3 = sVar2.f();
            q0(sVar2, iArr, i5, z, objArr);
            if (i6 < iArrD.length && iArrD[i6] == iF3) {
                iArrD[i6] = i5;
                i6++;
            }
            if (sVar2.getType() == FieldType.MAP) {
                iArr2[i7] = i5;
                i7++;
            } else {
                if (sVar2.getType().id() >= 18 && sVar2.getType().id() <= 49) {
                    i = i5;
                    iArr3[i8] = (int) f1.I(sVar2.e());
                    i8++;
                }
                i4++;
                i5 = i + 3;
            }
            i = i5;
            i4++;
            i5 = i + 3;
        }
        if (iArr2 == null) {
            iArr2 = r;
        }
        if (iArr3 == null) {
            iArr3 = r;
        }
        int[] iArr4 = new int[iArrD.length + iArr2.length + iArr3.length];
        System.arraycopy(iArrD, 0, iArr4, 0, iArrD.length);
        System.arraycopy(iArr2, 0, iArr4, iArrD.length, iArr2.length);
        System.arraycopy(iArr3, 0, iArr4, iArrD.length + iArr2.length, iArr3.length);
        return new m0<>(iArr, objArr, iF, iF2, a1Var.b(), z, true, iArr4, iArrD.length, iArrD.length + iArr2.length, o0Var, b0Var, c1Var, pVar, f0Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x039f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static <T> com.google.protobuf.m0<T> S(com.google.protobuf.u0 r36, com.google.protobuf.o0 r37, com.google.protobuf.b0 r38, com.google.protobuf.c1<?, ?> r39, com.google.protobuf.p<?> r40, com.google.protobuf.f0 r41) {
        /*
            Method dump skipped, instruction units count: 1038
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.m0.S(com.google.protobuf.u0, com.google.protobuf.o0, com.google.protobuf.b0, com.google.protobuf.c1, com.google.protobuf.p, com.google.protobuf.f0):com.google.protobuf.m0");
    }

    private int T(int i) {
        return this.f11738a[i];
    }

    private static long U(int i) {
        return i & 1048575;
    }

    private static <T> boolean V(T t, long j) {
        return ((Boolean) f1.E(t, j)).booleanValue();
    }

    private static <T> double W(T t, long j) {
        return ((Double) f1.E(t, j)).doubleValue();
    }

    private static <T> float X(T t, long j) {
        return ((Float) f1.E(t, j)).floatValue();
    }

    private static <T> int Y(T t, long j) {
        return ((Integer) f1.E(t, j)).intValue();
    }

    private static <T> long Z(T t, long j) {
        return ((Long) f1.E(t, j)).longValue();
    }

    private <K, V> int a0(T t, byte[] bArr, int i, int i2, int i3, long j, e.b bVar) throws IOException {
        Unsafe unsafe = s;
        Object objT = t(i3);
        Object object = unsafe.getObject(t, j);
        if (this.q.h(object)) {
            Object objD = this.q.d(objT);
            this.q.a(objD, object);
            unsafe.putObject(t, j, objD);
            object = objD;
        }
        return l(bArr, i, i2, this.q.b(objT), this.q.c(object), bVar);
    }

    private int b0(T t, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, e.b bVar) throws IOException {
        Unsafe unsafe = s;
        long j2 = this.f11738a[i8 + 2] & 1048575;
        switch (i7) {
            case 51:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(t, j, Double.valueOf(e.d(bArr, i)));
                int i9 = i + 8;
                unsafe.putInt(t, j2, i4);
                return i9;
            case 52:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(t, j, Float.valueOf(e.l(bArr, i)));
                int i10 = i + 4;
                unsafe.putInt(t, j2, i4);
                return i10;
            case 53:
            case 54:
                if (i5 != 0) {
                    return i;
                }
                int iL = e.L(bArr, i, bVar);
                unsafe.putObject(t, j, Long.valueOf(bVar.f11704b));
                unsafe.putInt(t, j2, i4);
                return iL;
            case 55:
            case 62:
                if (i5 != 0) {
                    return i;
                }
                int I = e.I(bArr, i, bVar);
                unsafe.putObject(t, j, Integer.valueOf(bVar.f11703a));
                unsafe.putInt(t, j2, i4);
                return I;
            case 56:
            case 65:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(t, j, Long.valueOf(e.j(bArr, i)));
                int i11 = i + 8;
                unsafe.putInt(t, j2, i4);
                return i11;
            case 57:
            case 64:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(t, j, Integer.valueOf(e.h(bArr, i)));
                int i12 = i + 4;
                unsafe.putInt(t, j2, i4);
                return i12;
            case 58:
                if (i5 != 0) {
                    return i;
                }
                int iL2 = e.L(bArr, i, bVar);
                unsafe.putObject(t, j, Boolean.valueOf(bVar.f11704b != 0));
                unsafe.putInt(t, j2, i4);
                return iL2;
            case 59:
                if (i5 != 2) {
                    return i;
                }
                int I2 = e.I(bArr, i, bVar);
                int i13 = bVar.f11703a;
                if (i13 == 0) {
                    unsafe.putObject(t, j, "");
                } else {
                    if ((i6 & 536870912) != 0 && !Utf8.t(bArr, I2, I2 + i13)) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    unsafe.putObject(t, j, new String(bArr, I2, i13, x.f11776a));
                    I2 += i13;
                }
                unsafe.putInt(t, j2, i4);
                return I2;
            case 60:
                if (i5 != 2) {
                    return i;
                }
                int iP = e.p(u(i8), bArr, i, i2, bVar);
                Object object = unsafe.getInt(t, j2) == i4 ? unsafe.getObject(t, j) : null;
                if (object == null) {
                    unsafe.putObject(t, j, bVar.f11705c);
                } else {
                    unsafe.putObject(t, j, x.h(object, bVar.f11705c));
                }
                unsafe.putInt(t, j2, i4);
                return iP;
            case 61:
                if (i5 != 2) {
                    return i;
                }
                int iB = e.b(bArr, i, bVar);
                unsafe.putObject(t, j, bVar.f11705c);
                unsafe.putInt(t, j2, i4);
                return iB;
            case 63:
                if (i5 != 0) {
                    return i;
                }
                int I3 = e.I(bArr, i, bVar);
                int i14 = bVar.f11703a;
                x.e eVarS = s(i8);
                if (eVarS == null || eVarS.a(i14)) {
                    unsafe.putObject(t, j, Integer.valueOf(i14));
                    unsafe.putInt(t, j2, i4);
                } else {
                    v(t).n(i3, Long.valueOf(i14));
                }
                return I3;
            case 66:
                if (i5 != 0) {
                    return i;
                }
                int I4 = e.I(bArr, i, bVar);
                unsafe.putObject(t, j, Integer.valueOf(i.b(bVar.f11703a)));
                unsafe.putInt(t, j2, i4);
                return I4;
            case 67:
                if (i5 != 0) {
                    return i;
                }
                int iL3 = e.L(bArr, i, bVar);
                unsafe.putObject(t, j, Long.valueOf(i.c(bVar.f11704b)));
                unsafe.putInt(t, j2, i4);
                return iL3;
            case 68:
                if (i5 != 3) {
                    return i;
                }
                int iN = e.n(u(i8), bArr, i, i2, (i3 & (-8)) | 4, bVar);
                Object object2 = unsafe.getInt(t, j2) == i4 ? unsafe.getObject(t, j) : null;
                if (object2 == null) {
                    unsafe.putObject(t, j, bVar.f11705c);
                } else {
                    unsafe.putObject(t, j, x.h(object2, bVar.f11705c));
                }
                unsafe.putInt(t, j2, i4);
                return iN;
            default:
                return i;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0229, code lost:
    
        if (r0 != r15) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x022c, code lost:
    
        r2 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01dc, code lost:
    
        if (r0 != r15) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x020a, code lost:
    
        if (r0 != r15) goto L105;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:18:0x005b. Please report as an issue. */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int d0(T r28, byte[] r29, int r30, int r31, com.google.protobuf.e.b r32) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 640
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.m0.d0(java.lang.Object, byte[], int, int, com.google.protobuf.e$b):int");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private int e0(T t, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, long j, int i7, long j2, e.b bVar) throws IOException {
        int iJ;
        Unsafe unsafe = s;
        x.j jVarB2 = (x.j) unsafe.getObject(t, j2);
        if (!jVarB2.F()) {
            int size = jVarB2.size();
            jVarB2 = jVarB2.b2(size == 0 ? 10 : size * 2);
            unsafe.putObject(t, j2, jVarB2);
        }
        switch (i7) {
            case 18:
            case 35:
                return i5 == 2 ? e.s(bArr, i, jVarB2, bVar) : i5 == 1 ? e.e(i3, bArr, i, i2, jVarB2, bVar) : i;
            case 19:
            case 36:
                return i5 == 2 ? e.v(bArr, i, jVarB2, bVar) : i5 == 5 ? e.m(i3, bArr, i, i2, jVarB2, bVar) : i;
            case 20:
            case 21:
            case 37:
            case 38:
                return i5 == 2 ? e.z(bArr, i, jVarB2, bVar) : i5 == 0 ? e.M(i3, bArr, i, i2, jVarB2, bVar) : i;
            case 22:
            case 29:
            case 39:
            case 43:
                return i5 == 2 ? e.y(bArr, i, jVarB2, bVar) : i5 == 0 ? e.J(i3, bArr, i, i2, jVarB2, bVar) : i;
            case 23:
            case 32:
            case 40:
            case 46:
                return i5 == 2 ? e.u(bArr, i, jVarB2, bVar) : i5 == 1 ? e.k(i3, bArr, i, i2, jVarB2, bVar) : i;
            case 24:
            case 31:
            case 41:
            case 45:
                return i5 == 2 ? e.t(bArr, i, jVarB2, bVar) : i5 == 5 ? e.i(i3, bArr, i, i2, jVarB2, bVar) : i;
            case 25:
            case 42:
                return i5 == 2 ? e.r(bArr, i, jVarB2, bVar) : i5 == 0 ? e.a(i3, bArr, i, i2, jVarB2, bVar) : i;
            case 26:
                return i5 == 2 ? (j & 536870912) == 0 ? e.D(i3, bArr, i, i2, jVarB2, bVar) : e.E(i3, bArr, i, i2, jVarB2, bVar) : i;
            case 27:
                return i5 == 2 ? e.q(u(i6), i3, bArr, i, i2, jVarB2, bVar) : i;
            case 28:
                return i5 == 2 ? e.c(i3, bArr, i, i2, jVarB2, bVar) : i;
            case 30:
            case 44:
                if (i5 == 2) {
                    iJ = e.y(bArr, i, jVarB2, bVar);
                } else {
                    if (i5 != 0) {
                        return i;
                    }
                    iJ = e.J(i3, bArr, i, i2, jVarB2, bVar);
                }
                GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) t;
                d1 d1Var = generatedMessageLite.unknownFields;
                if (d1Var == d1.e()) {
                    d1Var = null;
                }
                d1 d1Var2 = (d1) y0.A(i4, jVarB2, s(i6), d1Var, this.o);
                if (d1Var2 != null) {
                    generatedMessageLite.unknownFields = d1Var2;
                }
                return iJ;
            case 33:
            case 47:
                return i5 == 2 ? e.w(bArr, i, jVarB2, bVar) : i5 == 0 ? e.A(i3, bArr, i, i2, jVarB2, bVar) : i;
            case 34:
            case 48:
                return i5 == 2 ? e.x(bArr, i, jVarB2, bVar) : i5 == 0 ? e.B(i3, bArr, i, i2, jVarB2, bVar) : i;
            case 49:
                return i5 == 3 ? e.o(u(i6), i3, bArr, i, i2, jVarB2, bVar) : i;
            default:
                return i;
        }
    }

    private int f0(int i) {
        if (i < this.f11740c || i > this.d) {
            return -1;
        }
        return p0(i, 0);
    }

    private int g0(int i, int i2) {
        if (i < this.f11740c || i > this.d) {
            return -1;
        }
        return p0(i, i2);
    }

    private int h0(int i) {
        return this.f11738a[i + 2];
    }

    private <E> void i0(Object obj, long j, v0 v0Var, w0<E> w0Var, o oVar) throws IOException {
        v0Var.d(this.n.e(obj, j), w0Var, oVar);
    }

    private boolean j(T t, T t2, int i) {
        return B(t, i) == B(t2, i);
    }

    private <E> void j0(Object obj, int i, v0 v0Var, w0<E> w0Var, o oVar) throws IOException {
        v0Var.f(this.n.e(obj, U(i)), w0Var, oVar);
    }

    private static <T> boolean k(T t, long j) {
        return f1.r(t, j);
    }

    private void k0(Object obj, int i, v0 v0Var) throws IOException {
        if (A(i)) {
            f1.T(obj, U(i), v0Var.O());
        } else if (this.g) {
            f1.T(obj, U(i), v0Var.E());
        } else {
            f1.T(obj, U(i), v0Var.r());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <K, V> int l(byte[] bArr, int i, int i2, e0.a<K, V> aVar, Map<K, V> map, e.b bVar) throws IOException {
        int iH;
        int I = e.I(bArr, i, bVar);
        int i3 = bVar.f11703a;
        if (i3 < 0 || i3 > i2 - I) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        int i4 = I + i3;
        Object obj = aVar.f11710b;
        Object obj2 = aVar.d;
        while (I < i4) {
            int i5 = I + 1;
            int i6 = bArr[I];
            if (i6 < 0) {
                iH = e.H(i6, bArr, i5, bVar);
                i6 = bVar.f11703a;
            } else {
                iH = i5;
            }
            int i7 = i6 >>> 3;
            int i8 = i6 & 7;
            if (i7 != 1) {
                if (i7 == 2 && i8 == aVar.f11711c.getWireType()) {
                    I = m(bArr, iH, i2, aVar.f11711c, aVar.d.getClass(), bVar);
                    obj2 = bVar.f11705c;
                } else {
                    I = e.N(i6, bArr, iH, i2, bVar);
                }
            } else if (i8 == aVar.f11709a.getWireType()) {
                I = m(bArr, iH, i2, aVar.f11709a, null, bVar);
                obj = bVar.f11705c;
            } else {
                I = e.N(i6, bArr, iH, i2, bVar);
            }
        }
        if (I != i4) {
            throw InvalidProtocolBufferException.parseFailure();
        }
        map.put(obj, obj2);
        return i4;
    }

    private void l0(Object obj, int i, v0 v0Var) throws IOException {
        if (A(i)) {
            v0Var.q(this.n.e(obj, U(i)));
        } else {
            v0Var.G(this.n.e(obj, U(i)));
        }
    }

    private int m(byte[] bArr, int i, int i2, WireFormat.FieldType fieldType, Class<?> cls, e.b bVar) throws IOException {
        switch (a.f11741a[fieldType.ordinal()]) {
            case 1:
                int iL = e.L(bArr, i, bVar);
                bVar.f11705c = Boolean.valueOf(bVar.f11704b != 0);
                return iL;
            case 2:
                return e.b(bArr, i, bVar);
            case 3:
                bVar.f11705c = Double.valueOf(e.d(bArr, i));
                return i + 8;
            case 4:
            case 5:
                bVar.f11705c = Integer.valueOf(e.h(bArr, i));
                return i + 4;
            case 6:
            case 7:
                bVar.f11705c = Long.valueOf(e.j(bArr, i));
                return i + 8;
            case 8:
                bVar.f11705c = Float.valueOf(e.l(bArr, i));
                return i + 4;
            case 9:
            case 10:
            case 11:
                int I = e.I(bArr, i, bVar);
                bVar.f11705c = Integer.valueOf(bVar.f11703a);
                return I;
            case 12:
            case 13:
                int iL2 = e.L(bArr, i, bVar);
                bVar.f11705c = Long.valueOf(bVar.f11704b);
                return iL2;
            case 14:
                return e.p(t0.a().d(cls), bArr, i, i2, bVar);
            case 15:
                int I2 = e.I(bArr, i, bVar);
                bVar.f11705c = Integer.valueOf(i.b(bVar.f11703a));
                return I2;
            case 16:
                int iL3 = e.L(bArr, i, bVar);
                bVar.f11705c = Long.valueOf(i.c(bVar.f11704b));
                return iL3;
            case 17:
                return e.F(bArr, i, bVar);
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    private static Field m0(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    private static <T> double n(T t, long j) {
        return f1.y(t, j);
    }

    private void n0(T t, int i) {
        if (this.h) {
            return;
        }
        int iH0 = h0(i);
        long j = iH0 & 1048575;
        f1.R(t, j, f1.A(t, j) | (1 << (iH0 >>> 20)));
    }

    private boolean o(T t, T t2, int i) {
        int iS0 = s0(i);
        long jU = U(iS0);
        switch (r0(iS0)) {
            case 0:
                return j(t, t2, i) && Double.doubleToLongBits(f1.y(t, jU)) == Double.doubleToLongBits(f1.y(t2, jU));
            case 1:
                return j(t, t2, i) && Float.floatToIntBits(f1.z(t, jU)) == Float.floatToIntBits(f1.z(t2, jU));
            case 2:
                return j(t, t2, i) && f1.C(t, jU) == f1.C(t2, jU);
            case 3:
                return j(t, t2, i) && f1.C(t, jU) == f1.C(t2, jU);
            case 4:
                return j(t, t2, i) && f1.A(t, jU) == f1.A(t2, jU);
            case 5:
                return j(t, t2, i) && f1.C(t, jU) == f1.C(t2, jU);
            case 6:
                return j(t, t2, i) && f1.A(t, jU) == f1.A(t2, jU);
            case 7:
                return j(t, t2, i) && f1.r(t, jU) == f1.r(t2, jU);
            case 8:
                return j(t, t2, i) && y0.K(f1.E(t, jU), f1.E(t2, jU));
            case 9:
                return j(t, t2, i) && y0.K(f1.E(t, jU), f1.E(t2, jU));
            case 10:
                return j(t, t2, i) && y0.K(f1.E(t, jU), f1.E(t2, jU));
            case 11:
                return j(t, t2, i) && f1.A(t, jU) == f1.A(t2, jU);
            case 12:
                return j(t, t2, i) && f1.A(t, jU) == f1.A(t2, jU);
            case 13:
                return j(t, t2, i) && f1.A(t, jU) == f1.A(t2, jU);
            case 14:
                return j(t, t2, i) && f1.C(t, jU) == f1.C(t2, jU);
            case 15:
                return j(t, t2, i) && f1.A(t, jU) == f1.A(t2, jU);
            case 16:
                return j(t, t2, i) && f1.C(t, jU) == f1.C(t2, jU);
            case 17:
                return j(t, t2, i) && y0.K(f1.E(t, jU), f1.E(t2, jU));
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case 49:
                return y0.K(f1.E(t, jU), f1.E(t2, jU));
            case 50:
                return y0.K(f1.E(t, jU), f1.E(t2, jU));
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 68:
                return G(t, t2, i) && y0.K(f1.E(t, jU), f1.E(t2, jU));
            default:
                return true;
        }
    }

    private void o0(T t, int i, int i2) {
        f1.R(t, h0(i2) & 1048575, i);
    }

    private final <UT, UB> UB p(Object obj, int i, UB ub, c1<UT, UB> c1Var) {
        x.e eVarS;
        int iT = T(i);
        Object objE = f1.E(obj, U(s0(i)));
        return (objE == null || (eVarS = s(i)) == null) ? ub : (UB) q(i, iT, this.q.c(objE), eVarS, ub, c1Var);
    }

    private int p0(int i, int i2) {
        int length = (this.f11738a.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int iT = T(i4);
            if (i == iT) {
                return i4;
            }
            if (i < iT) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    private final <K, V, UT, UB> UB q(int i, int i2, Map<K, V> map, x.e eVar, UB ub, c1<UT, UB> c1Var) {
        e0.a<?, ?> aVarB = this.q.b(t(i));
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (!eVar.a(((Integer) next.getValue()).intValue())) {
                if (ub == null) {
                    ub = c1Var.n();
                }
                ByteString.g gVarNewCodedBuilder = ByteString.newCodedBuilder(e0.b(aVarB, next.getKey(), next.getValue()));
                try {
                    e0.e(gVarNewCodedBuilder.b(), aVarB, next.getKey(), next.getValue());
                    c1Var.d(ub, i2, gVarNewCodedBuilder.a());
                    it.remove();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        return ub;
    }

    private static void q0(s sVar, int[] iArr, int i, boolean z, Object[] objArr) {
        int I;
        int iNumberOfTrailingZeros;
        sVar.i();
        FieldType type = sVar.getType();
        int I2 = (int) f1.I(sVar.e());
        int iId = type.id();
        if (z || type.isList() || type.isMap()) {
            I = sVar.c() == null ? 0 : (int) f1.I(sVar.c());
            iNumberOfTrailingZeros = 0;
        } else {
            I = (int) f1.I(sVar.j());
            iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(sVar.k());
        }
        iArr[i] = sVar.f();
        iArr[i + 1] = (iId << 20) | (sVar.m() ? 268435456 : 0) | (sVar.l() ? 536870912 : 0) | I2;
        iArr[i + 2] = I | (iNumberOfTrailingZeros << 20);
        Class<?> clsH = sVar.h();
        if (sVar.g() == null) {
            if (clsH != null) {
                objArr[((i / 3) * 2) + 1] = clsH;
                return;
            } else {
                if (sVar.d() != null) {
                    objArr[((i / 3) * 2) + 1] = sVar.d();
                    return;
                }
                return;
            }
        }
        int i2 = (i / 3) * 2;
        objArr[i2] = sVar.g();
        if (clsH != null) {
            objArr[i2 + 1] = clsH;
        } else if (sVar.d() != null) {
            objArr[i2 + 1] = sVar.d();
        }
    }

    private static <T> float r(T t, long j) {
        return f1.z(t, j);
    }

    private static int r0(int i) {
        return (i & 267386880) >>> 20;
    }

    private x.e s(int i) {
        return (x.e) this.f11739b[((i / 3) * 2) + 1];
    }

    private int s0(int i) {
        return this.f11738a[i + 1];
    }

    private Object t(int i) {
        return this.f11739b[(i / 3) * 2];
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void t0(T r18, com.google.protobuf.Writer r19) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1352
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.m0.t0(java.lang.Object, com.google.protobuf.Writer):void");
    }

    private w0 u(int i) {
        int i2 = (i / 3) * 2;
        w0 w0Var = (w0) this.f11739b[i2];
        if (w0Var != null) {
            return w0Var;
        }
        w0<T> w0VarD = t0.a().d((Class) this.f11739b[i2 + 1]);
        this.f11739b[i2] = w0VarD;
        return w0VarD;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void u0(T r13, com.google.protobuf.Writer r14) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1584
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.m0.u0(java.lang.Object, com.google.protobuf.Writer):void");
    }

    static d1 v(Object obj) {
        GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) obj;
        d1 d1Var = generatedMessageLite.unknownFields;
        if (d1Var != d1.e()) {
            return d1Var;
        }
        d1 d1VarL = d1.l();
        generatedMessageLite.unknownFields = d1VarL;
        return d1VarL;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void v0(T r11, com.google.protobuf.Writer r12) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1586
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.m0.v0(java.lang.Object, com.google.protobuf.Writer):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private int w(T t) {
        int i;
        int i2;
        int iJ;
        int iE;
        int iL;
        int i3;
        int iV;
        int iX;
        Unsafe unsafe = s;
        int i4 = -1;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (i5 < this.f11738a.length) {
            int iS0 = s0(i5);
            int iT = T(i5);
            int iR0 = r0(iS0);
            if (iR0 <= 17) {
                i = this.f11738a[i5 + 2];
                int i8 = 1048575 & i;
                int i9 = 1 << (i >>> 20);
                if (i8 != i4) {
                    i7 = unsafe.getInt(t, i8);
                    i4 = i8;
                }
                i2 = i9;
            } else {
                i = (!this.i || iR0 < FieldType.DOUBLE_LIST_PACKED.id() || iR0 > FieldType.SINT64_LIST_PACKED.id()) ? 0 : this.f11738a[i5 + 2] & 1048575;
                i2 = 0;
            }
            long jU = U(iS0);
            int i10 = i4;
            switch (iR0) {
                case 0:
                    if ((i7 & i2) != 0) {
                        iJ = CodedOutputStream.j(iT, 0.0d);
                        i6 += iJ;
                    }
                    break;
                case 1:
                    if ((i7 & i2) != 0) {
                        iJ = CodedOutputStream.r(iT, 0.0f);
                        i6 += iJ;
                    }
                    break;
                case 2:
                    if ((i7 & i2) != 0) {
                        iJ = CodedOutputStream.y(iT, unsafe.getLong(t, jU));
                        i6 += iJ;
                    }
                    break;
                case 3:
                    if ((i7 & i2) != 0) {
                        iJ = CodedOutputStream.Y(iT, unsafe.getLong(t, jU));
                        i6 += iJ;
                    }
                    break;
                case 4:
                    if ((i7 & i2) != 0) {
                        iJ = CodedOutputStream.w(iT, unsafe.getInt(t, jU));
                        i6 += iJ;
                    }
                    break;
                case 5:
                    if ((i7 & i2) != 0) {
                        iJ = CodedOutputStream.p(iT, 0L);
                        i6 += iJ;
                    }
                    break;
                case 6:
                    if ((i7 & i2) != 0) {
                        iJ = CodedOutputStream.n(iT, 0);
                        i6 += iJ;
                    }
                    break;
                case 7:
                    if ((i7 & i2) != 0) {
                        iE = CodedOutputStream.e(iT, true);
                        i6 += iE;
                    }
                    break;
                case 8:
                    if ((i7 & i2) != 0) {
                        Object object = unsafe.getObject(t, jU);
                        iE = object instanceof ByteString ? CodedOutputStream.h(iT, (ByteString) object) : CodedOutputStream.T(iT, (String) object);
                        i6 += iE;
                    }
                    break;
                case 9:
                    if ((i7 & i2) != 0) {
                        iE = y0.o(iT, unsafe.getObject(t, jU), u(i5));
                        i6 += iE;
                    }
                    break;
                case 10:
                    if ((i7 & i2) != 0) {
                        iE = CodedOutputStream.h(iT, (ByteString) unsafe.getObject(t, jU));
                        i6 += iE;
                    }
                    break;
                case 11:
                    if ((i7 & i2) != 0) {
                        iE = CodedOutputStream.W(iT, unsafe.getInt(t, jU));
                        i6 += iE;
                    }
                    break;
                case 12:
                    if ((i7 & i2) != 0) {
                        iE = CodedOutputStream.l(iT, unsafe.getInt(t, jU));
                        i6 += iE;
                    }
                    break;
                case 13:
                    if ((i7 & i2) != 0) {
                        iL = CodedOutputStream.L(iT, 0);
                        i6 += iL;
                    }
                    break;
                case 14:
                    if ((i7 & i2) != 0) {
                        iE = CodedOutputStream.N(iT, 0L);
                        i6 += iE;
                    }
                    break;
                case 15:
                    if ((i7 & i2) != 0) {
                        iE = CodedOutputStream.P(iT, unsafe.getInt(t, jU));
                        i6 += iE;
                    }
                    break;
                case 16:
                    if ((i7 & i2) != 0) {
                        iE = CodedOutputStream.R(iT, unsafe.getLong(t, jU));
                        i6 += iE;
                    }
                    break;
                case 17:
                    if ((i7 & i2) != 0) {
                        iE = CodedOutputStream.t(iT, (k0) unsafe.getObject(t, jU), u(i5));
                        i6 += iE;
                    }
                    break;
                case 18:
                    iE = y0.h(iT, (List) unsafe.getObject(t, jU), false);
                    i6 += iE;
                    break;
                case 19:
                    iE = y0.f(iT, (List) unsafe.getObject(t, jU), false);
                    i6 += iE;
                    break;
                case 20:
                    iE = y0.m(iT, (List) unsafe.getObject(t, jU), false);
                    i6 += iE;
                    break;
                case 21:
                    iE = y0.x(iT, (List) unsafe.getObject(t, jU), false);
                    i6 += iE;
                    break;
                case 22:
                    iE = y0.k(iT, (List) unsafe.getObject(t, jU), false);
                    i6 += iE;
                    break;
                case 23:
                    iE = y0.h(iT, (List) unsafe.getObject(t, jU), false);
                    i6 += iE;
                    break;
                case 24:
                    iE = y0.f(iT, (List) unsafe.getObject(t, jU), false);
                    i6 += iE;
                    break;
                case 25:
                    iE = y0.a(iT, (List) unsafe.getObject(t, jU), false);
                    i6 += iE;
                    break;
                case 26:
                    iE = y0.u(iT, (List) unsafe.getObject(t, jU));
                    i6 += iE;
                    break;
                case 27:
                    iE = y0.p(iT, (List) unsafe.getObject(t, jU), u(i5));
                    i6 += iE;
                    break;
                case 28:
                    iE = y0.c(iT, (List) unsafe.getObject(t, jU));
                    i6 += iE;
                    break;
                case 29:
                    iE = y0.v(iT, (List) unsafe.getObject(t, jU), false);
                    i6 += iE;
                    break;
                case 30:
                    iE = y0.d(iT, (List) unsafe.getObject(t, jU), false);
                    i6 += iE;
                    break;
                case 31:
                    iE = y0.f(iT, (List) unsafe.getObject(t, jU), false);
                    i6 += iE;
                    break;
                case 32:
                    iE = y0.h(iT, (List) unsafe.getObject(t, jU), false);
                    i6 += iE;
                    break;
                case 33:
                    iE = y0.q(iT, (List) unsafe.getObject(t, jU), false);
                    i6 += iE;
                    break;
                case 34:
                    iE = y0.s(iT, (List) unsafe.getObject(t, jU), false);
                    i6 += iE;
                    break;
                case 35:
                    i3 = y0.i((List) unsafe.getObject(t, jU));
                    if (i3 > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i, i3);
                        }
                        iV = CodedOutputStream.V(iT);
                        iX = CodedOutputStream.X(i3);
                        iL = iV + iX + i3;
                        i6 += iL;
                    }
                    break;
                case 36:
                    i3 = y0.g((List) unsafe.getObject(t, jU));
                    if (i3 > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i, i3);
                        }
                        iV = CodedOutputStream.V(iT);
                        iX = CodedOutputStream.X(i3);
                        iL = iV + iX + i3;
                        i6 += iL;
                    }
                    break;
                case 37:
                    i3 = y0.n((List) unsafe.getObject(t, jU));
                    if (i3 > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i, i3);
                        }
                        iV = CodedOutputStream.V(iT);
                        iX = CodedOutputStream.X(i3);
                        iL = iV + iX + i3;
                        i6 += iL;
                    }
                    break;
                case 38:
                    i3 = y0.y((List) unsafe.getObject(t, jU));
                    if (i3 > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i, i3);
                        }
                        iV = CodedOutputStream.V(iT);
                        iX = CodedOutputStream.X(i3);
                        iL = iV + iX + i3;
                        i6 += iL;
                    }
                    break;
                case 39:
                    i3 = y0.l((List) unsafe.getObject(t, jU));
                    if (i3 > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i, i3);
                        }
                        iV = CodedOutputStream.V(iT);
                        iX = CodedOutputStream.X(i3);
                        iL = iV + iX + i3;
                        i6 += iL;
                    }
                    break;
                case 40:
                    i3 = y0.i((List) unsafe.getObject(t, jU));
                    if (i3 > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i, i3);
                        }
                        iV = CodedOutputStream.V(iT);
                        iX = CodedOutputStream.X(i3);
                        iL = iV + iX + i3;
                        i6 += iL;
                    }
                    break;
                case 41:
                    i3 = y0.g((List) unsafe.getObject(t, jU));
                    if (i3 > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i, i3);
                        }
                        iV = CodedOutputStream.V(iT);
                        iX = CodedOutputStream.X(i3);
                        iL = iV + iX + i3;
                        i6 += iL;
                    }
                    break;
                case 42:
                    i3 = y0.b((List) unsafe.getObject(t, jU));
                    if (i3 > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i, i3);
                        }
                        iV = CodedOutputStream.V(iT);
                        iX = CodedOutputStream.X(i3);
                        iL = iV + iX + i3;
                        i6 += iL;
                    }
                    break;
                case 43:
                    i3 = y0.w((List) unsafe.getObject(t, jU));
                    if (i3 > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i, i3);
                        }
                        iV = CodedOutputStream.V(iT);
                        iX = CodedOutputStream.X(i3);
                        iL = iV + iX + i3;
                        i6 += iL;
                    }
                    break;
                case 44:
                    i3 = y0.e((List) unsafe.getObject(t, jU));
                    if (i3 > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i, i3);
                        }
                        iV = CodedOutputStream.V(iT);
                        iX = CodedOutputStream.X(i3);
                        iL = iV + iX + i3;
                        i6 += iL;
                    }
                    break;
                case 45:
                    i3 = y0.g((List) unsafe.getObject(t, jU));
                    if (i3 > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i, i3);
                        }
                        iV = CodedOutputStream.V(iT);
                        iX = CodedOutputStream.X(i3);
                        iL = iV + iX + i3;
                        i6 += iL;
                    }
                    break;
                case 46:
                    i3 = y0.i((List) unsafe.getObject(t, jU));
                    if (i3 > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i, i3);
                        }
                        iV = CodedOutputStream.V(iT);
                        iX = CodedOutputStream.X(i3);
                        iL = iV + iX + i3;
                        i6 += iL;
                    }
                    break;
                case 47:
                    i3 = y0.r((List) unsafe.getObject(t, jU));
                    if (i3 > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i, i3);
                        }
                        iV = CodedOutputStream.V(iT);
                        iX = CodedOutputStream.X(i3);
                        iL = iV + iX + i3;
                        i6 += iL;
                    }
                    break;
                case 48:
                    i3 = y0.t((List) unsafe.getObject(t, jU));
                    if (i3 > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i, i3);
                        }
                        iV = CodedOutputStream.V(iT);
                        iX = CodedOutputStream.X(i3);
                        iL = iV + iX + i3;
                        i6 += iL;
                    }
                    break;
                case 49:
                    iE = y0.j(iT, (List) unsafe.getObject(t, jU), u(i5));
                    i6 += iE;
                    break;
                case 50:
                    iE = this.q.g(iT, unsafe.getObject(t, jU), t(i5));
                    i6 += iE;
                    break;
                case 51:
                    if (H(t, iT, i5)) {
                        iE = CodedOutputStream.j(iT, 0.0d);
                        i6 += iE;
                    }
                    break;
                case 52:
                    if (H(t, iT, i5)) {
                        iE = CodedOutputStream.r(iT, 0.0f);
                        i6 += iE;
                    }
                    break;
                case 53:
                    if (H(t, iT, i5)) {
                        iE = CodedOutputStream.y(iT, Z(t, jU));
                        i6 += iE;
                    }
                    break;
                case 54:
                    if (H(t, iT, i5)) {
                        iE = CodedOutputStream.Y(iT, Z(t, jU));
                        i6 += iE;
                    }
                    break;
                case 55:
                    if (H(t, iT, i5)) {
                        iE = CodedOutputStream.w(iT, Y(t, jU));
                        i6 += iE;
                    }
                    break;
                case 56:
                    if (H(t, iT, i5)) {
                        iE = CodedOutputStream.p(iT, 0L);
                        i6 += iE;
                    }
                    break;
                case 57:
                    if (H(t, iT, i5)) {
                        iL = CodedOutputStream.n(iT, 0);
                        i6 += iL;
                    }
                    break;
                case 58:
                    if (H(t, iT, i5)) {
                        iE = CodedOutputStream.e(iT, true);
                        i6 += iE;
                    }
                    break;
                case 59:
                    if (H(t, iT, i5)) {
                        Object object2 = unsafe.getObject(t, jU);
                        iE = object2 instanceof ByteString ? CodedOutputStream.h(iT, (ByteString) object2) : CodedOutputStream.T(iT, (String) object2);
                        i6 += iE;
                    }
                    break;
                case 60:
                    if (H(t, iT, i5)) {
                        iE = y0.o(iT, unsafe.getObject(t, jU), u(i5));
                        i6 += iE;
                    }
                    break;
                case 61:
                    if (H(t, iT, i5)) {
                        iE = CodedOutputStream.h(iT, (ByteString) unsafe.getObject(t, jU));
                        i6 += iE;
                    }
                    break;
                case 62:
                    if (H(t, iT, i5)) {
                        iE = CodedOutputStream.W(iT, Y(t, jU));
                        i6 += iE;
                    }
                    break;
                case 63:
                    if (H(t, iT, i5)) {
                        iE = CodedOutputStream.l(iT, Y(t, jU));
                        i6 += iE;
                    }
                    break;
                case 64:
                    if (H(t, iT, i5)) {
                        iL = CodedOutputStream.L(iT, 0);
                        i6 += iL;
                    }
                    break;
                case 65:
                    if (H(t, iT, i5)) {
                        iE = CodedOutputStream.N(iT, 0L);
                        i6 += iE;
                    }
                    break;
                case 66:
                    if (H(t, iT, i5)) {
                        iE = CodedOutputStream.P(iT, Y(t, jU));
                        i6 += iE;
                    }
                    break;
                case 67:
                    if (H(t, iT, i5)) {
                        iE = CodedOutputStream.R(iT, Z(t, jU));
                        i6 += iE;
                    }
                    break;
                case 68:
                    if (H(t, iT, i5)) {
                        iE = CodedOutputStream.t(iT, (k0) unsafe.getObject(t, jU), u(i5));
                        i6 += iE;
                    }
                    break;
            }
            i5 += 3;
            i4 = i10;
        }
        int iY = i6 + y(this.o, t);
        return this.f ? iY + this.p.c(t).l() : iY;
    }

    private <K, V> void w0(Writer writer, int i, Object obj, int i2) throws IOException {
        if (obj != null) {
            writer.G(i, this.q.b(t(i2)), this.q.e(obj));
        }
    }

    private int x(T t) {
        int iJ;
        int i;
        int iV;
        int iX;
        Unsafe unsafe = s;
        int i2 = 0;
        for (int i3 = 0; i3 < this.f11738a.length; i3 += 3) {
            int iS0 = s0(i3);
            int iR0 = r0(iS0);
            int iT = T(i3);
            long jU = U(iS0);
            int i4 = (iR0 < FieldType.DOUBLE_LIST_PACKED.id() || iR0 > FieldType.SINT64_LIST_PACKED.id()) ? 0 : this.f11738a[i3 + 2] & 1048575;
            switch (iR0) {
                case 0:
                    if (B(t, i3)) {
                        iJ = CodedOutputStream.j(iT, 0.0d);
                        i2 += iJ;
                    }
                    break;
                case 1:
                    if (B(t, i3)) {
                        iJ = CodedOutputStream.r(iT, 0.0f);
                        i2 += iJ;
                    }
                    break;
                case 2:
                    if (B(t, i3)) {
                        iJ = CodedOutputStream.y(iT, f1.C(t, jU));
                        i2 += iJ;
                    }
                    break;
                case 3:
                    if (B(t, i3)) {
                        iJ = CodedOutputStream.Y(iT, f1.C(t, jU));
                        i2 += iJ;
                    }
                    break;
                case 4:
                    if (B(t, i3)) {
                        iJ = CodedOutputStream.w(iT, f1.A(t, jU));
                        i2 += iJ;
                    }
                    break;
                case 5:
                    if (B(t, i3)) {
                        iJ = CodedOutputStream.p(iT, 0L);
                        i2 += iJ;
                    }
                    break;
                case 6:
                    if (B(t, i3)) {
                        iJ = CodedOutputStream.n(iT, 0);
                        i2 += iJ;
                    }
                    break;
                case 7:
                    if (B(t, i3)) {
                        iJ = CodedOutputStream.e(iT, true);
                        i2 += iJ;
                    }
                    break;
                case 8:
                    if (B(t, i3)) {
                        Object objE = f1.E(t, jU);
                        iJ = objE instanceof ByteString ? CodedOutputStream.h(iT, (ByteString) objE) : CodedOutputStream.T(iT, (String) objE);
                        i2 += iJ;
                    }
                    break;
                case 9:
                    if (B(t, i3)) {
                        iJ = y0.o(iT, f1.E(t, jU), u(i3));
                        i2 += iJ;
                    }
                    break;
                case 10:
                    if (B(t, i3)) {
                        iJ = CodedOutputStream.h(iT, (ByteString) f1.E(t, jU));
                        i2 += iJ;
                    }
                    break;
                case 11:
                    if (B(t, i3)) {
                        iJ = CodedOutputStream.W(iT, f1.A(t, jU));
                        i2 += iJ;
                    }
                    break;
                case 12:
                    if (B(t, i3)) {
                        iJ = CodedOutputStream.l(iT, f1.A(t, jU));
                        i2 += iJ;
                    }
                    break;
                case 13:
                    if (B(t, i3)) {
                        iJ = CodedOutputStream.L(iT, 0);
                        i2 += iJ;
                    }
                    break;
                case 14:
                    if (B(t, i3)) {
                        iJ = CodedOutputStream.N(iT, 0L);
                        i2 += iJ;
                    }
                    break;
                case 15:
                    if (B(t, i3)) {
                        iJ = CodedOutputStream.P(iT, f1.A(t, jU));
                        i2 += iJ;
                    }
                    break;
                case 16:
                    if (B(t, i3)) {
                        iJ = CodedOutputStream.R(iT, f1.C(t, jU));
                        i2 += iJ;
                    }
                    break;
                case 17:
                    if (B(t, i3)) {
                        iJ = CodedOutputStream.t(iT, (k0) f1.E(t, jU), u(i3));
                        i2 += iJ;
                    }
                    break;
                case 18:
                    iJ = y0.h(iT, J(t, jU), false);
                    i2 += iJ;
                    break;
                case 19:
                    iJ = y0.f(iT, J(t, jU), false);
                    i2 += iJ;
                    break;
                case 20:
                    iJ = y0.m(iT, J(t, jU), false);
                    i2 += iJ;
                    break;
                case 21:
                    iJ = y0.x(iT, J(t, jU), false);
                    i2 += iJ;
                    break;
                case 22:
                    iJ = y0.k(iT, J(t, jU), false);
                    i2 += iJ;
                    break;
                case 23:
                    iJ = y0.h(iT, J(t, jU), false);
                    i2 += iJ;
                    break;
                case 24:
                    iJ = y0.f(iT, J(t, jU), false);
                    i2 += iJ;
                    break;
                case 25:
                    iJ = y0.a(iT, J(t, jU), false);
                    i2 += iJ;
                    break;
                case 26:
                    iJ = y0.u(iT, J(t, jU));
                    i2 += iJ;
                    break;
                case 27:
                    iJ = y0.p(iT, J(t, jU), u(i3));
                    i2 += iJ;
                    break;
                case 28:
                    iJ = y0.c(iT, J(t, jU));
                    i2 += iJ;
                    break;
                case 29:
                    iJ = y0.v(iT, J(t, jU), false);
                    i2 += iJ;
                    break;
                case 30:
                    iJ = y0.d(iT, J(t, jU), false);
                    i2 += iJ;
                    break;
                case 31:
                    iJ = y0.f(iT, J(t, jU), false);
                    i2 += iJ;
                    break;
                case 32:
                    iJ = y0.h(iT, J(t, jU), false);
                    i2 += iJ;
                    break;
                case 33:
                    iJ = y0.q(iT, J(t, jU), false);
                    i2 += iJ;
                    break;
                case 34:
                    iJ = y0.s(iT, J(t, jU), false);
                    i2 += iJ;
                    break;
                case 35:
                    i = y0.i((List) unsafe.getObject(t, jU));
                    if (i > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i4, i);
                        }
                        iV = CodedOutputStream.V(iT);
                        iX = CodedOutputStream.X(i);
                        iJ = iV + iX + i;
                        i2 += iJ;
                    }
                    break;
                case 36:
                    i = y0.g((List) unsafe.getObject(t, jU));
                    if (i > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i4, i);
                        }
                        iV = CodedOutputStream.V(iT);
                        iX = CodedOutputStream.X(i);
                        iJ = iV + iX + i;
                        i2 += iJ;
                    }
                    break;
                case 37:
                    i = y0.n((List) unsafe.getObject(t, jU));
                    if (i > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i4, i);
                        }
                        iV = CodedOutputStream.V(iT);
                        iX = CodedOutputStream.X(i);
                        iJ = iV + iX + i;
                        i2 += iJ;
                    }
                    break;
                case 38:
                    i = y0.y((List) unsafe.getObject(t, jU));
                    if (i > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i4, i);
                        }
                        iV = CodedOutputStream.V(iT);
                        iX = CodedOutputStream.X(i);
                        iJ = iV + iX + i;
                        i2 += iJ;
                    }
                    break;
                case 39:
                    i = y0.l((List) unsafe.getObject(t, jU));
                    if (i > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i4, i);
                        }
                        iV = CodedOutputStream.V(iT);
                        iX = CodedOutputStream.X(i);
                        iJ = iV + iX + i;
                        i2 += iJ;
                    }
                    break;
                case 40:
                    i = y0.i((List) unsafe.getObject(t, jU));
                    if (i > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i4, i);
                        }
                        iV = CodedOutputStream.V(iT);
                        iX = CodedOutputStream.X(i);
                        iJ = iV + iX + i;
                        i2 += iJ;
                    }
                    break;
                case 41:
                    i = y0.g((List) unsafe.getObject(t, jU));
                    if (i > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i4, i);
                        }
                        iV = CodedOutputStream.V(iT);
                        iX = CodedOutputStream.X(i);
                        iJ = iV + iX + i;
                        i2 += iJ;
                    }
                    break;
                case 42:
                    i = y0.b((List) unsafe.getObject(t, jU));
                    if (i > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i4, i);
                        }
                        iV = CodedOutputStream.V(iT);
                        iX = CodedOutputStream.X(i);
                        iJ = iV + iX + i;
                        i2 += iJ;
                    }
                    break;
                case 43:
                    i = y0.w((List) unsafe.getObject(t, jU));
                    if (i > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i4, i);
                        }
                        iV = CodedOutputStream.V(iT);
                        iX = CodedOutputStream.X(i);
                        iJ = iV + iX + i;
                        i2 += iJ;
                    }
                    break;
                case 44:
                    i = y0.e((List) unsafe.getObject(t, jU));
                    if (i > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i4, i);
                        }
                        iV = CodedOutputStream.V(iT);
                        iX = CodedOutputStream.X(i);
                        iJ = iV + iX + i;
                        i2 += iJ;
                    }
                    break;
                case 45:
                    i = y0.g((List) unsafe.getObject(t, jU));
                    if (i > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i4, i);
                        }
                        iV = CodedOutputStream.V(iT);
                        iX = CodedOutputStream.X(i);
                        iJ = iV + iX + i;
                        i2 += iJ;
                    }
                    break;
                case 46:
                    i = y0.i((List) unsafe.getObject(t, jU));
                    if (i > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i4, i);
                        }
                        iV = CodedOutputStream.V(iT);
                        iX = CodedOutputStream.X(i);
                        iJ = iV + iX + i;
                        i2 += iJ;
                    }
                    break;
                case 47:
                    i = y0.r((List) unsafe.getObject(t, jU));
                    if (i > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i4, i);
                        }
                        iV = CodedOutputStream.V(iT);
                        iX = CodedOutputStream.X(i);
                        iJ = iV + iX + i;
                        i2 += iJ;
                    }
                    break;
                case 48:
                    i = y0.t((List) unsafe.getObject(t, jU));
                    if (i > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i4, i);
                        }
                        iV = CodedOutputStream.V(iT);
                        iX = CodedOutputStream.X(i);
                        iJ = iV + iX + i;
                        i2 += iJ;
                    }
                    break;
                case 49:
                    iJ = y0.j(iT, J(t, jU), u(i3));
                    i2 += iJ;
                    break;
                case 50:
                    iJ = this.q.g(iT, f1.E(t, jU), t(i3));
                    i2 += iJ;
                    break;
                case 51:
                    if (H(t, iT, i3)) {
                        iJ = CodedOutputStream.j(iT, 0.0d);
                        i2 += iJ;
                    }
                    break;
                case 52:
                    if (H(t, iT, i3)) {
                        iJ = CodedOutputStream.r(iT, 0.0f);
                        i2 += iJ;
                    }
                    break;
                case 53:
                    if (H(t, iT, i3)) {
                        iJ = CodedOutputStream.y(iT, Z(t, jU));
                        i2 += iJ;
                    }
                    break;
                case 54:
                    if (H(t, iT, i3)) {
                        iJ = CodedOutputStream.Y(iT, Z(t, jU));
                        i2 += iJ;
                    }
                    break;
                case 55:
                    if (H(t, iT, i3)) {
                        iJ = CodedOutputStream.w(iT, Y(t, jU));
                        i2 += iJ;
                    }
                    break;
                case 56:
                    if (H(t, iT, i3)) {
                        iJ = CodedOutputStream.p(iT, 0L);
                        i2 += iJ;
                    }
                    break;
                case 57:
                    if (H(t, iT, i3)) {
                        iJ = CodedOutputStream.n(iT, 0);
                        i2 += iJ;
                    }
                    break;
                case 58:
                    if (H(t, iT, i3)) {
                        iJ = CodedOutputStream.e(iT, true);
                        i2 += iJ;
                    }
                    break;
                case 59:
                    if (H(t, iT, i3)) {
                        Object objE2 = f1.E(t, jU);
                        iJ = objE2 instanceof ByteString ? CodedOutputStream.h(iT, (ByteString) objE2) : CodedOutputStream.T(iT, (String) objE2);
                        i2 += iJ;
                    }
                    break;
                case 60:
                    if (H(t, iT, i3)) {
                        iJ = y0.o(iT, f1.E(t, jU), u(i3));
                        i2 += iJ;
                    }
                    break;
                case 61:
                    if (H(t, iT, i3)) {
                        iJ = CodedOutputStream.h(iT, (ByteString) f1.E(t, jU));
                        i2 += iJ;
                    }
                    break;
                case 62:
                    if (H(t, iT, i3)) {
                        iJ = CodedOutputStream.W(iT, Y(t, jU));
                        i2 += iJ;
                    }
                    break;
                case 63:
                    if (H(t, iT, i3)) {
                        iJ = CodedOutputStream.l(iT, Y(t, jU));
                        i2 += iJ;
                    }
                    break;
                case 64:
                    if (H(t, iT, i3)) {
                        iJ = CodedOutputStream.L(iT, 0);
                        i2 += iJ;
                    }
                    break;
                case 65:
                    if (H(t, iT, i3)) {
                        iJ = CodedOutputStream.N(iT, 0L);
                        i2 += iJ;
                    }
                    break;
                case 66:
                    if (H(t, iT, i3)) {
                        iJ = CodedOutputStream.P(iT, Y(t, jU));
                        i2 += iJ;
                    }
                    break;
                case 67:
                    if (H(t, iT, i3)) {
                        iJ = CodedOutputStream.R(iT, Z(t, jU));
                        i2 += iJ;
                    }
                    break;
                case 68:
                    if (H(t, iT, i3)) {
                        iJ = CodedOutputStream.t(iT, (k0) f1.E(t, jU), u(i3));
                        i2 += iJ;
                    }
                    break;
            }
        }
        return i2 + y(this.o, t);
    }

    private void x0(int i, Object obj, Writer writer) throws IOException {
        if (obj instanceof String) {
            writer.f(i, (String) obj);
        } else {
            writer.j(i, (ByteString) obj);
        }
    }

    private <UT, UB> int y(c1<UT, UB> c1Var, T t) {
        return c1Var.h(c1Var.g(t));
    }

    private <UT, UB> void y0(c1<UT, UB> c1Var, T t, Writer writer) throws IOException {
        c1Var.t(c1Var.g(t), writer);
    }

    private static <T> int z(T t, long j) {
        return f1.A(t, j);
    }

    @Override // com.google.protobuf.w0
    public void a(T t, T t2) {
        t2.getClass();
        for (int i = 0; i < this.f11738a.length; i += 3) {
            P(t, t2, i);
        }
        y0.G(this.o, t, t2);
        if (this.f) {
            y0.E(this.p, t, t2);
        }
    }

    @Override // com.google.protobuf.w0
    public void b(T t, Writer writer) throws IOException {
        if (writer.y() == Writer.FieldOrder.DESCENDING) {
            v0(t, writer);
        } else if (this.h) {
            u0(t, writer);
        } else {
            t0(t, writer);
        }
    }

    @Override // com.google.protobuf.w0
    public void c(T t) {
        int i;
        int i2 = this.k;
        while (true) {
            i = this.l;
            if (i2 >= i) {
                break;
            }
            long jU = U(s0(this.j[i2]));
            Object objE = f1.E(t, jU);
            if (objE != null) {
                f1.T(t, jU, this.q.f(objE));
            }
            i2++;
        }
        int length = this.j.length;
        while (i < length) {
            this.n.c(t, this.j[i]);
            i++;
        }
        this.o.j(t);
        if (this.f) {
            this.p.f(t);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:119:0x0345, code lost:
    
        if (r0 != r11) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0347, code lost:
    
        r15 = r29;
        r14 = r30;
        r12 = r31;
        r13 = r33;
        r11 = r34;
        r9 = r35;
        r1 = r17;
        r3 = r18;
        r7 = r19;
        r2 = r20;
        r6 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x038e, code lost:
    
        if (r0 != r15) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x03b1, code lost:
    
        if (r0 != r15) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x03b4, code lost:
    
        r2 = r0;
        r8 = r18;
        r0 = r34;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:25:0x008a. Please report as an issue. */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    int c0(T r30, byte[] r31, int r32, int r33, int r34, com.google.protobuf.e.b r35) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1152
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.m0.c0(java.lang.Object, byte[], int, int, int, com.google.protobuf.e$b):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0078  */
    @Override // com.google.protobuf.w0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean d(T r13) {
        /*
            r12 = this;
            r0 = -1
            r1 = 0
            r2 = 0
            r3 = 0
        L4:
            int r4 = r12.k
            r5 = 1
            if (r2 >= r4) goto L94
            int[] r4 = r12.j
            r4 = r4[r2]
            int r6 = r12.T(r4)
            int r7 = r12.s0(r4)
            boolean r8 = r12.h
            if (r8 != 0) goto L31
            int[] r8 = r12.f11738a
            int r9 = r4 + 2
            r8 = r8[r9]
            r9 = 1048575(0xfffff, float:1.469367E-39)
            r9 = r9 & r8
            int r8 = r8 >>> 20
            int r5 = r5 << r8
            if (r9 == r0) goto L32
            sun.misc.Unsafe r0 = com.google.protobuf.m0.s
            long r10 = (long) r9
            int r3 = r0.getInt(r13, r10)
            r0 = r9
            goto L32
        L31:
            r5 = 0
        L32:
            boolean r8 = I(r7)
            if (r8 == 0) goto L3f
            boolean r8 = r12.C(r13, r4, r3, r5)
            if (r8 != 0) goto L3f
            return r1
        L3f:
            int r8 = r0(r7)
            r9 = 9
            if (r8 == r9) goto L7f
            r9 = 17
            if (r8 == r9) goto L7f
            r5 = 27
            if (r8 == r5) goto L78
            r5 = 60
            if (r8 == r5) goto L67
            r5 = 68
            if (r8 == r5) goto L67
            r5 = 49
            if (r8 == r5) goto L78
            r5 = 50
            if (r8 == r5) goto L60
            goto L90
        L60:
            boolean r4 = r12.F(r13, r7, r4)
            if (r4 != 0) goto L90
            return r1
        L67:
            boolean r5 = r12.H(r13, r6, r4)
            if (r5 == 0) goto L90
            com.google.protobuf.w0 r4 = r12.u(r4)
            boolean r4 = D(r13, r7, r4)
            if (r4 != 0) goto L90
            return r1
        L78:
            boolean r4 = r12.E(r13, r7, r4)
            if (r4 != 0) goto L90
            return r1
        L7f:
            boolean r5 = r12.C(r13, r4, r3, r5)
            if (r5 == 0) goto L90
            com.google.protobuf.w0 r4 = r12.u(r4)
            boolean r4 = D(r13, r7, r4)
            if (r4 != 0) goto L90
            return r1
        L90:
            int r2 = r2 + 1
            goto L4
        L94:
            boolean r0 = r12.f
            if (r0 == 0) goto La5
            com.google.protobuf.p<?> r0 = r12.p
            com.google.protobuf.t r13 = r0.c(r13)
            boolean r13 = r13.p()
            if (r13 != 0) goto La5
            return r1
        La5:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.m0.d(java.lang.Object):boolean");
    }

    @Override // com.google.protobuf.w0
    public int e(T t) {
        return this.h ? x(t) : w(t);
    }

    @Override // com.google.protobuf.w0
    public int f(T t) {
        int i;
        int iF;
        int length = this.f11738a.length;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3 += 3) {
            int iS0 = s0(i3);
            int iT = T(i3);
            long jU = U(iS0);
            int iHashCode = 37;
            switch (r0(iS0)) {
                case 0:
                    i = i2 * 53;
                    iF = x.f(Double.doubleToLongBits(f1.y(t, jU)));
                    i2 = i + iF;
                    break;
                case 1:
                    i = i2 * 53;
                    iF = Float.floatToIntBits(f1.z(t, jU));
                    i2 = i + iF;
                    break;
                case 2:
                    i = i2 * 53;
                    iF = x.f(f1.C(t, jU));
                    i2 = i + iF;
                    break;
                case 3:
                    i = i2 * 53;
                    iF = x.f(f1.C(t, jU));
                    i2 = i + iF;
                    break;
                case 4:
                    i = i2 * 53;
                    iF = f1.A(t, jU);
                    i2 = i + iF;
                    break;
                case 5:
                    i = i2 * 53;
                    iF = x.f(f1.C(t, jU));
                    i2 = i + iF;
                    break;
                case 6:
                    i = i2 * 53;
                    iF = f1.A(t, jU);
                    i2 = i + iF;
                    break;
                case 7:
                    i = i2 * 53;
                    iF = x.c(f1.r(t, jU));
                    i2 = i + iF;
                    break;
                case 8:
                    i = i2 * 53;
                    iF = ((String) f1.E(t, jU)).hashCode();
                    i2 = i + iF;
                    break;
                case 9:
                    Object objE = f1.E(t, jU);
                    if (objE != null) {
                        iHashCode = objE.hashCode();
                    }
                    i2 = (i2 * 53) + iHashCode;
                    break;
                case 10:
                    i = i2 * 53;
                    iF = f1.E(t, jU).hashCode();
                    i2 = i + iF;
                    break;
                case 11:
                    i = i2 * 53;
                    iF = f1.A(t, jU);
                    i2 = i + iF;
                    break;
                case 12:
                    i = i2 * 53;
                    iF = f1.A(t, jU);
                    i2 = i + iF;
                    break;
                case 13:
                    i = i2 * 53;
                    iF = f1.A(t, jU);
                    i2 = i + iF;
                    break;
                case 14:
                    i = i2 * 53;
                    iF = x.f(f1.C(t, jU));
                    i2 = i + iF;
                    break;
                case 15:
                    i = i2 * 53;
                    iF = f1.A(t, jU);
                    i2 = i + iF;
                    break;
                case 16:
                    i = i2 * 53;
                    iF = x.f(f1.C(t, jU));
                    i2 = i + iF;
                    break;
                case 17:
                    Object objE2 = f1.E(t, jU);
                    if (objE2 != null) {
                        iHashCode = objE2.hashCode();
                    }
                    i2 = (i2 * 53) + iHashCode;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i = i2 * 53;
                    iF = f1.E(t, jU).hashCode();
                    i2 = i + iF;
                    break;
                case 50:
                    i = i2 * 53;
                    iF = f1.E(t, jU).hashCode();
                    i2 = i + iF;
                    break;
                case 51:
                    if (H(t, iT, i3)) {
                        i = i2 * 53;
                        iF = x.f(Double.doubleToLongBits(W(t, jU)));
                        i2 = i + iF;
                    }
                    break;
                case 52:
                    if (H(t, iT, i3)) {
                        i = i2 * 53;
                        iF = Float.floatToIntBits(X(t, jU));
                        i2 = i + iF;
                    }
                    break;
                case 53:
                    if (H(t, iT, i3)) {
                        i = i2 * 53;
                        iF = x.f(Z(t, jU));
                        i2 = i + iF;
                    }
                    break;
                case 54:
                    if (H(t, iT, i3)) {
                        i = i2 * 53;
                        iF = x.f(Z(t, jU));
                        i2 = i + iF;
                    }
                    break;
                case 55:
                    if (H(t, iT, i3)) {
                        i = i2 * 53;
                        iF = Y(t, jU);
                        i2 = i + iF;
                    }
                    break;
                case 56:
                    if (H(t, iT, i3)) {
                        i = i2 * 53;
                        iF = x.f(Z(t, jU));
                        i2 = i + iF;
                    }
                    break;
                case 57:
                    if (H(t, iT, i3)) {
                        i = i2 * 53;
                        iF = Y(t, jU);
                        i2 = i + iF;
                    }
                    break;
                case 58:
                    if (H(t, iT, i3)) {
                        i = i2 * 53;
                        iF = x.c(V(t, jU));
                        i2 = i + iF;
                    }
                    break;
                case 59:
                    if (H(t, iT, i3)) {
                        i = i2 * 53;
                        iF = ((String) f1.E(t, jU)).hashCode();
                        i2 = i + iF;
                    }
                    break;
                case 60:
                    if (H(t, iT, i3)) {
                        i = i2 * 53;
                        iF = f1.E(t, jU).hashCode();
                        i2 = i + iF;
                    }
                    break;
                case 61:
                    if (H(t, iT, i3)) {
                        i = i2 * 53;
                        iF = f1.E(t, jU).hashCode();
                        i2 = i + iF;
                    }
                    break;
                case 62:
                    if (H(t, iT, i3)) {
                        i = i2 * 53;
                        iF = Y(t, jU);
                        i2 = i + iF;
                    }
                    break;
                case 63:
                    if (H(t, iT, i3)) {
                        i = i2 * 53;
                        iF = Y(t, jU);
                        i2 = i + iF;
                    }
                    break;
                case 64:
                    if (H(t, iT, i3)) {
                        i = i2 * 53;
                        iF = Y(t, jU);
                        i2 = i + iF;
                    }
                    break;
                case 65:
                    if (H(t, iT, i3)) {
                        i = i2 * 53;
                        iF = x.f(Z(t, jU));
                        i2 = i + iF;
                    }
                    break;
                case 66:
                    if (H(t, iT, i3)) {
                        i = i2 * 53;
                        iF = Y(t, jU);
                        i2 = i + iF;
                    }
                    break;
                case 67:
                    if (H(t, iT, i3)) {
                        i = i2 * 53;
                        iF = x.f(Z(t, jU));
                        i2 = i + iF;
                    }
                    break;
                case 68:
                    if (H(t, iT, i3)) {
                        i = i2 * 53;
                        iF = f1.E(t, jU).hashCode();
                        i2 = i + iF;
                    }
                    break;
            }
        }
        int iHashCode2 = (i2 * 53) + this.o.g(t).hashCode();
        return this.f ? (iHashCode2 * 53) + this.p.c(t).hashCode() : iHashCode2;
    }

    @Override // com.google.protobuf.w0
    public void g(T t, v0 v0Var, o oVar) throws IOException {
        oVar.getClass();
        L(this.o, this.p, t, v0Var, oVar);
    }

    @Override // com.google.protobuf.w0
    public void h(T t, byte[] bArr, int i, int i2, e.b bVar) throws IOException {
        if (this.h) {
            d0(t, bArr, i, i2, bVar);
        } else {
            c0(t, bArr, i, i2, 0, bVar);
        }
    }

    @Override // com.google.protobuf.w0
    public boolean i(T t, T t2) {
        int length = this.f11738a.length;
        for (int i = 0; i < length; i += 3) {
            if (!o(t, t2, i)) {
                return false;
            }
        }
        if (!this.o.g(t).equals(this.o.g(t2))) {
            return false;
        }
        if (this.f) {
            return this.p.c(t).equals(this.p.c(t2));
        }
        return true;
    }

    @Override // com.google.protobuf.w0
    public T newInstance() {
        return (T) this.m.a(this.e);
    }
}
