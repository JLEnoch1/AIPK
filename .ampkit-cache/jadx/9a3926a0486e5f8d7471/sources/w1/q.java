package w1;

import com.google.android.exoplayer2.s1;
import java.io.IOException;
import w1.t;
import w1.v;

/* JADX INFO: loaded from: classes.dex */
public final class q implements t, t.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f14389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v.a f14390b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final q2.b f14391c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private t f14392d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private t.a f14393e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f14394f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private a f14395g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f14396h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f14397k = -9223372036854775807L;

    public interface a {
        void a(v.a aVar);

        void b(v.a aVar, IOException iOException);
    }

    public q(v vVar, v.a aVar, q2.b bVar, long j6) {
        this.f14390b = aVar;
        this.f14391c = bVar;
        this.f14389a = vVar;
        this.f14394f = j6;
    }

    private long r(long j6) {
        long j7 = this.f14397k;
        return j7 != -9223372036854775807L ? j7 : j6;
    }

    @Override // w1.t, w1.s0
    public boolean a() {
        t tVar = this.f14392d;
        return tVar != null && tVar.a();
    }

    @Override // w1.t
    public long c(long j6, s1 s1Var) {
        return ((t) com.google.android.exoplayer2.util.s0.j(this.f14392d)).c(j6, s1Var);
    }

    @Override // w1.t, w1.s0
    public long d() {
        return ((t) com.google.android.exoplayer2.util.s0.j(this.f14392d)).d();
    }

    public void e(v.a aVar) {
        long jR = r(this.f14394f);
        t tVarO = this.f14389a.o(aVar, this.f14391c, jR);
        this.f14392d = tVarO;
        if (this.f14393e != null) {
            tVarO.o(this, jR);
        }
    }

    @Override // w1.t, w1.s0
    public long f() {
        return ((t) com.google.android.exoplayer2.util.s0.j(this.f14392d)).f();
    }

    @Override // w1.t.a
    public void g(t tVar) {
        ((t.a) com.google.android.exoplayer2.util.s0.j(this.f14393e)).g(this);
        a aVar = this.f14395g;
        if (aVar != null) {
            aVar.a(this.f14390b);
        }
    }

    @Override // w1.t, w1.s0
    public boolean h(long j6) {
        t tVar = this.f14392d;
        return tVar != null && tVar.h(j6);
    }

    @Override // w1.t, w1.s0
    public void i(long j6) {
        ((t) com.google.android.exoplayer2.util.s0.j(this.f14392d)).i(j6);
    }

    public long k() {
        return this.f14397k;
    }

    @Override // w1.t
    public long l() {
        return ((t) com.google.android.exoplayer2.util.s0.j(this.f14392d)).l();
    }

    @Override // w1.t
    public y0 n() {
        return ((t) com.google.android.exoplayer2.util.s0.j(this.f14392d)).n();
    }

    @Override // w1.t
    public void o(t.a aVar, long j6) {
        this.f14393e = aVar;
        t tVar = this.f14392d;
        if (tVar != null) {
            tVar.o(this, r(this.f14394f));
        }
    }

    public long p() {
        return this.f14394f;
    }

    @Override // w1.t
    public long q(o2.j[] jVarArr, boolean[] zArr, r0[] r0VarArr, boolean[] zArr2, long j6) {
        long j7;
        long j8 = this.f14397k;
        if (j8 == -9223372036854775807L || j6 != this.f14394f) {
            j7 = j6;
        } else {
            this.f14397k = -9223372036854775807L;
            j7 = j8;
        }
        return ((t) com.google.android.exoplayer2.util.s0.j(this.f14392d)).q(jVarArr, zArr, r0VarArr, zArr2, j7);
    }

    @Override // w1.t
    public void s() throws IOException {
        try {
            t tVar = this.f14392d;
            if (tVar != null) {
                tVar.s();
            } else {
                this.f14389a.e();
            }
        } catch (IOException e6) {
            a aVar = this.f14395g;
            if (aVar == null) {
                throw e6;
            }
            if (this.f14396h) {
                return;
            }
            this.f14396h = true;
            aVar.b(this.f14390b, e6);
        }
    }

    @Override // w1.t
    public void t(long j6, boolean z5) {
        ((t) com.google.android.exoplayer2.util.s0.j(this.f14392d)).t(j6, z5);
    }

    @Override // w1.t
    public long u(long j6) {
        return ((t) com.google.android.exoplayer2.util.s0.j(this.f14392d)).u(j6);
    }

    @Override // w1.s0.a
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void j(t tVar) {
        ((t.a) com.google.android.exoplayer2.util.s0.j(this.f14393e)).j(this);
    }

    public void w(long j6) {
        this.f14397k = j6;
    }

    public void x() {
        t tVar = this.f14392d;
        if (tVar != null) {
            this.f14389a.i(tVar);
        }
    }
}
