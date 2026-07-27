package j1;

import c1.a0;
import c1.k;
import c1.w;
import c1.x;
import com.google.android.exoplayer2.s0;
import com.google.android.exoplayer2.util.y;

/* JADX INFO: loaded from: classes.dex */
abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f11397a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a0 f11398b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private k f11399c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private g f11400d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f11401e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f11402f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f11403g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f11404h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f11405i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private b f11406j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f11407k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f11408l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f11409m;

    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        s0 f11410a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        g f11411b;

        b() {
        }
    }

    private static final class c implements g {
        private c() {
        }

        @Override // j1.g
        public x a() {
            return new x.b(-9223372036854775807L);
        }

        @Override // j1.g
        public long b(c1.j jVar) {
            return -1L;
        }

        @Override // j1.g
        public void c(long j6) {
        }
    }

    private int g(c1.j jVar) {
        boolean zH = true;
        while (zH) {
            if (!this.f11397a.d(jVar)) {
                this.f11404h = 3;
                return -1;
            }
            this.f11407k = jVar.p() - this.f11402f;
            zH = h(this.f11397a.c(), this.f11402f, this.f11406j);
            if (zH) {
                this.f11402f = jVar.p();
            }
        }
        s0 s0Var = this.f11406j.f11410a;
        this.f11405i = s0Var.B;
        if (!this.f11409m) {
            this.f11398b.e(s0Var);
            this.f11409m = true;
        }
        g gVar = this.f11406j.f11411b;
        if (gVar != null) {
            this.f11400d = gVar;
        } else if (jVar.a() == -1) {
            this.f11400d = new c();
        } else {
            f fVarB = this.f11397a.b();
            this.f11400d = new j1.a(this, this.f11402f, jVar.a(), fVarB.f11391h + fVarB.f11392i, fVarB.f11386c, (fVarB.f11385b & 4) != 0);
        }
        this.f11406j = null;
        this.f11404h = 2;
        this.f11397a.f();
        return 0;
    }

    private int i(c1.j jVar, w wVar) {
        long jB = this.f11400d.b(jVar);
        if (jB >= 0) {
            wVar.f3375a = jB;
            return 1;
        }
        if (jB < -1) {
            d(-(jB + 2));
        }
        if (!this.f11408l) {
            this.f11399c.r((x) com.google.android.exoplayer2.util.a.i(this.f11400d.a()));
            this.f11408l = true;
        }
        if (this.f11407k <= 0 && !this.f11397a.d(jVar)) {
            this.f11404h = 3;
            return -1;
        }
        this.f11407k = 0L;
        y yVarC = this.f11397a.c();
        long jE = e(yVarC);
        if (jE >= 0) {
            long j6 = this.f11403g;
            if (j6 + jE >= this.f11401e) {
                long jA = a(j6);
                this.f11398b.a(yVarC, yVarC.e());
                this.f11398b.d(jA, 1, yVarC.e(), 0, null);
                this.f11401e = -1L;
            }
        }
        this.f11403g += jE;
        return 0;
    }

    protected long a(long j6) {
        return (j6 * 1000000) / ((long) this.f11405i);
    }

    protected long b(long j6) {
        return (((long) this.f11405i) * j6) / 1000000;
    }

    void c(k kVar, a0 a0Var) {
        this.f11399c = kVar;
        this.f11398b = a0Var;
        j(true);
    }

    protected void d(long j6) {
        this.f11403g = j6;
    }

    protected abstract long e(y yVar);

    final int f(c1.j jVar, w wVar) {
        int i6 = this.f11404h;
        if (i6 == 0) {
            return g(jVar);
        }
        if (i6 != 1) {
            if (i6 == 2) {
                return i(jVar, wVar);
            }
            throw new IllegalStateException();
        }
        jVar.h((int) this.f11402f);
        this.f11404h = 2;
        return 0;
    }

    protected abstract boolean h(y yVar, long j6, b bVar);

    protected void j(boolean z5) {
        int i6;
        if (z5) {
            this.f11406j = new b();
            this.f11402f = 0L;
            i6 = 0;
        } else {
            i6 = 1;
        }
        this.f11404h = i6;
        this.f11401e = -1L;
        this.f11403g = 0L;
    }

    final void k(long j6, long j7) {
        this.f11397a.e();
        if (j6 == 0) {
            j(!this.f11408l);
        } else if (this.f11404h != 0) {
            long jB = b(j7);
            this.f11401e = jB;
            this.f11400d.c(jB);
            this.f11404h = 2;
        }
    }
}
