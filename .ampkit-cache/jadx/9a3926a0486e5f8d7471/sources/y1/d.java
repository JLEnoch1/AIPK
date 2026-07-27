package y1;

import android.util.SparseArray;
import c1.a0;
import c1.w;
import c1.x;
import c1.z;
import com.google.android.exoplayer2.s0;
import com.google.android.exoplayer2.util.y;
import y1.f;

/* JADX INFO: loaded from: classes.dex */
public final class d implements c1.k, f {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final w f14676l = new w();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c1.i f14677a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f14678b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final s0 f14679c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SparseArray f14680d = new SparseArray();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f14681e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private f.a f14682f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f14683g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private x f14684h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private s0[] f14685k;

    private static final class a implements a0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f14686a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f14687b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final s0 f14688c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final c1.h f14689d = new c1.h();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public s0 f14690e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private a0 f14691f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f14692g;

        public a(int i6, int i7, s0 s0Var) {
            this.f14686a = i6;
            this.f14687b = i7;
            this.f14688c = s0Var;
        }

        @Override // c1.a0
        public /* synthetic */ void a(y yVar, int i6) {
            z.b(this, yVar, i6);
        }

        @Override // c1.a0
        public /* synthetic */ int b(q2.h hVar, int i6, boolean z5) {
            return z.a(this, hVar, i6, z5);
        }

        @Override // c1.a0
        public int c(q2.h hVar, int i6, boolean z5, int i7) {
            return ((a0) com.google.android.exoplayer2.util.s0.j(this.f14691f)).b(hVar, i6, z5);
        }

        @Override // c1.a0
        public void d(long j6, int i6, int i7, int i8, a0.a aVar) {
            long j7 = this.f14692g;
            if (j7 != -9223372036854775807L && j6 >= j7) {
                this.f14691f = this.f14689d;
            }
            ((a0) com.google.android.exoplayer2.util.s0.j(this.f14691f)).d(j6, i6, i7, i8, aVar);
        }

        @Override // c1.a0
        public void e(s0 s0Var) {
            s0 s0Var2 = this.f14688c;
            if (s0Var2 != null) {
                s0Var = s0Var.i(s0Var2);
            }
            this.f14690e = s0Var;
            ((a0) com.google.android.exoplayer2.util.s0.j(this.f14691f)).e(this.f14690e);
        }

        @Override // c1.a0
        public void f(y yVar, int i6, int i7) {
            ((a0) com.google.android.exoplayer2.util.s0.j(this.f14691f)).a(yVar, i6);
        }

        public void g(f.a aVar, long j6) {
            if (aVar == null) {
                this.f14691f = this.f14689d;
                return;
            }
            this.f14692g = j6;
            a0 a0VarE = aVar.e(this.f14686a, this.f14687b);
            this.f14691f = a0VarE;
            s0 s0Var = this.f14690e;
            if (s0Var != null) {
                a0VarE.e(s0Var);
            }
        }
    }

    public d(c1.i iVar, int i6, s0 s0Var) {
        this.f14677a = iVar;
        this.f14678b = i6;
        this.f14679c = s0Var;
    }

    @Override // y1.f
    public void a() {
        this.f14677a.a();
    }

    @Override // y1.f
    public boolean b(c1.j jVar) {
        int iG = this.f14677a.g(jVar, f14676l);
        com.google.android.exoplayer2.util.a.g(iG != 1);
        return iG == 0;
    }

    @Override // y1.f
    public void c(f.a aVar, long j6, long j7) {
        this.f14682f = aVar;
        this.f14683g = j7;
        if (!this.f14681e) {
            this.f14677a.c(this);
            if (j6 != -9223372036854775807L) {
                this.f14677a.d(0L, j6);
            }
            this.f14681e = true;
            return;
        }
        c1.i iVar = this.f14677a;
        if (j6 == -9223372036854775807L) {
            j6 = 0;
        }
        iVar.d(0L, j6);
        for (int i6 = 0; i6 < this.f14680d.size(); i6++) {
            ((a) this.f14680d.valueAt(i6)).g(aVar, j7);
        }
    }

    @Override // y1.f
    public c1.d d() {
        x xVar = this.f14684h;
        if (xVar instanceof c1.d) {
            return (c1.d) xVar;
        }
        return null;
    }

    @Override // c1.k
    public a0 e(int i6, int i7) {
        a aVar = (a) this.f14680d.get(i6);
        if (aVar == null) {
            com.google.android.exoplayer2.util.a.g(this.f14685k == null);
            aVar = new a(i6, i7, i7 == this.f14678b ? this.f14679c : null);
            aVar.g(this.f14682f, this.f14683g);
            this.f14680d.put(i6, aVar);
        }
        return aVar;
    }

    @Override // y1.f
    public s0[] f() {
        return this.f14685k;
    }

    @Override // c1.k
    public void g() {
        s0[] s0VarArr = new s0[this.f14680d.size()];
        for (int i6 = 0; i6 < this.f14680d.size(); i6++) {
            s0VarArr[i6] = (s0) com.google.android.exoplayer2.util.a.i(((a) this.f14680d.valueAt(i6)).f14690e);
        }
        this.f14685k = s0VarArr;
    }

    @Override // c1.k
    public void r(x xVar) {
        this.f14684h = xVar;
    }
}
