package com.google.android.exoplayer2;

import android.net.Uri;
import android.util.Pair;
import com.google.android.exoplayer2.w0;
import x1.a;

/* JADX INFO: loaded from: classes.dex */
public abstract class y1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y1 f4954a = new a();

    class a extends y1 {
        a() {
        }

        @Override // com.google.android.exoplayer2.y1
        public int b(Object obj) {
            return -1;
        }

        @Override // com.google.android.exoplayer2.y1
        public b g(int i6, b bVar, boolean z5) {
            throw new IndexOutOfBoundsException();
        }

        @Override // com.google.android.exoplayer2.y1
        public int i() {
            return 0;
        }

        @Override // com.google.android.exoplayer2.y1
        public Object l(int i6) {
            throw new IndexOutOfBoundsException();
        }

        @Override // com.google.android.exoplayer2.y1
        public c n(int i6, c cVar, long j6) {
            throw new IndexOutOfBoundsException();
        }

        @Override // com.google.android.exoplayer2.y1
        public int o() {
            return 0;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f4955a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f4956b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f4957c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f4958d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f4959e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private x1.a f4960f = x1.a.f14594f;

        public int a(int i6) {
            return this.f4960f.f14597c[i6].f14600a;
        }

        public long b(int i6, int i7) {
            a.C0224a c0224a = this.f4960f.f14597c[i6];
            if (c0224a.f14600a != -1) {
                return c0224a.f14603d[i7];
            }
            return -9223372036854775807L;
        }

        public int c(long j6) {
            return this.f4960f.a(j6, this.f4958d);
        }

        public int d(long j6) {
            return this.f4960f.b(j6, this.f4958d);
        }

        public long e(int i6) {
            return this.f4960f.f14596b[i6];
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !b.class.equals(obj.getClass())) {
                return false;
            }
            b bVar = (b) obj;
            return com.google.android.exoplayer2.util.s0.c(this.f4955a, bVar.f4955a) && com.google.android.exoplayer2.util.s0.c(this.f4956b, bVar.f4956b) && this.f4957c == bVar.f4957c && this.f4958d == bVar.f4958d && this.f4959e == bVar.f4959e && com.google.android.exoplayer2.util.s0.c(this.f4960f, bVar.f4960f);
        }

        public long f() {
            return this.f4960f.f14598d;
        }

        public long g() {
            return this.f4958d;
        }

        public int h(int i6) {
            return this.f4960f.f14597c[i6].a();
        }

        public int hashCode() {
            Object obj = this.f4955a;
            int iHashCode = (217 + (obj == null ? 0 : obj.hashCode())) * 31;
            Object obj2 = this.f4956b;
            int iHashCode2 = (((iHashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31) + this.f4957c) * 31;
            long j6 = this.f4958d;
            int i6 = (iHashCode2 + ((int) (j6 ^ (j6 >>> 32)))) * 31;
            long j7 = this.f4959e;
            return ((i6 + ((int) (j7 ^ (j7 >>> 32)))) * 31) + this.f4960f.hashCode();
        }

        public int i(int i6, int i7) {
            return this.f4960f.f14597c[i6].b(i7);
        }

        public long j() {
            return p.b(this.f4959e);
        }

        public long k() {
            return this.f4959e;
        }

        public boolean l(int i6, int i7) {
            a.C0224a c0224a = this.f4960f.f14597c[i6];
            return (c0224a.f14600a == -1 || c0224a.f14602c[i7] == 0) ? false : true;
        }

        public b m(Object obj, Object obj2, int i6, long j6, long j7) {
            return n(obj, obj2, i6, j6, j7, x1.a.f14594f);
        }

        public b n(Object obj, Object obj2, int i6, long j6, long j7, x1.a aVar) {
            this.f4955a = obj;
            this.f4956b = obj2;
            this.f4957c = i6;
            this.f4958d = j6;
            this.f4959e = j7;
            this.f4960f = aVar;
            return this;
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final Object f4961q = new Object();

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private static final w0 f4962r = new w0.b().c("com.google.android.exoplayer2.Timeline").g(Uri.EMPTY).a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f4964b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Object f4966d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f4967e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f4968f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f4969g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f4970h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f4971i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f4972j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f4973k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f4974l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f4975m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public long f4976n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public long f4977o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public long f4978p;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f4963a = f4961q;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public w0 f4965c = f4962r;

        public long a() {
            return p.b(this.f4976n);
        }

        public long b() {
            return this.f4976n;
        }

        public long c() {
            return p.b(this.f4977o);
        }

        public long d() {
            return this.f4978p;
        }

        public c e(Object obj, w0 w0Var, Object obj2, long j6, long j7, long j8, boolean z5, boolean z6, boolean z7, long j9, long j10, int i6, int i7, long j11) {
            w0.e eVar;
            this.f4963a = obj;
            this.f4965c = w0Var != null ? w0Var : f4962r;
            this.f4964b = (w0Var == null || (eVar = w0Var.f4830b) == null) ? null : eVar.f4875h;
            this.f4966d = obj2;
            this.f4967e = j6;
            this.f4968f = j7;
            this.f4969g = j8;
            this.f4970h = z5;
            this.f4971i = z6;
            this.f4972j = z7;
            this.f4976n = j9;
            this.f4977o = j10;
            this.f4974l = i6;
            this.f4975m = i7;
            this.f4978p = j11;
            this.f4973k = false;
            return this;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !c.class.equals(obj.getClass())) {
                return false;
            }
            c cVar = (c) obj;
            return com.google.android.exoplayer2.util.s0.c(this.f4963a, cVar.f4963a) && com.google.android.exoplayer2.util.s0.c(this.f4965c, cVar.f4965c) && com.google.android.exoplayer2.util.s0.c(this.f4966d, cVar.f4966d) && this.f4967e == cVar.f4967e && this.f4968f == cVar.f4968f && this.f4969g == cVar.f4969g && this.f4970h == cVar.f4970h && this.f4971i == cVar.f4971i && this.f4972j == cVar.f4972j && this.f4973k == cVar.f4973k && this.f4976n == cVar.f4976n && this.f4977o == cVar.f4977o && this.f4974l == cVar.f4974l && this.f4975m == cVar.f4975m && this.f4978p == cVar.f4978p;
        }

        public int hashCode() {
            int iHashCode = (((217 + this.f4963a.hashCode()) * 31) + this.f4965c.hashCode()) * 31;
            Object obj = this.f4966d;
            int iHashCode2 = obj == null ? 0 : obj.hashCode();
            long j6 = this.f4967e;
            int i6 = (((iHashCode + iHashCode2) * 31) + ((int) (j6 ^ (j6 >>> 32)))) * 31;
            long j7 = this.f4968f;
            int i7 = (i6 + ((int) (j7 ^ (j7 >>> 32)))) * 31;
            long j8 = this.f4969g;
            int i8 = (((((((((i7 + ((int) (j8 ^ (j8 >>> 32)))) * 31) + (this.f4970h ? 1 : 0)) * 31) + (this.f4971i ? 1 : 0)) * 31) + (this.f4972j ? 1 : 0)) * 31) + (this.f4973k ? 1 : 0)) * 31;
            long j9 = this.f4976n;
            int i9 = (i8 + ((int) (j9 ^ (j9 >>> 32)))) * 31;
            long j10 = this.f4977o;
            int i10 = (((((i9 + ((int) (j10 ^ (j10 >>> 32)))) * 31) + this.f4974l) * 31) + this.f4975m) * 31;
            long j11 = this.f4978p;
            return i10 + ((int) (j11 ^ (j11 >>> 32)));
        }
    }

    public int a(boolean z5) {
        return p() ? -1 : 0;
    }

    public abstract int b(Object obj);

    public int c(boolean z5) {
        if (p()) {
            return -1;
        }
        return o() - 1;
    }

    public final int d(int i6, b bVar, c cVar, int i7, boolean z5) {
        int i8 = f(i6, bVar).f4957c;
        if (m(i8, cVar).f4975m != i6) {
            return i6 + 1;
        }
        int iE = e(i8, i7, z5);
        if (iE == -1) {
            return -1;
        }
        return m(iE, cVar).f4974l;
    }

    public int e(int i6, int i7, boolean z5) {
        if (i7 == 0) {
            if (i6 == c(z5)) {
                return -1;
            }
            return i6 + 1;
        }
        if (i7 == 1) {
            return i6;
        }
        if (i7 == 2) {
            return i6 == c(z5) ? a(z5) : i6 + 1;
        }
        throw new IllegalStateException();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y1)) {
            return false;
        }
        y1 y1Var = (y1) obj;
        if (y1Var.o() != o() || y1Var.i() != i()) {
            return false;
        }
        c cVar = new c();
        b bVar = new b();
        c cVar2 = new c();
        b bVar2 = new b();
        for (int i6 = 0; i6 < o(); i6++) {
            if (!m(i6, cVar).equals(y1Var.m(i6, cVar2))) {
                return false;
            }
        }
        for (int i7 = 0; i7 < i(); i7++) {
            if (!g(i7, bVar, true).equals(y1Var.g(i7, bVar2, true))) {
                return false;
            }
        }
        return true;
    }

    public final b f(int i6, b bVar) {
        return g(i6, bVar, false);
    }

    public abstract b g(int i6, b bVar, boolean z5);

    public b h(Object obj, b bVar) {
        return g(b(obj), bVar, true);
    }

    public int hashCode() {
        int i6;
        c cVar = new c();
        b bVar = new b();
        int iO = 217 + o();
        int i7 = 0;
        while (true) {
            i6 = iO * 31;
            if (i7 >= o()) {
                break;
            }
            iO = i6 + m(i7, cVar).hashCode();
            i7++;
        }
        int i8 = i6 + i();
        for (int i9 = 0; i9 < i(); i9++) {
            i8 = (i8 * 31) + g(i9, bVar, true).hashCode();
        }
        return i8;
    }

    public abstract int i();

    public final Pair j(c cVar, b bVar, int i6, long j6) {
        return (Pair) com.google.android.exoplayer2.util.a.e(k(cVar, bVar, i6, j6, 0L));
    }

    public final Pair k(c cVar, b bVar, int i6, long j6, long j7) {
        com.google.android.exoplayer2.util.a.c(i6, 0, o());
        n(i6, cVar, j7);
        if (j6 == -9223372036854775807L) {
            j6 = cVar.b();
            if (j6 == -9223372036854775807L) {
                return null;
            }
        }
        int i7 = cVar.f4974l;
        long jD = cVar.d() + j6;
        while (true) {
            long jG = g(i7, bVar, true).g();
            if (jG == -9223372036854775807L || jD < jG || i7 >= cVar.f4975m) {
                break;
            }
            jD -= jG;
            i7++;
        }
        return Pair.create(com.google.android.exoplayer2.util.a.e(bVar.f4956b), Long.valueOf(jD));
    }

    public abstract Object l(int i6);

    public final c m(int i6, c cVar) {
        return n(i6, cVar, 0L);
    }

    public abstract c n(int i6, c cVar, long j6);

    public abstract int o();

    public final boolean p() {
        return o() == 0;
    }

    public final boolean q(int i6, b bVar, c cVar, int i7, boolean z5) {
        return d(i6, bVar, cVar, i7, z5) == -1;
    }
}
