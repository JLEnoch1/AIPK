package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class l2 {
    private static final l2 f = new l2(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f10823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f10824b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object[] f10825c;
    private int d;
    private boolean e;

    private l2() {
        this(0, new int[8], new Object[8], true);
    }

    private l2(int i, int[] iArr, Object[] objArr, boolean z) {
        this.d = -1;
        this.f10823a = i;
        this.f10824b = iArr;
        this.f10825c = objArr;
        this.e = z;
    }

    public static l2 c() {
        return f;
    }

    static l2 e(l2 l2Var, l2 l2Var2) {
        int i = l2Var.f10823a + l2Var2.f10823a;
        int[] iArrCopyOf = Arrays.copyOf(l2Var.f10824b, i);
        System.arraycopy(l2Var2.f10824b, 0, iArrCopyOf, l2Var.f10823a, l2Var2.f10823a);
        Object[] objArrCopyOf = Arrays.copyOf(l2Var.f10825c, i);
        System.arraycopy(l2Var2.f10825c, 0, objArrCopyOf, l2Var.f10823a, l2Var2.f10823a);
        return new l2(i, iArrCopyOf, objArrCopyOf, true);
    }

    static l2 f() {
        return new l2(0, new int[8], new Object[8], true);
    }

    private final void m(int i) {
        int[] iArr = this.f10824b;
        if (i > iArr.length) {
            int i2 = this.f10823a;
            int i3 = i2 + (i2 / 2);
            if (i3 >= i) {
                i = i3;
            }
            if (i < 8) {
                i = 8;
            }
            this.f10824b = Arrays.copyOf(iArr, i);
            this.f10825c = Arrays.copyOf(this.f10825c, i);
        }
    }

    public final int a() {
        int iA;
        int iB;
        int iA2;
        int i = this.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.f10823a; i3++) {
            int i4 = this.f10824b[i3];
            int i5 = i4 >>> 3;
            int i6 = i4 & 7;
            if (i6 != 0) {
                if (i6 == 1) {
                    ((Long) this.f10825c[i3]).longValue();
                    iA2 = g0.a(i5 << 3) + 8;
                } else if (i6 == 2) {
                    int i7 = i5 << 3;
                    zzdf zzdfVar = (zzdf) this.f10825c[i3];
                    int iA3 = g0.a(i7);
                    int iZzd = zzdfVar.zzd();
                    iA2 = iA3 + g0.a(iZzd) + iZzd;
                } else if (i6 == 3) {
                    int iA4 = g0.a(i5 << 3);
                    iA = iA4 + iA4;
                    iB = ((l2) this.f10825c[i3]).a();
                } else {
                    if (i6 != 5) {
                        throw new IllegalStateException(new zzeq("Protocol message tag had invalid wire type."));
                    }
                    ((Integer) this.f10825c[i3]).intValue();
                    iA2 = g0.a(i5 << 3) + 4;
                }
                i2 += iA2;
            } else {
                int i8 = i5 << 3;
                long jLongValue = ((Long) this.f10825c[i3]).longValue();
                iA = g0.a(i8);
                iB = g0.b(jLongValue);
            }
            iA2 = iA + iB;
            i2 += iA2;
        }
        this.d = i2;
        return i2;
    }

    public final int b() {
        int i = this.d;
        if (i != -1) {
            return i;
        }
        int iA = 0;
        for (int i2 = 0; i2 < this.f10823a; i2++) {
            int i3 = this.f10824b[i2] >>> 3;
            zzdf zzdfVar = (zzdf) this.f10825c[i2];
            int iA2 = g0.a(8);
            int iA3 = g0.a(16) + g0.a(i3);
            int iA4 = g0.a(24);
            int iZzd = zzdfVar.zzd();
            iA += iA2 + iA2 + iA3 + iA4 + g0.a(iZzd) + iZzd;
        }
        this.d = iA;
        return iA;
    }

    final l2 d(l2 l2Var) {
        if (l2Var.equals(f)) {
            return this;
        }
        g();
        int i = this.f10823a + l2Var.f10823a;
        m(i);
        System.arraycopy(l2Var.f10824b, 0, this.f10824b, this.f10823a, l2Var.f10823a);
        System.arraycopy(l2Var.f10825c, 0, this.f10825c, this.f10823a, l2Var.f10823a);
        this.f10823a = i;
        return this;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof l2)) {
            return false;
        }
        l2 l2Var = (l2) obj;
        int i = this.f10823a;
        if (i == l2Var.f10823a) {
            int[] iArr = this.f10824b;
            int[] iArr2 = l2Var.f10824b;
            int i2 = 0;
            while (true) {
                if (i2 >= i) {
                    Object[] objArr = this.f10825c;
                    Object[] objArr2 = l2Var.f10825c;
                    int i3 = this.f10823a;
                    for (int i4 = 0; i4 < i3; i4++) {
                        if (objArr[i4].equals(objArr2[i4])) {
                        }
                    }
                    return true;
                }
                if (iArr[i2] != iArr2[i2]) {
                    break;
                }
                i2++;
            }
        }
        return false;
    }

    final void g() {
        if (!this.e) {
            throw new UnsupportedOperationException();
        }
    }

    public final void h() {
        if (this.e) {
            this.e = false;
        }
    }

    public final int hashCode() {
        int i = this.f10823a;
        int i2 = i + 527;
        int[] iArr = this.f10824b;
        int iHashCode = 17;
        int i3 = 17;
        for (int i4 = 0; i4 < i; i4++) {
            i3 = (i3 * 31) + iArr[i4];
        }
        int i5 = ((i2 * 31) + i3) * 31;
        Object[] objArr = this.f10825c;
        int i6 = this.f10823a;
        for (int i7 = 0; i7 < i6; i7++) {
            iHashCode = (iHashCode * 31) + objArr[i7].hashCode();
        }
        return i5 + iHashCode;
    }

    final void i(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < this.f10823a; i2++) {
            o1.b(sb, i, String.valueOf(this.f10824b[i2] >>> 3), this.f10825c[i2]);
        }
    }

    final void j(int i, Object obj) {
        g();
        m(this.f10823a + 1);
        int[] iArr = this.f10824b;
        int i2 = this.f10823a;
        iArr[i2] = i;
        this.f10825c[i2] = obj;
        this.f10823a = i2 + 1;
    }

    final void k(x2 x2Var) throws IOException {
        for (int i = 0; i < this.f10823a; i++) {
            x2Var.F(this.f10824b[i] >>> 3, this.f10825c[i]);
        }
    }

    public final void l(x2 x2Var) throws IOException {
        if (this.f10823a != 0) {
            for (int i = 0; i < this.f10823a; i++) {
                int i2 = this.f10824b[i];
                Object obj = this.f10825c[i];
                int i3 = i2 & 7;
                int i4 = i2 >>> 3;
                if (i3 == 0) {
                    x2Var.e(i4, ((Long) obj).longValue());
                } else if (i3 == 1) {
                    x2Var.I(i4, ((Long) obj).longValue());
                } else if (i3 == 2) {
                    x2Var.j(i4, (zzdf) obj);
                } else if (i3 == 3) {
                    x2Var.s(i4);
                    ((l2) obj).l(x2Var);
                    x2Var.r(i4);
                } else {
                    if (i3 != 5) {
                        throw new RuntimeException(new zzeq("Protocol message tag had invalid wire type."));
                    }
                    x2Var.v(i4, ((Integer) obj).intValue());
                }
            }
        }
    }
}
