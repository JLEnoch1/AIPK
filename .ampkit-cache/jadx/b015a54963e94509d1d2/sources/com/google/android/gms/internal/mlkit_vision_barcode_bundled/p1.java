package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import defpackage.h16;
import defpackage.jz5;
import defpackage.k06;
import defpackage.p26;
import defpackage.r06;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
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
    */
    static p1 r(Class cls, m1 m1Var, r1 r1Var, d1 d1Var, k2 k2Var, l0 l0Var, k1 k1Var) {
        int i;
        int iCharAt;
        int iCharAt2;
        int i2;
        int i3;
        int i4;
        int[] iArr;
        int i5;
        int i6;
        int i7;
        char cCharAt;
        int i8;
        char cCharAt2;
        int i9;
        char cCharAt3;
        int i10;
        char cCharAt4;
        int i11;
        char cCharAt5;
        int i12;
        char cCharAt6;
        int i13;
        char cCharAt7;
        int i14;
        char cCharAt8;
        int i15;
        int i16;
        int i17;
        int i18;
        v1 v1Var;
        String str;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i19;
        Class<?> cls2;
        int i20;
        int i21;
        Field fieldO;
        char cCharAt9;
        int i22;
        int i23;
        int i24;
        Object obj;
        Field fieldO2;
        Object obj2;
        Field fieldO3;
        int i25;
        char cCharAt10;
        int i26;
        char cCharAt11;
        int i27;
        char cCharAt12;
        int i28;
        char cCharAt13;
        if (!(m1Var instanceof v1)) {
            throw null;
        }
        v1 v1Var2 = (v1) m1Var;
        String strA = v1Var2.a();
        int length = strA.length();
        char c2 = 55296;
        if (strA.charAt(0) >= 55296) {
            int i29 = 1;
            while (true) {
                i = i29 + 1;
                if (strA.charAt(i29) < 55296) {
                    break;
                }
                i29 = i;
            }
        } else {
            i = 1;
        }
        int i30 = i + 1;
        int iCharAt3 = strA.charAt(i);
        if (iCharAt3 >= 55296) {
            int i31 = iCharAt3 & 8191;
            int i32 = 13;
            while (true) {
                i28 = i30 + 1;
                cCharAt13 = strA.charAt(i30);
                if (cCharAt13 < 55296) {
                    break;
                }
                i31 |= (cCharAt13 & 8191) << i32;
                i32 += 13;
                i30 = i28;
            }
            iCharAt3 = i31 | (cCharAt13 << i32);
            i30 = i28;
        }
        if (iCharAt3 == 0) {
            iArr = l;
            i6 = 0;
            i4 = 0;
            iCharAt = 0;
            iCharAt2 = 0;
            i2 = 0;
            i5 = 0;
            i3 = 0;
        } else {
            int i33 = i30 + 1;
            int iCharAt4 = strA.charAt(i30);
            if (iCharAt4 >= 55296) {
                int i34 = iCharAt4 & 8191;
                int i35 = 13;
                while (true) {
                    i14 = i33 + 1;
                    cCharAt8 = strA.charAt(i33);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i34 |= (cCharAt8 & 8191) << i35;
                    i35 += 13;
                    i33 = i14;
                }
                iCharAt4 = i34 | (cCharAt8 << i35);
                i33 = i14;
            }
            int i36 = i33 + 1;
            int iCharAt5 = strA.charAt(i33);
            if (iCharAt5 >= 55296) {
                int i37 = iCharAt5 & 8191;
                int i38 = 13;
                while (true) {
                    i13 = i36 + 1;
                    cCharAt7 = strA.charAt(i36);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i37 |= (cCharAt7 & 8191) << i38;
                    i38 += 13;
                    i36 = i13;
                }
                iCharAt5 = i37 | (cCharAt7 << i38);
                i36 = i13;
            }
            int i39 = i36 + 1;
            int iCharAt6 = strA.charAt(i36);
            if (iCharAt6 >= 55296) {
                int i40 = iCharAt6 & 8191;
                int i41 = 13;
                while (true) {
                    i12 = i39 + 1;
                    cCharAt6 = strA.charAt(i39);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i40 |= (cCharAt6 & 8191) << i41;
                    i41 += 13;
                    i39 = i12;
                }
                iCharAt6 = i40 | (cCharAt6 << i41);
                i39 = i12;
            }
            int i42 = i39 + 1;
            int iCharAt7 = strA.charAt(i39);
            if (iCharAt7 >= 55296) {
                int i43 = iCharAt7 & 8191;
                int i44 = 13;
                while (true) {
                    i11 = i42 + 1;
                    cCharAt5 = strA.charAt(i42);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i43 |= (cCharAt5 & 8191) << i44;
                    i44 += 13;
                    i42 = i11;
                }
                iCharAt7 = i43 | (cCharAt5 << i44);
                i42 = i11;
            }
            int i45 = i42 + 1;
            iCharAt = strA.charAt(i42);
            if (iCharAt >= 55296) {
                int i46 = iCharAt & 8191;
                int i47 = 13;
                while (true) {
                    i10 = i45 + 1;
                    cCharAt4 = strA.charAt(i45);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i46 |= (cCharAt4 & 8191) << i47;
                    i47 += 13;
                    i45 = i10;
                }
                iCharAt = i46 | (cCharAt4 << i47);
                i45 = i10;
            }
            int i48 = i45 + 1;
            iCharAt2 = strA.charAt(i45);
            if (iCharAt2 >= 55296) {
                int i49 = iCharAt2 & 8191;
                int i50 = 13;
                while (true) {
                    i9 = i48 + 1;
                    cCharAt3 = strA.charAt(i48);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i49 |= (cCharAt3 & 8191) << i50;
                    i50 += 13;
                    i48 = i9;
                }
                iCharAt2 = i49 | (cCharAt3 << i50);
                i48 = i9;
            }
            int i51 = i48 + 1;
            int iCharAt8 = strA.charAt(i48);
            if (iCharAt8 >= 55296) {
                int i52 = iCharAt8 & 8191;
                int i53 = 13;
                while (true) {
                    i8 = i51 + 1;
                    cCharAt2 = strA.charAt(i51);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i52 |= (cCharAt2 & 8191) << i53;
                    i53 += 13;
                    i51 = i8;
                }
                iCharAt8 = i52 | (cCharAt2 << i53);
                i51 = i8;
            }
            int i54 = i51 + 1;
            int iCharAt9 = strA.charAt(i51);
            if (iCharAt9 >= 55296) {
                int i55 = iCharAt9 & 8191;
                int i56 = 13;
                while (true) {
                    i7 = i54 + 1;
                    cCharAt = strA.charAt(i54);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i55 |= (cCharAt & 8191) << i56;
                    i56 += 13;
                    i54 = i7;
                }
                iCharAt9 = i55 | (cCharAt << i56);
                i54 = i7;
            }
            int i57 = iCharAt4 + iCharAt4 + iCharAt5;
            int[] iArr2 = new int[iCharAt9 + iCharAt2 + iCharAt8];
            i2 = iCharAt6;
            i3 = iCharAt9;
            i4 = i57;
            iArr = iArr2;
            i5 = iCharAt7;
            i6 = iCharAt4;
            i30 = i54;
        }
        Unsafe unsafe = m;
        Object[] objArrB = v1Var2.b();
        Class<?> cls3 = v1Var2.zza().getClass();
        int i58 = i3 + iCharAt2;
        int i59 = iCharAt + iCharAt;
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr = new Object[i59];
        int i60 = i3;
        int i61 = i58;
        int i62 = 0;
        int i63 = 0;
        while (i30 < length) {
            int i64 = i30 + 1;
            int iCharAt10 = strA.charAt(i30);
            if (iCharAt10 >= c2) {
                int i65 = iCharAt10 & 8191;
                int i66 = i64;
                int i67 = 13;
                while (true) {
                    i27 = i66 + 1;
                    cCharAt12 = strA.charAt(i66);
                    if (cCharAt12 < c2) {
                        break;
                    }
                    i65 |= (cCharAt12 & 8191) << i67;
                    i67 += 13;
                    i66 = i27;
                }
                iCharAt10 = i65 | (cCharAt12 << i67);
                i15 = i27;
            } else {
                i15 = i64;
            }
            int i68 = i15 + 1;
            int iCharAt11 = strA.charAt(i15);
            if (iCharAt11 >= c2) {
                int i69 = iCharAt11 & 8191;
                int i70 = i68;
                int i71 = 13;
                while (true) {
                    i26 = i70 + 1;
                    cCharAt11 = strA.charAt(i70);
                    if (cCharAt11 < c2) {
                        break;
                    }
                    i69 |= (cCharAt11 & 8191) << i71;
                    i71 += 13;
                    i70 = i26;
                }
                iCharAt11 = i69 | (cCharAt11 << i71);
                i16 = i26;
            } else {
                i16 = i68;
            }
            if ((iCharAt11 & 1024) != 0) {
                iArr[i62] = i63;
                i62++;
            }
            int i72 = iCharAt11 & 255;
            int i73 = length;
            int i74 = iCharAt11 & 2048;
            int i75 = i5;
            if (i72 >= 51) {
                int i76 = i16 + 1;
                int iCharAt12 = strA.charAt(i16);
                if (iCharAt12 >= 55296) {
                    int i77 = iCharAt12 & 8191;
                    int i78 = i76;
                    int i79 = 13;
                    while (true) {
                        i25 = i78 + 1;
                        cCharAt10 = strA.charAt(i78);
                        i17 = i2;
                        if (cCharAt10 < 55296) {
                            break;
                        }
                        i77 |= (cCharAt10 & 8191) << i79;
                        i79 += 13;
                        i78 = i25;
                        i2 = i17;
                    }
                    iCharAt12 = i77 | (cCharAt10 << i79);
                    i23 = i25;
                } else {
                    i17 = i2;
                    i23 = i76;
                }
                int i80 = i72 - 51;
                int i81 = i23;
                if (i80 == 9 || i80 == 17) {
                    i24 = i4 + 1;
                    int i82 = i63 / 3;
                    objArr[i82 + i82 + 1] = objArrB[i4];
                } else {
                    if (i80 == 12) {
                        if (v1Var2.S() == 1 || i74 != 0) {
                            i24 = i4 + 1;
                            int i83 = i63 / 3;
                            objArr[i83 + i83 + 1] = objArrB[i4];
                        } else {
                            i74 = 0;
                        }
                    }
                    int i84 = iCharAt12 + iCharAt12;
                    obj = objArrB[i84];
                    if (obj instanceof Field) {
                        fieldO2 = O(cls3, (String) obj);
                        objArrB[i84] = fieldO2;
                    } else {
                        fieldO2 = (Field) obj;
                    }
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldO2);
                    int i85 = i84 + 1;
                    obj2 = objArrB[i85];
                    int i86 = i74;
                    if (obj2 instanceof Field) {
                        fieldO3 = O(cls3, (String) obj2);
                        objArrB[i85] = fieldO3;
                    } else {
                        fieldO3 = (Field) obj2;
                    }
                    int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldO3);
                    str = strA;
                    iObjectFieldOffset = iObjectFieldOffset3;
                    i18 = i4;
                    i20 = i81;
                    i19 = i86;
                    v1Var = v1Var2;
                    cls2 = cls3;
                    iObjectFieldOffset2 = iObjectFieldOffset4;
                    i21 = 0;
                }
                i4 = i24;
                int i842 = iCharAt12 + iCharAt12;
                obj = objArrB[i842];
                if (obj instanceof Field) {
                }
                int iObjectFieldOffset32 = (int) unsafe.objectFieldOffset(fieldO2);
                int i852 = i842 + 1;
                obj2 = objArrB[i852];
                int i862 = i74;
                if (obj2 instanceof Field) {
                }
                int iObjectFieldOffset42 = (int) unsafe.objectFieldOffset(fieldO3);
                str = strA;
                iObjectFieldOffset = iObjectFieldOffset32;
                i18 = i4;
                i20 = i81;
                i19 = i862;
                v1Var = v1Var2;
                cls2 = cls3;
                iObjectFieldOffset2 = iObjectFieldOffset42;
                i21 = 0;
            } else {
                i17 = i2;
                i18 = i4 + 1;
                Field fieldO4 = O(cls3, (String) objArrB[i4]);
                if (i72 == 9 || i72 == 17) {
                    v1Var = v1Var2;
                    int i87 = i63 / 3;
                    objArr[i87 + i87 + 1] = fieldO4.getType();
                } else {
                    if (i72 == 27) {
                        v1Var = v1Var2;
                        i22 = i18 + 1;
                    } else if (i72 == 49) {
                        i22 = i18 + 1;
                        v1Var = v1Var2;
                    } else {
                        if (i72 == 12 || i72 == 30 || i72 == 44) {
                            v1Var = v1Var2;
                            if (v1Var2.S() == 1 || i74 != 0) {
                                i22 = i18 + 1;
                                int i88 = i63 / 3;
                                objArr[i88 + i88 + 1] = objArrB[i18];
                                i18 = i22;
                            } else {
                                str = strA;
                                i74 = 0;
                            }
                        } else if (i72 == 50) {
                            int i89 = i18 + 1;
                            int i90 = i60 + 1;
                            iArr[i60] = i63;
                            int i91 = i63 / 3;
                            int i92 = i91 + i91;
                            objArr[i92] = objArrB[i18];
                            if (i74 != 0) {
                                i18 = i89 + 1;
                                objArr[i92 + 1] = objArrB[i89];
                                str = strA;
                                i60 = i90;
                                v1Var = v1Var2;
                            } else {
                                i18 = i89;
                                i60 = i90;
                                i74 = 0;
                                v1Var = v1Var2;
                            }
                        } else {
                            v1Var = v1Var2;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldO4);
                        iObjectFieldOffset2 = 1048575;
                        if ((iCharAt11 & 4096) != 0 || i72 > 17) {
                            i19 = i74;
                            cls2 = cls3;
                            i20 = i16;
                            i21 = 0;
                        } else {
                            int i93 = i16 + 1;
                            int iCharAt13 = str.charAt(i16);
                            if (iCharAt13 >= 55296) {
                                int i94 = iCharAt13 & 8191;
                                int i95 = 13;
                                while (true) {
                                    i20 = i93 + 1;
                                    cCharAt9 = str.charAt(i93);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i94 |= (cCharAt9 & 8191) << i95;
                                    i95 += 13;
                                    i93 = i20;
                                }
                                iCharAt13 = i94 | (cCharAt9 << i95);
                            } else {
                                i20 = i93;
                            }
                            int i96 = i6 + i6 + (iCharAt13 / 32);
                            Object obj3 = objArrB[i96];
                            i19 = i74;
                            if (obj3 instanceof Field) {
                                fieldO = (Field) obj3;
                            } else {
                                fieldO = O(cls3, (String) obj3);
                                objArrB[i96] = fieldO;
                            }
                            cls2 = cls3;
                            i21 = iCharAt13 % 32;
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldO);
                        }
                        if (i72 >= 18 && i72 <= 49) {
                            iArr[i61] = iObjectFieldOffset;
                            i61++;
                        }
                    }
                    int i97 = i63 / 3;
                    objArr[i97 + i97 + 1] = objArrB[i18];
                    i18 = i22;
                }
                str = strA;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldO4);
                iObjectFieldOffset2 = 1048575;
                if ((iCharAt11 & 4096) != 0) {
                    i19 = i74;
                    cls2 = cls3;
                    i20 = i16;
                    i21 = 0;
                    if (i72 >= 18) {
                        iArr[i61] = iObjectFieldOffset;
                        i61++;
                    }
                }
            }
            int i98 = i63 + 1;
            iArr3[i63] = iCharAt10;
            int i99 = i98 + 1;
            iArr3[i98] = iObjectFieldOffset | ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | (i19 != 0 ? Integer.MIN_VALUE : 0) | (i72 << 20);
            i63 = i99 + 1;
            iArr3[i99] = (i21 << 20) | iObjectFieldOffset2;
            cls3 = cls2;
            i4 = i18;
            strA = str;
            length = i73;
            i5 = i75;
            v1Var2 = v1Var;
            i30 = i20;
            i2 = i17;
            c2 = 55296;
        }
        return new p1(iArr3, objArr, i2, i5, v1Var2.zza(), false, iArr, i3, i58, r1Var, d1Var, k2Var, l0Var, k1Var);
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
    */
    public final void G(Object obj) {
        if (l(obj)) {
            if (obj instanceof x0) {
                x0 x0Var = (x0) obj;
                x0Var.A(Integer.MAX_VALUE);
                x0Var.zza = 0;
                x0Var.y();
            }
            int[] iArr = this.f10837a;
            for (int i = 0; i < iArr.length; i += 3) {
                int iY = y(i);
                int i2 = 1048575 & iY;
                int iX = x(iY);
                long j = i2;
                if (iX != 9) {
                    if (iX != 60 && iX != 68) {
                        switch (iX) {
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
                                ((r06) r2.k(obj, j)).zzb();
                                break;
                            case 50:
                                Unsafe unsafe = m;
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    ((zzfg) object).zzc();
                                    unsafe.putObject(obj, j, object);
                                }
                                break;
                        }
                    } else if (m(obj, this.f10837a[i], i)) {
                        B(i).G(m.getObject(obj, j));
                    }
                } else if (i(obj, i)) {
                    B(i).G(m.getObject(obj, j));
                }
            }
            this.j.a(obj);
            if (this.f) {
                this.k.a(obj);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0023  */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.a2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H(Object obj, x2 x2Var) throws IOException {
        Map.Entry entry;
        Iterator it;
        int i;
        Map.Entry entry2;
        int i2;
        Iterator it2;
        int[] iArr;
        Map.Entry entry3;
        if (this.f) {
            o0 o0Var = ((u0) obj).zzb;
            if (o0Var.f10831a.isEmpty()) {
                entry = null;
                it = null;
            } else {
                Iterator itF = o0Var.f();
                entry = (Map.Entry) itF.next();
                it = itF;
            }
        }
        int[] iArr2 = this.f10837a;
        Unsafe unsafe = m;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        while (i5 < iArr2.length) {
            int iY = y(i5);
            int[] iArr3 = this.f10837a;
            int iX = x(iY);
            int i6 = iArr3[i5];
            if (iX <= 17) {
                int i7 = iArr3[i5 + 2];
                int i8 = i7 & 1048575;
                if (i8 != i3) {
                    if (i8 == 1048575) {
                        entry3 = entry;
                        i4 = 0;
                    } else {
                        entry3 = entry;
                        i4 = unsafe.getInt(obj, i8);
                    }
                    i3 = i8;
                } else {
                    entry3 = entry;
                }
                i2 = 1 << (i7 >>> 20);
                i = i4;
                entry2 = entry3;
            } else {
                i = i4;
                entry2 = entry;
                i2 = 0;
            }
            int i9 = i3;
            while (entry2 != null && ((v0) entry2.getKey()).f10862a <= i6) {
                this.k.b(x2Var, entry2);
                entry2 = it.hasNext() ? (Map.Entry) it.next() : null;
            }
            long j = iY & 1048575;
            switch (iX) {
                case 0:
                    it2 = it;
                    iArr = iArr2;
                    if (j(obj, i5, i9, i, i2)) {
                        x2Var.k(i6, r2.f(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it2;
                    iArr2 = iArr;
                    i4 = i;
                    break;
                case 1:
                    it2 = it;
                    iArr = iArr2;
                    if (j(obj, i5, i9, i, i2)) {
                        x2Var.D(i6, r2.g(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it2;
                    iArr2 = iArr;
                    i4 = i;
                    break;
                case 2:
                    it2 = it;
                    iArr = iArr2;
                    if (j(obj, i5, i9, i, i2)) {
                        x2Var.e(i6, unsafe.getLong(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it2;
                    iArr2 = iArr;
                    i4 = i;
                    break;
                case 3:
                    it2 = it;
                    iArr = iArr2;
                    if (j(obj, i5, i9, i, i2)) {
                        x2Var.K(i6, unsafe.getLong(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it2;
                    iArr2 = iArr;
                    i4 = i;
                    break;
                case 4:
                    it2 = it;
                    iArr = iArr2;
                    if (j(obj, i5, i9, i, i2)) {
                        x2Var.i(i6, unsafe.getInt(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it2;
                    iArr2 = iArr;
                    i4 = i;
                    break;
                case 5:
                    it2 = it;
                    iArr = iArr2;
                    if (j(obj, i5, i9, i, i2)) {
                        x2Var.I(i6, unsafe.getLong(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it2;
                    iArr2 = iArr;
                    i4 = i;
                    break;
                case 6:
                    it2 = it;
                    iArr = iArr2;
                    if (j(obj, i5, i9, i, i2)) {
                        x2Var.v(i6, unsafe.getInt(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it2;
                    iArr2 = iArr;
                    i4 = i;
                    break;
                case 7:
                    it2 = it;
                    iArr = iArr2;
                    if (j(obj, i5, i9, i, i2)) {
                        x2Var.c(i6, r2.B(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it2;
                    iArr2 = iArr;
                    i4 = i;
                    break;
                case 8:
                    it2 = it;
                    iArr = iArr2;
                    if (j(obj, i5, i9, i, i2)) {
                        o(i6, unsafe.getObject(obj, j), x2Var);
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it2;
                    iArr2 = iArr;
                    i4 = i;
                    break;
                case 9:
                    it2 = it;
                    iArr = iArr2;
                    if (j(obj, i5, i9, i, i2)) {
                        x2Var.d(i6, unsafe.getObject(obj, j), B(i5));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it2;
                    iArr2 = iArr;
                    i4 = i;
                    break;
                case 10:
                    it2 = it;
                    iArr = iArr2;
                    if (j(obj, i5, i9, i, i2)) {
                        x2Var.j(i6, (zzdf) unsafe.getObject(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it2;
                    iArr2 = iArr;
                    i4 = i;
                    break;
                case 11:
                    it2 = it;
                    iArr = iArr2;
                    if (j(obj, i5, i9, i, i2)) {
                        x2Var.t(i6, unsafe.getInt(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it2;
                    iArr2 = iArr;
                    i4 = i;
                    break;
                case 12:
                    it2 = it;
                    iArr = iArr2;
                    if (j(obj, i5, i9, i, i2)) {
                        x2Var.z(i6, unsafe.getInt(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it2;
                    iArr2 = iArr;
                    i4 = i;
                    break;
                case 13:
                    it2 = it;
                    iArr = iArr2;
                    if (j(obj, i5, i9, i, i2)) {
                        x2Var.o(i6, unsafe.getInt(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it2;
                    iArr2 = iArr;
                    i4 = i;
                    break;
                case 14:
                    it2 = it;
                    iArr = iArr2;
                    if (j(obj, i5, i9, i, i2)) {
                        x2Var.y(i6, unsafe.getLong(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it2;
                    iArr2 = iArr;
                    i4 = i;
                    break;
                case 15:
                    it2 = it;
                    iArr = iArr2;
                    if (j(obj, i5, i9, i, i2)) {
                        x2Var.q(i6, unsafe.getInt(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it2;
                    iArr2 = iArr;
                    i4 = i;
                    break;
                case 16:
                    it2 = it;
                    iArr = iArr2;
                    if (j(obj, i5, i9, i, i2)) {
                        x2Var.l(i6, unsafe.getLong(obj, j));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it2;
                    iArr2 = iArr;
                    i4 = i;
                    break;
                case 17:
                    it2 = it;
                    iArr = iArr2;
                    if (j(obj, i5, i9, i, i2)) {
                        x2Var.C(i6, unsafe.getObject(obj, j), B(i5));
                    }
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it2;
                    iArr2 = iArr;
                    i4 = i;
                    break;
                case 18:
                    c2.w(this.f10837a[i5], (List) unsafe.getObject(obj, j), x2Var, false);
                    it2 = it;
                    iArr = iArr2;
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it2;
                    iArr2 = iArr;
                    i4 = i;
                    break;
                case 19:
                    c2.A(this.f10837a[i5], (List) unsafe.getObject(obj, j), x2Var, false);
                    it2 = it;
                    iArr = iArr2;
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it2;
                    iArr2 = iArr;
                    i4 = i;
                    break;
                case 20:
                    c2.C(this.f10837a[i5], (List) unsafe.getObject(obj, j), x2Var, false);
                    it2 = it;
                    iArr = iArr2;
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it2;
                    iArr2 = iArr;
                    i4 = i;
                    break;
                case 21:
                    c2.d(this.f10837a[i5], (List) unsafe.getObject(obj, j), x2Var, false);
                    it2 = it;
                    iArr = iArr2;
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it2;
                    iArr2 = iArr;
                    i4 = i;
                    break;
                case 22:
                    c2.B(this.f10837a[i5], (List) unsafe.getObject(obj, j), x2Var, false);
                    it2 = it;
                    iArr = iArr2;
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it2;
                    iArr2 = iArr;
                    i4 = i;
                    break;
                case 23:
                    c2.z(this.f10837a[i5], (List) unsafe.getObject(obj, j), x2Var, false);
                    it2 = it;
                    iArr = iArr2;
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it2;
                    iArr2 = iArr;
                    i4 = i;
                    break;
                case 24:
                    c2.y(this.f10837a[i5], (List) unsafe.getObject(obj, j), x2Var, false);
                    it2 = it;
                    iArr = iArr2;
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it2;
                    iArr2 = iArr;
                    i4 = i;
                    break;
                case 25:
                    c2.v(this.f10837a[i5], (List) unsafe.getObject(obj, j), x2Var, false);
                    it2 = it;
                    iArr = iArr2;
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it2;
                    iArr2 = iArr;
                    i4 = i;
                    break;
                case 26:
                    int i10 = this.f10837a[i5];
                    List list = (List) unsafe.getObject(obj, j);
                    int i11 = c2.f10782b;
                    if (list != null && !list.isEmpty()) {
                        x2Var.J(i10, list);
                    }
                    it2 = it;
                    iArr = iArr2;
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it2;
                    iArr2 = iArr;
                    i4 = i;
                    break;
                case 27:
                    int i12 = this.f10837a[i5];
                    List list2 = (List) unsafe.getObject(obj, j);
                    a2 a2VarB = B(i5);
                    int i13 = c2.f10782b;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i14 = 0; i14 < list2.size(); i14++) {
                            ((h0) x2Var).d(i12, list2.get(i14), a2VarB);
                        }
                    }
                    it2 = it;
                    iArr = iArr2;
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it2;
                    iArr2 = iArr;
                    i4 = i;
                    break;
                case 28:
                    int i15 = this.f10837a[i5];
                    List list3 = (List) unsafe.getObject(obj, j);
                    int i16 = c2.f10782b;
                    if (list3 != null && !list3.isEmpty()) {
                        x2Var.a(i15, list3);
                    }
                    it2 = it;
                    iArr = iArr2;
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it2;
                    iArr2 = iArr;
                    i4 = i;
                    break;
                case 29:
                    c2.c(this.f10837a[i5], (List) unsafe.getObject(obj, j), x2Var, false);
                    it2 = it;
                    iArr = iArr2;
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it2;
                    iArr2 = iArr;
                    i4 = i;
                    break;
                case 30:
                    c2.x(this.f10837a[i5], (List) unsafe.getObject(obj, j), x2Var, false);
                    it2 = it;
                    iArr = iArr2;
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it2;
                    iArr2 = iArr;
                    i4 = i;
                    break;
                case 31:
                    c2.D(this.f10837a[i5], (List) unsafe.getObject(obj, j), x2Var, false);
                    it2 = it;
                    iArr = iArr2;
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it2;
                    iArr2 = iArr;
                    i4 = i;
                    break;
                case 32:
                    c2.E(this.f10837a[i5], (List) unsafe.getObject(obj, j), x2Var, false);
                    it2 = it;
                    iArr = iArr2;
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it2;
                    iArr2 = iArr;
                    i4 = i;
                    break;
                case 33:
                    c2.a(this.f10837a[i5], (List) unsafe.getObject(obj, j), x2Var, false);
                    it2 = it;
                    iArr = iArr2;
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it2;
                    iArr2 = iArr;
                    i4 = i;
                    break;
                case 34:
                    c2.b(this.f10837a[i5], (List) unsafe.getObject(obj, j), x2Var, false);
                    it2 = it;
                    iArr = iArr2;
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it2;
                    iArr2 = iArr;
                    i4 = i;
                    break;
                case 35:
                    c2.w(this.f10837a[i5], (List) unsafe.getObject(obj, j), x2Var, true);
                    it2 = it;
                    iArr = iArr2;
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it2;
                    iArr2 = iArr;
                    i4 = i;
                    break;
                case 36:
                    c2.A(this.f10837a[i5], (List) unsafe.getObject(obj, j), x2Var, true);
                    it2 = it;
                    iArr = iArr2;
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it2;
                    iArr2 = iArr;
                    i4 = i;
                    break;
                case 37:
                    c2.C(this.f10837a[i5], (List) unsafe.getObject(obj, j), x2Var, true);
                    it2 = it;
                    iArr = iArr2;
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it2;
                    iArr2 = iArr;
                    i4 = i;
                    break;
                case 38:
                    c2.d(this.f10837a[i5], (List) unsafe.getObject(obj, j), x2Var, true);
                    it2 = it;
                    iArr = iArr2;
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it2;
                    iArr2 = iArr;
                    i4 = i;
                    break;
                case 39:
                    c2.B(this.f10837a[i5], (List) unsafe.getObject(obj, j), x2Var, true);
                    it2 = it;
                    iArr = iArr2;
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it2;
                    iArr2 = iArr;
                    i4 = i;
                    break;
                case 40:
                    c2.z(this.f10837a[i5], (List) unsafe.getObject(obj, j), x2Var, true);
                    it2 = it;
                    iArr = iArr2;
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it2;
                    iArr2 = iArr;
                    i4 = i;
                    break;
                case 41:
                    c2.y(this.f10837a[i5], (List) unsafe.getObject(obj, j), x2Var, true);
                    it2 = it;
                    iArr = iArr2;
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it2;
                    iArr2 = iArr;
                    i4 = i;
                    break;
                case 42:
                    c2.v(this.f10837a[i5], (List) unsafe.getObject(obj, j), x2Var, true);
                    it2 = it;
                    iArr = iArr2;
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it2;
                    iArr2 = iArr;
                    i4 = i;
                    break;
                case 43:
                    c2.c(this.f10837a[i5], (List) unsafe.getObject(obj, j), x2Var, true);
                    it2 = it;
                    iArr = iArr2;
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it2;
                    iArr2 = iArr;
                    i4 = i;
                    break;
                case 44:
                    c2.x(this.f10837a[i5], (List) unsafe.getObject(obj, j), x2Var, true);
                    it2 = it;
                    iArr = iArr2;
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it2;
                    iArr2 = iArr;
                    i4 = i;
                    break;
                case 45:
                    c2.D(this.f10837a[i5], (List) unsafe.getObject(obj, j), x2Var, true);
                    it2 = it;
                    iArr = iArr2;
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it2;
                    iArr2 = iArr;
                    i4 = i;
                    break;
                case 46:
                    c2.E(this.f10837a[i5], (List) unsafe.getObject(obj, j), x2Var, true);
                    it2 = it;
                    iArr = iArr2;
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it2;
                    iArr2 = iArr;
                    i4 = i;
                    break;
                case 47:
                    c2.a(this.f10837a[i5], (List) unsafe.getObject(obj, j), x2Var, true);
                    it2 = it;
                    iArr = iArr2;
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it2;
                    iArr2 = iArr;
                    i4 = i;
                    break;
                case 48:
                    c2.b(this.f10837a[i5], (List) unsafe.getObject(obj, j), x2Var, true);
                    it2 = it;
                    iArr = iArr2;
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it2;
                    iArr2 = iArr;
                    i4 = i;
                    break;
                case 49:
                    int i17 = this.f10837a[i5];
                    List list4 = (List) unsafe.getObject(obj, j);
                    a2 a2VarB2 = B(i5);
                    int i18 = c2.f10782b;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i19 = 0; i19 < list4.size(); i19++) {
                            ((h0) x2Var).C(i17, list4.get(i19), a2VarB2);
                        }
                    }
                    it2 = it;
                    iArr = iArr2;
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it2;
                    iArr2 = iArr;
                    i4 = i;
                    break;
                case 50:
                    if (unsafe.getObject(obj, j) != null) {
                        throw null;
                    }
                    it2 = it;
                    iArr = iArr2;
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it2;
                    iArr2 = iArr;
                    i4 = i;
                    break;
                case 51:
                    if (m(obj, i6, i5)) {
                        x2Var.k(i6, s(obj, j));
                    }
                    it2 = it;
                    iArr = iArr2;
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it2;
                    iArr2 = iArr;
                    i4 = i;
                    break;
                case 52:
                    if (m(obj, i6, i5)) {
                        x2Var.D(i6, t(obj, j));
                    }
                    it2 = it;
                    iArr = iArr2;
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it2;
                    iArr2 = iArr;
                    i4 = i;
                    break;
                case 53:
                    if (m(obj, i6, i5)) {
                        x2Var.e(i6, z(obj, j));
                    }
                    it2 = it;
                    iArr = iArr2;
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it2;
                    iArr2 = iArr;
                    i4 = i;
                    break;
                case 54:
                    if (m(obj, i6, i5)) {
                        x2Var.K(i6, z(obj, j));
                    }
                    it2 = it;
                    iArr = iArr2;
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it2;
                    iArr2 = iArr;
                    i4 = i;
                    break;
                case 55:
                    if (m(obj, i6, i5)) {
                        x2Var.i(i6, u(obj, j));
                    }
                    it2 = it;
                    iArr = iArr2;
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it2;
                    iArr2 = iArr;
                    i4 = i;
                    break;
                case 56:
                    if (m(obj, i6, i5)) {
                        x2Var.I(i6, z(obj, j));
                    }
                    it2 = it;
                    iArr = iArr2;
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it2;
                    iArr2 = iArr;
                    i4 = i;
                    break;
                case 57:
                    if (m(obj, i6, i5)) {
                        x2Var.v(i6, u(obj, j));
                    }
                    it2 = it;
                    iArr = iArr2;
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it2;
                    iArr2 = iArr;
                    i4 = i;
                    break;
                case 58:
                    if (m(obj, i6, i5)) {
                        x2Var.c(i6, n(obj, j));
                    }
                    it2 = it;
                    iArr = iArr2;
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it2;
                    iArr2 = iArr;
                    i4 = i;
                    break;
                case 59:
                    if (m(obj, i6, i5)) {
                        o(i6, unsafe.getObject(obj, j), x2Var);
                    }
                    it2 = it;
                    iArr = iArr2;
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it2;
                    iArr2 = iArr;
                    i4 = i;
                    break;
                case 60:
                    if (m(obj, i6, i5)) {
                        x2Var.d(i6, unsafe.getObject(obj, j), B(i5));
                    }
                    it2 = it;
                    iArr = iArr2;
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it2;
                    iArr2 = iArr;
                    i4 = i;
                    break;
                case 61:
                    if (m(obj, i6, i5)) {
                        x2Var.j(i6, (zzdf) unsafe.getObject(obj, j));
                    }
                    it2 = it;
                    iArr = iArr2;
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it2;
                    iArr2 = iArr;
                    i4 = i;
                    break;
                case 62:
                    if (m(obj, i6, i5)) {
                        x2Var.t(i6, u(obj, j));
                    }
                    it2 = it;
                    iArr = iArr2;
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it2;
                    iArr2 = iArr;
                    i4 = i;
                    break;
                case 63:
                    if (m(obj, i6, i5)) {
                        x2Var.z(i6, u(obj, j));
                    }
                    it2 = it;
                    iArr = iArr2;
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it2;
                    iArr2 = iArr;
                    i4 = i;
                    break;
                case 64:
                    if (m(obj, i6, i5)) {
                        x2Var.o(i6, u(obj, j));
                    }
                    it2 = it;
                    iArr = iArr2;
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it2;
                    iArr2 = iArr;
                    i4 = i;
                    break;
                case 65:
                    if (m(obj, i6, i5)) {
                        x2Var.y(i6, z(obj, j));
                    }
                    it2 = it;
                    iArr = iArr2;
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it2;
                    iArr2 = iArr;
                    i4 = i;
                    break;
                case 66:
                    if (m(obj, i6, i5)) {
                        x2Var.q(i6, u(obj, j));
                    }
                    it2 = it;
                    iArr = iArr2;
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it2;
                    iArr2 = iArr;
                    i4 = i;
                    break;
                case 67:
                    if (m(obj, i6, i5)) {
                        x2Var.l(i6, z(obj, j));
                    }
                    it2 = it;
                    iArr = iArr2;
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it2;
                    iArr2 = iArr;
                    i4 = i;
                    break;
                case 68:
                    if (m(obj, i6, i5)) {
                        x2Var.C(i6, unsafe.getObject(obj, j), B(i5));
                    }
                    it2 = it;
                    iArr = iArr2;
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it2;
                    iArr2 = iArr;
                    i4 = i;
                    break;
                default:
                    it2 = it;
                    iArr = iArr2;
                    i5 += 3;
                    i3 = i9;
                    entry = entry2;
                    it = it2;
                    iArr2 = iArr;
                    i4 = i;
                    break;
            }
        }
        Iterator it3 = it;
        while (entry != null) {
            this.k.b(x2Var, entry);
            entry = it3.hasNext() ? (Map.Entry) it3.next() : null;
        }
        ((x0) obj).zzc.l(x2Var);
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
    */
    public final int J(Object obj) {
        int i;
        int i2;
        int i3;
        int iA;
        int iA2;
        int iA3;
        int iB;
        int iA4;
        int iA5;
        int iZzd;
        int iA6;
        int iM;
        int size;
        int iA7;
        int iL;
        int iA8;
        int iA9;
        int iJ;
        int iA10;
        int iA11;
        int iZ;
        Unsafe unsafe = m;
        boolean z = false;
        int i4 = 1048575;
        int i5 = 1048575;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        while (i7 < this.f10837a.length) {
            int iY = y(i7);
            int iX = x(iY);
            int[] iArr = this.f10837a;
            int i9 = iArr[i7];
            int i10 = iArr[i7 + 2];
            int i11 = i10 & i4;
            if (iX <= 17) {
                if (i11 != i5) {
                    i6 = i11 == i4 ? 0 : unsafe.getInt(obj, i11);
                    i5 = i11;
                }
                i = i5;
                i2 = i6;
                i3 = 1 << (i10 >>> 20);
            } else {
                i = i5;
                i2 = i6;
                i3 = 0;
            }
            int i12 = iY & i4;
            if (iX >= zzdy.zzJ.zza()) {
                zzdy.zzW.zza();
            }
            long j = i12;
            switch (iX) {
                case 0:
                    if (j(obj, i7, i, i2, i3)) {
                        iA = g0.a(i9 << 3);
                        iM = iA + 8;
                        i8 += iM;
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    } else {
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    }
                    break;
                case 1:
                    if (j(obj, i7, i, i2, i3)) {
                        iA2 = g0.a(i9 << 3);
                        iM = iA2 + 4;
                        i8 += iM;
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    } else {
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    }
                    break;
                case 2:
                    if (j(obj, i7, i, i2, i3)) {
                        long j2 = unsafe.getLong(obj, j);
                        iA3 = g0.a(i9 << 3);
                        iB = g0.b(j2);
                        iM = iA3 + iB;
                        i8 += iM;
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    } else {
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    }
                    break;
                case 3:
                    if (j(obj, i7, i, i2, i3)) {
                        long j3 = unsafe.getLong(obj, j);
                        iA3 = g0.a(i9 << 3);
                        iB = g0.b(j3);
                        iM = iA3 + iB;
                        i8 += iM;
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    } else {
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    }
                    break;
                case 4:
                    if (j(obj, i7, i, i2, i3)) {
                        long j4 = unsafe.getInt(obj, j);
                        iA3 = g0.a(i9 << 3);
                        iB = g0.b(j4);
                        iM = iA3 + iB;
                        i8 += iM;
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    } else {
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    }
                    break;
                case 5:
                    if (j(obj, i7, i, i2, i3)) {
                        iA = g0.a(i9 << 3);
                        iM = iA + 8;
                        i8 += iM;
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    } else {
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    }
                    break;
                case 6:
                    if (j(obj, i7, i, i2, i3)) {
                        iA2 = g0.a(i9 << 3);
                        iM = iA2 + 4;
                        i8 += iM;
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    } else {
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    }
                    break;
                case 7:
                    if (j(obj, i7, i, i2, i3)) {
                        iA4 = g0.a(i9 << 3);
                        iM = iA4 + 1;
                        i8 += iM;
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    } else {
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    }
                    break;
                case 8:
                    if (j(obj, i7, i, i2, i3)) {
                        int i13 = i9 << 3;
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof zzdf) {
                            iA5 = g0.a(i13);
                            iZzd = ((zzdf) object).zzd();
                            iA6 = g0.a(iZzd);
                            iM = iA5 + iA6 + iZzd;
                            i8 += iM;
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            z = false;
                            i4 = 1048575;
                        } else {
                            iA3 = g0.a(i13);
                            iB = g0.C((String) object);
                            iM = iA3 + iB;
                            i8 += iM;
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            z = false;
                            i4 = 1048575;
                        }
                    } else {
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    }
                    break;
                case 9:
                    if (j(obj, i7, i, i2, i3)) {
                        iM = c2.m(i9, unsafe.getObject(obj, j), B(i7));
                        i8 += iM;
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    } else {
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    }
                    break;
                case 10:
                    if (j(obj, i7, i, i2, i3)) {
                        zzdf zzdfVar = (zzdf) unsafe.getObject(obj, j);
                        iA5 = g0.a(i9 << 3);
                        iZzd = zzdfVar.zzd();
                        iA6 = g0.a(iZzd);
                        iM = iA5 + iA6 + iZzd;
                        i8 += iM;
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    } else {
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    }
                    break;
                case 11:
                    if (j(obj, i7, i, i2, i3)) {
                        int i14 = unsafe.getInt(obj, j);
                        iA3 = g0.a(i9 << 3);
                        iB = g0.a(i14);
                        iM = iA3 + iB;
                        i8 += iM;
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    } else {
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    }
                    break;
                case 12:
                    if (j(obj, i7, i, i2, i3)) {
                        long j5 = unsafe.getInt(obj, j);
                        iA3 = g0.a(i9 << 3);
                        iB = g0.b(j5);
                        iM = iA3 + iB;
                        i8 += iM;
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    } else {
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    }
                    break;
                case 13:
                    if (j(obj, i7, i, i2, i3)) {
                        iA2 = g0.a(i9 << 3);
                        iM = iA2 + 4;
                        i8 += iM;
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    } else {
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    }
                    break;
                case 14:
                    if (j(obj, i7, i, i2, i3)) {
                        iA = g0.a(i9 << 3);
                        iM = iA + 8;
                        i8 += iM;
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    } else {
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    }
                    break;
                case 15:
                    if (j(obj, i7, i, i2, i3)) {
                        int i15 = unsafe.getInt(obj, j);
                        iA3 = g0.a(i9 << 3);
                        iB = g0.a((i15 >> 31) ^ (i15 + i15));
                        iM = iA3 + iB;
                        i8 += iM;
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    } else {
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    }
                    break;
                case 16:
                    if (j(obj, i7, i, i2, i3)) {
                        long j6 = unsafe.getLong(obj, j);
                        iA3 = g0.a(i9 << 3);
                        iB = g0.b((j6 >> 63) ^ (j6 + j6));
                        iM = iA3 + iB;
                        i8 += iM;
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    } else {
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    }
                    break;
                case 17:
                    if (j(obj, i7, i, i2, i3)) {
                        iM = g0.z(i9, (p26) unsafe.getObject(obj, j), B(i7));
                        i8 += iM;
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    } else {
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    }
                    break;
                case 18:
                    iM = c2.i(i9, (List) unsafe.getObject(obj, j), z);
                    i8 += iM;
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 19:
                    iM = c2.g(i9, (List) unsafe.getObject(obj, j), z);
                    i8 += iM;
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(obj, j);
                    int i16 = c2.f10782b;
                    iL = list.size() == 0 ? 0 : c2.l(list) + (list.size() * g0.a(i9 << 3));
                    i8 += iL;
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(obj, j);
                    int i17 = c2.f10782b;
                    size = list2.size();
                    if (size != 0) {
                        iA3 = c2.q(list2);
                        iA7 = g0.a(i9 << 3);
                        iB = size * iA7;
                        iM = iA3 + iB;
                        i8 += iM;
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    }
                    i8 += iM;
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(obj, j);
                    int i18 = c2.f10782b;
                    size = list3.size();
                    if (size != 0) {
                        iA3 = c2.k(list3);
                        iA7 = g0.a(i9 << 3);
                        iB = size * iA7;
                        iM = iA3 + iB;
                        i8 += iM;
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    }
                    i8 += iM;
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 23:
                    iM = c2.i(i9, (List) unsafe.getObject(obj, j), z);
                    i8 += iM;
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 24:
                    iM = c2.g(i9, (List) unsafe.getObject(obj, j), z);
                    i8 += iM;
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(obj, j);
                    int i19 = c2.f10782b;
                    int size2 = list4.size();
                    iM = size2 == 0 ? 0 : size2 * (g0.a(i9 << 3) + 1);
                    i8 += iM;
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 26:
                    List list5 = (List) unsafe.getObject(obj, j);
                    int i20 = c2.f10782b;
                    int size3 = list5.size();
                    if (size3 != 0) {
                        iL = g0.a(i9 << 3) * size3;
                        if (list5 instanceof h16) {
                            h16 h16Var = (h16) list5;
                            for (int i21 = 0; i21 < size3; i21++) {
                                Object objZza = h16Var.zza();
                                if (objZza instanceof zzdf) {
                                    int iZzd2 = ((zzdf) objZza).zzd();
                                    iL += g0.a(iZzd2) + iZzd2;
                                } else {
                                    iL += g0.C((String) objZza);
                                }
                            }
                        } else {
                            for (int i22 = 0; i22 < size3; i22++) {
                                Object obj2 = list5.get(i22);
                                if (obj2 instanceof zzdf) {
                                    int iZzd3 = ((zzdf) obj2).zzd();
                                    iL += g0.a(iZzd3) + iZzd3;
                                } else {
                                    iL += g0.C((String) obj2);
                                }
                            }
                        }
                    }
                    i8 += iL;
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 27:
                    List list6 = (List) unsafe.getObject(obj, j);
                    a2 a2VarB = B(i7);
                    int i23 = c2.f10782b;
                    int size4 = list6.size();
                    if (size4 == 0) {
                        iA8 = 0;
                    } else {
                        iA8 = g0.a(i9 << 3) * size4;
                        for (int i24 = 0; i24 < size4; i24++) {
                            Object obj3 = list6.get(i24);
                            if (obj3 instanceof c1) {
                                int iA12 = ((c1) obj3).a();
                                iA8 += g0.a(iA12) + iA12;
                            } else {
                                iA8 += g0.B((p26) obj3, a2VarB);
                            }
                        }
                    }
                    i8 += iA8;
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 28:
                    List list7 = (List) unsafe.getObject(obj, j);
                    int i25 = c2.f10782b;
                    int size5 = list7.size();
                    if (size5 == 0) {
                        iA9 = 0;
                    } else {
                        iA9 = size5 * g0.a(i9 << 3);
                        for (int i26 = 0; i26 < list7.size(); i26++) {
                            int iZzd4 = ((zzdf) list7.get(i26)).zzd();
                            iA9 += g0.a(iZzd4) + iZzd4;
                        }
                    }
                    i8 += iA9;
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 29:
                    List list8 = (List) unsafe.getObject(obj, j);
                    int i27 = c2.f10782b;
                    size = list8.size();
                    if (size != 0) {
                        iA3 = c2.p(list8);
                        iA7 = g0.a(i9 << 3);
                        iB = size * iA7;
                        iM = iA3 + iB;
                        i8 += iM;
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    }
                    i8 += iM;
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 30:
                    List list9 = (List) unsafe.getObject(obj, j);
                    int i28 = c2.f10782b;
                    size = list9.size();
                    if (size != 0) {
                        iA3 = c2.f(list9);
                        iA7 = g0.a(i9 << 3);
                        iB = size * iA7;
                        iM = iA3 + iB;
                        i8 += iM;
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    }
                    i8 += iM;
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 31:
                    iM = c2.g(i9, (List) unsafe.getObject(obj, j), z);
                    i8 += iM;
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 32:
                    iM = c2.i(i9, (List) unsafe.getObject(obj, j), z);
                    i8 += iM;
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 33:
                    List list10 = (List) unsafe.getObject(obj, j);
                    int i29 = c2.f10782b;
                    size = list10.size();
                    if (size != 0) {
                        iA3 = c2.n(list10);
                        iA7 = g0.a(i9 << 3);
                        iB = size * iA7;
                        iM = iA3 + iB;
                        i8 += iM;
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    }
                    i8 += iM;
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 34:
                    List list11 = (List) unsafe.getObject(obj, j);
                    int i30 = c2.f10782b;
                    size = list11.size();
                    if (size != 0) {
                        iA3 = c2.o(list11);
                        iA7 = g0.a(i9 << 3);
                        iB = size * iA7;
                        iM = iA3 + iB;
                        i8 += iM;
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    }
                    i8 += iM;
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 35:
                    iJ = c2.j((List) unsafe.getObject(obj, j));
                    if (iJ > 0) {
                        iA10 = g0.a(i9 << 3);
                        iA11 = g0.a(iJ);
                        iA9 = iA10 + iA11 + iJ;
                        i8 += iA9;
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    } else {
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    }
                    break;
                case 36:
                    iJ = c2.h((List) unsafe.getObject(obj, j));
                    if (iJ > 0) {
                        iA10 = g0.a(i9 << 3);
                        iA11 = g0.a(iJ);
                        iA9 = iA10 + iA11 + iJ;
                        i8 += iA9;
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    } else {
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    }
                    break;
                case 37:
                    iJ = c2.l((List) unsafe.getObject(obj, j));
                    if (iJ > 0) {
                        iA10 = g0.a(i9 << 3);
                        iA11 = g0.a(iJ);
                        iA9 = iA10 + iA11 + iJ;
                        i8 += iA9;
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    } else {
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    }
                    break;
                case 38:
                    iJ = c2.q((List) unsafe.getObject(obj, j));
                    if (iJ > 0) {
                        iA10 = g0.a(i9 << 3);
                        iA11 = g0.a(iJ);
                        iA9 = iA10 + iA11 + iJ;
                        i8 += iA9;
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    } else {
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    }
                    break;
                case 39:
                    iJ = c2.k((List) unsafe.getObject(obj, j));
                    if (iJ > 0) {
                        iA10 = g0.a(i9 << 3);
                        iA11 = g0.a(iJ);
                        iA9 = iA10 + iA11 + iJ;
                        i8 += iA9;
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    } else {
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    }
                    break;
                case 40:
                    iJ = c2.j((List) unsafe.getObject(obj, j));
                    if (iJ > 0) {
                        iA10 = g0.a(i9 << 3);
                        iA11 = g0.a(iJ);
                        iA9 = iA10 + iA11 + iJ;
                        i8 += iA9;
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    } else {
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    }
                    break;
                case 41:
                    iJ = c2.h((List) unsafe.getObject(obj, j));
                    if (iJ > 0) {
                        iA10 = g0.a(i9 << 3);
                        iA11 = g0.a(iJ);
                        iA9 = iA10 + iA11 + iJ;
                        i8 += iA9;
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    } else {
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    }
                    break;
                case 42:
                    List list12 = (List) unsafe.getObject(obj, j);
                    int i31 = c2.f10782b;
                    iJ = list12.size();
                    if (iJ > 0) {
                        iA10 = g0.a(i9 << 3);
                        iA11 = g0.a(iJ);
                        iA9 = iA10 + iA11 + iJ;
                        i8 += iA9;
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    } else {
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    }
                    break;
                case 43:
                    iJ = c2.p((List) unsafe.getObject(obj, j));
                    if (iJ > 0) {
                        iA10 = g0.a(i9 << 3);
                        iA11 = g0.a(iJ);
                        iA9 = iA10 + iA11 + iJ;
                        i8 += iA9;
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    } else {
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    }
                    break;
                case 44:
                    iJ = c2.f((List) unsafe.getObject(obj, j));
                    if (iJ > 0) {
                        iA10 = g0.a(i9 << 3);
                        iA11 = g0.a(iJ);
                        iA9 = iA10 + iA11 + iJ;
                        i8 += iA9;
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    } else {
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    }
                    break;
                case 45:
                    iJ = c2.h((List) unsafe.getObject(obj, j));
                    if (iJ > 0) {
                        iA10 = g0.a(i9 << 3);
                        iA11 = g0.a(iJ);
                        iA9 = iA10 + iA11 + iJ;
                        i8 += iA9;
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    } else {
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    }
                    break;
                case 46:
                    iJ = c2.j((List) unsafe.getObject(obj, j));
                    if (iJ > 0) {
                        iA10 = g0.a(i9 << 3);
                        iA11 = g0.a(iJ);
                        iA9 = iA10 + iA11 + iJ;
                        i8 += iA9;
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    } else {
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    }
                    break;
                case 47:
                    iJ = c2.n((List) unsafe.getObject(obj, j));
                    if (iJ > 0) {
                        iA10 = g0.a(i9 << 3);
                        iA11 = g0.a(iJ);
                        iA9 = iA10 + iA11 + iJ;
                        i8 += iA9;
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    } else {
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    }
                    break;
                case 48:
                    iJ = c2.o((List) unsafe.getObject(obj, j));
                    if (iJ > 0) {
                        iA10 = g0.a(i9 << 3);
                        iA11 = g0.a(iJ);
                        iA9 = iA10 + iA11 + iJ;
                        i8 += iA9;
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    } else {
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    }
                    break;
                case 49:
                    List list13 = (List) unsafe.getObject(obj, j);
                    a2 a2VarB2 = B(i7);
                    int i32 = c2.f10782b;
                    int size6 = list13.size();
                    if (size6 == 0) {
                        iZ = 0;
                    } else {
                        iZ = 0;
                        for (int i33 = 0; i33 < size6; i33++) {
                            iZ += g0.z(i9, (p26) list13.get(i33), a2VarB2);
                        }
                    }
                    i8 += iZ;
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
                case 50:
                    zzfg zzfgVar = (zzfg) unsafe.getObject(obj, j);
                    if (zzfgVar.isEmpty()) {
                        continue;
                    } else {
                        Iterator it = zzfgVar.entrySet().iterator();
                        if (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            entry.getKey();
                            entry.getValue();
                            throw null;
                        }
                    }
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                case 51:
                    if (m(obj, i9, i7)) {
                        iA = g0.a(i9 << 3);
                        iM = iA + 8;
                        i8 += iM;
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    } else {
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    }
                    break;
                case 52:
                    if (m(obj, i9, i7)) {
                        iA2 = g0.a(i9 << 3);
                        iM = iA2 + 4;
                        i8 += iM;
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    } else {
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    }
                    break;
                case 53:
                    if (m(obj, i9, i7)) {
                        long jZ = z(obj, j);
                        iA3 = g0.a(i9 << 3);
                        iB = g0.b(jZ);
                        iM = iA3 + iB;
                        i8 += iM;
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    } else {
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    }
                    break;
                case 54:
                    if (m(obj, i9, i7)) {
                        long jZ2 = z(obj, j);
                        iA3 = g0.a(i9 << 3);
                        iB = g0.b(jZ2);
                        iM = iA3 + iB;
                        i8 += iM;
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    } else {
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    }
                    break;
                case 55:
                    if (m(obj, i9, i7)) {
                        long jU = u(obj, j);
                        iA3 = g0.a(i9 << 3);
                        iB = g0.b(jU);
                        iM = iA3 + iB;
                        i8 += iM;
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    } else {
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    }
                    break;
                case 56:
                    if (m(obj, i9, i7)) {
                        iA = g0.a(i9 << 3);
                        iM = iA + 8;
                        i8 += iM;
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    } else {
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    }
                    break;
                case 57:
                    if (m(obj, i9, i7)) {
                        iA2 = g0.a(i9 << 3);
                        iM = iA2 + 4;
                        i8 += iM;
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    } else {
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    }
                    break;
                case 58:
                    if (m(obj, i9, i7)) {
                        iA4 = g0.a(i9 << 3);
                        iM = iA4 + 1;
                        i8 += iM;
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    } else {
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    }
                    break;
                case 59:
                    if (m(obj, i9, i7)) {
                        int i34 = i9 << 3;
                        Object object2 = unsafe.getObject(obj, j);
                        if (object2 instanceof zzdf) {
                            iA5 = g0.a(i34);
                            iZzd = ((zzdf) object2).zzd();
                            iA6 = g0.a(iZzd);
                            iM = iA5 + iA6 + iZzd;
                            i8 += iM;
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            z = false;
                            i4 = 1048575;
                        } else {
                            iA3 = g0.a(i34);
                            iB = g0.C((String) object2);
                            iM = iA3 + iB;
                            i8 += iM;
                            i7 += 3;
                            i5 = i;
                            i6 = i2;
                            z = false;
                            i4 = 1048575;
                        }
                    } else {
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    }
                    break;
                case 60:
                    if (m(obj, i9, i7)) {
                        iM = c2.m(i9, unsafe.getObject(obj, j), B(i7));
                        i8 += iM;
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    } else {
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    }
                    break;
                case 61:
                    if (m(obj, i9, i7)) {
                        zzdf zzdfVar2 = (zzdf) unsafe.getObject(obj, j);
                        iA5 = g0.a(i9 << 3);
                        iZzd = zzdfVar2.zzd();
                        iA6 = g0.a(iZzd);
                        iM = iA5 + iA6 + iZzd;
                        i8 += iM;
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    } else {
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    }
                    break;
                case 62:
                    if (m(obj, i9, i7)) {
                        int iU = u(obj, j);
                        iA3 = g0.a(i9 << 3);
                        iB = g0.a(iU);
                        iM = iA3 + iB;
                        i8 += iM;
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    } else {
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    }
                    break;
                case 63:
                    if (m(obj, i9, i7)) {
                        long jU2 = u(obj, j);
                        iA3 = g0.a(i9 << 3);
                        iB = g0.b(jU2);
                        iM = iA3 + iB;
                        i8 += iM;
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    } else {
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    }
                    break;
                case 64:
                    if (m(obj, i9, i7)) {
                        iA2 = g0.a(i9 << 3);
                        iM = iA2 + 4;
                        i8 += iM;
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    } else {
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    }
                    break;
                case 65:
                    if (m(obj, i9, i7)) {
                        iA = g0.a(i9 << 3);
                        iM = iA + 8;
                        i8 += iM;
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    } else {
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    }
                    break;
                case 66:
                    if (m(obj, i9, i7)) {
                        int iU2 = u(obj, j);
                        iA3 = g0.a(i9 << 3);
                        iB = g0.a((iU2 >> 31) ^ (iU2 + iU2));
                        iM = iA3 + iB;
                        i8 += iM;
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    } else {
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    }
                    break;
                case 67:
                    if (m(obj, i9, i7)) {
                        long jZ3 = z(obj, j);
                        iA3 = g0.a(i9 << 3);
                        iB = g0.b((jZ3 >> 63) ^ (jZ3 + jZ3));
                        iM = iA3 + iB;
                        i8 += iM;
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    } else {
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    }
                    break;
                case 68:
                    if (m(obj, i9, i7)) {
                        iM = g0.z(i9, (p26) unsafe.getObject(obj, j), B(i7));
                        i8 += iM;
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    } else {
                        i7 += 3;
                        i5 = i;
                        i6 = i2;
                        z = false;
                        i4 = 1048575;
                    }
                    break;
                default:
                    i7 += 3;
                    i5 = i;
                    i6 = i2;
                    z = false;
                    i4 = 1048575;
                    break;
            }
        }
        int iA13 = i8 + ((x0) obj).zzc.a();
        if (!this.f) {
            return iA13;
        }
        o0 o0Var = ((u0) obj).zzb;
        int iC = o0Var.f10831a.c();
        int iA14 = 0;
        for (int i35 = 0; i35 < iC; i35++) {
            Map.Entry entryG = o0Var.f10831a.g(i35);
            iA14 += o0.a((jz5) ((e2) entryG).a(), entryG.getValue());
        }
        for (Map.Entry entry2 : o0Var.f10831a.d()) {
            iA14 += o0.a((jz5) entry2.getKey(), entry2.getValue());
        }
        return iA13 + iA14;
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
    */
    public final boolean N(Object obj) {
        int i;
        int i2;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        while (i5 < this.h) {
            int[] iArr = this.g;
            int[] iArr2 = this.f10837a;
            int i6 = iArr[i5];
            int i7 = iArr2[i6];
            int iY = y(i6);
            int i8 = this.f10837a[i6 + 2];
            int i9 = i8 & 1048575;
            int i10 = 1 << (i8 >>> 20);
            if (i9 != i3) {
                if (i9 != 1048575) {
                    i4 = m.getInt(obj, i9);
                }
                i2 = i4;
                i = i9;
            } else {
                i = i3;
                i2 = i4;
            }
            if ((268435456 & iY) != 0 && !j(obj, i6, i, i2, i10)) {
                return false;
            }
            int iX = x(iY);
            if (iX == 9 || iX == 17) {
                if (j(obj, i6, i, i2, i10) && !k(obj, iY, B(i6))) {
                    return false;
                }
            } else if (iX == 27) {
                List list = (List) r2.k(obj, iY & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    a2 a2VarB = B(i6);
                    for (int i11 = 0; i11 < list.size(); i11++) {
                        if (!a2VarB.N(list.get(i11))) {
                            return false;
                        }
                    }
                }
            } else if (iX == 60 || iX == 68) {
                if (m(obj, i7, i6) && !k(obj, iY, B(i6))) {
                    return false;
                }
            } else if (iX != 49) {
                if (iX == 50 && !((zzfg) r2.k(obj, iY & 1048575)).isEmpty()) {
                    throw null;
                }
            }
            i5++;
            i3 = i;
            i4 = i2;
        }
        return !this.f || ((u0) obj).zzb.k();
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
    */
    final int p(Object obj, byte[] bArr, int i, int i2, int i3, x xVar) throws IOException {
        p1<T> p1Var;
        Unsafe unsafe;
        int i4;
        int i5;
        int i6;
        int iK;
        int i7;
        int i8;
        int iW;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        x xVar2;
        int i16;
        int i17;
        int i18;
        p1<T> p1Var2;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        Unsafe unsafe2;
        x xVar3;
        int i25;
        int i26;
        int i27;
        int i28;
        x xVar4;
        Object obj2;
        r06 r06Var;
        x xVar5;
        int i29;
        int i30;
        p1<T> p1Var3;
        int i31;
        int iJ;
        int iM;
        Object obj3;
        x xVar6;
        int i32;
        int i33;
        int i34;
        int iL;
        int i35;
        int iJ2;
        int i36;
        int i37;
        int iM2;
        int i38;
        int i39;
        int iA;
        int i40;
        int i41;
        int i42;
        p1<T> p1Var4 = this;
        byte[] bArr2 = bArr;
        int i43 = i2;
        int i44 = i3;
        x xVar7 = xVar;
        a(obj);
        Unsafe unsafe3 = m;
        int i45 = 0;
        int i46 = i;
        int i47 = -1;
        int i48 = 0;
        int i49 = 0;
        int i50 = 0;
        int i51 = 1048575;
        while (true) {
            if (i46 < i43) {
                int i52 = i46 + 1;
                byte b2 = bArr2[i46];
                if (b2 < 0) {
                    iK = y.k(b2, bArr2, i52, xVar7);
                    i6 = xVar7.f10876a;
                } else {
                    i6 = b2;
                    iK = i52;
                }
                int i53 = i6 >>> 3;
                if (i53 > i47) {
                    iW = (i53 < p1Var4.f10839c || i53 > p1Var4.d) ? -1 : p1Var4.w(i53, i48 / 3);
                } else if (i53 < p1Var4.f10839c || i53 > p1Var4.d) {
                    i7 = -1;
                    i8 = -1;
                    if (i8 != i7) {
                        i9 = iK;
                        i10 = i50;
                        i11 = i51;
                        i12 = i53;
                        unsafe = unsafe3;
                        i13 = i44;
                        i14 = 0;
                        i15 = i6;
                        xVar2 = xVar7;
                    } else {
                        int i54 = i6 & 7;
                        int[] iArr = p1Var4.f10837a;
                        int i55 = iArr[i8 + 1];
                        int i56 = i6;
                        int iX = x(i55);
                        long j = i55 & 1048575;
                        String str = "Protocol message had invalid UTF-8.";
                        if (iX <= 17) {
                            int i57 = iArr[i8 + 2];
                            int i58 = 1 << (i57 >>> 20);
                            int i59 = i57 & 1048575;
                            if (i59 != i51) {
                                if (i51 != 1048575) {
                                    unsafe3.putInt(obj, i51, i50);
                                }
                                i50 = i59 == 1048575 ? 0 : unsafe3.getInt(obj, i59);
                                i11 = i59;
                            } else {
                                i11 = i51;
                            }
                            switch (iX) {
                                case 0:
                                    i19 = iK;
                                    i20 = i8;
                                    i21 = i56;
                                    i45 = 0;
                                    if (i54 == 1) {
                                        i46 = i19 + 8;
                                        i50 |= i58;
                                        r2.t(obj, j, Double.longBitsToDouble(y.q(bArr2, i19)));
                                        i49 = i21;
                                        i48 = i20;
                                        i51 = i11;
                                        i47 = i53;
                                        i43 = i2;
                                        i44 = i3;
                                    } else {
                                        i22 = i50;
                                        i23 = i19;
                                        unsafe2 = unsafe3;
                                        xVar3 = xVar7;
                                        i25 = i21;
                                        i26 = i20;
                                        i13 = i3;
                                        xVar2 = xVar3;
                                        i12 = i53;
                                        unsafe = unsafe2;
                                        i14 = i26;
                                        i10 = i22;
                                        i9 = i23;
                                        i15 = i25;
                                    }
                                    break;
                                case 1:
                                    i19 = iK;
                                    i20 = i8;
                                    i21 = i56;
                                    i45 = 0;
                                    if (i54 == 5) {
                                        i46 = i19 + 4;
                                        i50 |= i58;
                                        r2.u(obj, j, Float.intBitsToFloat(y.c(bArr2, i19)));
                                        i49 = i21;
                                        i48 = i20;
                                        i51 = i11;
                                        i47 = i53;
                                        i43 = i2;
                                        i44 = i3;
                                    } else {
                                        i22 = i50;
                                        i23 = i19;
                                        unsafe2 = unsafe3;
                                        xVar3 = xVar7;
                                        i25 = i21;
                                        i26 = i20;
                                        i13 = i3;
                                        xVar2 = xVar3;
                                        i12 = i53;
                                        unsafe = unsafe2;
                                        i14 = i26;
                                        i10 = i22;
                                        i9 = i23;
                                        i15 = i25;
                                    }
                                    break;
                                case 2:
                                case 3:
                                    i19 = iK;
                                    i20 = i8;
                                    i21 = i56;
                                    i45 = 0;
                                    if (i54 == 0) {
                                        int i60 = i50 | i58;
                                        int iM3 = y.m(bArr2, i19, xVar7);
                                        unsafe3.putLong(obj, j, xVar7.f10877b);
                                        i50 = i60;
                                        i46 = iM3;
                                        i49 = i21;
                                        i48 = i20;
                                        i51 = i11;
                                        i47 = i53;
                                        i43 = i2;
                                        i44 = i3;
                                    } else {
                                        i22 = i50;
                                        i23 = i19;
                                        unsafe2 = unsafe3;
                                        xVar3 = xVar7;
                                        i25 = i21;
                                        i26 = i20;
                                        i13 = i3;
                                        xVar2 = xVar3;
                                        i12 = i53;
                                        unsafe = unsafe2;
                                        i14 = i26;
                                        i10 = i22;
                                        i9 = i23;
                                        i15 = i25;
                                    }
                                    break;
                                case 4:
                                case 11:
                                    i19 = iK;
                                    i20 = i8;
                                    i21 = i56;
                                    i45 = 0;
                                    if (i54 == 0) {
                                        i50 |= i58;
                                        i46 = y.j(bArr2, i19, xVar7);
                                        unsafe3.putInt(obj, j, xVar7.f10876a);
                                        i49 = i21;
                                        i48 = i20;
                                        i51 = i11;
                                        i47 = i53;
                                        i43 = i2;
                                        i44 = i3;
                                    } else {
                                        i22 = i50;
                                        i23 = i19;
                                        unsafe2 = unsafe3;
                                        xVar3 = xVar7;
                                        i25 = i21;
                                        i26 = i20;
                                        i13 = i3;
                                        xVar2 = xVar3;
                                        i12 = i53;
                                        unsafe = unsafe2;
                                        i14 = i26;
                                        i10 = i22;
                                        i9 = i23;
                                        i15 = i25;
                                    }
                                    break;
                                case 5:
                                case 14:
                                    i19 = iK;
                                    i20 = i8;
                                    i21 = i56;
                                    i45 = 0;
                                    if (i54 == 1) {
                                        unsafe3.putLong(obj, j, y.q(bArr2, i19));
                                        i46 = i19 + 8;
                                        i50 = i58 | i50;
                                        i49 = i21;
                                        i48 = i20;
                                        i51 = i11;
                                        i47 = i53;
                                        i43 = i2;
                                        i44 = i3;
                                    } else {
                                        i22 = i50;
                                        i23 = i19;
                                        unsafe2 = unsafe3;
                                        xVar3 = xVar7;
                                        i25 = i21;
                                        i26 = i20;
                                        i13 = i3;
                                        xVar2 = xVar3;
                                        i12 = i53;
                                        unsafe = unsafe2;
                                        i14 = i26;
                                        i10 = i22;
                                        i9 = i23;
                                        i15 = i25;
                                    }
                                    break;
                                case 6:
                                case 13:
                                    i19 = iK;
                                    i20 = i8;
                                    i21 = i56;
                                    i45 = 0;
                                    if (i54 == 5) {
                                        i46 = i19 + 4;
                                        i50 |= i58;
                                        unsafe3.putInt(obj, j, y.c(bArr2, i19));
                                        i49 = i21;
                                        i48 = i20;
                                        i51 = i11;
                                        i47 = i53;
                                        i43 = i2;
                                        i44 = i3;
                                    } else {
                                        i22 = i50;
                                        i23 = i19;
                                        unsafe2 = unsafe3;
                                        xVar3 = xVar7;
                                        i25 = i21;
                                        i26 = i20;
                                        i13 = i3;
                                        xVar2 = xVar3;
                                        i12 = i53;
                                        unsafe = unsafe2;
                                        i14 = i26;
                                        i10 = i22;
                                        i9 = i23;
                                        i15 = i25;
                                    }
                                    break;
                                case 7:
                                    i19 = iK;
                                    i20 = i8;
                                    i21 = i56;
                                    i45 = 0;
                                    if (i54 == 0) {
                                        i50 |= i58;
                                        i46 = y.m(bArr2, i19, xVar7);
                                        r2.r(obj, j, xVar7.f10877b != 0);
                                        i49 = i21;
                                        i48 = i20;
                                        i51 = i11;
                                        i47 = i53;
                                        i43 = i2;
                                        i44 = i3;
                                    } else {
                                        i22 = i50;
                                        i23 = i19;
                                        unsafe2 = unsafe3;
                                        xVar3 = xVar7;
                                        i25 = i21;
                                        i26 = i20;
                                        i13 = i3;
                                        xVar2 = xVar3;
                                        i12 = i53;
                                        unsafe = unsafe2;
                                        i14 = i26;
                                        i10 = i22;
                                        i9 = i23;
                                        i15 = i25;
                                    }
                                    break;
                                case 8:
                                    i19 = iK;
                                    i20 = i8;
                                    i21 = i56;
                                    if (i54 == 2) {
                                        if ((i55 & 536870912) != 0) {
                                            i46 = y.j(bArr2, i19, xVar7);
                                            int i61 = xVar7.f10876a;
                                            if (i61 < 0) {
                                                throw new zzer("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            }
                                            int i62 = i50 | i58;
                                            if (i61 == 0) {
                                                xVar7.f10878c = "";
                                                i24 = i62;
                                                i45 = 0;
                                            } else {
                                                int length = bArr2.length;
                                                int i63 = w2.f10874b;
                                                if ((i46 | i61 | ((length - i46) - i61)) < 0) {
                                                    throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(i46), Integer.valueOf(i61)));
                                                }
                                                int i64 = i46 + i61;
                                                char[] cArr = new char[i61];
                                                int i65 = 0;
                                                while (i46 < i64) {
                                                    byte b3 = bArr2[i46];
                                                    if (t2.d(b3)) {
                                                        i46++;
                                                        cArr[i65] = (char) b3;
                                                        i65++;
                                                    } else {
                                                        while (i46 < i64) {
                                                            int i66 = i46 + 1;
                                                            byte b4 = bArr2[i46];
                                                            if (t2.d(b4)) {
                                                                int i67 = i65 + 1;
                                                                cArr[i65] = (char) b4;
                                                                i46 = i66;
                                                                while (true) {
                                                                    i65 = i67;
                                                                    if (i46 < i64) {
                                                                        byte b5 = bArr2[i46];
                                                                        if (t2.d(b5)) {
                                                                            i46++;
                                                                            i67 = i65 + 1;
                                                                            cArr[i65] = (char) b5;
                                                                        }
                                                                    }
                                                                }
                                                            } else if (b4 >= -32) {
                                                                int i68 = i62;
                                                                String str2 = str;
                                                                if (b4 < -16) {
                                                                    if (i66 >= i64 - 1) {
                                                                        throw new zzer(str2);
                                                                    }
                                                                    int i69 = i66 + 1;
                                                                    t2.b(b4, bArr2[i66], bArr2[i69], cArr, i65);
                                                                    i65++;
                                                                    str = str2;
                                                                    i62 = i68;
                                                                    i46 = i69 + 1;
                                                                } else {
                                                                    if (i66 >= i64 - 2) {
                                                                        throw new zzer(str2);
                                                                    }
                                                                    int i70 = i66 + 1;
                                                                    byte b6 = bArr2[i66];
                                                                    int i71 = i70 + 1;
                                                                    t2.a(b4, b6, bArr2[i70], bArr2[i71], cArr, i65);
                                                                    i65 += 2;
                                                                    i46 = i71 + 1;
                                                                    str = str2;
                                                                    i62 = i68;
                                                                }
                                                            } else {
                                                                if (i66 >= i64) {
                                                                    throw new zzer(str);
                                                                }
                                                                t2.c(b4, bArr2[i66], cArr, i65);
                                                                i65++;
                                                                i46 = i66 + 1;
                                                            }
                                                        }
                                                        i24 = i62;
                                                        i45 = 0;
                                                        xVar7.f10878c = new String(cArr, 0, i65);
                                                        i46 = i64;
                                                    }
                                                }
                                                while (i46 < i64) {
                                                }
                                                i24 = i62;
                                                i45 = 0;
                                                xVar7.f10878c = new String(cArr, 0, i65);
                                                i46 = i64;
                                            }
                                            i50 = i24;
                                        } else {
                                            i45 = 0;
                                            i50 |= i58;
                                            i46 = y.h(bArr2, i19, xVar7);
                                        }
                                        unsafe3.putObject(obj, j, xVar7.f10878c);
                                        i49 = i21;
                                        i48 = i20;
                                        i51 = i11;
                                        i47 = i53;
                                        i43 = i2;
                                        i44 = i3;
                                    } else {
                                        i22 = i50;
                                        i23 = i19;
                                        unsafe2 = unsafe3;
                                        xVar3 = xVar7;
                                        i25 = i21;
                                        i26 = i20;
                                        i13 = i3;
                                        xVar2 = xVar3;
                                        i12 = i53;
                                        unsafe = unsafe2;
                                        i14 = i26;
                                        i10 = i22;
                                        i9 = i23;
                                        i15 = i25;
                                    }
                                    break;
                                case 9:
                                    i20 = i8;
                                    i21 = i56;
                                    if (i54 == 2) {
                                        int i72 = i50 | i58;
                                        Object objD = p1Var4.D(obj, i20);
                                        i46 = y.o(objD, p1Var4.B(i20), bArr, iK, i2, xVar);
                                        p1Var4.f(obj, i20, objD);
                                        i50 = i72;
                                        i49 = i21;
                                        i48 = i20;
                                        i51 = i11;
                                        i47 = i53;
                                        i45 = 0;
                                        i43 = i2;
                                        i44 = i3;
                                    } else {
                                        i23 = iK;
                                        i22 = i50;
                                        unsafe2 = unsafe3;
                                        xVar3 = xVar7;
                                        i25 = i21;
                                        i26 = i20;
                                        i13 = i3;
                                        xVar2 = xVar3;
                                        i12 = i53;
                                        unsafe = unsafe2;
                                        i14 = i26;
                                        i10 = i22;
                                        i9 = i23;
                                        i15 = i25;
                                    }
                                    break;
                                case 10:
                                    i20 = i8;
                                    i21 = i56;
                                    if (i54 == 2) {
                                        i50 |= i58;
                                        i46 = y.a(bArr2, iK, xVar7);
                                        unsafe3.putObject(obj, j, xVar7.f10878c);
                                        i49 = i21;
                                        i48 = i20;
                                        i51 = i11;
                                        i47 = i53;
                                        i45 = 0;
                                        i43 = i2;
                                        i44 = i3;
                                    } else {
                                        i23 = iK;
                                        i22 = i50;
                                        unsafe2 = unsafe3;
                                        xVar3 = xVar7;
                                        i25 = i21;
                                        i26 = i20;
                                        i13 = i3;
                                        xVar2 = xVar3;
                                        i12 = i53;
                                        unsafe = unsafe2;
                                        i14 = i26;
                                        i10 = i22;
                                        i9 = i23;
                                        i15 = i25;
                                    }
                                    break;
                                case 12:
                                    i20 = i8;
                                    i21 = i56;
                                    if (i54 == 0) {
                                        i46 = y.j(bArr2, iK, xVar7);
                                        int i73 = xVar7.f10876a;
                                        k06 k06VarA = p1Var4.A(i20);
                                        if ((i55 & Integer.MIN_VALUE) == 0 || k06VarA == null || k06VarA.a(i73)) {
                                            i50 |= i58;
                                            unsafe3.putInt(obj, j, i73);
                                        } else {
                                            q(obj).j(i21, Long.valueOf(i73));
                                        }
                                        i49 = i21;
                                        i48 = i20;
                                        i51 = i11;
                                        i47 = i53;
                                        i45 = 0;
                                        i43 = i2;
                                        i44 = i3;
                                    } else {
                                        i23 = iK;
                                        i22 = i50;
                                        unsafe2 = unsafe3;
                                        xVar3 = xVar7;
                                        i25 = i21;
                                        i26 = i20;
                                        i13 = i3;
                                        xVar2 = xVar3;
                                        i12 = i53;
                                        unsafe = unsafe2;
                                        i14 = i26;
                                        i10 = i22;
                                        i9 = i23;
                                        i15 = i25;
                                    }
                                    break;
                                case 15:
                                    i20 = i8;
                                    i21 = i56;
                                    if (i54 == 0) {
                                        i50 |= i58;
                                        i46 = y.j(bArr2, iK, xVar7);
                                        unsafe3.putInt(obj, j, e0.a(xVar7.f10876a));
                                        i49 = i21;
                                        i48 = i20;
                                        i51 = i11;
                                        i47 = i53;
                                        i45 = 0;
                                        i43 = i2;
                                        i44 = i3;
                                    } else {
                                        i23 = iK;
                                        i22 = i50;
                                        unsafe2 = unsafe3;
                                        xVar3 = xVar7;
                                        i25 = i21;
                                        i26 = i20;
                                        i13 = i3;
                                        xVar2 = xVar3;
                                        i12 = i53;
                                        unsafe = unsafe2;
                                        i14 = i26;
                                        i10 = i22;
                                        i9 = i23;
                                        i15 = i25;
                                    }
                                    break;
                                case 16:
                                    if (i54 == 0) {
                                        int i74 = i50 | i58;
                                        int iM4 = y.m(bArr2, iK, xVar7);
                                        i20 = i8;
                                        i21 = i56;
                                        unsafe3.putLong(obj, j, e0.b(xVar7.f10877b));
                                        i50 = i74;
                                        i46 = iM4;
                                        i49 = i21;
                                        i48 = i20;
                                        i51 = i11;
                                        i47 = i53;
                                        i45 = 0;
                                        i43 = i2;
                                        i44 = i3;
                                    } else {
                                        i23 = iK;
                                        i26 = i8;
                                        i22 = i50;
                                        unsafe2 = unsafe3;
                                        xVar3 = xVar7;
                                        i25 = i56;
                                        i13 = i3;
                                        xVar2 = xVar3;
                                        i12 = i53;
                                        unsafe = unsafe2;
                                        i14 = i26;
                                        i10 = i22;
                                        i9 = i23;
                                        i15 = i25;
                                    }
                                    break;
                                default:
                                    i19 = iK;
                                    i20 = i8;
                                    i21 = i56;
                                    if (i54 == 3) {
                                        Object objD2 = p1Var4.D(obj, i20);
                                        int iN = y.n(objD2, p1Var4.B(i20), bArr, i19, i2, (i53 << 3) | 4, xVar);
                                        p1Var4.f(obj, i20, objD2);
                                        i44 = i3;
                                        xVar7 = xVar;
                                        i43 = i2;
                                        i47 = i53;
                                        unsafe3 = unsafe3;
                                        i48 = i20;
                                        i46 = iN;
                                        i51 = i11;
                                        i49 = i21;
                                        i45 = 0;
                                        i50 |= i58;
                                    } else {
                                        i22 = i50;
                                        i23 = i19;
                                        unsafe2 = unsafe3;
                                        xVar3 = xVar7;
                                        i25 = i21;
                                        i26 = i20;
                                        i13 = i3;
                                        xVar2 = xVar3;
                                        i12 = i53;
                                        unsafe = unsafe2;
                                        i14 = i26;
                                        i10 = i22;
                                        i9 = i23;
                                        i15 = i25;
                                    }
                                    break;
                            }
                        } else {
                            int i75 = iK;
                            i11 = i51;
                            x xVar8 = xVar7;
                            int i76 = i56;
                            int i77 = i8;
                            i10 = i50;
                            Unsafe unsafe4 = unsafe3;
                            i43 = i2;
                            if (iX != 27) {
                                unsafe = unsafe4;
                                if (iX <= 49) {
                                    long j2 = i55;
                                    Unsafe unsafe5 = m;
                                    r06 r06Var2 = (r06) unsafe5.getObject(obj, j);
                                    if (r06Var2.S()) {
                                        obj2 = "";
                                        r06Var = r06Var2;
                                    } else {
                                        int size = r06Var2.size();
                                        if (size == 0) {
                                            obj2 = "";
                                            i36 = 10;
                                        } else {
                                            obj2 = "";
                                            i36 = size + size;
                                        }
                                        r06 r06VarD = r06Var2.d(i36);
                                        unsafe5.putObject(obj, j, r06VarD);
                                        r06Var = r06VarD;
                                    }
                                    switch (iX) {
                                        case 18:
                                        case 35:
                                            xVar5 = xVar8;
                                            r06 r06Var3 = r06Var;
                                            i29 = i75;
                                            i30 = i77;
                                            p1Var3 = p1Var4;
                                            i12 = i53;
                                            i31 = i76;
                                            if (i54 == 2) {
                                                int i78 = y.f10882b;
                                                i0 i0Var = (i0) r06Var3;
                                                iJ = y.j(bArr2, i29, xVar5);
                                                int i79 = xVar5.f10876a + iJ;
                                                while (iJ < i79) {
                                                    i0Var.e(Double.longBitsToDouble(y.q(bArr2, iJ)));
                                                    iJ += 8;
                                                }
                                                if (iJ != i79) {
                                                    throw new zzer("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                i46 = iJ;
                                                if (i46 != i29) {
                                                    i47 = i12;
                                                    i48 = i30;
                                                    p1Var4 = p1Var3;
                                                    i49 = i31;
                                                    i51 = i11;
                                                    i50 = i10;
                                                    i45 = 0;
                                                    i44 = i3;
                                                    xVar7 = xVar5;
                                                    unsafe3 = unsafe;
                                                } else {
                                                    i13 = i3;
                                                    i9 = i46;
                                                    i14 = i30;
                                                    xVar2 = xVar5;
                                                    i15 = i31;
                                                }
                                                break;
                                            } else {
                                                if (i54 == 1) {
                                                    i46 = i29 + 8;
                                                    int i80 = y.f10882b;
                                                    i0 i0Var2 = (i0) r06Var3;
                                                    i0Var2.e(Double.longBitsToDouble(y.q(bArr2, i29)));
                                                    while (i46 < i43) {
                                                        int iJ3 = y.j(bArr2, i46, xVar5);
                                                        if (i31 == xVar5.f10876a) {
                                                            i0Var2.e(Double.longBitsToDouble(y.q(bArr2, iJ3)));
                                                            i46 = iJ3 + 8;
                                                        }
                                                    }
                                                } else {
                                                    i46 = i29;
                                                }
                                                if (i46 != i29) {
                                                }
                                            }
                                            break;
                                        case 19:
                                        case 36:
                                            xVar5 = xVar8;
                                            r06 r06Var4 = r06Var;
                                            i29 = i75;
                                            i30 = i77;
                                            p1Var3 = p1Var4;
                                            i12 = i53;
                                            i31 = i76;
                                            if (i54 == 2) {
                                                int i81 = y.f10882b;
                                                p0 p0Var = (p0) r06Var4;
                                                iJ = y.j(bArr2, i29, xVar5);
                                                int i82 = xVar5.f10876a + iJ;
                                                while (iJ < i82) {
                                                    p0Var.E(Float.intBitsToFloat(y.c(bArr2, iJ)));
                                                    iJ += 4;
                                                }
                                                if (iJ != i82) {
                                                    throw new zzer("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                i46 = iJ;
                                                if (i46 != i29) {
                                                }
                                            } else {
                                                if (i54 == 5) {
                                                    i46 = i29 + 4;
                                                    int i83 = y.f10882b;
                                                    p0 p0Var2 = (p0) r06Var4;
                                                    p0Var2.E(Float.intBitsToFloat(y.c(bArr2, i29)));
                                                    while (i46 < i43) {
                                                        int iJ4 = y.j(bArr2, i46, xVar5);
                                                        if (i31 == xVar5.f10876a) {
                                                            p0Var2.E(Float.intBitsToFloat(y.c(bArr2, iJ4)));
                                                            i46 = iJ4 + 4;
                                                        }
                                                    }
                                                }
                                                if (i46 != i29) {
                                                }
                                            }
                                            break;
                                        case 20:
                                        case 21:
                                        case 37:
                                        case 38:
                                            xVar5 = xVar8;
                                            r06 r06Var5 = r06Var;
                                            i29 = i75;
                                            i30 = i77;
                                            p1Var3 = p1Var4;
                                            i12 = i53;
                                            i31 = i76;
                                            if (i54 == 2) {
                                                int i84 = y.f10882b;
                                                g1 g1Var = (g1) r06Var5;
                                                iJ = y.j(bArr2, i29, xVar5);
                                                int i85 = xVar5.f10876a + iJ;
                                                while (iJ < i85) {
                                                    iJ = y.m(bArr2, iJ, xVar5);
                                                    g1Var.e(xVar5.f10877b);
                                                }
                                                if (iJ != i85) {
                                                    throw new zzer("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                i46 = iJ;
                                                if (i46 != i29) {
                                                }
                                            } else {
                                                if (i54 == 0) {
                                                    int i86 = y.f10882b;
                                                    g1 g1Var2 = (g1) r06Var5;
                                                    iM = y.m(bArr2, i29, xVar5);
                                                    g1Var2.e(xVar5.f10877b);
                                                    while (iM < i43) {
                                                        int iJ5 = y.j(bArr2, iM, xVar5);
                                                        if (i31 == xVar5.f10876a) {
                                                            iM = y.m(bArr2, iJ5, xVar5);
                                                            g1Var2.e(xVar5.f10877b);
                                                        } else {
                                                            i46 = iM;
                                                            if (i46 != i29) {
                                                            }
                                                        }
                                                    }
                                                    i46 = iM;
                                                    if (i46 != i29) {
                                                    }
                                                }
                                                i46 = i29;
                                                if (i46 != i29) {
                                                }
                                            }
                                            break;
                                        case 22:
                                        case 29:
                                        case 39:
                                        case 43:
                                            xVar5 = xVar8;
                                            r06 r06Var6 = r06Var;
                                            i12 = i53;
                                            i31 = i76;
                                            i29 = i75;
                                            i30 = i77;
                                            if (i54 == 2) {
                                                i46 = y.g(bArr2, i29, r06Var6, xVar5);
                                                p1Var3 = this;
                                                if (i46 != i29) {
                                                }
                                            } else {
                                                if (i54 == 0) {
                                                    p1Var3 = this;
                                                    i46 = y.l(i31, bArr, i29, i2, r06Var6, xVar);
                                                    if (i46 != i29) {
                                                    }
                                                }
                                                p1Var3 = this;
                                                i46 = i29;
                                                if (i46 != i29) {
                                                }
                                            }
                                            break;
                                        case 23:
                                        case 32:
                                        case 40:
                                        case 46:
                                            xVar5 = xVar8;
                                            r06 r06Var7 = r06Var;
                                            i12 = i53;
                                            i31 = i76;
                                            i29 = i75;
                                            i30 = i77;
                                            if (i54 == 2) {
                                                int i87 = y.f10882b;
                                                g1 g1Var3 = (g1) r06Var7;
                                                iM = y.j(bArr2, i29, xVar5);
                                                int i88 = xVar5.f10876a + iM;
                                                while (iM < i88) {
                                                    g1Var3.e(y.q(bArr2, iM));
                                                    iM += 8;
                                                }
                                                if (iM != i88) {
                                                    throw new zzer("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                p1Var3 = this;
                                                i46 = iM;
                                                if (i46 != i29) {
                                                }
                                            } else {
                                                if (i54 == 1) {
                                                    i46 = i29 + 8;
                                                    int i89 = y.f10882b;
                                                    g1 g1Var4 = (g1) r06Var7;
                                                    g1Var4.e(y.q(bArr2, i29));
                                                    while (i46 < i43) {
                                                        int iJ6 = y.j(bArr2, i46, xVar5);
                                                        if (i31 == xVar5.f10876a) {
                                                            g1Var4.e(y.q(bArr2, iJ6));
                                                            i46 = iJ6 + 8;
                                                        } else {
                                                            p1Var3 = this;
                                                            if (i46 != i29) {
                                                            }
                                                        }
                                                    }
                                                    p1Var3 = this;
                                                    if (i46 != i29) {
                                                    }
                                                }
                                                p1Var3 = this;
                                                i46 = i29;
                                                if (i46 != i29) {
                                                }
                                            }
                                            break;
                                        case 24:
                                        case 31:
                                        case 41:
                                        case 45:
                                            xVar5 = xVar8;
                                            r06 r06Var8 = r06Var;
                                            i12 = i53;
                                            i31 = i76;
                                            i29 = i75;
                                            i30 = i77;
                                            if (i54 == 2) {
                                                int i90 = y.f10882b;
                                                y0 y0Var = (y0) r06Var8;
                                                iM = y.j(bArr2, i29, xVar5);
                                                int i91 = xVar5.f10876a + iM;
                                                while (iM < i91) {
                                                    y0Var.f(y.c(bArr2, iM));
                                                    iM += 4;
                                                }
                                                if (iM != i91) {
                                                    throw new zzer("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                p1Var3 = this;
                                                i46 = iM;
                                                if (i46 != i29) {
                                                }
                                            } else {
                                                if (i54 == 5) {
                                                    i46 = i29 + 4;
                                                    int i92 = y.f10882b;
                                                    y0 y0Var2 = (y0) r06Var8;
                                                    y0Var2.f(y.c(bArr2, i29));
                                                    while (i46 < i43) {
                                                        int iJ7 = y.j(bArr2, i46, xVar5);
                                                        if (i31 == xVar5.f10876a) {
                                                            y0Var2.f(y.c(bArr2, iJ7));
                                                            i46 = iJ7 + 4;
                                                        } else {
                                                            p1Var3 = this;
                                                            if (i46 != i29) {
                                                            }
                                                        }
                                                    }
                                                    p1Var3 = this;
                                                    if (i46 != i29) {
                                                    }
                                                }
                                                p1Var3 = this;
                                                i46 = i29;
                                                if (i46 != i29) {
                                                }
                                            }
                                            break;
                                        case 25:
                                        case 42:
                                            xVar5 = xVar8;
                                            r06 r06Var9 = r06Var;
                                            i12 = i53;
                                            i31 = i76;
                                            i29 = i75;
                                            i30 = i77;
                                            if (i54 == 2) {
                                                int i93 = y.f10882b;
                                                z zVar = (z) r06Var9;
                                                iM = y.j(bArr2, i29, xVar5);
                                                int i94 = xVar5.f10876a + iM;
                                                while (iM < i94) {
                                                    iM = y.m(bArr2, iM, xVar5);
                                                    zVar.c(xVar5.f10877b != 0);
                                                }
                                                if (iM != i94) {
                                                    throw new zzer("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                p1Var3 = this;
                                                i46 = iM;
                                                if (i46 != i29) {
                                                }
                                            } else {
                                                if (i54 == 0) {
                                                    int i95 = y.f10882b;
                                                    z zVar2 = (z) r06Var9;
                                                    i46 = y.m(bArr2, i29, xVar5);
                                                    zVar2.c(xVar5.f10877b != 0);
                                                    while (i46 < i43) {
                                                        int iJ8 = y.j(bArr2, i46, xVar5);
                                                        if (i31 == xVar5.f10876a) {
                                                            i46 = y.m(bArr2, iJ8, xVar5);
                                                            zVar2.c(xVar5.f10877b != 0);
                                                        } else {
                                                            p1Var3 = this;
                                                            if (i46 != i29) {
                                                            }
                                                        }
                                                    }
                                                    p1Var3 = this;
                                                    if (i46 != i29) {
                                                    }
                                                }
                                                p1Var3 = this;
                                                i46 = i29;
                                                if (i46 != i29) {
                                                }
                                            }
                                            break;
                                        case 26:
                                            p1<T> p1Var5 = p1Var4;
                                            r06 r06Var10 = r06Var;
                                            i12 = i53;
                                            i31 = i76;
                                            i29 = i75;
                                            i30 = i77;
                                            if (i54 != 2) {
                                                p1Var3 = this;
                                                xVar5 = xVar8;
                                                i46 = i29;
                                                if (i46 != i29) {
                                                }
                                            } else if ((j2 & 536870912) == 0) {
                                                int iJ9 = y.j(bArr2, i29, xVar8);
                                                int i96 = xVar8.f10876a;
                                                if (i96 < 0) {
                                                    throw new zzer("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                }
                                                if (i96 == 0) {
                                                    obj3 = obj2;
                                                    r06Var10.add(obj3);
                                                } else {
                                                    obj3 = obj2;
                                                    r06Var10.add(new String(bArr2, iJ9, i96, z0.f10888a));
                                                    iJ9 += i96;
                                                }
                                                while (iJ9 < i43) {
                                                    int iJ10 = y.j(bArr2, iJ9, xVar8);
                                                    if (i31 == xVar8.f10876a) {
                                                        iJ9 = y.j(bArr2, iJ10, xVar8);
                                                        int i97 = xVar8.f10876a;
                                                        if (i97 < 0) {
                                                            throw new zzer("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                        }
                                                        if (i97 == 0) {
                                                            r06Var10.add(obj3);
                                                        } else {
                                                            r06Var10.add(new String(bArr2, iJ9, i97, z0.f10888a));
                                                            iJ9 += i97;
                                                        }
                                                    } else {
                                                        xVar5 = xVar8;
                                                        i46 = iJ9;
                                                        p1Var3 = p1Var5;
                                                        if (i46 != i29) {
                                                        }
                                                    }
                                                }
                                                xVar5 = xVar8;
                                                i46 = iJ9;
                                                p1Var3 = p1Var5;
                                                if (i46 != i29) {
                                                }
                                            } else {
                                                Object obj4 = obj2;
                                                iM = y.j(bArr2, i29, xVar8);
                                                int i98 = xVar8.f10876a;
                                                if (i98 < 0) {
                                                    throw new zzer("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                }
                                                if (i98 == 0) {
                                                    r06Var10.add(obj4);
                                                } else {
                                                    int i99 = iM + i98;
                                                    if (!w2.g(bArr2, iM, i99)) {
                                                        throw new zzer(str);
                                                    }
                                                    r06Var10.add(new String(bArr2, iM, i98, z0.f10888a));
                                                    iM = i99;
                                                }
                                                while (iM < i43) {
                                                    int iJ11 = y.j(bArr2, iM, xVar8);
                                                    if (i31 == xVar8.f10876a) {
                                                        iM = y.j(bArr2, iJ11, xVar8);
                                                        int i100 = xVar8.f10876a;
                                                        if (i100 < 0) {
                                                            throw new zzer("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                        }
                                                        if (i100 == 0) {
                                                            r06Var10.add(obj4);
                                                        } else {
                                                            int i101 = iM + i100;
                                                            if (!w2.g(bArr2, iM, i101)) {
                                                                throw new zzer(str);
                                                            }
                                                            r06Var10.add(new String(bArr2, iM, i100, z0.f10888a));
                                                            iM = i101;
                                                        }
                                                    } else {
                                                        p1Var3 = this;
                                                        xVar5 = xVar8;
                                                        i46 = iM;
                                                        if (i46 != i29) {
                                                        }
                                                    }
                                                }
                                                p1Var3 = this;
                                                xVar5 = xVar8;
                                                i46 = iM;
                                                if (i46 != i29) {
                                                }
                                            }
                                            break;
                                        case 27:
                                            xVar6 = xVar8;
                                            i32 = i76;
                                            i33 = i75;
                                            i34 = i77;
                                            if (i54 == 2) {
                                                unsafe = unsafe;
                                                i12 = i53;
                                                int iF = y.f(B(i34), i32, bArr, i33, i2, r06Var, xVar);
                                                xVar5 = xVar6;
                                                i30 = i34;
                                                i31 = i32;
                                                p1Var3 = this;
                                                i43 = i43;
                                                i46 = iF;
                                                i29 = i33;
                                                if (i46 != i29) {
                                                }
                                            } else {
                                                unsafe = unsafe;
                                                i12 = i53;
                                                p1Var3 = this;
                                                i31 = i32;
                                                i30 = i34;
                                                i29 = i33;
                                                xVar5 = xVar6;
                                                i46 = i29;
                                                if (i46 != i29) {
                                                }
                                            }
                                            break;
                                        case 28:
                                            xVar6 = xVar8;
                                            i32 = i76;
                                            i33 = i75;
                                            i34 = i77;
                                            if (i54 == 2) {
                                                int iJ12 = y.j(bArr2, i33, xVar6);
                                                int i102 = xVar6.f10876a;
                                                if (i102 < 0) {
                                                    throw new zzer("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                }
                                                if (i102 > bArr2.length - iJ12) {
                                                    throw new zzer("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                if (i102 == 0) {
                                                    r06Var.add(zzdf.zzb);
                                                } else {
                                                    r06Var.add(zzdf.zzr(bArr2, iJ12, i102));
                                                    iJ12 += i102;
                                                }
                                                while (iJ12 < i43) {
                                                    int iJ13 = y.j(bArr2, iJ12, xVar6);
                                                    if (i32 == xVar6.f10876a) {
                                                        iJ12 = y.j(bArr2, iJ13, xVar6);
                                                        int i103 = xVar6.f10876a;
                                                        if (i103 < 0) {
                                                            throw new zzer("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                        }
                                                        if (i103 > bArr2.length - iJ12) {
                                                            throw new zzer("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                        }
                                                        if (i103 == 0) {
                                                            r06Var.add(zzdf.zzb);
                                                        } else {
                                                            r06Var.add(zzdf.zzr(bArr2, iJ12, i103));
                                                            iJ12 += i103;
                                                        }
                                                    } else {
                                                        p1Var3 = this;
                                                        unsafe = unsafe;
                                                        i46 = iJ12;
                                                        i12 = i53;
                                                        i31 = i32;
                                                        i30 = i34;
                                                        i29 = i33;
                                                        xVar5 = xVar6;
                                                        if (i46 != i29) {
                                                        }
                                                    }
                                                }
                                                p1Var3 = this;
                                                unsafe = unsafe;
                                                i46 = iJ12;
                                                i12 = i53;
                                                i31 = i32;
                                                i30 = i34;
                                                i29 = i33;
                                                xVar5 = xVar6;
                                                if (i46 != i29) {
                                                }
                                            } else {
                                                p1Var3 = this;
                                                unsafe = unsafe;
                                                i12 = i53;
                                                i31 = i32;
                                                i30 = i34;
                                                i29 = i33;
                                                xVar5 = xVar6;
                                                i46 = i29;
                                                if (i46 != i29) {
                                                }
                                            }
                                            break;
                                        case 30:
                                        case 44:
                                            i32 = i76;
                                            i33 = i75;
                                            if (i54 == 2) {
                                                iL = y.g(bArr2, i33, r06Var, xVar8);
                                                xVar6 = xVar8;
                                                i34 = i77;
                                            } else if (i54 == 0) {
                                                xVar6 = xVar8;
                                                i34 = i77;
                                                iL = y.l(i32, bArr, i33, i2, r06Var, xVar);
                                            } else {
                                                p1Var3 = this;
                                                i29 = i33;
                                                i12 = i53;
                                                xVar5 = xVar8;
                                                i31 = i32;
                                                i30 = i77;
                                                i46 = i29;
                                                if (i46 != i29) {
                                                }
                                            }
                                            k06 k06VarA2 = p1Var4.A(i34);
                                            k2 k2Var = p1Var4.j;
                                            int i104 = c2.f10782b;
                                            if (k06VarA2 == null) {
                                                i35 = iL;
                                            } else if (r06Var instanceof RandomAccess) {
                                                int size2 = r06Var.size();
                                                i35 = iL;
                                                Object objS = null;
                                                int i105 = 0;
                                                for (int i106 = 0; i106 < size2; i106++) {
                                                    int iIntValue = ((Integer) r06Var.get(i106)).intValue();
                                                    if (k06VarA2.a(iIntValue)) {
                                                        if (i106 != i105) {
                                                            r06Var.set(i105, Integer.valueOf(iIntValue));
                                                        }
                                                        i105++;
                                                    } else {
                                                        objS = c2.s(obj, i53, iIntValue, objS, k2Var);
                                                    }
                                                }
                                                if (i105 != size2) {
                                                    r06Var.subList(i105, size2).clear();
                                                }
                                            } else {
                                                i35 = iL;
                                                Iterator it = r06Var.iterator();
                                                Object objS2 = null;
                                                while (it.hasNext()) {
                                                    int iIntValue2 = ((Integer) it.next()).intValue();
                                                    if (!k06VarA2.a(iIntValue2)) {
                                                        objS2 = c2.s(obj, i53, iIntValue2, objS2, k2Var);
                                                        it.remove();
                                                    }
                                                }
                                            }
                                            p1Var3 = this;
                                            i46 = i35;
                                            i12 = i53;
                                            i31 = i32;
                                            i30 = i34;
                                            i29 = i33;
                                            xVar5 = xVar6;
                                            if (i46 != i29) {
                                            }
                                            break;
                                        case 33:
                                        case 47:
                                            i32 = i76;
                                            i33 = i75;
                                            if (i54 == 2) {
                                                int i107 = y.f10882b;
                                                y0 y0Var3 = (y0) r06Var;
                                                iJ2 = y.j(bArr2, i33, xVar8);
                                                int i108 = xVar8.f10876a + iJ2;
                                                while (iJ2 < i108) {
                                                    iJ2 = y.j(bArr2, iJ2, xVar8);
                                                    y0Var3.f(e0.a(xVar8.f10876a));
                                                }
                                                if (iJ2 != i108) {
                                                    throw new zzer("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                            } else if (i54 == 0) {
                                                int i109 = y.f10882b;
                                                y0 y0Var4 = (y0) r06Var;
                                                iJ2 = y.j(bArr2, i33, xVar8);
                                                y0Var4.f(e0.a(xVar8.f10876a));
                                                while (iJ2 < i43) {
                                                    int iJ14 = y.j(bArr2, iJ2, xVar8);
                                                    if (i32 == xVar8.f10876a) {
                                                        iJ2 = y.j(bArr2, iJ14, xVar8);
                                                        y0Var4.f(e0.a(xVar8.f10876a));
                                                    }
                                                }
                                            } else {
                                                p1Var3 = p1Var4;
                                                i29 = i33;
                                                i12 = i53;
                                                xVar5 = xVar8;
                                                i31 = i32;
                                                i30 = i77;
                                                i46 = i29;
                                                if (i46 != i29) {
                                                }
                                            }
                                            p1Var3 = p1Var4;
                                            i29 = i33;
                                            i12 = i53;
                                            xVar5 = xVar8;
                                            i46 = iJ2;
                                            i31 = i32;
                                            i30 = i77;
                                            if (i46 != i29) {
                                            }
                                            break;
                                        case 34:
                                        case 48:
                                            if (i54 == 2) {
                                                int i110 = y.f10882b;
                                                g1 g1Var5 = (g1) r06Var;
                                                iM = y.j(bArr2, i75, xVar8);
                                                int i111 = xVar8.f10876a + iM;
                                                while (iM < i111) {
                                                    iM = y.m(bArr2, iM, xVar8);
                                                    g1Var5.e(e0.b(xVar8.f10877b));
                                                }
                                                if (iM != i111) {
                                                    throw new zzer("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                p1Var3 = p1Var4;
                                                i29 = i75;
                                                i12 = i53;
                                                i31 = i76;
                                                i30 = i77;
                                                xVar5 = xVar8;
                                                i46 = iM;
                                                if (i46 != i29) {
                                                }
                                            } else {
                                                i33 = i75;
                                                if (i54 == 0) {
                                                    int i112 = y.f10882b;
                                                    g1 g1Var6 = (g1) r06Var;
                                                    iJ2 = y.m(bArr2, i33, xVar8);
                                                    g1Var6.e(e0.b(xVar8.f10877b));
                                                    while (true) {
                                                        if (iJ2 < i43) {
                                                            int iJ15 = y.j(bArr2, iJ2, xVar8);
                                                            i32 = i76;
                                                            if (i32 == xVar8.f10876a) {
                                                                iJ2 = y.m(bArr2, iJ15, xVar8);
                                                                g1Var6.e(e0.b(xVar8.f10877b));
                                                                i76 = i32;
                                                            }
                                                        } else {
                                                            i32 = i76;
                                                        }
                                                    }
                                                    p1Var3 = p1Var4;
                                                    i29 = i33;
                                                    i12 = i53;
                                                    xVar5 = xVar8;
                                                    i46 = iJ2;
                                                    i31 = i32;
                                                    i30 = i77;
                                                    if (i46 != i29) {
                                                    }
                                                } else {
                                                    p1Var3 = p1Var4;
                                                    i29 = i33;
                                                    i12 = i53;
                                                    i31 = i76;
                                                    i30 = i77;
                                                    xVar5 = xVar8;
                                                    i46 = i29;
                                                    if (i46 != i29) {
                                                    }
                                                }
                                            }
                                            break;
                                        default:
                                            xVar5 = xVar8;
                                            r06 r06Var11 = r06Var;
                                            i29 = i75;
                                            i30 = i77;
                                            p1Var3 = p1Var4;
                                            i12 = i53;
                                            i31 = i76;
                                            if (i54 == 3) {
                                                int i113 = (i31 & (-8)) | 4;
                                                a2 a2VarB = p1Var3.B(i30);
                                                i46 = y.d(a2VarB, bArr, i29, i2, i113, xVar);
                                                r06Var11.add(xVar5.f10878c);
                                                while (i46 < i43) {
                                                    int iJ16 = y.j(bArr2, i46, xVar5);
                                                    if (i31 == xVar5.f10876a) {
                                                        i46 = y.d(a2VarB, bArr, iJ16, i2, i113, xVar);
                                                        r06Var11.add(xVar5.f10878c);
                                                    }
                                                }
                                            }
                                            if (i46 != i29) {
                                            }
                                            break;
                                    }
                                } else {
                                    i27 = i77;
                                    xVar4 = xVar8;
                                    p1<T> p1Var6 = p1Var4;
                                    i12 = i53;
                                    i28 = i76;
                                    if (iX != 50) {
                                        Unsafe unsafe6 = m;
                                        i14 = i27;
                                        long j3 = iArr[i27 + 2] & 1048575;
                                        switch (iX) {
                                            case 51:
                                                xVar2 = xVar4;
                                                i15 = i28;
                                                i37 = i75;
                                                if (i54 == 1) {
                                                    iM2 = i37 + 8;
                                                    unsafe6.putObject(obj, j, Double.valueOf(Double.longBitsToDouble(y.q(bArr2, i37))));
                                                    unsafe6.putInt(obj, j3, i12);
                                                } else {
                                                    iM2 = i37;
                                                }
                                                if (iM2 == i37) {
                                                    i43 = i2;
                                                    i44 = i3;
                                                    i46 = iM2;
                                                    xVar7 = xVar2;
                                                    i49 = i15;
                                                    i51 = i11;
                                                    i50 = i10;
                                                    unsafe3 = unsafe;
                                                    i48 = i14;
                                                    i45 = 0;
                                                    i47 = i12;
                                                    p1Var4 = this;
                                                } else {
                                                    i13 = i3;
                                                    i9 = iM2;
                                                }
                                                break;
                                            case 52:
                                                xVar2 = xVar4;
                                                i15 = i28;
                                                i37 = i75;
                                                if (i54 == 5) {
                                                    iM2 = i37 + 4;
                                                    unsafe6.putObject(obj, j, Float.valueOf(Float.intBitsToFloat(y.c(bArr2, i37))));
                                                    unsafe6.putInt(obj, j3, i12);
                                                }
                                                if (iM2 == i37) {
                                                }
                                                break;
                                            case 53:
                                            case 54:
                                                xVar2 = xVar4;
                                                i15 = i28;
                                                i37 = i75;
                                                if (i54 == 0) {
                                                    iM2 = y.m(bArr2, i37, xVar2);
                                                    unsafe6.putObject(obj, j, Long.valueOf(xVar2.f10877b));
                                                    unsafe6.putInt(obj, j3, i12);
                                                }
                                                if (iM2 == i37) {
                                                }
                                                break;
                                            case 55:
                                            case 62:
                                                xVar2 = xVar4;
                                                i15 = i28;
                                                i37 = i75;
                                                if (i54 == 0) {
                                                    iM2 = y.j(bArr2, i37, xVar2);
                                                    unsafe6.putObject(obj, j, Integer.valueOf(xVar2.f10876a));
                                                    unsafe6.putInt(obj, j3, i12);
                                                }
                                                if (iM2 == i37) {
                                                }
                                                break;
                                            case 56:
                                            case 65:
                                                xVar2 = xVar4;
                                                i15 = i28;
                                                i37 = i75;
                                                if (i54 == 1) {
                                                    iM2 = i37 + 8;
                                                    unsafe6.putObject(obj, j, Long.valueOf(y.q(bArr2, i37)));
                                                    unsafe6.putInt(obj, j3, i12);
                                                }
                                                if (iM2 == i37) {
                                                }
                                                break;
                                            case 57:
                                            case 64:
                                                xVar2 = xVar4;
                                                i15 = i28;
                                                i37 = i75;
                                                if (i54 == 5) {
                                                    iM2 = i37 + 4;
                                                    unsafe6.putObject(obj, j, Integer.valueOf(y.c(bArr2, i37)));
                                                    unsafe6.putInt(obj, j3, i12);
                                                }
                                                if (iM2 == i37) {
                                                }
                                                break;
                                            case 58:
                                                xVar2 = xVar4;
                                                i15 = i28;
                                                i37 = i75;
                                                if (i54 == 0) {
                                                    iM2 = y.m(bArr2, i37, xVar2);
                                                    unsafe6.putObject(obj, j, Boolean.valueOf(xVar2.f10877b != 0));
                                                    unsafe6.putInt(obj, j3, i12);
                                                }
                                                if (iM2 == i37) {
                                                }
                                                break;
                                            case 59:
                                                xVar2 = xVar4;
                                                i15 = i28;
                                                i37 = i75;
                                                if (i54 == 2) {
                                                    iM2 = y.j(bArr2, i37, xVar2);
                                                    int i114 = xVar2.f10876a;
                                                    if (i114 == 0) {
                                                        unsafe6.putObject(obj, j, "");
                                                    } else {
                                                        int i115 = iM2 + i114;
                                                        if ((i55 & 536870912) != 0 && !w2.g(bArr2, iM2, i115)) {
                                                            throw new zzer(str);
                                                        }
                                                        unsafe6.putObject(obj, j, new String(bArr2, iM2, i114, z0.f10888a));
                                                        iM2 = i115;
                                                    }
                                                    unsafe6.putInt(obj, j3, i12);
                                                }
                                                if (iM2 == i37) {
                                                }
                                                break;
                                            case 60:
                                                i15 = i28;
                                                i38 = i75;
                                                i39 = i14;
                                                if (i54 == 2) {
                                                    Object objE = p1Var6.E(obj, i12, i39);
                                                    int iO = y.o(objE, p1Var6.B(i39), bArr, i38, i2, xVar);
                                                    p1Var6.g(obj, i12, i39, objE);
                                                    iM2 = iO;
                                                    i14 = i39;
                                                    i37 = i38;
                                                    xVar2 = xVar4;
                                                    if (iM2 == i37) {
                                                    }
                                                } else {
                                                    i14 = i39;
                                                    i37 = i38;
                                                    xVar2 = xVar4;
                                                    iM2 = i37;
                                                    if (iM2 == i37) {
                                                    }
                                                }
                                                break;
                                            case 61:
                                                i15 = i28;
                                                i38 = i75;
                                                i39 = i14;
                                                if (i54 == 2) {
                                                    iA = y.a(bArr2, i38, xVar4);
                                                    unsafe6.putObject(obj, j, xVar4.f10878c);
                                                    unsafe6.putInt(obj, j3, i12);
                                                    iM2 = iA;
                                                    i14 = i39;
                                                    i37 = i38;
                                                    xVar2 = xVar4;
                                                    if (iM2 == i37) {
                                                    }
                                                }
                                                i14 = i39;
                                                i37 = i38;
                                                xVar2 = xVar4;
                                                iM2 = i37;
                                                if (iM2 == i37) {
                                                }
                                                break;
                                            case 63:
                                                i38 = i75;
                                                i39 = i14;
                                                if (i54 == 0) {
                                                    iA = y.j(bArr2, i38, xVar4);
                                                    int i116 = xVar4.f10876a;
                                                    k06 k06VarA3 = A(i39);
                                                    if (k06VarA3 == null || k06VarA3.a(i116)) {
                                                        i15 = i28;
                                                        unsafe6.putObject(obj, j, Integer.valueOf(i116));
                                                        unsafe6.putInt(obj, j3, i12);
                                                    } else {
                                                        q(obj).j(i28, Long.valueOf(i116));
                                                        i15 = i28;
                                                    }
                                                    iM2 = iA;
                                                    i14 = i39;
                                                    i37 = i38;
                                                    xVar2 = xVar4;
                                                    if (iM2 == i37) {
                                                    }
                                                } else {
                                                    i15 = i28;
                                                    i14 = i39;
                                                    i37 = i38;
                                                    xVar2 = xVar4;
                                                    iM2 = i37;
                                                    if (iM2 == i37) {
                                                    }
                                                }
                                                break;
                                            case 66:
                                                i40 = i28;
                                                i41 = i75;
                                                i42 = i14;
                                                if (i54 == 0) {
                                                    int iJ17 = y.j(bArr2, i41, xVar4);
                                                    unsafe6.putObject(obj, j, Integer.valueOf(e0.a(xVar4.f10876a)));
                                                    unsafe6.putInt(obj, j3, i12);
                                                    iM2 = iJ17;
                                                    i14 = i42;
                                                    i37 = i41;
                                                    xVar2 = xVar4;
                                                    i15 = i40;
                                                    if (iM2 == i37) {
                                                    }
                                                }
                                                i14 = i42;
                                                i37 = i41;
                                                xVar2 = xVar4;
                                                i15 = i40;
                                                iM2 = i37;
                                                if (iM2 == i37) {
                                                }
                                                break;
                                            case 67:
                                                i40 = i28;
                                                i41 = i75;
                                                i42 = i14;
                                                if (i54 == 0) {
                                                    int iM5 = y.m(bArr2, i41, xVar4);
                                                    unsafe6.putObject(obj, j, Long.valueOf(e0.b(xVar4.f10877b)));
                                                    unsafe6.putInt(obj, j3, i12);
                                                    iM2 = iM5;
                                                    i14 = i42;
                                                    i37 = i41;
                                                    xVar2 = xVar4;
                                                    i15 = i40;
                                                    if (iM2 == i37) {
                                                    }
                                                }
                                                i14 = i42;
                                                i37 = i41;
                                                xVar2 = xVar4;
                                                i15 = i40;
                                                iM2 = i37;
                                                if (iM2 == i37) {
                                                }
                                                break;
                                            case 68:
                                                if (i54 != 3) {
                                                    break;
                                                } else {
                                                    Object objE2 = p1Var6.E(obj, i12, i14);
                                                    i40 = i28;
                                                    int iN2 = y.n(objE2, p1Var6.B(i14), bArr, i75, i2, (i28 & (-8)) | 4, xVar);
                                                    p1Var6.g(obj, i12, i14, objE2);
                                                    i37 = i75;
                                                    xVar2 = xVar4;
                                                    iM2 = iN2;
                                                    i15 = i40;
                                                    if (iM2 == i37) {
                                                    }
                                                }
                                            default:
                                                xVar2 = xVar4;
                                                i15 = i28;
                                                i37 = i75;
                                                iM2 = i37;
                                                if (iM2 == i37) {
                                                }
                                                break;
                                        }
                                    } else if (i54 == 2) {
                                        Unsafe unsafe7 = m;
                                        Object objC = p1Var6.C(i27);
                                        Object object = unsafe7.getObject(obj, j);
                                        if (!((zzfg) object).zze()) {
                                            zzfg zzfgVarZzb = zzfg.zza().zzb();
                                            k1.a(zzfgVarZzb, object);
                                            unsafe7.putObject(obj, j, zzfgVarZzb);
                                        }
                                        throw null;
                                    }
                                }
                            } else if (i54 == 2) {
                                r06 r06VarD2 = (r06) unsafe4.getObject(obj, j);
                                if (!r06VarD2.S()) {
                                    int size3 = r06VarD2.size();
                                    r06VarD2 = r06VarD2.d(size3 == 0 ? 10 : size3 + size3);
                                    unsafe4.putObject(obj, j, r06VarD2);
                                }
                                r06 r06Var12 = r06VarD2;
                                i47 = i53;
                                int iF2 = y.f(p1Var4.B(i77), i76, bArr, i75, i2, r06Var12, xVar);
                                i44 = i3;
                                xVar7 = xVar8;
                                i43 = i43;
                                i46 = iF2;
                                unsafe3 = unsafe4;
                                i48 = i77;
                                i51 = i11;
                                i49 = i76;
                                i50 = i10;
                                i45 = 0;
                            } else {
                                i27 = i77;
                                i28 = i76;
                                xVar4 = xVar8;
                                i12 = i53;
                                unsafe = unsafe4;
                            }
                            i13 = i3;
                            xVar2 = xVar4;
                            i14 = i27;
                            i15 = i28;
                            i9 = i75;
                        }
                    }
                    if (i15 != i13 && i13 != 0) {
                        p1Var = this;
                        i5 = i2;
                        i46 = i9;
                        i49 = i15;
                        i4 = i13;
                        i51 = i11;
                        i50 = i10;
                    } else if (!this.f) {
                        k0 k0Var = xVar2.d;
                        k0 k0Var2 = k0.f10819b;
                        int i117 = t1.d;
                        if (k0Var != k0.f10819b) {
                            p26 p26Var = this.e;
                            k2 k2Var2 = this.j;
                            int i118 = y.f10882b;
                            w0 w0VarB = k0Var.b(p26Var, i12);
                            if (w0VarB == null) {
                                i46 = y.i(i15, bArr, i9, i2, q(obj), xVar);
                                i18 = i2;
                                i16 = i15;
                                p1Var2 = this;
                                i17 = i13;
                            } else {
                                u0 u0Var = (u0) obj;
                                u0Var.G();
                                i16 = i15;
                                i46 = y.b(i15, bArr, i9, i2, u0Var, w0VarB, k2Var2, xVar);
                                i17 = i13;
                                i18 = i2;
                                p1Var2 = this;
                            }
                        } else {
                            i16 = i15;
                            i17 = i13;
                            i18 = i2;
                            p1Var2 = this;
                            i46 = y.i(i16, bArr, i9, i2, q(obj), xVar);
                        }
                        bArr2 = bArr;
                        xVar7 = xVar;
                        i47 = i12;
                        i44 = i17;
                        i43 = i18;
                        p1Var4 = p1Var2;
                        i49 = i16;
                        i51 = i11;
                        i50 = i10;
                        unsafe3 = unsafe;
                        i48 = i14;
                        i45 = 0;
                    }
                } else {
                    iW = p1Var4.w(i53, i45);
                }
                i8 = iW;
                i7 = -1;
                if (i8 != i7) {
                }
                if (i15 != i13) {
                }
                if (!this.f) {
                }
            } else {
                p1Var = p1Var4;
                unsafe = unsafe3;
                i4 = i44;
                i5 = i43;
            }
        }
        if (i51 != 1048575) {
            unsafe.putInt(obj, i51, i50);
        }
        for (int i119 = p1Var.h; i119 < p1Var.i; i119++) {
            int[] iArr2 = p1Var.g;
            int[] iArr3 = p1Var.f10837a;
            int i120 = iArr2[i119];
            int i121 = iArr3[i120];
            Object objK = r2.k(obj, p1Var.y(i120) & 1048575);
            if (objK != null && p1Var.A(i120) != null) {
                throw null;
            }
        }
        if (i4 == 0) {
            if (i46 != i5) {
                throw new zzer("Failed to parse the message.");
            }
        } else if (i46 > i5 || i49 != i4) {
            throw new zzer("Failed to parse the message.");
        }
        return i46;
    }
}
