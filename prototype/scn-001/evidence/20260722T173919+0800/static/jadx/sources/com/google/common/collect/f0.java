package com.google.common.collect;

import com.google.common.collect.Multisets;
import com.google.common.collect.c0;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import defpackage.nz2;
import defpackage.sl2;
import io.flutter.embedding.android.KeyboardMap;
import java.util.Arrays;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
class f0<K> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    transient Object[] f11420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    transient int[] f11421b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    transient int f11422c;
    transient int d;
    private transient int[] e;
    transient long[] f;
    private transient float g;
    private transient int h;

    class a extends Multisets.b<K> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final K f11423a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f11424b;

        a(int i) {
            this.f11423a = (K) f0.this.f11420a[i];
            this.f11424b = i;
        }

        void f() {
            int i = this.f11424b;
            if (i == -1 || i >= f0.this.C() || !sl2.a(this.f11423a, f0.this.f11420a[this.f11424b])) {
                this.f11424b = f0.this.m(this.f11423a);
            }
        }

        @Override // com.google.common.collect.c0.a
        public int getCount() {
            f();
            int i = this.f11424b;
            if (i == -1) {
                return 0;
            }
            return f0.this.f11421b[i];
        }

        @Override // com.google.common.collect.c0.a
        public K getElement() {
            return this.f11423a;
        }
    }

    f0() {
        n(3, 1.0f);
    }

    private void A(int i) {
        if (this.e.length >= 1073741824) {
            this.h = Integer.MAX_VALUE;
            return;
        }
        int i2 = ((int) (i * this.g)) + 1;
        int[] iArrR = r(i);
        long[] jArr = this.f;
        int length = iArrR.length - 1;
        for (int i3 = 0; i3 < this.f11422c; i3++) {
            int iH = h(jArr[i3]);
            int i4 = iH & length;
            int i5 = iArrR[i4];
            iArrR[i4] = i3;
            jArr[i3] = (((long) iH) << 32) | (((long) i5) & KeyboardMap.kValueMask);
        }
        this.h = i2;
        this.e = iArrR;
    }

    private static long D(long j, int i) {
        return (j & (-4294967296L)) | (KeyboardMap.kValueMask & ((long) i));
    }

    static <K> f0<K> b() {
        return new f0<>();
    }

    static <K> f0<K> c(int i) {
        return new f0<>(i);
    }

    private static int h(long j) {
        return (int) (j >>> 32);
    }

    private static int j(long j) {
        return (int) j;
    }

    private int l() {
        return this.e.length - 1;
    }

    private static long[] q(int i) {
        long[] jArr = new long[i];
        Arrays.fill(jArr, -1L);
        return jArr;
    }

    private static int[] r(int i) {
        int[] iArr = new int[i];
        Arrays.fill(iArr, -1);
        return iArr;
    }

    private int w(@CheckForNull Object obj, int i) {
        int iL = l() & i;
        int i2 = this.e[iL];
        if (i2 == -1) {
            return 0;
        }
        int i3 = -1;
        while (true) {
            if (h(this.f[i2]) == i && sl2.a(obj, this.f11420a[i2])) {
                int i4 = this.f11421b[i2];
                if (i3 == -1) {
                    this.e[iL] = j(this.f[i2]);
                } else {
                    long[] jArr = this.f;
                    jArr[i3] = D(jArr[i3], j(jArr[i2]));
                }
                p(i2);
                this.f11422c--;
                this.d++;
                return i4;
            }
            int iJ = j(this.f[i2]);
            if (iJ == -1) {
                return 0;
            }
            i3 = i2;
            i2 = iJ;
        }
    }

    private void z(int i) {
        int length = this.f.length;
        if (i > length) {
            int iMax = Math.max(1, length >>> 1) + length;
            if (iMax < 0) {
                iMax = Integer.MAX_VALUE;
            }
            if (iMax != length) {
                y(iMax);
            }
        }
    }

    void B(int i, int i2) {
        nz2.n(i, this.f11422c);
        this.f11421b[i] = i2;
    }

    int C() {
        return this.f11422c;
    }

    public void a() {
        this.d++;
        Arrays.fill(this.f11420a, 0, this.f11422c, (Object) null);
        Arrays.fill(this.f11421b, 0, this.f11422c, 0);
        Arrays.fill(this.e, -1);
        Arrays.fill(this.f, -1L);
        this.f11422c = 0;
    }

    void d(int i) {
        if (i > this.f.length) {
            y(i);
        }
        if (i >= this.h) {
            A(Math.max(2, Integer.highestOneBit(i - 1) << 1));
        }
    }

    int e() {
        return this.f11422c == 0 ? -1 : 0;
    }

    public int f(@CheckForNull Object obj) {
        int iM = m(obj);
        if (iM == -1) {
            return 0;
        }
        return this.f11421b[iM];
    }

    c0.a<K> g(int i) {
        nz2.n(i, this.f11422c);
        return new a(i);
    }

    K i(int i) {
        nz2.n(i, this.f11422c);
        return (K) this.f11420a[i];
    }

    int k(int i) {
        nz2.n(i, this.f11422c);
        return this.f11421b[i];
    }

    int m(@CheckForNull Object obj) {
        int iD = a0.d(obj);
        int iJ = this.e[l() & iD];
        while (iJ != -1) {
            long j = this.f[iJ];
            if (h(j) == iD && sl2.a(obj, this.f11420a[iJ])) {
                return iJ;
            }
            iJ = j(j);
        }
        return -1;
    }

    void n(int i, float f) {
        nz2.e(i >= 0, "Initial capacity must be non-negative");
        nz2.e(f > 0.0f, "Illegal load factor");
        int iA = a0.a(i, f);
        this.e = r(iA);
        this.g = f;
        this.f11420a = new Object[i];
        this.f11421b = new int[i];
        this.f = q(i);
        this.h = Math.max(1, (int) (iA * f));
    }

    void o(int i, K k, int i2, int i3) {
        this.f[i] = (((long) i3) << 32) | KeyboardMap.kValueMask;
        this.f11420a[i] = k;
        this.f11421b[i] = i2;
    }

    void p(int i) {
        int iC = C() - 1;
        if (i >= iC) {
            this.f11420a[i] = null;
            this.f11421b[i] = 0;
            this.f[i] = -1;
            return;
        }
        Object[] objArr = this.f11420a;
        objArr[i] = objArr[iC];
        int[] iArr = this.f11421b;
        iArr[i] = iArr[iC];
        objArr[iC] = null;
        iArr[iC] = 0;
        long[] jArr = this.f;
        long j = jArr[iC];
        jArr[i] = j;
        jArr[iC] = -1;
        int iH = h(j) & l();
        int[] iArr2 = this.e;
        int i2 = iArr2[iH];
        if (i2 == iC) {
            iArr2[iH] = i;
            return;
        }
        while (true) {
            long j2 = this.f[i2];
            int iJ = j(j2);
            if (iJ == iC) {
                this.f[i2] = D(j2, i);
                return;
            }
            i2 = iJ;
        }
    }

    int s(int i) {
        int i2 = i + 1;
        if (i2 < this.f11422c) {
            return i2;
        }
        return -1;
    }

    int t(int i, int i2) {
        return i - 1;
    }

    @CanIgnoreReturnValue
    public int u(K k, int i) {
        k.d(i, "count");
        long[] jArr = this.f;
        Object[] objArr = this.f11420a;
        int[] iArr = this.f11421b;
        int iD = a0.d(k);
        int iL = l() & iD;
        int i2 = this.f11422c;
        int[] iArr2 = this.e;
        int i3 = iArr2[iL];
        if (i3 == -1) {
            iArr2[iL] = i2;
        } else {
            while (true) {
                long j = jArr[i3];
                if (h(j) == iD && sl2.a(k, objArr[i3])) {
                    int i4 = iArr[i3];
                    iArr[i3] = i;
                    return i4;
                }
                int iJ = j(j);
                if (iJ == -1) {
                    jArr[i3] = D(j, i2);
                    break;
                }
                i3 = iJ;
            }
        }
        if (i2 == Integer.MAX_VALUE) {
            throw new IllegalStateException("Cannot contain more than Integer.MAX_VALUE elements!");
        }
        int i5 = i2 + 1;
        z(i5);
        o(i2, k, i, iD);
        this.f11422c = i5;
        if (i2 >= this.h) {
            A(this.e.length * 2);
        }
        this.d++;
        return 0;
    }

    @CanIgnoreReturnValue
    public int v(@CheckForNull Object obj) {
        return w(obj, a0.d(obj));
    }

    @CanIgnoreReturnValue
    int x(int i) {
        return w(this.f11420a[i], h(this.f[i]));
    }

    void y(int i) {
        this.f11420a = Arrays.copyOf(this.f11420a, i);
        this.f11421b = Arrays.copyOf(this.f11421b, i);
        long[] jArr = this.f;
        int length = jArr.length;
        long[] jArrCopyOf = Arrays.copyOf(jArr, i);
        if (i > length) {
            Arrays.fill(jArrCopyOf, length, i, -1L);
        }
        this.f = jArrCopyOf;
    }

    f0(f0<? extends K> f0Var) {
        n(f0Var.C(), 1.0f);
        int iE = f0Var.e();
        while (iE != -1) {
            u(f0Var.i(iE), f0Var.k(iE));
            iE = f0Var.s(iE);
        }
    }

    f0(int i) {
        this(i, 1.0f);
    }

    f0(int i, float f) {
        n(i, f);
    }
}
