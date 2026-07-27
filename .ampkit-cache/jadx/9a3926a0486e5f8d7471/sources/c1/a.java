package c1;

import c1.x;
import com.google.android.exoplayer2.util.s0;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final C0033a f3261a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final f f3262b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected c f3263c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f3264d;

    /* JADX INFO: renamed from: c1.a$a, reason: collision with other inner class name */
    public static class C0033a implements x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f3265a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f3266b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f3267c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final long f3268d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final long f3269e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final long f3270f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final long f3271g;

        public C0033a(d dVar, long j6, long j7, long j8, long j9, long j10, long j11) {
            this.f3265a = dVar;
            this.f3266b = j6;
            this.f3267c = j7;
            this.f3268d = j8;
            this.f3269e = j9;
            this.f3270f = j10;
            this.f3271g = j11;
        }

        @Override // c1.x
        public boolean f() {
            return true;
        }

        @Override // c1.x
        public x.a i(long j6) {
            return new x.a(new y(j6, c.h(this.f3265a.a(j6), this.f3267c, this.f3268d, this.f3269e, this.f3270f, this.f3271g)));
        }

        @Override // c1.x
        public long j() {
            return this.f3266b;
        }

        public long k(long j6) {
            return this.f3265a.a(j6);
        }
    }

    public static final class b implements d {
        @Override // c1.a.d
        public long a(long j6) {
            return j6;
        }
    }

    protected static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f3272a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f3273b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f3274c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f3275d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f3276e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f3277f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f3278g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f3279h;

        protected c(long j6, long j7, long j8, long j9, long j10, long j11, long j12) {
            this.f3272a = j6;
            this.f3273b = j7;
            this.f3275d = j8;
            this.f3276e = j9;
            this.f3277f = j10;
            this.f3278g = j11;
            this.f3274c = j12;
            this.f3279h = h(j7, j8, j9, j10, j11, j12);
        }

        protected static long h(long j6, long j7, long j8, long j9, long j10, long j11) {
            if (j9 + 1 >= j10 || j7 + 1 >= j8) {
                return j9;
            }
            long j12 = (long) ((j6 - j7) * ((j10 - j9) / (j8 - j7)));
            return s0.s(((j12 + j9) - j11) - (j12 / 20), j9, j10 - 1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long i() {
            return this.f3278g;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long j() {
            return this.f3277f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long k() {
            return this.f3279h;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long l() {
            return this.f3272a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long m() {
            return this.f3273b;
        }

        private void n() {
            this.f3279h = h(this.f3273b, this.f3275d, this.f3276e, this.f3277f, this.f3278g, this.f3274c);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void o(long j6, long j7) {
            this.f3276e = j6;
            this.f3278g = j7;
            n();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void p(long j6, long j7) {
            this.f3275d = j6;
            this.f3277f = j7;
            n();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public interface d {
        long a(long j6);
    }

    public static final class e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final e f3280d = new e(-3, -9223372036854775807L, -1);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f3281a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f3282b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f3283c;

        private e(int i6, long j6, long j7) {
            this.f3281a = i6;
            this.f3282b = j6;
            this.f3283c = j7;
        }

        public static e d(long j6, long j7) {
            return new e(-1, j6, j7);
        }

        public static e e(long j6) {
            return new e(0, -9223372036854775807L, j6);
        }

        public static e f(long j6, long j7) {
            return new e(-2, j6, j7);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public interface f {
        void a();

        e b(j jVar, long j6);
    }

    protected a(d dVar, f fVar, long j6, long j7, long j8, long j9, long j10, long j11, int i6) {
        this.f3262b = fVar;
        this.f3264d = i6;
        this.f3261a = new C0033a(dVar, j6, j7, j8, j9, j10, j11);
    }

    protected c a(long j6) {
        return new c(j6, this.f3261a.k(j6), this.f3261a.f3267c, this.f3261a.f3268d, this.f3261a.f3269e, this.f3261a.f3270f, this.f3261a.f3271g);
    }

    public final x b() {
        return this.f3261a;
    }

    public int c(j jVar, w wVar) {
        while (true) {
            c cVar = (c) com.google.android.exoplayer2.util.a.i(this.f3263c);
            long j6 = cVar.j();
            long jI = cVar.i();
            long jK = cVar.k();
            if (jI - j6 <= this.f3264d) {
                e(false, j6);
                return g(jVar, j6, wVar);
            }
            if (!i(jVar, jK)) {
                return g(jVar, jK, wVar);
            }
            jVar.g();
            e eVarB = this.f3262b.b(jVar, cVar.m());
            int i6 = eVarB.f3281a;
            if (i6 == -3) {
                e(false, jK);
                return g(jVar, jK, wVar);
            }
            if (i6 == -2) {
                cVar.p(eVarB.f3282b, eVarB.f3283c);
            } else {
                if (i6 != -1) {
                    if (i6 != 0) {
                        throw new IllegalStateException("Invalid case");
                    }
                    i(jVar, eVarB.f3283c);
                    e(true, eVarB.f3283c);
                    return g(jVar, eVarB.f3283c, wVar);
                }
                cVar.o(eVarB.f3282b, eVarB.f3283c);
            }
        }
    }

    public final boolean d() {
        return this.f3263c != null;
    }

    protected final void e(boolean z5, long j6) {
        this.f3263c = null;
        this.f3262b.a();
        f(z5, j6);
    }

    protected void f(boolean z5, long j6) {
    }

    protected final int g(j jVar, long j6, w wVar) {
        if (j6 == jVar.p()) {
            return 0;
        }
        wVar.f3375a = j6;
        return 1;
    }

    public final void h(long j6) {
        c cVar = this.f3263c;
        if (cVar == null || cVar.l() != j6) {
            this.f3263c = a(j6);
        }
    }

    protected final boolean i(j jVar, long j6) {
        long jP = j6 - jVar.p();
        if (jP < 0 || jP > 262144) {
            return false;
        }
        jVar.h((int) jP);
        return true;
    }
}
