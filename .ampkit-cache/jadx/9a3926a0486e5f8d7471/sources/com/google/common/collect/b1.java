package com.google.common.collect;

import com.google.common.collect.v0;
import com.google.common.collect.w0;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
class b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    transient Object[] f5742a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    transient int[] f5743b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    transient int f5744c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    transient int f5745d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private transient int[] f5746e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    transient long[] f5747f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private transient float f5748g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private transient int f5749h;

    class a extends w0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f5750a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f5751b;

        a(int i6) {
            this.f5750a = b1.this.f5742a[i6];
            this.f5751b = i6;
        }

        void a() {
            int i6 = this.f5751b;
            if (i6 == -1 || i6 >= b1.this.C() || !com.google.common.base.h.a(this.f5750a, b1.this.f5742a[this.f5751b])) {
                this.f5751b = b1.this.m(this.f5750a);
            }
        }

        @Override // com.google.common.collect.v0.a
        public int getCount() {
            a();
            int i6 = this.f5751b;
            if (i6 == -1) {
                return 0;
            }
            return b1.this.f5743b[i6];
        }

        @Override // com.google.common.collect.v0.a
        public Object getElement() {
            return this.f5750a;
        }
    }

    b1() {
        n(3, 1.0f);
    }

    private void A(int i6) {
        if (this.f5746e.length >= 1073741824) {
            this.f5749h = Integer.MAX_VALUE;
            return;
        }
        int i7 = ((int) (i6 * this.f5748g)) + 1;
        int[] iArrR = r(i6);
        long[] jArr = this.f5747f;
        int length = iArrR.length - 1;
        for (int i8 = 0; i8 < this.f5744c; i8++) {
            int iH = h(jArr[i8]);
            int i9 = iH & length;
            int i10 = iArrR[i9];
            iArrR[i9] = i8;
            jArr[i8] = (((long) iH) << 32) | (((long) i10) & 4294967295L);
        }
        this.f5749h = i7;
        this.f5746e = iArrR;
    }

    private static long D(long j6, int i6) {
        return (j6 & (-4294967296L)) | (4294967295L & ((long) i6));
    }

    public static b1 b() {
        return new b1();
    }

    public static b1 c(int i6) {
        return new b1(i6);
    }

    private static int h(long j6) {
        return (int) (j6 >>> 32);
    }

    private static int j(long j6) {
        return (int) j6;
    }

    private int l() {
        return this.f5746e.length - 1;
    }

    private static long[] q(int i6) {
        long[] jArr = new long[i6];
        Arrays.fill(jArr, -1L);
        return jArr;
    }

    private static int[] r(int i6) {
        int[] iArr = new int[i6];
        Arrays.fill(iArr, -1);
        return iArr;
    }

    private int w(Object obj, int i6) {
        int iL = l() & i6;
        int i7 = this.f5746e[iL];
        if (i7 == -1) {
            return 0;
        }
        int i8 = -1;
        while (true) {
            if (h(this.f5747f[i7]) == i6 && com.google.common.base.h.a(obj, this.f5742a[i7])) {
                int i9 = this.f5743b[i7];
                if (i8 == -1) {
                    this.f5746e[iL] = j(this.f5747f[i7]);
                } else {
                    long[] jArr = this.f5747f;
                    jArr[i8] = D(jArr[i8], j(jArr[i7]));
                }
                p(i7);
                this.f5744c--;
                this.f5745d++;
                return i9;
            }
            int iJ = j(this.f5747f[i7]);
            if (iJ == -1) {
                return 0;
            }
            i8 = i7;
            i7 = iJ;
        }
    }

    private void z(int i6) {
        int length = this.f5747f.length;
        if (i6 > length) {
            int iMax = Math.max(1, length >>> 1) + length;
            if (iMax < 0) {
                iMax = Integer.MAX_VALUE;
            }
            if (iMax != length) {
                y(iMax);
            }
        }
    }

    void B(int i6, int i7) {
        com.google.common.base.j.h(i6, this.f5744c);
        this.f5743b[i6] = i7;
    }

    int C() {
        return this.f5744c;
    }

    public void a() {
        this.f5745d++;
        Arrays.fill(this.f5742a, 0, this.f5744c, (Object) null);
        Arrays.fill(this.f5743b, 0, this.f5744c, 0);
        Arrays.fill(this.f5746e, -1);
        Arrays.fill(this.f5747f, -1L);
        this.f5744c = 0;
    }

    void d(int i6) {
        if (i6 > this.f5747f.length) {
            y(i6);
        }
        if (i6 >= this.f5749h) {
            A(Math.max(2, Integer.highestOneBit(i6 - 1) << 1));
        }
    }

    int e() {
        return this.f5744c == 0 ? -1 : 0;
    }

    public int f(Object obj) {
        int iM = m(obj);
        if (iM == -1) {
            return 0;
        }
        return this.f5743b[iM];
    }

    v0.a g(int i6) {
        com.google.common.base.j.h(i6, this.f5744c);
        return new a(i6);
    }

    Object i(int i6) {
        com.google.common.base.j.h(i6, this.f5744c);
        return this.f5742a[i6];
    }

    int k(int i6) {
        com.google.common.base.j.h(i6, this.f5744c);
        return this.f5743b[i6];
    }

    int m(Object obj) {
        int iC = v.c(obj);
        int iJ = this.f5746e[l() & iC];
        while (iJ != -1) {
            long j6 = this.f5747f[iJ];
            if (h(j6) == iC && com.google.common.base.h.a(obj, this.f5742a[iJ])) {
                return iJ;
            }
            iJ = j(j6);
        }
        return -1;
    }

    void n(int i6, float f6) {
        com.google.common.base.j.e(i6 >= 0, "Initial capacity must be non-negative");
        com.google.common.base.j.e(f6 > 0.0f, "Illegal load factor");
        int iA = v.a(i6, f6);
        this.f5746e = r(iA);
        this.f5748g = f6;
        this.f5742a = new Object[i6];
        this.f5743b = new int[i6];
        this.f5747f = q(i6);
        this.f5749h = Math.max(1, (int) (iA * f6));
    }

    void o(int i6, Object obj, int i7, int i8) {
        this.f5747f[i6] = (((long) i8) << 32) | 4294967295L;
        this.f5742a[i6] = obj;
        this.f5743b[i6] = i7;
    }

    void p(int i6) {
        int iC = C() - 1;
        if (i6 >= iC) {
            this.f5742a[i6] = null;
            this.f5743b[i6] = 0;
            this.f5747f[i6] = -1;
            return;
        }
        Object[] objArr = this.f5742a;
        objArr[i6] = objArr[iC];
        int[] iArr = this.f5743b;
        iArr[i6] = iArr[iC];
        objArr[iC] = null;
        iArr[iC] = 0;
        long[] jArr = this.f5747f;
        long j6 = jArr[iC];
        jArr[i6] = j6;
        jArr[iC] = -1;
        int iH = h(j6) & l();
        int[] iArr2 = this.f5746e;
        int i7 = iArr2[iH];
        if (i7 == iC) {
            iArr2[iH] = i6;
            return;
        }
        while (true) {
            long j7 = this.f5747f[i7];
            int iJ = j(j7);
            if (iJ == iC) {
                this.f5747f[i7] = D(j7, i6);
                return;
            }
            i7 = iJ;
        }
    }

    int s(int i6) {
        int i7 = i6 + 1;
        if (i7 < this.f5744c) {
            return i7;
        }
        return -1;
    }

    int t(int i6, int i7) {
        return i6 - 1;
    }

    public int u(Object obj, int i6) {
        i.c(i6, "count");
        long[] jArr = this.f5747f;
        Object[] objArr = this.f5742a;
        int[] iArr = this.f5743b;
        int iC = v.c(obj);
        int iL = l() & iC;
        int i7 = this.f5744c;
        int[] iArr2 = this.f5746e;
        int i8 = iArr2[iL];
        if (i8 == -1) {
            iArr2[iL] = i7;
        } else {
            while (true) {
                long j6 = jArr[i8];
                if (h(j6) == iC && com.google.common.base.h.a(obj, objArr[i8])) {
                    int i9 = iArr[i8];
                    iArr[i8] = i6;
                    return i9;
                }
                int iJ = j(j6);
                if (iJ == -1) {
                    jArr[i8] = D(j6, i7);
                    break;
                }
                i8 = iJ;
            }
        }
        if (i7 == Integer.MAX_VALUE) {
            throw new IllegalStateException("Cannot contain more than Integer.MAX_VALUE elements!");
        }
        int i10 = i7 + 1;
        z(i10);
        o(i7, obj, i6, iC);
        this.f5744c = i10;
        if (i7 >= this.f5749h) {
            A(this.f5746e.length * 2);
        }
        this.f5745d++;
        return 0;
    }

    public int v(Object obj) {
        return w(obj, v.c(obj));
    }

    int x(int i6) {
        return w(this.f5742a[i6], h(this.f5747f[i6]));
    }

    void y(int i6) {
        this.f5742a = Arrays.copyOf(this.f5742a, i6);
        this.f5743b = Arrays.copyOf(this.f5743b, i6);
        long[] jArr = this.f5747f;
        int length = jArr.length;
        long[] jArrCopyOf = Arrays.copyOf(jArr, i6);
        if (i6 > length) {
            Arrays.fill(jArrCopyOf, length, i6, -1L);
        }
        this.f5747f = jArrCopyOf;
    }

    b1(int i6) {
        this(i6, 1.0f);
    }

    b1(int i6, float f6) {
        n(i6, f6);
    }

    b1(b1 b1Var) {
        n(b1Var.C(), 1.0f);
        int iE = b1Var.e();
        while (iE != -1) {
            u(b1Var.i(iE), b1Var.k(iE));
            iE = b1Var.s(iE);
        }
    }
}
