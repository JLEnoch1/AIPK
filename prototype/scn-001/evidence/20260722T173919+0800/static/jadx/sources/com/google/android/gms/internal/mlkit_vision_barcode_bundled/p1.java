package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import defpackage.k06;
import defpackage.p26;
import defpackage.r06;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes3.dex */
final class p1<T> implements a2<T> {
    private static final int[] l = new int[0];
    private static final Unsafe m = r2.l();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f10837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object[] f10838b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f10839c;
    private final int d;
    private final p26 e;
    private final boolean f;
    private final int[] g;
    private final int h;
    private final int i;
    private final k2 j;
    private final l0 k;

    private p1(int[] iArr, Object[] objArr, int i, int i2, p26 p26Var, boolean z, int[] iArr2, int i3, int i4, r1 r1Var, d1 d1Var, k2 k2Var, l0 l0Var, k1 k1Var) {
        this.f10837a = iArr;
        this.f10838b = objArr;
        this.f10839c = i;
        this.d = i2;
        boolean z2 = false;
        if (l0Var != null && (p26Var instanceof u0)) {
            z2 = true;
        }
        this.f = z2;
        this.g = iArr2;
        this.h = i3;
        this.i = i4;
        this.j = k2Var;
        this.k = l0Var;
        this.e = p26Var;
    }

    private final k06 A(int i) {
        int i2 = i / 3;
        return (k06) this.f10838b[i2 + i2 + 1];
    }

    private final a2 B(int i) {
        Object[] objArr = this.f10838b;
        int i2 = i / 3;
        int i3 = i2 + i2;
        a2 a2Var = (a2) objArr[i3];
        if (a2Var != null) {
            return a2Var;
        }
        a2 a2VarB = t1.a().b((Class) objArr[i3 + 1]);
        this.f10838b[i3] = a2VarB;
        return a2VarB;
    }

    private final Object C(int i) {
        int i2 = i / 3;
        return this.f10838b[i2 + i2];
    }

    private final Object D(Object obj, int i) {
        a2 a2VarB = B(i);
        int iY = y(i) & 1048575;
        if (!i(obj, i)) {
            return a2VarB.F();
        }
        Object object = m.getObject(obj, iY);
        if (l(object)) {
            return object;
        }
        Object objF = a2VarB.F();
        if (object != null) {
            a2VarB.K(objF, object);
        }
        return objF;
    }

    private final Object E(Object obj, int i, int i2) {
        a2 a2VarB = B(i2);
        if (!m(obj, i, i2)) {
            return a2VarB.F();
        }
        Object object = m.getObject(obj, y(i2) & 1048575);
        if (l(object)) {
            return object;
        }
        Object objF = a2VarB.F();
        if (object != null) {
            a2VarB.K(objF, object);
        }
        return objF;
    }

    private static Field O(Class cls, String str) {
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

    private static void a(Object obj) {
        if (!l(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    private final void b(Object obj, Object obj2, int i) {
        if (i(obj2, i)) {
            int iY = y(i) & 1048575;
            Unsafe unsafe = m;
            long j = iY;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.f10837a[i] + " is present but null: " + obj2.toString());
            }
            a2 a2VarB = B(i);
            if (!i(obj, i)) {
                if (l(object)) {
                    Object objF = a2VarB.F();
                    a2VarB.K(objF, object);
                    unsafe.putObject(obj, j, objF);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                d(obj, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!l(object2)) {
                Object objF2 = a2VarB.F();
                a2VarB.K(objF2, object2);
                unsafe.putObject(obj, j, objF2);
                object2 = objF2;
            }
            a2VarB.K(object2, object);
        }
    }

    private final void c(Object obj, Object obj2, int i) {
        int i2 = this.f10837a[i];
        if (m(obj2, i2, i)) {
            int iY = y(i) & 1048575;
            Unsafe unsafe = m;
            long j = iY;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.f10837a[i] + " is present but null: " + obj2.toString());
            }
            a2 a2VarB = B(i);
            if (!m(obj, i2, i)) {
                if (l(object)) {
                    Object objF = a2VarB.F();
                    a2VarB.K(objF, object);
                    unsafe.putObject(obj, j, objF);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                e(obj, i2, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!l(object2)) {
                Object objF2 = a2VarB.F();
                a2VarB.K(objF2, object2);
                unsafe.putObject(obj, j, objF2);
                object2 = objF2;
            }
            a2VarB.K(object2, object);
        }
    }

    private final void d(Object obj, int i) {
        int iV = v(i);
        long j = 1048575 & iV;
        if (j == 1048575) {
            return;
        }
        r2.v(obj, j, (1 << (iV >>> 20)) | r2.h(obj, j));
    }

    private final void e(Object obj, int i, int i2) {
        r2.v(obj, v(i2) & 1048575, i);
    }

    private final void f(Object obj, int i, Object obj2) {
        m.putObject(obj, y(i) & 1048575, obj2);
        d(obj, i);
    }

    private final void g(Object obj, int i, int i2, Object obj2) {
        m.putObject(obj, y(i2) & 1048575, obj2);
        e(obj, i, i2);
    }

    private final boolean h(Object obj, Object obj2, int i) {
        return i(obj, i) == i(obj2, i);
    }

    private final boolean i(Object obj, int i) {
        int iV = v(i);
        long j = iV & 1048575;
        if (j != 1048575) {
            return (r2.h(obj, j) & (1 << (iV >>> 20))) != 0;
        }
        int iY = y(i);
        long j2 = iY & 1048575;
        switch (x(iY)) {
            case 0:
                return Double.doubleToRawLongBits(r2.f(obj, j2)) != 0;
            case 1:
                return Float.floatToRawIntBits(r2.g(obj, j2)) != 0;
            case 2:
                return r2.i(obj, j2) != 0;
            case 3:
                return r2.i(obj, j2) != 0;
            case 4:
                return r2.h(obj, j2) != 0;
            case 5:
                return r2.i(obj, j2) != 0;
            case 6:
                return r2.h(obj, j2) != 0;
            case 7:
                return r2.B(obj, j2);
            case 8:
                Object objK = r2.k(obj, j2);
                if (objK instanceof String) {
                    return !((String) objK).isEmpty();
                }
                if (objK instanceof zzdf) {
                    return !zzdf.zzb.equals(objK);
                }
                throw new IllegalArgumentException();
            case 9:
                return r2.k(obj, j2) != null;
            case 10:
                return !zzdf.zzb.equals(r2.k(obj, j2));
            case 11:
                return r2.h(obj, j2) != 0;
            case 12:
                return r2.h(obj, j2) != 0;
            case 13:
                return r2.h(obj, j2) != 0;
            case 14:
                return r2.i(obj, j2) != 0;
            case 15:
                return r2.h(obj, j2) != 0;
            case 16:
                return r2.i(obj, j2) != 0;
            case 17:
                return r2.k(obj, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean j(Object obj, int i, int i2, int i3, int i4) {
        return i2 == 1048575 ? i(obj, i) : (i3 & i4) != 0;
    }

    private static boolean k(Object obj, int i, a2 a2Var) {
        return a2Var.N(r2.k(obj, i & 1048575));
    }

    private static boolean l(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof x0) {
            return ((x0) obj).C();
        }
        return true;
    }

    private final boolean m(Object obj, int i, int i2) {
        return r2.h(obj, (long) (v(i2) & 1048575)) == i;
    }

    private static boolean n(Object obj, long j) {
        return ((Boolean) r2.k(obj, j)).booleanValue();
    }

    private static final void o(int i, Object obj, x2 x2Var) throws IOException {
        if (obj instanceof String) {
            x2Var.b(i, (String) obj);
        } else {
            x2Var.j(i, (zzdf) obj);
        }
    }

    static l2 q(Object obj) {
        x0 x0Var = (x0) obj;
        l2 l2Var = x0Var.zzc;
        if (l2Var != l2.c()) {
            return l2Var;
        }
        l2 l2VarF = l2.f();
        x0Var.zzc = l2VarF;
        return l2VarF;
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0397  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static com.google.android.gms.internal.mlkit_vision_barcode_bundled.p1 r(java.lang.Class r33, com.google.android.gms.internal.mlkit_vision_barcode_bundled.m1 r34, com.google.android.gms.internal.mlkit_vision_barcode_bundled.r1 r35, com.google.android.gms.internal.mlkit_vision_barcode_bundled.d1 r36, com.google.android.gms.internal.mlkit_vision_barcode_bundled.k2 r37, com.google.android.gms.internal.mlkit_vision_barcode_bundled.l0 r38, com.google.android.gms.internal.mlkit_vision_barcode_bundled.k1 r39) {
        /*
            Method dump skipped, instruction units count: 1043
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.mlkit_vision_barcode_bundled.p1.r(java.lang.Class, com.google.android.gms.internal.mlkit_vision_barcode_bundled.m1, com.google.android.gms.internal.mlkit_vision_barcode_bundled.r1, com.google.android.gms.internal.mlkit_vision_barcode_bundled.d1, com.google.android.gms.internal.mlkit_vision_barcode_bundled.k2, com.google.android.gms.internal.mlkit_vision_barcode_bundled.l0, com.google.android.gms.internal.mlkit_vision_barcode_bundled.k1):com.google.android.gms.internal.mlkit_vision_barcode_bundled.p1");
    }

    private static double s(Object obj, long j) {
        return ((Double) r2.k(obj, j)).doubleValue();
    }

    private static float t(Object obj, long j) {
        return ((Float) r2.k(obj, j)).floatValue();
    }

    private static int u(Object obj, long j) {
        return ((Integer) r2.k(obj, j)).intValue();
    }

    private final int v(int i) {
        return this.f10837a[i + 2];
    }

    private final int w(int i, int i2) {
        int length = (this.f10837a.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = this.f10837a[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    private static int x(int i) {
        return (i >>> 20) & 255;
    }

    private final int y(int i) {
        return this.f10837a[i + 1];
    }

    private static long z(Object obj, long j) {
        return ((Long) r2.k(obj, j)).longValue();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.a2
    public final Object F() {
        return ((x0) this.e).o();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0071  */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.a2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void G(java.lang.Object r8) {
        /*
            Method dump skipped, instruction units count: 222
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.mlkit_vision_barcode_bundled.p1.G(java.lang.Object):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0023  */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.a2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void H(java.lang.Object r24, com.google.android.gms.internal.mlkit_vision_barcode_bundled.x2 r25) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1910
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.mlkit_vision_barcode_bundled.p1.H(java.lang.Object, com.google.android.gms.internal.mlkit_vision_barcode_bundled.x2):void");
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.a2
    public final int I(Object obj) {
        int i;
        long jDoubleToLongBits;
        int i2;
        int iFloatToIntBits;
        int i3;
        int i4 = 0;
        for (int i5 = 0; i5 < this.f10837a.length; i5 += 3) {
            int iY = y(i5);
            int[] iArr = this.f10837a;
            int i6 = 1048575 & iY;
            int iX = x(iY);
            int i7 = iArr[i5];
            long j = i6;
            int iHashCode = 37;
            switch (iX) {
                case 0:
                    i = i4 * 53;
                    jDoubleToLongBits = Double.doubleToLongBits(r2.f(obj, j));
                    byte[] bArr = z0.f10889b;
                    i4 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 1:
                    i2 = i4 * 53;
                    iFloatToIntBits = Float.floatToIntBits(r2.g(obj, j));
                    i4 = i2 + iFloatToIntBits;
                    break;
                case 2:
                    i = i4 * 53;
                    jDoubleToLongBits = r2.i(obj, j);
                    byte[] bArr2 = z0.f10889b;
                    i4 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 3:
                    i = i4 * 53;
                    jDoubleToLongBits = r2.i(obj, j);
                    byte[] bArr3 = z0.f10889b;
                    i4 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 4:
                    i2 = i4 * 53;
                    iFloatToIntBits = r2.h(obj, j);
                    i4 = i2 + iFloatToIntBits;
                    break;
                case 5:
                    i = i4 * 53;
                    jDoubleToLongBits = r2.i(obj, j);
                    byte[] bArr4 = z0.f10889b;
                    i4 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 6:
                    i2 = i4 * 53;
                    iFloatToIntBits = r2.h(obj, j);
                    i4 = i2 + iFloatToIntBits;
                    break;
                case 7:
                    i2 = i4 * 53;
                    iFloatToIntBits = z0.a(r2.B(obj, j));
                    i4 = i2 + iFloatToIntBits;
                    break;
                case 8:
                    i2 = i4 * 53;
                    iFloatToIntBits = ((String) r2.k(obj, j)).hashCode();
                    i4 = i2 + iFloatToIntBits;
                    break;
                case 9:
                    i3 = i4 * 53;
                    Object objK = r2.k(obj, j);
                    if (objK != null) {
                        iHashCode = objK.hashCode();
                    }
                    i4 = i3 + iHashCode;
                    break;
                case 10:
                    i2 = i4 * 53;
                    iFloatToIntBits = r2.k(obj, j).hashCode();
                    i4 = i2 + iFloatToIntBits;
                    break;
                case 11:
                    i2 = i4 * 53;
                    iFloatToIntBits = r2.h(obj, j);
                    i4 = i2 + iFloatToIntBits;
                    break;
                case 12:
                    i2 = i4 * 53;
                    iFloatToIntBits = r2.h(obj, j);
                    i4 = i2 + iFloatToIntBits;
                    break;
                case 13:
                    i2 = i4 * 53;
                    iFloatToIntBits = r2.h(obj, j);
                    i4 = i2 + iFloatToIntBits;
                    break;
                case 14:
                    i = i4 * 53;
                    jDoubleToLongBits = r2.i(obj, j);
                    byte[] bArr5 = z0.f10889b;
                    i4 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 15:
                    i2 = i4 * 53;
                    iFloatToIntBits = r2.h(obj, j);
                    i4 = i2 + iFloatToIntBits;
                    break;
                case 16:
                    i = i4 * 53;
                    jDoubleToLongBits = r2.i(obj, j);
                    byte[] bArr6 = z0.f10889b;
                    i4 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 17:
                    i3 = i4 * 53;
                    Object objK2 = r2.k(obj, j);
                    if (objK2 != null) {
                        iHashCode = objK2.hashCode();
                    }
                    i4 = i3 + iHashCode;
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
                    i2 = i4 * 53;
                    iFloatToIntBits = r2.k(obj, j).hashCode();
                    i4 = i2 + iFloatToIntBits;
                    break;
                case 50:
                    i2 = i4 * 53;
                    iFloatToIntBits = r2.k(obj, j).hashCode();
                    i4 = i2 + iFloatToIntBits;
                    break;
                case 51:
                    if (m(obj, i7, i5)) {
                        i = i4 * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(s(obj, j));
                        byte[] bArr7 = z0.f10889b;
                        i4 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 52:
                    if (m(obj, i7, i5)) {
                        i2 = i4 * 53;
                        iFloatToIntBits = Float.floatToIntBits(t(obj, j));
                        i4 = i2 + iFloatToIntBits;
                    }
                    break;
                case 53:
                    if (m(obj, i7, i5)) {
                        i = i4 * 53;
                        jDoubleToLongBits = z(obj, j);
                        byte[] bArr8 = z0.f10889b;
                        i4 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 54:
                    if (m(obj, i7, i5)) {
                        i = i4 * 53;
                        jDoubleToLongBits = z(obj, j);
                        byte[] bArr9 = z0.f10889b;
                        i4 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 55:
                    if (m(obj, i7, i5)) {
                        i2 = i4 * 53;
                        iFloatToIntBits = u(obj, j);
                        i4 = i2 + iFloatToIntBits;
                    }
                    break;
                case 56:
                    if (m(obj, i7, i5)) {
                        i = i4 * 53;
                        jDoubleToLongBits = z(obj, j);
                        byte[] bArr10 = z0.f10889b;
                        i4 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 57:
                    if (m(obj, i7, i5)) {
                        i2 = i4 * 53;
                        iFloatToIntBits = u(obj, j);
                        i4 = i2 + iFloatToIntBits;
                    }
                    break;
                case 58:
                    if (m(obj, i7, i5)) {
                        i2 = i4 * 53;
                        iFloatToIntBits = z0.a(n(obj, j));
                        i4 = i2 + iFloatToIntBits;
                    }
                    break;
                case 59:
                    if (m(obj, i7, i5)) {
                        i2 = i4 * 53;
                        iFloatToIntBits = ((String) r2.k(obj, j)).hashCode();
                        i4 = i2 + iFloatToIntBits;
                    }
                    break;
                case 60:
                    if (m(obj, i7, i5)) {
                        i2 = i4 * 53;
                        iFloatToIntBits = r2.k(obj, j).hashCode();
                        i4 = i2 + iFloatToIntBits;
                    }
                    break;
                case 61:
                    if (m(obj, i7, i5)) {
                        i2 = i4 * 53;
                        iFloatToIntBits = r2.k(obj, j).hashCode();
                        i4 = i2 + iFloatToIntBits;
                    }
                    break;
                case 62:
                    if (m(obj, i7, i5)) {
                        i2 = i4 * 53;
                        iFloatToIntBits = u(obj, j);
                        i4 = i2 + iFloatToIntBits;
                    }
                    break;
                case 63:
                    if (m(obj, i7, i5)) {
                        i2 = i4 * 53;
                        iFloatToIntBits = u(obj, j);
                        i4 = i2 + iFloatToIntBits;
                    }
                    break;
                case 64:
                    if (m(obj, i7, i5)) {
                        i2 = i4 * 53;
                        iFloatToIntBits = u(obj, j);
                        i4 = i2 + iFloatToIntBits;
                    }
                    break;
                case 65:
                    if (m(obj, i7, i5)) {
                        i = i4 * 53;
                        jDoubleToLongBits = z(obj, j);
                        byte[] bArr11 = z0.f10889b;
                        i4 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 66:
                    if (m(obj, i7, i5)) {
                        i2 = i4 * 53;
                        iFloatToIntBits = u(obj, j);
                        i4 = i2 + iFloatToIntBits;
                    }
                    break;
                case 67:
                    if (m(obj, i7, i5)) {
                        i = i4 * 53;
                        jDoubleToLongBits = z(obj, j);
                        byte[] bArr12 = z0.f10889b;
                        i4 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 68:
                    if (m(obj, i7, i5)) {
                        i2 = i4 * 53;
                        iFloatToIntBits = r2.k(obj, j).hashCode();
                        i4 = i2 + iFloatToIntBits;
                    }
                    break;
            }
        }
        int iHashCode2 = (i4 * 53) + ((x0) obj).zzc.hashCode();
        return this.f ? (iHashCode2 * 53) + ((u0) obj).zzb.f10831a.hashCode() : iHashCode2;
    }

    /* JADX WARN: Removed duplicated region for block: B:207:0x0555  */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.a2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int J(java.lang.Object r20) {
        /*
            Method dump skipped, instruction units count: 2202
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.mlkit_vision_barcode_bundled.p1.J(java.lang.Object):int");
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.a2
    public final void K(Object obj, Object obj2) {
        a(obj);
        obj2.getClass();
        for (int i = 0; i < this.f10837a.length; i += 3) {
            int iY = y(i);
            int i2 = 1048575 & iY;
            int[] iArr = this.f10837a;
            int iX = x(iY);
            int i3 = iArr[i];
            long j = i2;
            switch (iX) {
                case 0:
                    if (i(obj2, i)) {
                        r2.t(obj, j, r2.f(obj2, j));
                        d(obj, i);
                    }
                    break;
                case 1:
                    if (i(obj2, i)) {
                        r2.u(obj, j, r2.g(obj2, j));
                        d(obj, i);
                    }
                    break;
                case 2:
                    if (i(obj2, i)) {
                        r2.w(obj, j, r2.i(obj2, j));
                        d(obj, i);
                    }
                    break;
                case 3:
                    if (i(obj2, i)) {
                        r2.w(obj, j, r2.i(obj2, j));
                        d(obj, i);
                    }
                    break;
                case 4:
                    if (i(obj2, i)) {
                        r2.v(obj, j, r2.h(obj2, j));
                        d(obj, i);
                    }
                    break;
                case 5:
                    if (i(obj2, i)) {
                        r2.w(obj, j, r2.i(obj2, j));
                        d(obj, i);
                    }
                    break;
                case 6:
                    if (i(obj2, i)) {
                        r2.v(obj, j, r2.h(obj2, j));
                        d(obj, i);
                    }
                    break;
                case 7:
                    if (i(obj2, i)) {
                        r2.r(obj, j, r2.B(obj2, j));
                        d(obj, i);
                    }
                    break;
                case 8:
                    if (i(obj2, i)) {
                        r2.x(obj, j, r2.k(obj2, j));
                        d(obj, i);
                    }
                    break;
                case 9:
                    b(obj, obj2, i);
                    break;
                case 10:
                    if (i(obj2, i)) {
                        r2.x(obj, j, r2.k(obj2, j));
                        d(obj, i);
                    }
                    break;
                case 11:
                    if (i(obj2, i)) {
                        r2.v(obj, j, r2.h(obj2, j));
                        d(obj, i);
                    }
                    break;
                case 12:
                    if (i(obj2, i)) {
                        r2.v(obj, j, r2.h(obj2, j));
                        d(obj, i);
                    }
                    break;
                case 13:
                    if (i(obj2, i)) {
                        r2.v(obj, j, r2.h(obj2, j));
                        d(obj, i);
                    }
                    break;
                case 14:
                    if (i(obj2, i)) {
                        r2.w(obj, j, r2.i(obj2, j));
                        d(obj, i);
                    }
                    break;
                case 15:
                    if (i(obj2, i)) {
                        r2.v(obj, j, r2.h(obj2, j));
                        d(obj, i);
                    }
                    break;
                case 16:
                    if (i(obj2, i)) {
                        r2.w(obj, j, r2.i(obj2, j));
                        d(obj, i);
                    }
                    break;
                case 17:
                    b(obj, obj2, i);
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
                    r06 r06VarD = (r06) r2.k(obj, j);
                    r06 r06Var = (r06) r2.k(obj2, j);
                    int size = r06VarD.size();
                    int size2 = r06Var.size();
                    if (size > 0 && size2 > 0) {
                        if (!r06VarD.S()) {
                            r06VarD = r06VarD.d(size2 + size);
                        }
                        r06VarD.addAll(r06Var);
                    }
                    if (size > 0) {
                        r06Var = r06VarD;
                    }
                    r2.x(obj, j, r06Var);
                    break;
                case 50:
                    int i4 = c2.f10782b;
                    r2.x(obj, j, k1.a(r2.k(obj, j), r2.k(obj2, j)));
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
                    if (m(obj2, i3, i)) {
                        r2.x(obj, j, r2.k(obj2, j));
                        e(obj, i3, i);
                    }
                    break;
                case 60:
                    c(obj, obj2, i);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (m(obj2, i3, i)) {
                        r2.x(obj, j, r2.k(obj2, j));
                        e(obj, i3, i);
                    }
                    break;
                case 68:
                    c(obj, obj2, i);
                    break;
            }
        }
        c2.u(this.j, obj, obj2);
        if (this.f) {
            c2.t(this.k, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.a2
    public final boolean L(Object obj, Object obj2) {
        boolean zE;
        for (int i = 0; i < this.f10837a.length; i += 3) {
            int iY = y(i);
            long j = iY & 1048575;
            switch (x(iY)) {
                case 0:
                    if (!h(obj, obj2, i) || Double.doubleToLongBits(r2.f(obj, j)) != Double.doubleToLongBits(r2.f(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 1:
                    if (!h(obj, obj2, i) || Float.floatToIntBits(r2.g(obj, j)) != Float.floatToIntBits(r2.g(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 2:
                    if (!h(obj, obj2, i) || r2.i(obj, j) != r2.i(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 3:
                    if (!h(obj, obj2, i) || r2.i(obj, j) != r2.i(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 4:
                    if (!h(obj, obj2, i) || r2.h(obj, j) != r2.h(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 5:
                    if (!h(obj, obj2, i) || r2.i(obj, j) != r2.i(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 6:
                    if (!h(obj, obj2, i) || r2.h(obj, j) != r2.h(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 7:
                    if (!h(obj, obj2, i) || r2.B(obj, j) != r2.B(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 8:
                    if (!h(obj, obj2, i) || !c2.e(r2.k(obj, j), r2.k(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 9:
                    if (!h(obj, obj2, i) || !c2.e(r2.k(obj, j), r2.k(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 10:
                    if (!h(obj, obj2, i) || !c2.e(r2.k(obj, j), r2.k(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 11:
                    if (!h(obj, obj2, i) || r2.h(obj, j) != r2.h(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 12:
                    if (!h(obj, obj2, i) || r2.h(obj, j) != r2.h(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 13:
                    if (!h(obj, obj2, i) || r2.h(obj, j) != r2.h(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 14:
                    if (!h(obj, obj2, i) || r2.i(obj, j) != r2.i(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 15:
                    if (!h(obj, obj2, i) || r2.h(obj, j) != r2.h(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 16:
                    if (!h(obj, obj2, i) || r2.i(obj, j) != r2.i(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 17:
                    if (!h(obj, obj2, i) || !c2.e(r2.k(obj, j), r2.k(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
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
                    zE = c2.e(r2.k(obj, j), r2.k(obj2, j));
                    break;
                case 50:
                    zE = c2.e(r2.k(obj, j), r2.k(obj2, j));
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
                case 60:
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                case 68:
                    long jV = v(i) & 1048575;
                    if (r2.h(obj, jV) != r2.h(obj2, jV) || !c2.e(r2.k(obj, j), r2.k(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                default:
                    break;
            }
            if (!zE) {
                return false;
            }
        }
        if (!((x0) obj).zzc.equals(((x0) obj2).zzc)) {
            return false;
        }
        if (this.f) {
            return ((u0) obj).zzb.equals(((u0) obj2).zzb);
        }
        return true;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.a2
    public final void M(Object obj, byte[] bArr, int i, int i2, x xVar) throws IOException {
        p(obj, bArr, i, i2, 0, xVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x009d  */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.a2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean N(java.lang.Object r18) {
        /*
            Method dump skipped, instruction units count: 247
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.mlkit_vision_barcode_bundled.p1.N(java.lang.Object):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:446:0x0a12 A[PHI: r0 r8 r10 r11 r12 r13 r24
      0x0a12: PHI (r0v61 int) = (r0v14 int), (r0v16 int), (r0v19 int), (r0v26 int), (r0v41 int), (r0v54 int), (r0v55 int), (r0v64 int) binds: [B:436:0x09c8, B:420:0x0967, B:403:0x090c, B:393:0x08d8, B:276:0x06c1, B:241:0x0610, B:327:0x079d, B:173:0x047d] A[DONT_GENERATE, DONT_INLINE]
      0x0a12: PHI (r8v86 int) = (r8v54 int), (r8v55 int), (r8v57 int), (r8v61 int), (r8v71 int), (r8v79 int), (r8v80 int), (r8v89 int) binds: [B:436:0x09c8, B:420:0x0967, B:403:0x090c, B:393:0x08d8, B:276:0x06c1, B:241:0x0610, B:327:0x079d, B:173:0x047d] A[DONT_GENERATE, DONT_INLINE]
      0x0a12: PHI (r10v77 int) = (r10v44 int), (r10v45 int), (r10v47 int), (r10v51 int), (r10v60 int), (r10v66 int), (r10v68 int), (r10v80 int) binds: [B:436:0x09c8, B:420:0x0967, B:403:0x090c, B:393:0x08d8, B:276:0x06c1, B:241:0x0610, B:327:0x079d, B:173:0x047d] A[DONT_GENERATE, DONT_INLINE]
      0x0a12: PHI (r11v49 com.google.android.gms.internal.mlkit_vision_barcode_bundled.x) = 
      (r11v11 com.google.android.gms.internal.mlkit_vision_barcode_bundled.x)
      (r11v12 com.google.android.gms.internal.mlkit_vision_barcode_bundled.x)
      (r11v14 com.google.android.gms.internal.mlkit_vision_barcode_bundled.x)
      (r11v18 com.google.android.gms.internal.mlkit_vision_barcode_bundled.x)
      (r11v34 com.google.android.gms.internal.mlkit_vision_barcode_bundled.x)
      (r11v40 com.google.android.gms.internal.mlkit_vision_barcode_bundled.x)
      (r11v42 com.google.android.gms.internal.mlkit_vision_barcode_bundled.x)
      (r11v52 com.google.android.gms.internal.mlkit_vision_barcode_bundled.x)
     binds: [B:436:0x09c8, B:420:0x0967, B:403:0x090c, B:393:0x08d8, B:276:0x06c1, B:241:0x0610, B:327:0x079d, B:173:0x047d] A[DONT_GENERATE, DONT_INLINE]
      0x0a12: PHI (r12v63 com.google.android.gms.internal.mlkit_vision_barcode_bundled.p1<T>) = 
      (r12v14 com.google.android.gms.internal.mlkit_vision_barcode_bundled.p1<T>)
      (r12v15 com.google.android.gms.internal.mlkit_vision_barcode_bundled.p1<T>)
      (r12v17 com.google.android.gms.internal.mlkit_vision_barcode_bundled.p1<T>)
      (r12v27 com.google.android.gms.internal.mlkit_vision_barcode_bundled.p1<T>)
      (r12v45 com.google.android.gms.internal.mlkit_vision_barcode_bundled.p1<T>)
      (r12v51 com.google.android.gms.internal.mlkit_vision_barcode_bundled.p1<T>)
      (r12v55 com.google.android.gms.internal.mlkit_vision_barcode_bundled.p1<T>)
      (r12v66 com.google.android.gms.internal.mlkit_vision_barcode_bundled.p1<T>)
     binds: [B:436:0x09c8, B:420:0x0967, B:403:0x090c, B:393:0x08d8, B:276:0x06c1, B:241:0x0610, B:327:0x079d, B:173:0x047d] A[DONT_GENERATE, DONT_INLINE]
      0x0a12: PHI (r13v62 int) = (r13v39 int), (r13v40 int), (r13v42 int), (r13v46 int), (r13v53 int), (r13v55 int), (r13v56 int), (r13v65 int) binds: [B:436:0x09c8, B:420:0x0967, B:403:0x090c, B:393:0x08d8, B:276:0x06c1, B:241:0x0610, B:327:0x079d, B:173:0x047d] A[DONT_GENERATE, DONT_INLINE]
      0x0a12: PHI (r24v21 sun.misc.Unsafe) = 
      (r24v14 sun.misc.Unsafe)
      (r24v14 sun.misc.Unsafe)
      (r24v14 sun.misc.Unsafe)
      (r24v14 sun.misc.Unsafe)
      (r24v17 sun.misc.Unsafe)
      (r24v14 sun.misc.Unsafe)
      (r24v14 sun.misc.Unsafe)
      (r24v14 sun.misc.Unsafe)
     binds: [B:436:0x09c8, B:420:0x0967, B:403:0x090c, B:393:0x08d8, B:276:0x06c1, B:241:0x0610, B:327:0x079d, B:173:0x047d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:534:0x0c8d A[PHI: r1 r4 r8 r29
      0x0c8d: PHI (r1v175 int) = 
      (r1v147 int)
      (r1v148 int)
      (r1v149 int)
      (r1v150 int)
      (r1v151 int)
      (r1v152 int)
      (r1v153 int)
      (r1v154 int)
      (r1v161 int)
      (r1v166 int)
      (r1v176 int)
     binds: [B:532:0x0c76, B:529:0x0c5a, B:526:0x0c42, B:523:0x0c2b, B:520:0x0c13, B:517:0x0bfa, B:510:0x0bd8, B:496:0x0ba1, B:494:0x0b95, B:475:0x0aff, B:462:0x0a7e] A[DONT_GENERATE, DONT_INLINE]
      0x0c8d: PHI (r4v109 com.google.android.gms.internal.mlkit_vision_barcode_bundled.x) = 
      (r4v85 com.google.android.gms.internal.mlkit_vision_barcode_bundled.x)
      (r4v86 com.google.android.gms.internal.mlkit_vision_barcode_bundled.x)
      (r4v87 com.google.android.gms.internal.mlkit_vision_barcode_bundled.x)
      (r4v88 com.google.android.gms.internal.mlkit_vision_barcode_bundled.x)
      (r4v89 com.google.android.gms.internal.mlkit_vision_barcode_bundled.x)
      (r4v90 com.google.android.gms.internal.mlkit_vision_barcode_bundled.x)
      (r4v91 com.google.android.gms.internal.mlkit_vision_barcode_bundled.x)
      (r4v92 com.google.android.gms.internal.mlkit_vision_barcode_bundled.x)
      (r4v97 com.google.android.gms.internal.mlkit_vision_barcode_bundled.x)
      (r4v101 com.google.android.gms.internal.mlkit_vision_barcode_bundled.x)
      (r4v110 com.google.android.gms.internal.mlkit_vision_barcode_bundled.x)
     binds: [B:532:0x0c76, B:529:0x0c5a, B:526:0x0c42, B:523:0x0c2b, B:520:0x0c13, B:517:0x0bfa, B:510:0x0bd8, B:496:0x0ba1, B:494:0x0b95, B:475:0x0aff, B:462:0x0a7e] A[DONT_GENERATE, DONT_INLINE]
      0x0c8d: PHI (r8v122 int) = 
      (r8v99 int)
      (r8v100 int)
      (r8v101 int)
      (r8v102 int)
      (r8v103 int)
      (r8v104 int)
      (r8v105 int)
      (r8v106 int)
      (r8v109 int)
      (r8v117 int)
      (r8v123 int)
     binds: [B:532:0x0c76, B:529:0x0c5a, B:526:0x0c42, B:523:0x0c2b, B:520:0x0c13, B:517:0x0bfa, B:510:0x0bd8, B:496:0x0ba1, B:494:0x0b95, B:475:0x0aff, B:462:0x0a7e] A[DONT_GENERATE, DONT_INLINE]
      0x0c8d: PHI (r29v16 int) = 
      (r29v8 int)
      (r29v8 int)
      (r29v8 int)
      (r29v8 int)
      (r29v8 int)
      (r29v8 int)
      (r29v8 int)
      (r29v8 int)
      (r29v10 int)
      (r29v12 int)
      (r29v8 int)
     binds: [B:532:0x0c76, B:529:0x0c5a, B:526:0x0c42, B:523:0x0c2b, B:520:0x0c13, B:517:0x0bfa, B:510:0x0bd8, B:496:0x0ba1, B:494:0x0b95, B:475:0x0aff, B:462:0x0a7e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:543:0x0cbf  */
    /* JADX WARN: Removed duplicated region for block: B:549:0x0d09  */
    /* JADX WARN: Removed duplicated region for block: B:613:0x0a15 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:616:0x0c90 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:618:0x0059 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:656:0x0a25 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:657:0x0ca5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0206  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final int p(java.lang.Object r38, byte[] r39, int r40, int r41, int r42, com.google.android.gms.internal.mlkit_vision_barcode_bundled.x r43) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 3616
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.mlkit_vision_barcode_bundled.p1.p(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.mlkit_vision_barcode_bundled.x):int");
    }
}
