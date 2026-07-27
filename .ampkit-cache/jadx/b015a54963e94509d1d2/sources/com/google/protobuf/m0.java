package com.google.protobuf;

import com.google.protobuf.ByteString;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.WireFormat;
import com.google.protobuf.Writer;
import com.google.protobuf.e;
import com.google.protobuf.e0;
import com.google.protobuf.t;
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
    */
    private <UT, UB, ET extends t.b<ET>> void L(c1<UT, UB> c1Var, p<ET> pVar, T t, v0 v0Var, o oVar) throws IOException {
        Object objP = null;
        Object objD = null;
        while (true) {
            try {
                int iF = v0Var.F();
                int iF0 = f0(iF);
                if (iF0 >= 0) {
                    int iS0 = s0(iF0);
                    try {
                        switch (r0(iS0)) {
                            case 0:
                                f1.P(t, U(iS0), v0Var.readDouble());
                                n0(t, iF0);
                                break;
                            case 1:
                                f1.Q(t, U(iS0), v0Var.readFloat());
                                n0(t, iF0);
                                break;
                            case 2:
                                f1.S(t, U(iS0), v0Var.N());
                                n0(t, iF0);
                                break;
                            case 3:
                                f1.S(t, U(iS0), v0Var.v());
                                n0(t, iF0);
                                break;
                            case 4:
                                f1.R(t, U(iS0), v0Var.s());
                                n0(t, iF0);
                                break;
                            case 5:
                                f1.S(t, U(iS0), v0Var.a());
                                n0(t, iF0);
                                break;
                            case 6:
                                f1.R(t, U(iS0), v0Var.y());
                                n0(t, iF0);
                                break;
                            case 7:
                                f1.J(t, U(iS0), v0Var.e());
                                n0(t, iF0);
                                break;
                            case 8:
                                k0(t, iS0, v0Var);
                                n0(t, iF0);
                                break;
                            case 9:
                                if (B(t, iF0)) {
                                    f1.T(t, U(iS0), x.h(f1.E(t, U(iS0)), v0Var.H(u(iF0), oVar)));
                                } else {
                                    f1.T(t, U(iS0), v0Var.H(u(iF0), oVar));
                                    n0(t, iF0);
                                }
                                break;
                            case 10:
                                f1.T(t, U(iS0), v0Var.r());
                                n0(t, iF0);
                                break;
                            case 11:
                                f1.R(t, U(iS0), v0Var.i());
                                n0(t, iF0);
                                break;
                            case 12:
                                int iL = v0Var.l();
                                x.e eVarS = s(iF0);
                                if (eVarS == null || eVarS.a(iL)) {
                                    f1.R(t, U(iS0), iL);
                                    n0(t, iF0);
                                } else {
                                    objP = y0.L(iF, iL, objP, c1Var);
                                }
                                break;
                            case 13:
                                f1.R(t, U(iS0), v0Var.K());
                                n0(t, iF0);
                                break;
                            case 14:
                                f1.S(t, U(iS0), v0Var.g());
                                n0(t, iF0);
                                break;
                            case 15:
                                f1.R(t, U(iS0), v0Var.m());
                                n0(t, iF0);
                                break;
                            case 16:
                                f1.S(t, U(iS0), v0Var.D());
                                n0(t, iF0);
                                break;
                            case 17:
                                if (B(t, iF0)) {
                                    f1.T(t, U(iS0), x.h(f1.E(t, U(iS0)), v0Var.z(u(iF0), oVar)));
                                } else {
                                    f1.T(t, U(iS0), v0Var.z(u(iF0), oVar));
                                    n0(t, iF0);
                                }
                                break;
                            case 18:
                                v0Var.M(this.n.e(t, U(iS0)));
                                break;
                            case 19:
                                v0Var.I(this.n.e(t, U(iS0)));
                                break;
                            case 20:
                                v0Var.j(this.n.e(t, U(iS0)));
                                break;
                            case 21:
                                v0Var.h(this.n.e(t, U(iS0)));
                                break;
                            case 22:
                                v0Var.B(this.n.e(t, U(iS0)));
                                break;
                            case 23:
                                v0Var.t(this.n.e(t, U(iS0)));
                                break;
                            case 24:
                                v0Var.C(this.n.e(t, U(iS0)));
                                break;
                            case 25:
                                v0Var.n(this.n.e(t, U(iS0)));
                                break;
                            case 26:
                                l0(t, iS0, v0Var);
                                break;
                            case 27:
                                j0(t, iS0, v0Var, u(iF0), oVar);
                                break;
                            case 28:
                                v0Var.L(this.n.e(t, U(iS0)));
                                break;
                            case 29:
                                v0Var.w(this.n.e(t, U(iS0)));
                                break;
                            case 30:
                                List<Integer> listE = this.n.e(t, U(iS0));
                                v0Var.k(listE);
                                objP = y0.A(iF, listE, s(iF0), objP, c1Var);
                                break;
                            case 31:
                                v0Var.b(this.n.e(t, U(iS0)));
                                break;
                            case 32:
                                v0Var.A(this.n.e(t, U(iS0)));
                                break;
                            case 33:
                                v0Var.u(this.n.e(t, U(iS0)));
                                break;
                            case 34:
                                v0Var.c(this.n.e(t, U(iS0)));
                                break;
                            case 35:
                                v0Var.M(this.n.e(t, U(iS0)));
                                break;
                            case 36:
                                v0Var.I(this.n.e(t, U(iS0)));
                                break;
                            case 37:
                                v0Var.j(this.n.e(t, U(iS0)));
                                break;
                            case 38:
                                v0Var.h(this.n.e(t, U(iS0)));
                                break;
                            case 39:
                                v0Var.B(this.n.e(t, U(iS0)));
                                break;
                            case 40:
                                v0Var.t(this.n.e(t, U(iS0)));
                                break;
                            case 41:
                                v0Var.C(this.n.e(t, U(iS0)));
                                break;
                            case 42:
                                v0Var.n(this.n.e(t, U(iS0)));
                                break;
                            case 43:
                                v0Var.w(this.n.e(t, U(iS0)));
                                break;
                            case 44:
                                List<Integer> listE2 = this.n.e(t, U(iS0));
                                v0Var.k(listE2);
                                objP = y0.A(iF, listE2, s(iF0), objP, c1Var);
                                break;
                            case 45:
                                v0Var.b(this.n.e(t, U(iS0)));
                                break;
                            case 46:
                                v0Var.A(this.n.e(t, U(iS0)));
                                break;
                            case 47:
                                v0Var.u(this.n.e(t, U(iS0)));
                                break;
                            case 48:
                                v0Var.c(this.n.e(t, U(iS0)));
                                break;
                            case 49:
                                i0(t, U(iS0), v0Var, u(iF0), oVar);
                                break;
                            case 50:
                                M(t, iF0, t(iF0), oVar, v0Var);
                                break;
                            case 51:
                                f1.T(t, U(iS0), Double.valueOf(v0Var.readDouble()));
                                o0(t, iF, iF0);
                                break;
                            case 52:
                                f1.T(t, U(iS0), Float.valueOf(v0Var.readFloat()));
                                o0(t, iF, iF0);
                                break;
                            case 53:
                                f1.T(t, U(iS0), Long.valueOf(v0Var.N()));
                                o0(t, iF, iF0);
                                break;
                            case 54:
                                f1.T(t, U(iS0), Long.valueOf(v0Var.v()));
                                o0(t, iF, iF0);
                                break;
                            case 55:
                                f1.T(t, U(iS0), Integer.valueOf(v0Var.s()));
                                o0(t, iF, iF0);
                                break;
                            case 56:
                                f1.T(t, U(iS0), Long.valueOf(v0Var.a()));
                                o0(t, iF, iF0);
                                break;
                            case 57:
                                f1.T(t, U(iS0), Integer.valueOf(v0Var.y()));
                                o0(t, iF, iF0);
                                break;
                            case 58:
                                f1.T(t, U(iS0), Boolean.valueOf(v0Var.e()));
                                o0(t, iF, iF0);
                                break;
                            case 59:
                                k0(t, iS0, v0Var);
                                o0(t, iF, iF0);
                                break;
                            case 60:
                                if (H(t, iF, iF0)) {
                                    f1.T(t, U(iS0), x.h(f1.E(t, U(iS0)), v0Var.H(u(iF0), oVar)));
                                } else {
                                    f1.T(t, U(iS0), v0Var.H(u(iF0), oVar));
                                    n0(t, iF0);
                                }
                                o0(t, iF, iF0);
                                break;
                            case 61:
                                f1.T(t, U(iS0), v0Var.r());
                                o0(t, iF, iF0);
                                break;
                            case 62:
                                f1.T(t, U(iS0), Integer.valueOf(v0Var.i()));
                                o0(t, iF, iF0);
                                break;
                            case 63:
                                int iL2 = v0Var.l();
                                x.e eVarS2 = s(iF0);
                                if (eVarS2 == null || eVarS2.a(iL2)) {
                                    f1.T(t, U(iS0), Integer.valueOf(iL2));
                                    o0(t, iF, iF0);
                                } else {
                                    objP = y0.L(iF, iL2, objP, c1Var);
                                }
                                break;
                            case 64:
                                f1.T(t, U(iS0), Integer.valueOf(v0Var.K()));
                                o0(t, iF, iF0);
                                break;
                            case 65:
                                f1.T(t, U(iS0), Long.valueOf(v0Var.g()));
                                o0(t, iF, iF0);
                                break;
                            case 66:
                                f1.T(t, U(iS0), Integer.valueOf(v0Var.m()));
                                o0(t, iF, iF0);
                                break;
                            case 67:
                                f1.T(t, U(iS0), Long.valueOf(v0Var.D()));
                                o0(t, iF, iF0);
                                break;
                            case 68:
                                f1.T(t, U(iS0), v0Var.z(u(iF0), oVar));
                                o0(t, iF, iF0);
                                break;
                            default:
                                if (objP == null) {
                                    objP = c1Var.n();
                                }
                                if (!c1Var.m(objP, v0Var)) {
                                    for (int i = this.k; i < this.l; i++) {
                                        objP = p(t, this.j[i], objP, c1Var);
                                    }
                                    if (objP != null) {
                                        c1Var.o(t, objP);
                                        return;
                                    }
                                    return;
                                }
                                break;
                                break;
                        }
                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused) {
                        if (!c1Var.q(v0Var)) {
                            if (objP == null) {
                                objP = c1Var.f(t);
                            }
                            if (!c1Var.m(objP, v0Var)) {
                                for (int i2 = this.k; i2 < this.l; i2++) {
                                    objP = p(t, this.j[i2], objP, c1Var);
                                }
                                if (objP != null) {
                                    c1Var.o(t, objP);
                                    return;
                                }
                                return;
                            }
                        } else if (!v0Var.J()) {
                            for (int i3 = this.k; i3 < this.l; i3++) {
                                objP = p(t, this.j[i3], objP, c1Var);
                            }
                            if (objP != null) {
                                c1Var.o(t, objP);
                                return;
                            }
                            return;
                        }
                    }
                } else {
                    if (iF == Integer.MAX_VALUE) {
                        for (int i4 = this.k; i4 < this.l; i4++) {
                            objP = p(t, this.j[i4], objP, c1Var);
                        }
                        if (objP != null) {
                            c1Var.o(t, objP);
                            return;
                        }
                        return;
                    }
                    Object objB = !this.f ? null : pVar.b(oVar, this.e, iF);
                    if (objB != null) {
                        if (objD == null) {
                            objD = pVar.d(t);
                        }
                        objP = pVar.g(v0Var, objB, oVar, objD, objP, c1Var);
                    } else if (!c1Var.q(v0Var)) {
                        if (objP == null) {
                            objP = c1Var.f(t);
                        }
                        if (c1Var.m(objP, v0Var)) {
                        }
                    } else if (v0Var.J()) {
                    }
                }
            } catch (Throwable th) {
                for (int i5 = this.k; i5 < this.l; i5++) {
                    objP = p(t, this.j[i5], objP, c1Var);
                }
                if (objP != null) {
                    c1Var.o(t, objP);
                }
                throw th;
            }
        }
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
    */
    static <T> m0<T> S(u0 u0Var, o0 o0Var, b0 b0Var, c1<?, ?> c1Var, p<?> pVar, f0 f0Var) {
        int i;
        int iCharAt;
        int iCharAt2;
        int iCharAt3;
        int i2;
        int i3;
        int[] iArr;
        int i4;
        int i5;
        char cCharAt;
        int i6;
        char cCharAt2;
        int i7;
        char cCharAt3;
        int i8;
        char cCharAt4;
        int i9;
        char cCharAt5;
        int i10;
        char cCharAt6;
        int i11;
        char cCharAt7;
        int i12;
        char cCharAt8;
        int i13;
        int i14;
        boolean z;
        int i15;
        int[] iArr2;
        int i16;
        int i17;
        int i18;
        int iObjectFieldOffset;
        String str;
        Class<?> cls;
        int i19;
        int i20;
        int i21;
        int iObjectFieldOffset2;
        int i22;
        Field fieldM0;
        int i23;
        char cCharAt9;
        int i24;
        int i25;
        Object obj;
        Field fieldM02;
        Object obj2;
        Field fieldM03;
        int i26;
        char cCharAt10;
        int i27;
        char cCharAt11;
        int i28;
        char cCharAt12;
        int i29;
        char cCharAt13;
        char cCharAt14;
        int i30 = 0;
        boolean z2 = u0Var.c() == ProtoSyntax.PROTO3;
        String strE = u0Var.e();
        int length = strE.length();
        int iCharAt4 = strE.charAt(0);
        if (iCharAt4 >= 55296) {
            int i31 = iCharAt4 & 8191;
            int i32 = 1;
            int i33 = 13;
            while (true) {
                i = i32 + 1;
                cCharAt14 = strE.charAt(i32);
                if (cCharAt14 < 55296) {
                    break;
                }
                i31 |= (cCharAt14 & 8191) << i33;
                i33 += 13;
                i32 = i;
            }
            iCharAt4 = i31 | (cCharAt14 << i33);
        } else {
            i = 1;
        }
        int i34 = i + 1;
        int iCharAt5 = strE.charAt(i);
        if (iCharAt5 >= 55296) {
            int i35 = iCharAt5 & 8191;
            int i36 = 13;
            while (true) {
                i29 = i34 + 1;
                cCharAt13 = strE.charAt(i34);
                if (cCharAt13 < 55296) {
                    break;
                }
                i35 |= (cCharAt13 & 8191) << i36;
                i36 += 13;
                i34 = i29;
            }
            iCharAt5 = i35 | (cCharAt13 << i36);
            i34 = i29;
        }
        if (iCharAt5 == 0) {
            iArr = r;
            i3 = 0;
            i4 = 0;
            iCharAt = 0;
            iCharAt2 = 0;
            i2 = 0;
            iCharAt3 = 0;
        } else {
            int i37 = i34 + 1;
            int iCharAt6 = strE.charAt(i34);
            if (iCharAt6 >= 55296) {
                int i38 = iCharAt6 & 8191;
                int i39 = 13;
                while (true) {
                    i12 = i37 + 1;
                    cCharAt8 = strE.charAt(i37);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i38 |= (cCharAt8 & 8191) << i39;
                    i39 += 13;
                    i37 = i12;
                }
                iCharAt6 = i38 | (cCharAt8 << i39);
                i37 = i12;
            }
            int i40 = i37 + 1;
            int iCharAt7 = strE.charAt(i37);
            if (iCharAt7 >= 55296) {
                int i41 = iCharAt7 & 8191;
                int i42 = 13;
                while (true) {
                    i11 = i40 + 1;
                    cCharAt7 = strE.charAt(i40);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i41 |= (cCharAt7 & 8191) << i42;
                    i42 += 13;
                    i40 = i11;
                }
                iCharAt7 = i41 | (cCharAt7 << i42);
                i40 = i11;
            }
            int i43 = i40 + 1;
            int iCharAt8 = strE.charAt(i40);
            if (iCharAt8 >= 55296) {
                int i44 = iCharAt8 & 8191;
                int i45 = 13;
                while (true) {
                    i10 = i43 + 1;
                    cCharAt6 = strE.charAt(i43);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i44 |= (cCharAt6 & 8191) << i45;
                    i45 += 13;
                    i43 = i10;
                }
                iCharAt8 = i44 | (cCharAt6 << i45);
                i43 = i10;
            }
            int i46 = i43 + 1;
            iCharAt = strE.charAt(i43);
            if (iCharAt >= 55296) {
                int i47 = iCharAt & 8191;
                int i48 = 13;
                while (true) {
                    i9 = i46 + 1;
                    cCharAt5 = strE.charAt(i46);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i47 |= (cCharAt5 & 8191) << i48;
                    i48 += 13;
                    i46 = i9;
                }
                iCharAt = i47 | (cCharAt5 << i48);
                i46 = i9;
            }
            int i49 = i46 + 1;
            iCharAt2 = strE.charAt(i46);
            if (iCharAt2 >= 55296) {
                int i50 = iCharAt2 & 8191;
                int i51 = 13;
                while (true) {
                    i8 = i49 + 1;
                    cCharAt4 = strE.charAt(i49);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i50 |= (cCharAt4 & 8191) << i51;
                    i51 += 13;
                    i49 = i8;
                }
                iCharAt2 = i50 | (cCharAt4 << i51);
                i49 = i8;
            }
            int i52 = i49 + 1;
            int iCharAt9 = strE.charAt(i49);
            if (iCharAt9 >= 55296) {
                int i53 = iCharAt9 & 8191;
                int i54 = 13;
                while (true) {
                    i7 = i52 + 1;
                    cCharAt3 = strE.charAt(i52);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i53 |= (cCharAt3 & 8191) << i54;
                    i54 += 13;
                    i52 = i7;
                }
                iCharAt9 = i53 | (cCharAt3 << i54);
                i52 = i7;
            }
            int i55 = i52 + 1;
            int iCharAt10 = strE.charAt(i52);
            if (iCharAt10 >= 55296) {
                int i56 = iCharAt10 & 8191;
                int i57 = 13;
                while (true) {
                    i6 = i55 + 1;
                    cCharAt2 = strE.charAt(i55);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i56 |= (cCharAt2 & 8191) << i57;
                    i57 += 13;
                    i55 = i6;
                }
                iCharAt10 = i56 | (cCharAt2 << i57);
                i55 = i6;
            }
            int i58 = i55 + 1;
            iCharAt3 = strE.charAt(i55);
            if (iCharAt3 >= 55296) {
                int i59 = iCharAt3 & 8191;
                int i60 = i58;
                int i61 = 13;
                while (true) {
                    i5 = i60 + 1;
                    cCharAt = strE.charAt(i60);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i59 |= (cCharAt & 8191) << i61;
                    i61 += 13;
                    i60 = i5;
                }
                iCharAt3 = i59 | (cCharAt << i61);
                i58 = i5;
            }
            int[] iArr3 = new int[iCharAt3 + iCharAt9 + iCharAt10];
            i2 = (iCharAt6 * 2) + iCharAt7;
            i3 = iCharAt6;
            i34 = i58;
            int i62 = iCharAt9;
            iArr = iArr3;
            i30 = iCharAt8;
            i4 = i62;
        }
        Unsafe unsafe = s;
        Object[] objArrD = u0Var.d();
        Class<?> cls2 = u0Var.b().getClass();
        int[] iArr4 = new int[iCharAt2 * 3];
        Object[] objArr = new Object[iCharAt2 * 2];
        int i63 = iCharAt3 + i4;
        int i64 = iCharAt3;
        int i65 = i63;
        int i66 = 0;
        int i67 = 0;
        while (i34 < length) {
            int i68 = i34 + 1;
            int iCharAt11 = strE.charAt(i34);
            int i69 = length;
            if (iCharAt11 >= 55296) {
                int i70 = iCharAt11 & 8191;
                int i71 = i68;
                int i72 = 13;
                while (true) {
                    i28 = i71 + 1;
                    cCharAt12 = strE.charAt(i71);
                    i13 = iCharAt3;
                    if (cCharAt12 < 55296) {
                        break;
                    }
                    i70 |= (cCharAt12 & 8191) << i72;
                    i72 += 13;
                    i71 = i28;
                    iCharAt3 = i13;
                }
                iCharAt11 = i70 | (cCharAt12 << i72);
                i14 = i28;
            } else {
                i13 = iCharAt3;
                i14 = i68;
            }
            int i73 = i14 + 1;
            int iCharAt12 = strE.charAt(i14);
            if (iCharAt12 >= 55296) {
                int i74 = iCharAt12 & 8191;
                int i75 = i73;
                int i76 = 13;
                while (true) {
                    i27 = i75 + 1;
                    cCharAt11 = strE.charAt(i75);
                    z = z2;
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i74 |= (cCharAt11 & 8191) << i76;
                    i76 += 13;
                    i75 = i27;
                    z2 = z;
                }
                iCharAt12 = i74 | (cCharAt11 << i76);
                i15 = i27;
            } else {
                z = z2;
                i15 = i73;
            }
            int i77 = iCharAt12 & 255;
            int i78 = iCharAt;
            if ((iCharAt12 & 1024) != 0) {
                iArr[i66] = i67;
                i66++;
            }
            int i79 = i66;
            if (i77 >= 51) {
                int i80 = i15 + 1;
                int iCharAt13 = strE.charAt(i15);
                char c2 = 55296;
                if (iCharAt13 >= 55296) {
                    int i81 = iCharAt13 & 8191;
                    int i82 = 13;
                    while (true) {
                        i26 = i80 + 1;
                        cCharAt10 = strE.charAt(i80);
                        if (cCharAt10 < c2) {
                            break;
                        }
                        i81 |= (cCharAt10 & 8191) << i82;
                        i82 += 13;
                        i80 = i26;
                        c2 = 55296;
                    }
                    iCharAt13 = i81 | (cCharAt10 << i82);
                    i80 = i26;
                }
                int i83 = i77 - 51;
                int i84 = i80;
                if (i83 == 9 || i83 == 17) {
                    i25 = i2 + 1;
                    objArr[((i67 / 3) * 2) + 1] = objArrD[i2];
                } else {
                    if (i83 == 12 && (iCharAt4 & 1) == 1) {
                        i25 = i2 + 1;
                        objArr[((i67 / 3) * 2) + 1] = objArrD[i2];
                    }
                    int i85 = iCharAt13 * 2;
                    obj = objArrD[i85];
                    if (obj instanceof Field) {
                        fieldM02 = m0(cls2, (String) obj);
                        objArrD[i85] = fieldM02;
                    } else {
                        fieldM02 = (Field) obj;
                    }
                    iArr2 = iArr4;
                    i16 = iCharAt11;
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldM02);
                    int i86 = i85 + 1;
                    obj2 = objArrD[i86];
                    if (obj2 instanceof Field) {
                        fieldM03 = m0(cls2, (String) obj2);
                        objArrD[i86] = fieldM03;
                    } else {
                        fieldM03 = (Field) obj2;
                    }
                    str = strE;
                    cls = cls2;
                    i19 = iCharAt4;
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldM03);
                    iObjectFieldOffset = iObjectFieldOffset3;
                    i20 = i77;
                    i17 = i2;
                    i21 = i84;
                    i22 = 0;
                }
                i2 = i25;
                int i852 = iCharAt13 * 2;
                obj = objArrD[i852];
                if (obj instanceof Field) {
                }
                iArr2 = iArr4;
                i16 = iCharAt11;
                int iObjectFieldOffset32 = (int) unsafe.objectFieldOffset(fieldM02);
                int i862 = i852 + 1;
                obj2 = objArrD[i862];
                if (obj2 instanceof Field) {
                }
                str = strE;
                cls = cls2;
                i19 = iCharAt4;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldM03);
                iObjectFieldOffset = iObjectFieldOffset32;
                i20 = i77;
                i17 = i2;
                i21 = i84;
                i22 = 0;
            } else {
                iArr2 = iArr4;
                i16 = iCharAt11;
                i17 = i2 + 1;
                Field fieldM04 = m0(cls2, (String) objArrD[i2]);
                if (i77 == 9 || i77 == 17) {
                    objArr[((i67 / 3) * 2) + 1] = fieldM04.getType();
                } else {
                    if (i77 == 27 || i77 == 49) {
                        i24 = i17 + 1;
                        objArr[((i67 / 3) * 2) + 1] = objArrD[i17];
                    } else if (i77 == 12 || i77 == 30 || i77 == 44) {
                        if ((iCharAt4 & 1) == 1) {
                            i24 = i17 + 1;
                            objArr[((i67 / 3) * 2) + 1] = objArrD[i17];
                        }
                    } else if (i77 == 50) {
                        int i87 = i64 + 1;
                        iArr[i64] = i67;
                        int i88 = (i67 / 3) * 2;
                        int i89 = i17 + 1;
                        objArr[i88] = objArrD[i17];
                        if ((iCharAt12 & 2048) != 0) {
                            i17 = i89 + 1;
                            objArr[i88 + 1] = objArrD[i89];
                            i64 = i87;
                        } else {
                            i64 = i87;
                            i17 = i89;
                        }
                    }
                    i18 = i77;
                    i17 = i24;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM04);
                    if ((iCharAt4 & 1) != 1) {
                        i20 = i18;
                        if (i20 <= 17) {
                            i21 = i15 + 1;
                            int iCharAt14 = strE.charAt(i15);
                            if (iCharAt14 >= 55296) {
                                int i90 = iCharAt14 & 8191;
                                int i91 = 13;
                                while (true) {
                                    i23 = i21 + 1;
                                    cCharAt9 = strE.charAt(i21);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i90 |= (cCharAt9 & 8191) << i91;
                                    i91 += 13;
                                    i21 = i23;
                                }
                                iCharAt14 = i90 | (cCharAt9 << i91);
                                i21 = i23;
                            }
                            int i92 = (i3 * 2) + (iCharAt14 / 32);
                            Object obj3 = objArrD[i92];
                            str = strE;
                            if (obj3 instanceof Field) {
                                fieldM0 = (Field) obj3;
                            } else {
                                fieldM0 = m0(cls2, (String) obj3);
                                objArrD[i92] = fieldM0;
                            }
                            cls = cls2;
                            i19 = iCharAt4;
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldM0);
                            i22 = iCharAt14 % 32;
                            if (i20 >= 18 && i20 <= 49) {
                                iArr[i65] = iObjectFieldOffset;
                                i65++;
                            }
                        } else {
                            str = strE;
                            cls = cls2;
                            i19 = iCharAt4;
                        }
                    } else {
                        str = strE;
                        cls = cls2;
                        i19 = iCharAt4;
                        i20 = i18;
                    }
                    i21 = i15;
                    iObjectFieldOffset2 = 0;
                    i22 = 0;
                    if (i20 >= 18) {
                        iArr[i65] = iObjectFieldOffset;
                        i65++;
                    }
                }
                i18 = i77;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM04);
                if ((iCharAt4 & 1) != 1) {
                }
                i21 = i15;
                iObjectFieldOffset2 = 0;
                i22 = 0;
                if (i20 >= 18) {
                }
            }
            int i93 = i67 + 1;
            iArr2[i67] = i16;
            int i94 = i93 + 1;
            int i95 = i19;
            iArr2[i93] = ((iCharAt12 & 512) != 0 ? 536870912 : 0) | ((iCharAt12 & 256) != 0 ? 268435456 : 0) | (i20 << 20) | iObjectFieldOffset;
            int i96 = i94 + 1;
            iArr2[i94] = (i22 << 20) | iObjectFieldOffset2;
            i34 = i21;
            cls2 = cls;
            iCharAt4 = i95;
            length = i69;
            iCharAt3 = i13;
            z2 = z;
            i66 = i79;
            i67 = i96;
            i2 = i17;
            iArr4 = iArr2;
            iCharAt = i78;
            strE = str;
        }
        return new m0<>(iArr4, objArr, i30, iCharAt, u0Var.b(), z2, false, iArr, iCharAt3, i63, o0Var, b0Var, c1Var, pVar, f0Var);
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
    */
    private int d0(T t, byte[] bArr, int i, int i2, e.b bVar) throws IOException {
        int i3;
        int iH;
        int i4;
        int i5;
        int i6;
        Unsafe unsafe;
        int i7;
        int i8;
        int iL;
        m0<T> m0Var = this;
        T t2 = t;
        byte[] bArr2 = bArr;
        int i9 = i2;
        e.b bVar2 = bVar;
        Unsafe unsafe2 = s;
        int i10 = -1;
        int iB0 = i;
        int i11 = -1;
        int i12 = 0;
        while (iB0 < i9) {
            int i13 = iB0 + 1;
            byte b2 = bArr2[iB0];
            if (b2 < 0) {
                iH = e.H(b2, bArr2, i13, bVar2);
                i3 = bVar2.f11703a;
            } else {
                i3 = b2;
                iH = i13;
            }
            int i14 = i3 >>> 3;
            int i15 = i3 & 7;
            int iG0 = i14 > i11 ? m0Var.g0(i14, i12 / 3) : m0Var.f0(i14);
            if (iG0 == i10) {
                i5 = i14;
                i7 = iH;
                unsafe = unsafe2;
                i4 = 0;
            } else {
                int i16 = m0Var.f11738a[iG0 + 1];
                int iR0 = r0(i16);
                long jU = U(i16);
                if (iR0 <= 17) {
                    switch (iR0) {
                        case 0:
                            i8 = iG0;
                            if (i15 == 1) {
                                f1.P(t2, jU, e.d(bArr2, iH));
                                iB0 = iH + 8;
                                i11 = i14;
                                i12 = i8;
                            }
                            i5 = i14;
                            i6 = iH;
                            unsafe = unsafe2;
                            i4 = i8;
                            break;
                        case 1:
                            i8 = iG0;
                            if (i15 == 5) {
                                f1.Q(t2, jU, e.l(bArr2, iH));
                                iB0 = iH + 4;
                                i11 = i14;
                                i12 = i8;
                            }
                            i5 = i14;
                            i6 = iH;
                            unsafe = unsafe2;
                            i4 = i8;
                            break;
                        case 2:
                        case 3:
                            i8 = iG0;
                            if (i15 == 0) {
                                iL = e.L(bArr2, iH, bVar2);
                                unsafe2.putLong(t, jU, bVar2.f11704b);
                                iB0 = iL;
                                i11 = i14;
                                i12 = i8;
                            }
                            i5 = i14;
                            i6 = iH;
                            unsafe = unsafe2;
                            i4 = i8;
                            break;
                        case 4:
                        case 11:
                            i8 = iG0;
                            if (i15 == 0) {
                                iB0 = e.I(bArr2, iH, bVar2);
                                unsafe2.putInt(t2, jU, bVar2.f11703a);
                                i11 = i14;
                                i12 = i8;
                            }
                            i5 = i14;
                            i6 = iH;
                            unsafe = unsafe2;
                            i4 = i8;
                            break;
                        case 5:
                        case 14:
                            if (i15 == 1) {
                                i8 = iG0;
                                unsafe2.putLong(t, jU, e.j(bArr2, iH));
                                iB0 = iH + 8;
                                i11 = i14;
                                i12 = i8;
                            }
                            i4 = iG0;
                            i5 = i14;
                            i6 = iH;
                            unsafe = unsafe2;
                            break;
                        case 6:
                        case 13:
                            if (i15 == 5) {
                                unsafe2.putInt(t2, jU, e.h(bArr2, iH));
                                iB0 = iH + 4;
                                i12 = iG0;
                                i11 = i14;
                            }
                            i4 = iG0;
                            i5 = i14;
                            i6 = iH;
                            unsafe = unsafe2;
                            break;
                        case 7:
                            if (i15 == 0) {
                                int iL2 = e.L(bArr2, iH, bVar2);
                                f1.J(t2, jU, bVar2.f11704b != 0);
                                iB0 = iL2;
                                i12 = iG0;
                                i11 = i14;
                            }
                            i4 = iG0;
                            i5 = i14;
                            i6 = iH;
                            unsafe = unsafe2;
                            break;
                        case 8:
                            if (i15 == 2) {
                                iB0 = (536870912 & i16) == 0 ? e.C(bArr2, iH, bVar2) : e.F(bArr2, iH, bVar2);
                                unsafe2.putObject(t2, jU, bVar2.f11705c);
                                i12 = iG0;
                                i11 = i14;
                            }
                            i4 = iG0;
                            i5 = i14;
                            i6 = iH;
                            unsafe = unsafe2;
                            break;
                        case 9:
                            if (i15 == 2) {
                                iB0 = e.p(m0Var.u(iG0), bArr2, iH, i9, bVar2);
                                Object object = unsafe2.getObject(t2, jU);
                                if (object == null) {
                                    unsafe2.putObject(t2, jU, bVar2.f11705c);
                                } else {
                                    unsafe2.putObject(t2, jU, x.h(object, bVar2.f11705c));
                                }
                                i12 = iG0;
                                i11 = i14;
                            }
                            i4 = iG0;
                            i5 = i14;
                            i6 = iH;
                            unsafe = unsafe2;
                            break;
                        case 10:
                            if (i15 == 2) {
                                iB0 = e.b(bArr2, iH, bVar2);
                                unsafe2.putObject(t2, jU, bVar2.f11705c);
                                i12 = iG0;
                                i11 = i14;
                            }
                            i4 = iG0;
                            i5 = i14;
                            i6 = iH;
                            unsafe = unsafe2;
                            break;
                        case 12:
                            i8 = iG0;
                            if (i15 == 0) {
                                iB0 = e.I(bArr2, iH, bVar2);
                                unsafe2.putInt(t2, jU, bVar2.f11703a);
                                i11 = i14;
                                i12 = i8;
                            }
                            i5 = i14;
                            i6 = iH;
                            unsafe = unsafe2;
                            i4 = i8;
                            break;
                        case 15:
                            i8 = iG0;
                            if (i15 == 0) {
                                iB0 = e.I(bArr2, iH, bVar2);
                                unsafe2.putInt(t2, jU, i.b(bVar2.f11703a));
                                i11 = i14;
                                i12 = i8;
                            }
                            i5 = i14;
                            i6 = iH;
                            unsafe = unsafe2;
                            i4 = i8;
                            break;
                        case 16:
                            if (i15 == 0) {
                                iL = e.L(bArr2, iH, bVar2);
                                i8 = iG0;
                                unsafe2.putLong(t, jU, i.c(bVar2.f11704b));
                                iB0 = iL;
                                i11 = i14;
                                i12 = i8;
                            }
                            i4 = iG0;
                            i5 = i14;
                            i6 = iH;
                            unsafe = unsafe2;
                            break;
                        default:
                            i4 = iG0;
                            i5 = i14;
                            i6 = iH;
                            unsafe = unsafe2;
                            break;
                    }
                    i10 = -1;
                } else if (iR0 == 27) {
                    if (i15 == 2) {
                        x.j jVarB2 = (x.j) unsafe2.getObject(t2, jU);
                        if (!jVarB2.F()) {
                            int size = jVarB2.size();
                            jVarB2 = jVarB2.b2(size == 0 ? 10 : size * 2);
                            unsafe2.putObject(t2, jU, jVarB2);
                        }
                        iB0 = e.q(m0Var.u(iG0), i3, bArr, iH, i2, jVarB2, bVar);
                        i11 = i14;
                        i12 = iG0;
                        i10 = -1;
                    }
                    i4 = iG0;
                    i5 = i14;
                    i6 = iH;
                    unsafe = unsafe2;
                } else {
                    i4 = iG0;
                    if (iR0 <= 49) {
                        i5 = i14;
                        int i17 = iH;
                        unsafe = unsafe2;
                        iB0 = e0(t, bArr, iH, i2, i3, i14, i15, i4, i16, iR0, jU, bVar);
                    } else {
                        i5 = i14;
                        i6 = iH;
                        unsafe = unsafe2;
                        if (iR0 == 50) {
                            if (i15 == 2) {
                                iB0 = a0(t, bArr, i6, i2, i4, jU, bVar);
                            }
                            i7 = i6;
                        } else {
                            iB0 = b0(t, bArr, i6, i2, i3, i5, i15, i16, iR0, jU, i4, bVar);
                        }
                    }
                    m0Var = this;
                    t2 = t;
                    bArr2 = bArr;
                    i9 = i2;
                    bVar2 = bVar;
                    unsafe2 = unsafe;
                    i12 = i4;
                    i11 = i5;
                    i10 = -1;
                }
                i7 = i6;
            }
            iB0 = e.G(i3, bArr, i7, i2, v(t), bVar);
            m0Var = this;
            t2 = t;
            bArr2 = bArr;
            i9 = i2;
            bVar2 = bVar;
            unsafe2 = unsafe;
            i12 = i4;
            i11 = i5;
            i10 = -1;
        }
        if (iB0 == i9) {
            return iB0;
        }
        throw InvalidProtocolBufferException.parseFailure();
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
    */
    private void t0(T t, Writer writer) throws IOException {
        Iterator itS;
        Map.Entry<?, ?> entry;
        Map.Entry<?, ?> entry2;
        int i;
        if (this.f) {
            t<T> tVarC = this.p.c(t);
            if (tVarC.n()) {
                itS = null;
                entry = null;
            } else {
                itS = tVarC.s();
                entry = (Map.Entry) itS.next();
            }
        }
        int length = this.f11738a.length;
        Unsafe unsafe = s;
        int i2 = -1;
        int i3 = 0;
        int i4 = 0;
        while (i3 < length) {
            int iS0 = s0(i3);
            int iT = T(i3);
            int iR0 = r0(iS0);
            if (this.h || iR0 > 17) {
                entry2 = entry;
                i = 0;
            } else {
                int i5 = this.f11738a[i3 + 2];
                int i6 = i5 & 1048575;
                Map.Entry<?, ?> entry3 = entry;
                if (i6 != i2) {
                    i4 = unsafe.getInt(t, i6);
                    i2 = i6;
                }
                i = 1 << (i5 >>> 20);
                entry2 = entry3;
            }
            while (entry2 != null && this.p.a(entry2) <= iT) {
                this.p.j(writer, entry2);
                entry2 = itS.hasNext() ? (Map.Entry) itS.next() : null;
            }
            Map.Entry<?, ?> entry4 = entry2;
            int i7 = length;
            long jU = U(iS0);
            switch (iR0) {
                case 0:
                    if ((i & i4) != 0) {
                        writer.t(iT, n(t, jU));
                        continue;
                    }
                    i3 += 3;
                    length = i7;
                    entry = entry4;
                    break;
                case 1:
                    if ((i & i4) != 0) {
                        writer.H(iT, r(t, jU));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    length = i7;
                    entry = entry4;
                    break;
                case 2:
                    if ((i & i4) != 0) {
                        writer.z(iT, unsafe.getLong(t, jU));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    length = i7;
                    entry = entry4;
                    break;
                case 3:
                    if ((i & i4) != 0) {
                        writer.g(iT, unsafe.getLong(t, jU));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    length = i7;
                    entry = entry4;
                    break;
                case 4:
                    if ((i & i4) != 0) {
                        writer.k(iT, unsafe.getInt(t, jU));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    length = i7;
                    entry = entry4;
                    break;
                case 5:
                    if ((i & i4) != 0) {
                        writer.x(iT, unsafe.getLong(t, jU));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    length = i7;
                    entry = entry4;
                    break;
                case 6:
                    if ((i & i4) != 0) {
                        writer.d(iT, unsafe.getInt(t, jU));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    length = i7;
                    entry = entry4;
                    break;
                case 7:
                    if ((i & i4) != 0) {
                        writer.A(iT, k(t, jU));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    length = i7;
                    entry = entry4;
                    break;
                case 8:
                    if ((i & i4) != 0) {
                        x0(iT, unsafe.getObject(t, jU), writer);
                    } else {
                        continue;
                    }
                    i3 += 3;
                    length = i7;
                    entry = entry4;
                    break;
                case 9:
                    if ((i & i4) != 0) {
                        writer.w(iT, unsafe.getObject(t, jU), u(i3));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    length = i7;
                    entry = entry4;
                    break;
                case 10:
                    if ((i & i4) != 0) {
                        writer.j(iT, (ByteString) unsafe.getObject(t, jU));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    length = i7;
                    entry = entry4;
                    break;
                case 11:
                    if ((i & i4) != 0) {
                        writer.s(iT, unsafe.getInt(t, jU));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    length = i7;
                    entry = entry4;
                    break;
                case 12:
                    if ((i & i4) != 0) {
                        writer.K(iT, unsafe.getInt(t, jU));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    length = i7;
                    entry = entry4;
                    break;
                case 13:
                    if ((i & i4) != 0) {
                        writer.B(iT, unsafe.getInt(t, jU));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    length = i7;
                    entry = entry4;
                    break;
                case 14:
                    if ((i & i4) != 0) {
                        writer.l(iT, unsafe.getLong(t, jU));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    length = i7;
                    entry = entry4;
                    break;
                case 15:
                    if ((i & i4) != 0) {
                        writer.N(iT, unsafe.getInt(t, jU));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    length = i7;
                    entry = entry4;
                    break;
                case 16:
                    if ((i & i4) != 0) {
                        writer.p(iT, unsafe.getLong(t, jU));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    length = i7;
                    entry = entry4;
                    break;
                case 17:
                    if ((i & i4) != 0) {
                        writer.i(iT, unsafe.getObject(t, jU), u(i3));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    length = i7;
                    entry = entry4;
                    break;
                case 18:
                    y0.P(T(i3), (List) unsafe.getObject(t, jU), writer, false);
                    continue;
                    i3 += 3;
                    length = i7;
                    entry = entry4;
                    break;
                case 19:
                    y0.T(T(i3), (List) unsafe.getObject(t, jU), writer, false);
                    continue;
                    i3 += 3;
                    length = i7;
                    entry = entry4;
                    break;
                case 20:
                    y0.W(T(i3), (List) unsafe.getObject(t, jU), writer, false);
                    continue;
                    i3 += 3;
                    length = i7;
                    entry = entry4;
                    break;
                case 21:
                    y0.e0(T(i3), (List) unsafe.getObject(t, jU), writer, false);
                    continue;
                    i3 += 3;
                    length = i7;
                    entry = entry4;
                    break;
                case 22:
                    y0.V(T(i3), (List) unsafe.getObject(t, jU), writer, false);
                    continue;
                    i3 += 3;
                    length = i7;
                    entry = entry4;
                    break;
                case 23:
                    y0.S(T(i3), (List) unsafe.getObject(t, jU), writer, false);
                    continue;
                    i3 += 3;
                    length = i7;
                    entry = entry4;
                    break;
                case 24:
                    y0.R(T(i3), (List) unsafe.getObject(t, jU), writer, false);
                    continue;
                    i3 += 3;
                    length = i7;
                    entry = entry4;
                    break;
                case 25:
                    y0.N(T(i3), (List) unsafe.getObject(t, jU), writer, false);
                    continue;
                    i3 += 3;
                    length = i7;
                    entry = entry4;
                    break;
                case 26:
                    y0.c0(T(i3), (List) unsafe.getObject(t, jU), writer);
                    break;
                case 27:
                    y0.X(T(i3), (List) unsafe.getObject(t, jU), writer, u(i3));
                    break;
                case 28:
                    y0.O(T(i3), (List) unsafe.getObject(t, jU), writer);
                    break;
                case 29:
                    y0.d0(T(i3), (List) unsafe.getObject(t, jU), writer, false);
                    continue;
                    i3 += 3;
                    length = i7;
                    entry = entry4;
                    break;
                case 30:
                    y0.Q(T(i3), (List) unsafe.getObject(t, jU), writer, false);
                    continue;
                    i3 += 3;
                    length = i7;
                    entry = entry4;
                    break;
                case 31:
                    y0.Y(T(i3), (List) unsafe.getObject(t, jU), writer, false);
                    continue;
                    i3 += 3;
                    length = i7;
                    entry = entry4;
                    break;
                case 32:
                    y0.Z(T(i3), (List) unsafe.getObject(t, jU), writer, false);
                    continue;
                    i3 += 3;
                    length = i7;
                    entry = entry4;
                    break;
                case 33:
                    y0.a0(T(i3), (List) unsafe.getObject(t, jU), writer, false);
                    continue;
                    i3 += 3;
                    length = i7;
                    entry = entry4;
                    break;
                case 34:
                    y0.b0(T(i3), (List) unsafe.getObject(t, jU), writer, false);
                    continue;
                    i3 += 3;
                    length = i7;
                    entry = entry4;
                    break;
                case 35:
                    y0.P(T(i3), (List) unsafe.getObject(t, jU), writer, true);
                    break;
                case 36:
                    y0.T(T(i3), (List) unsafe.getObject(t, jU), writer, true);
                    break;
                case 37:
                    y0.W(T(i3), (List) unsafe.getObject(t, jU), writer, true);
                    break;
                case 38:
                    y0.e0(T(i3), (List) unsafe.getObject(t, jU), writer, true);
                    break;
                case 39:
                    y0.V(T(i3), (List) unsafe.getObject(t, jU), writer, true);
                    break;
                case 40:
                    y0.S(T(i3), (List) unsafe.getObject(t, jU), writer, true);
                    break;
                case 41:
                    y0.R(T(i3), (List) unsafe.getObject(t, jU), writer, true);
                    break;
                case 42:
                    y0.N(T(i3), (List) unsafe.getObject(t, jU), writer, true);
                    break;
                case 43:
                    y0.d0(T(i3), (List) unsafe.getObject(t, jU), writer, true);
                    break;
                case 44:
                    y0.Q(T(i3), (List) unsafe.getObject(t, jU), writer, true);
                    break;
                case 45:
                    y0.Y(T(i3), (List) unsafe.getObject(t, jU), writer, true);
                    break;
                case 46:
                    y0.Z(T(i3), (List) unsafe.getObject(t, jU), writer, true);
                    break;
                case 47:
                    y0.a0(T(i3), (List) unsafe.getObject(t, jU), writer, true);
                    break;
                case 48:
                    y0.b0(T(i3), (List) unsafe.getObject(t, jU), writer, true);
                    break;
                case 49:
                    y0.U(T(i3), (List) unsafe.getObject(t, jU), writer, u(i3));
                    break;
                case 50:
                    w0(writer, iT, unsafe.getObject(t, jU), i3);
                    break;
                case 51:
                    if (H(t, iT, i3)) {
                        writer.t(iT, W(t, jU));
                    }
                    break;
                case 52:
                    if (H(t, iT, i3)) {
                        writer.H(iT, X(t, jU));
                    }
                    break;
                case 53:
                    if (H(t, iT, i3)) {
                        writer.z(iT, Z(t, jU));
                    }
                    break;
                case 54:
                    if (H(t, iT, i3)) {
                        writer.g(iT, Z(t, jU));
                    }
                    break;
                case 55:
                    if (H(t, iT, i3)) {
                        writer.k(iT, Y(t, jU));
                    }
                    break;
                case 56:
                    if (H(t, iT, i3)) {
                        writer.x(iT, Z(t, jU));
                    }
                    break;
                case 57:
                    if (H(t, iT, i3)) {
                        writer.d(iT, Y(t, jU));
                    }
                    break;
                case 58:
                    if (H(t, iT, i3)) {
                        writer.A(iT, V(t, jU));
                    }
                    break;
                case 59:
                    if (H(t, iT, i3)) {
                        x0(iT, unsafe.getObject(t, jU), writer);
                    }
                    break;
                case 60:
                    if (H(t, iT, i3)) {
                        writer.w(iT, unsafe.getObject(t, jU), u(i3));
                    }
                    break;
                case 61:
                    if (H(t, iT, i3)) {
                        writer.j(iT, (ByteString) unsafe.getObject(t, jU));
                    }
                    break;
                case 62:
                    if (H(t, iT, i3)) {
                        writer.s(iT, Y(t, jU));
                    }
                    break;
                case 63:
                    if (H(t, iT, i3)) {
                        writer.K(iT, Y(t, jU));
                    }
                    break;
                case 64:
                    if (H(t, iT, i3)) {
                        writer.B(iT, Y(t, jU));
                    }
                    break;
                case 65:
                    if (H(t, iT, i3)) {
                        writer.l(iT, Z(t, jU));
                    }
                    break;
                case 66:
                    if (H(t, iT, i3)) {
                        writer.N(iT, Y(t, jU));
                    }
                    break;
                case 67:
                    if (H(t, iT, i3)) {
                        writer.p(iT, Z(t, jU));
                    }
                    break;
                case 68:
                    if (H(t, iT, i3)) {
                        writer.i(iT, unsafe.getObject(t, jU), u(i3));
                    }
                    break;
            }
            i3 += 3;
            length = i7;
            entry = entry4;
        }
        while (entry != null) {
            this.p.j(writer, entry);
            entry = itS.hasNext() ? (Map.Entry) itS.next() : null;
        }
        y0(this.o, t, writer);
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
    */
    private void u0(T t, Writer writer) throws IOException {
        Iterator itS;
        Map.Entry<?, ?> entry;
        if (this.f) {
            t<T> tVarC = this.p.c(t);
            if (tVarC.n()) {
                itS = null;
                entry = null;
            } else {
                itS = tVarC.s();
                entry = (Map.Entry) itS.next();
            }
        }
        int length = this.f11738a.length;
        for (int i = 0; i < length; i += 3) {
            int iS0 = s0(i);
            int iT = T(i);
            while (entry != null && this.p.a(entry) <= iT) {
                this.p.j(writer, entry);
                entry = itS.hasNext() ? (Map.Entry) itS.next() : null;
            }
            switch (r0(iS0)) {
                case 0:
                    if (B(t, i)) {
                        writer.t(iT, n(t, U(iS0)));
                    }
                    break;
                case 1:
                    if (B(t, i)) {
                        writer.H(iT, r(t, U(iS0)));
                    }
                    break;
                case 2:
                    if (B(t, i)) {
                        writer.z(iT, K(t, U(iS0)));
                    }
                    break;
                case 3:
                    if (B(t, i)) {
                        writer.g(iT, K(t, U(iS0)));
                    }
                    break;
                case 4:
                    if (B(t, i)) {
                        writer.k(iT, z(t, U(iS0)));
                    }
                    break;
                case 5:
                    if (B(t, i)) {
                        writer.x(iT, K(t, U(iS0)));
                    }
                    break;
                case 6:
                    if (B(t, i)) {
                        writer.d(iT, z(t, U(iS0)));
                    }
                    break;
                case 7:
                    if (B(t, i)) {
                        writer.A(iT, k(t, U(iS0)));
                    }
                    break;
                case 8:
                    if (B(t, i)) {
                        x0(iT, f1.E(t, U(iS0)), writer);
                    }
                    break;
                case 9:
                    if (B(t, i)) {
                        writer.w(iT, f1.E(t, U(iS0)), u(i));
                    }
                    break;
                case 10:
                    if (B(t, i)) {
                        writer.j(iT, (ByteString) f1.E(t, U(iS0)));
                    }
                    break;
                case 11:
                    if (B(t, i)) {
                        writer.s(iT, z(t, U(iS0)));
                    }
                    break;
                case 12:
                    if (B(t, i)) {
                        writer.K(iT, z(t, U(iS0)));
                    }
                    break;
                case 13:
                    if (B(t, i)) {
                        writer.B(iT, z(t, U(iS0)));
                    }
                    break;
                case 14:
                    if (B(t, i)) {
                        writer.l(iT, K(t, U(iS0)));
                    }
                    break;
                case 15:
                    if (B(t, i)) {
                        writer.N(iT, z(t, U(iS0)));
                    }
                    break;
                case 16:
                    if (B(t, i)) {
                        writer.p(iT, K(t, U(iS0)));
                    }
                    break;
                case 17:
                    if (B(t, i)) {
                        writer.i(iT, f1.E(t, U(iS0)), u(i));
                    }
                    break;
                case 18:
                    y0.P(T(i), (List) f1.E(t, U(iS0)), writer, false);
                    break;
                case 19:
                    y0.T(T(i), (List) f1.E(t, U(iS0)), writer, false);
                    break;
                case 20:
                    y0.W(T(i), (List) f1.E(t, U(iS0)), writer, false);
                    break;
                case 21:
                    y0.e0(T(i), (List) f1.E(t, U(iS0)), writer, false);
                    break;
                case 22:
                    y0.V(T(i), (List) f1.E(t, U(iS0)), writer, false);
                    break;
                case 23:
                    y0.S(T(i), (List) f1.E(t, U(iS0)), writer, false);
                    break;
                case 24:
                    y0.R(T(i), (List) f1.E(t, U(iS0)), writer, false);
                    break;
                case 25:
                    y0.N(T(i), (List) f1.E(t, U(iS0)), writer, false);
                    break;
                case 26:
                    y0.c0(T(i), (List) f1.E(t, U(iS0)), writer);
                    break;
                case 27:
                    y0.X(T(i), (List) f1.E(t, U(iS0)), writer, u(i));
                    break;
                case 28:
                    y0.O(T(i), (List) f1.E(t, U(iS0)), writer);
                    break;
                case 29:
                    y0.d0(T(i), (List) f1.E(t, U(iS0)), writer, false);
                    break;
                case 30:
                    y0.Q(T(i), (List) f1.E(t, U(iS0)), writer, false);
                    break;
                case 31:
                    y0.Y(T(i), (List) f1.E(t, U(iS0)), writer, false);
                    break;
                case 32:
                    y0.Z(T(i), (List) f1.E(t, U(iS0)), writer, false);
                    break;
                case 33:
                    y0.a0(T(i), (List) f1.E(t, U(iS0)), writer, false);
                    break;
                case 34:
                    y0.b0(T(i), (List) f1.E(t, U(iS0)), writer, false);
                    break;
                case 35:
                    y0.P(T(i), (List) f1.E(t, U(iS0)), writer, true);
                    break;
                case 36:
                    y0.T(T(i), (List) f1.E(t, U(iS0)), writer, true);
                    break;
                case 37:
                    y0.W(T(i), (List) f1.E(t, U(iS0)), writer, true);
                    break;
                case 38:
                    y0.e0(T(i), (List) f1.E(t, U(iS0)), writer, true);
                    break;
                case 39:
                    y0.V(T(i), (List) f1.E(t, U(iS0)), writer, true);
                    break;
                case 40:
                    y0.S(T(i), (List) f1.E(t, U(iS0)), writer, true);
                    break;
                case 41:
                    y0.R(T(i), (List) f1.E(t, U(iS0)), writer, true);
                    break;
                case 42:
                    y0.N(T(i), (List) f1.E(t, U(iS0)), writer, true);
                    break;
                case 43:
                    y0.d0(T(i), (List) f1.E(t, U(iS0)), writer, true);
                    break;
                case 44:
                    y0.Q(T(i), (List) f1.E(t, U(iS0)), writer, true);
                    break;
                case 45:
                    y0.Y(T(i), (List) f1.E(t, U(iS0)), writer, true);
                    break;
                case 46:
                    y0.Z(T(i), (List) f1.E(t, U(iS0)), writer, true);
                    break;
                case 47:
                    y0.a0(T(i), (List) f1.E(t, U(iS0)), writer, true);
                    break;
                case 48:
                    y0.b0(T(i), (List) f1.E(t, U(iS0)), writer, true);
                    break;
                case 49:
                    y0.U(T(i), (List) f1.E(t, U(iS0)), writer, u(i));
                    break;
                case 50:
                    w0(writer, iT, f1.E(t, U(iS0)), i);
                    break;
                case 51:
                    if (H(t, iT, i)) {
                        writer.t(iT, W(t, U(iS0)));
                    }
                    break;
                case 52:
                    if (H(t, iT, i)) {
                        writer.H(iT, X(t, U(iS0)));
                    }
                    break;
                case 53:
                    if (H(t, iT, i)) {
                        writer.z(iT, Z(t, U(iS0)));
                    }
                    break;
                case 54:
                    if (H(t, iT, i)) {
                        writer.g(iT, Z(t, U(iS0)));
                    }
                    break;
                case 55:
                    if (H(t, iT, i)) {
                        writer.k(iT, Y(t, U(iS0)));
                    }
                    break;
                case 56:
                    if (H(t, iT, i)) {
                        writer.x(iT, Z(t, U(iS0)));
                    }
                    break;
                case 57:
                    if (H(t, iT, i)) {
                        writer.d(iT, Y(t, U(iS0)));
                    }
                    break;
                case 58:
                    if (H(t, iT, i)) {
                        writer.A(iT, V(t, U(iS0)));
                    }
                    break;
                case 59:
                    if (H(t, iT, i)) {
                        x0(iT, f1.E(t, U(iS0)), writer);
                    }
                    break;
                case 60:
                    if (H(t, iT, i)) {
                        writer.w(iT, f1.E(t, U(iS0)), u(i));
                    }
                    break;
                case 61:
                    if (H(t, iT, i)) {
                        writer.j(iT, (ByteString) f1.E(t, U(iS0)));
                    }
                    break;
                case 62:
                    if (H(t, iT, i)) {
                        writer.s(iT, Y(t, U(iS0)));
                    }
                    break;
                case 63:
                    if (H(t, iT, i)) {
                        writer.K(iT, Y(t, U(iS0)));
                    }
                    break;
                case 64:
                    if (H(t, iT, i)) {
                        writer.B(iT, Y(t, U(iS0)));
                    }
                    break;
                case 65:
                    if (H(t, iT, i)) {
                        writer.l(iT, Z(t, U(iS0)));
                    }
                    break;
                case 66:
                    if (H(t, iT, i)) {
                        writer.N(iT, Y(t, U(iS0)));
                    }
                    break;
                case 67:
                    if (H(t, iT, i)) {
                        writer.p(iT, Z(t, U(iS0)));
                    }
                    break;
                case 68:
                    if (H(t, iT, i)) {
                        writer.i(iT, f1.E(t, U(iS0)), u(i));
                    }
                    break;
            }
        }
        while (entry != null) {
            this.p.j(writer, entry);
            entry = itS.hasNext() ? (Map.Entry) itS.next() : null;
        }
        y0(this.o, t, writer);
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
    */
    private void v0(T t, Writer writer) throws IOException {
        Iterator itG;
        Map.Entry<?, ?> entry;
        y0(this.o, t, writer);
        if (this.f) {
            t<T> tVarC = this.p.c(t);
            if (tVarC.n()) {
                itG = null;
                entry = null;
            } else {
                itG = tVarC.g();
                entry = (Map.Entry) itG.next();
            }
        }
        for (int length = this.f11738a.length - 3; length >= 0; length -= 3) {
            int iS0 = s0(length);
            int iT = T(length);
            while (entry != null && this.p.a(entry) > iT) {
                this.p.j(writer, entry);
                entry = itG.hasNext() ? (Map.Entry) itG.next() : null;
            }
            switch (r0(iS0)) {
                case 0:
                    if (B(t, length)) {
                        writer.t(iT, n(t, U(iS0)));
                    }
                    break;
                case 1:
                    if (B(t, length)) {
                        writer.H(iT, r(t, U(iS0)));
                    }
                    break;
                case 2:
                    if (B(t, length)) {
                        writer.z(iT, K(t, U(iS0)));
                    }
                    break;
                case 3:
                    if (B(t, length)) {
                        writer.g(iT, K(t, U(iS0)));
                    }
                    break;
                case 4:
                    if (B(t, length)) {
                        writer.k(iT, z(t, U(iS0)));
                    }
                    break;
                case 5:
                    if (B(t, length)) {
                        writer.x(iT, K(t, U(iS0)));
                    }
                    break;
                case 6:
                    if (B(t, length)) {
                        writer.d(iT, z(t, U(iS0)));
                    }
                    break;
                case 7:
                    if (B(t, length)) {
                        writer.A(iT, k(t, U(iS0)));
                    }
                    break;
                case 8:
                    if (B(t, length)) {
                        x0(iT, f1.E(t, U(iS0)), writer);
                    }
                    break;
                case 9:
                    if (B(t, length)) {
                        writer.w(iT, f1.E(t, U(iS0)), u(length));
                    }
                    break;
                case 10:
                    if (B(t, length)) {
                        writer.j(iT, (ByteString) f1.E(t, U(iS0)));
                    }
                    break;
                case 11:
                    if (B(t, length)) {
                        writer.s(iT, z(t, U(iS0)));
                    }
                    break;
                case 12:
                    if (B(t, length)) {
                        writer.K(iT, z(t, U(iS0)));
                    }
                    break;
                case 13:
                    if (B(t, length)) {
                        writer.B(iT, z(t, U(iS0)));
                    }
                    break;
                case 14:
                    if (B(t, length)) {
                        writer.l(iT, K(t, U(iS0)));
                    }
                    break;
                case 15:
                    if (B(t, length)) {
                        writer.N(iT, z(t, U(iS0)));
                    }
                    break;
                case 16:
                    if (B(t, length)) {
                        writer.p(iT, K(t, U(iS0)));
                    }
                    break;
                case 17:
                    if (B(t, length)) {
                        writer.i(iT, f1.E(t, U(iS0)), u(length));
                    }
                    break;
                case 18:
                    y0.P(T(length), (List) f1.E(t, U(iS0)), writer, false);
                    break;
                case 19:
                    y0.T(T(length), (List) f1.E(t, U(iS0)), writer, false);
                    break;
                case 20:
                    y0.W(T(length), (List) f1.E(t, U(iS0)), writer, false);
                    break;
                case 21:
                    y0.e0(T(length), (List) f1.E(t, U(iS0)), writer, false);
                    break;
                case 22:
                    y0.V(T(length), (List) f1.E(t, U(iS0)), writer, false);
                    break;
                case 23:
                    y0.S(T(length), (List) f1.E(t, U(iS0)), writer, false);
                    break;
                case 24:
                    y0.R(T(length), (List) f1.E(t, U(iS0)), writer, false);
                    break;
                case 25:
                    y0.N(T(length), (List) f1.E(t, U(iS0)), writer, false);
                    break;
                case 26:
                    y0.c0(T(length), (List) f1.E(t, U(iS0)), writer);
                    break;
                case 27:
                    y0.X(T(length), (List) f1.E(t, U(iS0)), writer, u(length));
                    break;
                case 28:
                    y0.O(T(length), (List) f1.E(t, U(iS0)), writer);
                    break;
                case 29:
                    y0.d0(T(length), (List) f1.E(t, U(iS0)), writer, false);
                    break;
                case 30:
                    y0.Q(T(length), (List) f1.E(t, U(iS0)), writer, false);
                    break;
                case 31:
                    y0.Y(T(length), (List) f1.E(t, U(iS0)), writer, false);
                    break;
                case 32:
                    y0.Z(T(length), (List) f1.E(t, U(iS0)), writer, false);
                    break;
                case 33:
                    y0.a0(T(length), (List) f1.E(t, U(iS0)), writer, false);
                    break;
                case 34:
                    y0.b0(T(length), (List) f1.E(t, U(iS0)), writer, false);
                    break;
                case 35:
                    y0.P(T(length), (List) f1.E(t, U(iS0)), writer, true);
                    break;
                case 36:
                    y0.T(T(length), (List) f1.E(t, U(iS0)), writer, true);
                    break;
                case 37:
                    y0.W(T(length), (List) f1.E(t, U(iS0)), writer, true);
                    break;
                case 38:
                    y0.e0(T(length), (List) f1.E(t, U(iS0)), writer, true);
                    break;
                case 39:
                    y0.V(T(length), (List) f1.E(t, U(iS0)), writer, true);
                    break;
                case 40:
                    y0.S(T(length), (List) f1.E(t, U(iS0)), writer, true);
                    break;
                case 41:
                    y0.R(T(length), (List) f1.E(t, U(iS0)), writer, true);
                    break;
                case 42:
                    y0.N(T(length), (List) f1.E(t, U(iS0)), writer, true);
                    break;
                case 43:
                    y0.d0(T(length), (List) f1.E(t, U(iS0)), writer, true);
                    break;
                case 44:
                    y0.Q(T(length), (List) f1.E(t, U(iS0)), writer, true);
                    break;
                case 45:
                    y0.Y(T(length), (List) f1.E(t, U(iS0)), writer, true);
                    break;
                case 46:
                    y0.Z(T(length), (List) f1.E(t, U(iS0)), writer, true);
                    break;
                case 47:
                    y0.a0(T(length), (List) f1.E(t, U(iS0)), writer, true);
                    break;
                case 48:
                    y0.b0(T(length), (List) f1.E(t, U(iS0)), writer, true);
                    break;
                case 49:
                    y0.U(T(length), (List) f1.E(t, U(iS0)), writer, u(length));
                    break;
                case 50:
                    w0(writer, iT, f1.E(t, U(iS0)), length);
                    break;
                case 51:
                    if (H(t, iT, length)) {
                        writer.t(iT, W(t, U(iS0)));
                    }
                    break;
                case 52:
                    if (H(t, iT, length)) {
                        writer.H(iT, X(t, U(iS0)));
                    }
                    break;
                case 53:
                    if (H(t, iT, length)) {
                        writer.z(iT, Z(t, U(iS0)));
                    }
                    break;
                case 54:
                    if (H(t, iT, length)) {
                        writer.g(iT, Z(t, U(iS0)));
                    }
                    break;
                case 55:
                    if (H(t, iT, length)) {
                        writer.k(iT, Y(t, U(iS0)));
                    }
                    break;
                case 56:
                    if (H(t, iT, length)) {
                        writer.x(iT, Z(t, U(iS0)));
                    }
                    break;
                case 57:
                    if (H(t, iT, length)) {
                        writer.d(iT, Y(t, U(iS0)));
                    }
                    break;
                case 58:
                    if (H(t, iT, length)) {
                        writer.A(iT, V(t, U(iS0)));
                    }
                    break;
                case 59:
                    if (H(t, iT, length)) {
                        x0(iT, f1.E(t, U(iS0)), writer);
                    }
                    break;
                case 60:
                    if (H(t, iT, length)) {
                        writer.w(iT, f1.E(t, U(iS0)), u(length));
                    }
                    break;
                case 61:
                    if (H(t, iT, length)) {
                        writer.j(iT, (ByteString) f1.E(t, U(iS0)));
                    }
                    break;
                case 62:
                    if (H(t, iT, length)) {
                        writer.s(iT, Y(t, U(iS0)));
                    }
                    break;
                case 63:
                    if (H(t, iT, length)) {
                        writer.K(iT, Y(t, U(iS0)));
                    }
                    break;
                case 64:
                    if (H(t, iT, length)) {
                        writer.B(iT, Y(t, U(iS0)));
                    }
                    break;
                case 65:
                    if (H(t, iT, length)) {
                        writer.l(iT, Z(t, U(iS0)));
                    }
                    break;
                case 66:
                    if (H(t, iT, length)) {
                        writer.N(iT, Y(t, U(iS0)));
                    }
                    break;
                case 67:
                    if (H(t, iT, length)) {
                        writer.p(iT, Z(t, U(iS0)));
                    }
                    break;
                case 68:
                    if (H(t, iT, length)) {
                        writer.i(iT, f1.E(t, U(iS0)), u(length));
                    }
                    break;
            }
        }
        while (entry != null) {
            this.p.j(writer, entry);
            entry = itG.hasNext() ? (Map.Entry) itG.next() : null;
        }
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
    */
    int c0(T t, byte[] bArr, int i, int i2, int i3, e.b bVar) throws IOException {
        Unsafe unsafe;
        int i4;
        m0<T> m0Var;
        T t2;
        int i5;
        int iH;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int iL;
        int i19;
        m0<T> m0Var2 = this;
        T t3 = t;
        byte[] bArr2 = bArr;
        int i20 = i2;
        int i21 = i3;
        e.b bVar2 = bVar;
        Unsafe unsafe2 = s;
        int iG = i;
        int i22 = -1;
        int i23 = 0;
        int i24 = 0;
        int i25 = 0;
        int i26 = -1;
        while (true) {
            if (iG < i20) {
                int i27 = iG + 1;
                byte b2 = bArr2[iG];
                if (b2 < 0) {
                    iH = e.H(b2, bArr2, i27, bVar2);
                    i5 = bVar2.f11703a;
                } else {
                    i5 = b2;
                    iH = i27;
                }
                int i28 = i5 >>> 3;
                int i29 = i5 & 7;
                int iG0 = i28 > i22 ? m0Var2.g0(i28, i23 / 3) : m0Var2.f0(i28);
                if (iG0 == -1) {
                    i6 = i28;
                    i7 = iH;
                    i8 = i5;
                    i9 = i25;
                    i10 = i26;
                    unsafe = unsafe2;
                    i11 = i21;
                    i12 = 0;
                } else {
                    int i30 = m0Var2.f11738a[iG0 + 1];
                    int iR0 = r0(i30);
                    long jU = U(i30);
                    int i31 = i5;
                    if (iR0 <= 17) {
                        int i32 = m0Var2.f11738a[iG0 + 2];
                        int i33 = 1 << (i32 >>> 20);
                        int i34 = i32 & 1048575;
                        if (i34 != i26) {
                            i15 = iG0;
                            if (i26 != -1) {
                                unsafe2.putInt(t3, i26, i25);
                            }
                            i25 = unsafe2.getInt(t3, i34);
                            i26 = i34;
                        } else {
                            i15 = iG0;
                        }
                        switch (iR0) {
                            case 0:
                                i16 = i15;
                                i17 = i31;
                                i6 = i28;
                                bArr2 = bArr;
                                i18 = iH;
                                if (i29 == 1) {
                                    f1.P(t3, jU, e.d(bArr2, i18));
                                    iG = i18 + 8;
                                    i25 |= i33;
                                    i21 = i3;
                                    i23 = i16;
                                    i24 = i17;
                                    i22 = i6;
                                    i20 = i2;
                                } else {
                                    i11 = i3;
                                    i9 = i25;
                                    i10 = i26;
                                    i12 = i16;
                                    unsafe = unsafe2;
                                    i7 = i18;
                                    i8 = i17;
                                }
                                break;
                            case 1:
                                i16 = i15;
                                i17 = i31;
                                i6 = i28;
                                bArr2 = bArr;
                                i18 = iH;
                                if (i29 == 5) {
                                    f1.Q(t3, jU, e.l(bArr2, i18));
                                    iG = i18 + 4;
                                    i25 |= i33;
                                    i21 = i3;
                                    i23 = i16;
                                    i24 = i17;
                                    i22 = i6;
                                    i20 = i2;
                                } else {
                                    i11 = i3;
                                    i9 = i25;
                                    i10 = i26;
                                    i12 = i16;
                                    unsafe = unsafe2;
                                    i7 = i18;
                                    i8 = i17;
                                }
                                break;
                            case 2:
                            case 3:
                                i16 = i15;
                                i17 = i31;
                                i6 = i28;
                                bArr2 = bArr;
                                i18 = iH;
                                if (i29 == 0) {
                                    iL = e.L(bArr2, i18, bVar2);
                                    unsafe2.putLong(t, jU, bVar2.f11704b);
                                    i25 |= i33;
                                    i23 = i16;
                                    iG = iL;
                                    i24 = i17;
                                    i22 = i6;
                                    i20 = i2;
                                    i21 = i3;
                                } else {
                                    i11 = i3;
                                    i9 = i25;
                                    i10 = i26;
                                    i12 = i16;
                                    unsafe = unsafe2;
                                    i7 = i18;
                                    i8 = i17;
                                }
                                break;
                            case 4:
                            case 11:
                                i16 = i15;
                                i17 = i31;
                                i6 = i28;
                                bArr2 = bArr;
                                i18 = iH;
                                if (i29 == 0) {
                                    iG = e.I(bArr2, i18, bVar2);
                                    unsafe2.putInt(t3, jU, bVar2.f11703a);
                                    i25 |= i33;
                                    i21 = i3;
                                    i23 = i16;
                                    i24 = i17;
                                    i22 = i6;
                                    i20 = i2;
                                } else {
                                    i11 = i3;
                                    i9 = i25;
                                    i10 = i26;
                                    i12 = i16;
                                    unsafe = unsafe2;
                                    i7 = i18;
                                    i8 = i17;
                                }
                                break;
                            case 5:
                            case 14:
                                i16 = i15;
                                i17 = i31;
                                i6 = i28;
                                bArr2 = bArr;
                                if (i29 == 1) {
                                    i18 = iH;
                                    unsafe2.putLong(t, jU, e.j(bArr2, iH));
                                    iG = i18 + 8;
                                    i25 |= i33;
                                    i21 = i3;
                                    i23 = i16;
                                    i24 = i17;
                                    i22 = i6;
                                    i20 = i2;
                                } else {
                                    i18 = iH;
                                    i11 = i3;
                                    i9 = i25;
                                    i10 = i26;
                                    i12 = i16;
                                    unsafe = unsafe2;
                                    i7 = i18;
                                    i8 = i17;
                                }
                                break;
                            case 6:
                            case 13:
                                i16 = i15;
                                i17 = i31;
                                i6 = i28;
                                bArr2 = bArr;
                                i19 = i2;
                                if (i29 == 5) {
                                    unsafe2.putInt(t3, jU, e.h(bArr2, iH));
                                    iG = iH + 4;
                                    i25 |= i33;
                                    i23 = i16;
                                    i24 = i17;
                                    i22 = i6;
                                    i20 = i19;
                                    i21 = i3;
                                } else {
                                    i18 = iH;
                                    i11 = i3;
                                    i9 = i25;
                                    i10 = i26;
                                    i12 = i16;
                                    unsafe = unsafe2;
                                    i7 = i18;
                                    i8 = i17;
                                }
                                break;
                            case 7:
                                i16 = i15;
                                i17 = i31;
                                i6 = i28;
                                bArr2 = bArr;
                                i19 = i2;
                                if (i29 == 0) {
                                    iG = e.L(bArr2, iH, bVar2);
                                    f1.J(t3, jU, bVar2.f11704b != 0);
                                    i25 |= i33;
                                    i23 = i16;
                                    i24 = i17;
                                    i22 = i6;
                                    i20 = i19;
                                    i21 = i3;
                                } else {
                                    i18 = iH;
                                    i11 = i3;
                                    i9 = i25;
                                    i10 = i26;
                                    i12 = i16;
                                    unsafe = unsafe2;
                                    i7 = i18;
                                    i8 = i17;
                                }
                                break;
                            case 8:
                                i16 = i15;
                                i17 = i31;
                                i6 = i28;
                                bArr2 = bArr;
                                i19 = i2;
                                if (i29 == 2) {
                                    iG = (i30 & 536870912) == 0 ? e.C(bArr2, iH, bVar2) : e.F(bArr2, iH, bVar2);
                                    unsafe2.putObject(t3, jU, bVar2.f11705c);
                                    i25 |= i33;
                                    i23 = i16;
                                    i24 = i17;
                                    i22 = i6;
                                    i20 = i19;
                                    i21 = i3;
                                } else {
                                    i18 = iH;
                                    i11 = i3;
                                    i9 = i25;
                                    i10 = i26;
                                    i12 = i16;
                                    unsafe = unsafe2;
                                    i7 = i18;
                                    i8 = i17;
                                }
                                break;
                            case 9:
                                i16 = i15;
                                i17 = i31;
                                i6 = i28;
                                bArr2 = bArr;
                                if (i29 == 2) {
                                    i19 = i2;
                                    iG = e.p(m0Var2.u(i16), bArr2, iH, i19, bVar2);
                                    if ((i25 & i33) == 0) {
                                        unsafe2.putObject(t3, jU, bVar2.f11705c);
                                    } else {
                                        unsafe2.putObject(t3, jU, x.h(unsafe2.getObject(t3, jU), bVar2.f11705c));
                                    }
                                    i25 |= i33;
                                    i23 = i16;
                                    i24 = i17;
                                    i22 = i6;
                                    i20 = i19;
                                    i21 = i3;
                                } else {
                                    i18 = iH;
                                    i11 = i3;
                                    i9 = i25;
                                    i10 = i26;
                                    i12 = i16;
                                    unsafe = unsafe2;
                                    i7 = i18;
                                    i8 = i17;
                                }
                                break;
                            case 10:
                                i16 = i15;
                                i17 = i31;
                                i6 = i28;
                                bArr2 = bArr;
                                if (i29 == 2) {
                                    iG = e.b(bArr2, iH, bVar2);
                                    unsafe2.putObject(t3, jU, bVar2.f11705c);
                                    i25 |= i33;
                                    i21 = i3;
                                    i23 = i16;
                                    i24 = i17;
                                    i22 = i6;
                                    i20 = i2;
                                } else {
                                    i18 = iH;
                                    i11 = i3;
                                    i9 = i25;
                                    i10 = i26;
                                    i12 = i16;
                                    unsafe = unsafe2;
                                    i7 = i18;
                                    i8 = i17;
                                }
                                break;
                            case 12:
                                i16 = i15;
                                i17 = i31;
                                i6 = i28;
                                bArr2 = bArr;
                                if (i29 == 0) {
                                    iG = e.I(bArr2, iH, bVar2);
                                    int i35 = bVar2.f11703a;
                                    x.e eVarS = m0Var2.s(i16);
                                    if (eVarS == null || eVarS.a(i35)) {
                                        unsafe2.putInt(t3, jU, i35);
                                        i25 |= i33;
                                        i21 = i3;
                                        i23 = i16;
                                        i24 = i17;
                                        i22 = i6;
                                        i20 = i2;
                                    } else {
                                        v(t).n(i17, Long.valueOf(i35));
                                        i21 = i3;
                                        i23 = i16;
                                        i24 = i17;
                                        i22 = i6;
                                        i20 = i2;
                                    }
                                } else {
                                    i18 = iH;
                                    i11 = i3;
                                    i9 = i25;
                                    i10 = i26;
                                    i12 = i16;
                                    unsafe = unsafe2;
                                    i7 = i18;
                                    i8 = i17;
                                }
                                break;
                            case 15:
                                i16 = i15;
                                i17 = i31;
                                i6 = i28;
                                bArr2 = bArr;
                                if (i29 == 0) {
                                    iG = e.I(bArr2, iH, bVar2);
                                    unsafe2.putInt(t3, jU, i.b(bVar2.f11703a));
                                    i25 |= i33;
                                    i21 = i3;
                                    i23 = i16;
                                    i24 = i17;
                                    i22 = i6;
                                    i20 = i2;
                                } else {
                                    i18 = iH;
                                    i11 = i3;
                                    i9 = i25;
                                    i10 = i26;
                                    i12 = i16;
                                    unsafe = unsafe2;
                                    i7 = i18;
                                    i8 = i17;
                                }
                                break;
                            case 16:
                                i16 = i15;
                                i17 = i31;
                                i6 = i28;
                                if (i29 == 0) {
                                    bArr2 = bArr;
                                    iL = e.L(bArr2, iH, bVar2);
                                    unsafe2.putLong(t, jU, i.c(bVar2.f11704b));
                                    i25 |= i33;
                                    i23 = i16;
                                    iG = iL;
                                    i24 = i17;
                                    i22 = i6;
                                    i20 = i2;
                                    i21 = i3;
                                } else {
                                    i18 = iH;
                                    i11 = i3;
                                    i9 = i25;
                                    i10 = i26;
                                    i12 = i16;
                                    unsafe = unsafe2;
                                    i7 = i18;
                                    i8 = i17;
                                }
                                break;
                            case 17:
                                if (i29 == 3) {
                                    int i36 = i15;
                                    i16 = i36;
                                    i6 = i28;
                                    i17 = i31;
                                    iG = e.n(m0Var2.u(i36), bArr, iH, i2, (i28 << 3) | 4, bVar);
                                    if ((i25 & i33) == 0) {
                                        unsafe2.putObject(t3, jU, bVar2.f11705c);
                                    } else {
                                        unsafe2.putObject(t3, jU, x.h(unsafe2.getObject(t3, jU), bVar2.f11705c));
                                    }
                                    i25 |= i33;
                                    bArr2 = bArr;
                                    i21 = i3;
                                    i23 = i16;
                                    i24 = i17;
                                    i22 = i6;
                                    i20 = i2;
                                } else {
                                    i16 = i15;
                                    i17 = i31;
                                    i6 = i28;
                                    i18 = iH;
                                    i11 = i3;
                                    i9 = i25;
                                    i10 = i26;
                                    i12 = i16;
                                    unsafe = unsafe2;
                                    i7 = i18;
                                    i8 = i17;
                                }
                                break;
                            default:
                                i18 = iH;
                                i16 = i15;
                                i17 = i31;
                                i6 = i28;
                                i11 = i3;
                                i9 = i25;
                                i10 = i26;
                                i12 = i16;
                                unsafe = unsafe2;
                                i7 = i18;
                                i8 = i17;
                                break;
                        }
                    } else {
                        i6 = i28;
                        bArr2 = bArr;
                        int i37 = iH;
                        if (iR0 != 27) {
                            i12 = iG0;
                            i9 = i25;
                            if (iR0 <= 49) {
                                i10 = i26;
                                unsafe = unsafe2;
                                i14 = i31;
                                iG = e0(t, bArr, i37, i2, i31, i6, i29, i12, i30, iR0, jU, bVar);
                            } else {
                                unsafe = unsafe2;
                                i13 = i37;
                                i14 = i31;
                                i10 = i26;
                                if (iR0 != 50) {
                                    iG = b0(t, bArr, i13, i2, i14, i6, i29, i30, iR0, jU, i12, bVar);
                                } else if (i29 == 2) {
                                    iG = a0(t, bArr, i13, i2, i12, jU, bVar);
                                }
                            }
                        } else if (i29 == 2) {
                            x.j jVarB2 = (x.j) unsafe2.getObject(t3, jU);
                            if (!jVarB2.F()) {
                                int size = jVarB2.size();
                                jVarB2 = jVarB2.b2(size == 0 ? 10 : size * 2);
                                unsafe2.putObject(t3, jU, jVarB2);
                            }
                            iG = e.q(m0Var2.u(iG0), i31, bArr, i37, i2, jVarB2, bVar);
                            i21 = i3;
                            i24 = i31;
                            i22 = i6;
                            i23 = iG0;
                            i25 = i25;
                            i20 = i2;
                        } else {
                            i12 = iG0;
                            i9 = i25;
                            i10 = i26;
                            unsafe = unsafe2;
                            i13 = i37;
                            i14 = i31;
                        }
                        i11 = i3;
                        i7 = i13;
                        i8 = i14;
                    }
                }
                if (i8 != i11 || i11 == 0) {
                    int i38 = i11;
                    iG = (!this.f || bVar.d == o.b()) ? e.G(i8, bArr, i7, i2, v(t), bVar) : e.g(i8, bArr, i7, i2, t, this.e, this.o, bVar);
                    t3 = t;
                    bArr2 = bArr;
                    i20 = i2;
                    i24 = i8;
                    m0Var2 = this;
                    bVar2 = bVar;
                    i22 = i6;
                    i26 = i10;
                    i23 = i12;
                    i25 = i9;
                    i21 = i38;
                    unsafe2 = unsafe;
                } else {
                    m0Var = this;
                    i4 = i11;
                    iG = i7;
                    i24 = i8;
                    i26 = i10;
                    i25 = i9;
                }
            } else {
                unsafe = unsafe2;
                i4 = i21;
                m0Var = m0Var2;
            }
        }
        if (i26 != -1) {
            t2 = t;
            unsafe.putInt(t2, i26, i25);
        } else {
            t2 = t;
        }
        d1 d1Var = null;
        for (int i39 = m0Var.k; i39 < m0Var.l; i39++) {
            d1Var = (d1) m0Var.p(t2, m0Var.j[i39], d1Var, m0Var.o);
        }
        if (d1Var != null) {
            m0Var.o.o(t2, d1Var);
        }
        if (i4 == 0) {
            if (iG != i2) {
                throw InvalidProtocolBufferException.parseFailure();
            }
        } else if (iG > i2 || i24 != i4) {
            throw InvalidProtocolBufferException.parseFailure();
        }
        return iG;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0078  */
    @Override // com.google.protobuf.w0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(T t) {
        int i;
        int i2 = -1;
        int i3 = 0;
        for (int i4 = 0; i4 < this.k; i4++) {
            int i5 = this.j[i4];
            int iT = T(i5);
            int iS0 = s0(i5);
            if (this.h) {
                i = 0;
            } else {
                int i6 = this.f11738a[i5 + 2];
                int i7 = 1048575 & i6;
                i = 1 << (i6 >>> 20);
                if (i7 != i2) {
                    i3 = s.getInt(t, i7);
                    i2 = i7;
                }
            }
            if (I(iS0) && !C(t, i5, i3, i)) {
                return false;
            }
            int iR0 = r0(iS0);
            if (iR0 == 9 || iR0 == 17) {
                if (C(t, i5, i3, i) && !D(t, iS0, u(i5))) {
                    return false;
                }
            } else if (iR0 == 27) {
                if (!E(t, iS0, i5)) {
                    return false;
                }
            } else if (iR0 == 60 || iR0 == 68) {
                if (H(t, iT, i5) && !D(t, iS0, u(i5))) {
                    return false;
                }
            } else if (iR0 != 49) {
                if (iR0 == 50 && !F(t, iS0, i5)) {
                    return false;
                }
            }
        }
        return !this.f || this.p.c(t).p();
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
