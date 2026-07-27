package w1;

import com.google.android.exoplayer2.s1;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import okio.Segment;
import q2.c0;
import q2.d0;
import q2.l;
import w1.e0;
import w1.t;

/* JADX INFO: loaded from: classes.dex */
final class v0 implements t, d0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q2.o f14469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l.a f14470b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final q2.i0 f14471c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final q2.c0 f14472d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final e0.a f14473e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final y0 f14474f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f14476h;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final com.google.android.exoplayer2.s0 f14478l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final boolean f14479m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    boolean f14480n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    byte[] f14481o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    int f14482p;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ArrayList f14475g = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final q2.d0 f14477k = new q2.d0("Loader:SingleSampleMediaPeriod");

    private final class b implements r0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f14483a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f14484b;

        private b() {
        }

        private void a() {
            if (this.f14484b) {
                return;
            }
            v0.this.f14473e.i(com.google.android.exoplayer2.util.q.j(v0.this.f14478l.f4184n), v0.this.f14478l, 0, null, 0L);
            this.f14484b = true;
        }

        @Override // w1.r0
        public void b() throws IOException {
            v0 v0Var = v0.this;
            if (v0Var.f14479m) {
                return;
            }
            v0Var.f14477k.b();
        }

        public void c() {
            if (this.f14483a == 2) {
                this.f14483a = 1;
            }
        }

        @Override // w1.r0
        public int e(com.google.android.exoplayer2.t0 t0Var, com.google.android.exoplayer2.decoder.j jVar, boolean z5) {
            a();
            int i6 = this.f14483a;
            if (i6 == 2) {
                jVar.addFlag(4);
                return -4;
            }
            if (z5 || i6 == 0) {
                t0Var.f4569b = v0.this.f14478l;
                this.f14483a = 1;
                return -5;
            }
            v0 v0Var = v0.this;
            if (!v0Var.f14480n) {
                return -3;
            }
            if (v0Var.f14481o != null) {
                jVar.addFlag(1);
                jVar.f3730d = 0L;
                if (jVar.i()) {
                    return -4;
                }
                jVar.f(v0.this.f14482p);
                ByteBuffer byteBuffer = jVar.f3728b;
                v0 v0Var2 = v0.this;
                byteBuffer.put(v0Var2.f14481o, 0, v0Var2.f14482p);
            } else {
                jVar.addFlag(4);
            }
            this.f14483a = 2;
            return -4;
        }

        @Override // w1.r0
        public boolean g() {
            return v0.this.f14480n;
        }

        @Override // w1.r0
        public int r(long j6) {
            a();
            if (j6 <= 0 || this.f14483a == 2) {
                return 0;
            }
            this.f14483a = 2;
            return 1;
        }
    }

    static final class c implements d0.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f14486a = p.a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final q2.o f14487b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final q2.g0 f14488c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte[] f14489d;

        public c(q2.o oVar, q2.l lVar) {
            this.f14487b = oVar;
            this.f14488c = new q2.g0(lVar);
        }

        @Override // q2.d0.e
        public void a() {
            this.f14488c.t();
            try {
                this.f14488c.b(this.f14487b);
                int i6 = 0;
                while (i6 != -1) {
                    int iQ = (int) this.f14488c.q();
                    byte[] bArr = this.f14489d;
                    if (bArr == null) {
                        this.f14489d = new byte[Segment.SHARE_MINIMUM];
                    } else if (iQ == bArr.length) {
                        this.f14489d = Arrays.copyOf(bArr, bArr.length * 2);
                    }
                    q2.g0 g0Var = this.f14488c;
                    byte[] bArr2 = this.f14489d;
                    i6 = g0Var.read(bArr2, iQ, bArr2.length - iQ);
                }
            } finally {
                com.google.android.exoplayer2.util.s0.o(this.f14488c);
            }
        }

        @Override // q2.d0.e
        public void c() {
        }
    }

    public v0(q2.o oVar, l.a aVar, q2.i0 i0Var, com.google.android.exoplayer2.s0 s0Var, long j6, q2.c0 c0Var, e0.a aVar2, boolean z5) {
        this.f14469a = oVar;
        this.f14470b = aVar;
        this.f14471c = i0Var;
        this.f14478l = s0Var;
        this.f14476h = j6;
        this.f14472d = c0Var;
        this.f14473e = aVar2;
        this.f14479m = z5;
        this.f14474f = new y0(new x0(s0Var));
    }

    @Override // w1.t, w1.s0
    public boolean a() {
        return this.f14477k.j();
    }

    @Override // w1.t
    public long c(long j6, s1 s1Var) {
        return j6;
    }

    @Override // w1.t, w1.s0
    public long d() {
        return (this.f14480n || this.f14477k.j()) ? Long.MIN_VALUE : 0L;
    }

    @Override // q2.d0.b
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void p(c cVar, long j6, long j7, boolean z5) {
        q2.g0 g0Var = cVar.f14488c;
        p pVar = new p(cVar.f14486a, cVar.f14487b, g0Var.r(), g0Var.s(), j6, j7, g0Var.q());
        this.f14472d.a(cVar.f14486a);
        this.f14473e.r(pVar, 1, -1, null, 0, null, 0L, this.f14476h);
    }

    @Override // w1.t, w1.s0
    public long f() {
        return this.f14480n ? Long.MIN_VALUE : 0L;
    }

    @Override // q2.d0.b
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void m(c cVar, long j6, long j7) {
        this.f14482p = (int) cVar.f14488c.q();
        this.f14481o = (byte[]) com.google.android.exoplayer2.util.a.e(cVar.f14489d);
        this.f14480n = true;
        q2.g0 g0Var = cVar.f14488c;
        p pVar = new p(cVar.f14486a, cVar.f14487b, g0Var.r(), g0Var.s(), j6, j7, this.f14482p);
        this.f14472d.a(cVar.f14486a);
        this.f14473e.u(pVar, 1, -1, this.f14478l, 0, null, 0L, this.f14476h);
    }

    @Override // w1.t, w1.s0
    public boolean h(long j6) {
        if (this.f14480n || this.f14477k.j() || this.f14477k.i()) {
            return false;
        }
        q2.l lVarA = this.f14470b.a();
        q2.i0 i0Var = this.f14471c;
        if (i0Var != null) {
            lVarA.i(i0Var);
        }
        c cVar = new c(this.f14469a, lVarA);
        this.f14473e.A(new p(cVar.f14486a, this.f14469a, this.f14477k.n(cVar, this, this.f14472d.d(1))), 1, -1, this.f14478l, 0, null, 0L, this.f14476h);
        return true;
    }

    @Override // w1.t, w1.s0
    public void i(long j6) {
    }

    @Override // q2.d0.b
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public d0.c k(c cVar, long j6, long j7, IOException iOException, int i6) {
        d0.c cVarH;
        q2.g0 g0Var = cVar.f14488c;
        p pVar = new p(cVar.f14486a, cVar.f14487b, g0Var.r(), g0Var.s(), j6, j7, g0Var.q());
        long jB = this.f14472d.b(new c0.a(pVar, new s(1, -1, this.f14478l, 0, null, 0L, com.google.android.exoplayer2.p.b(this.f14476h)), iOException, i6));
        boolean z5 = jB == -9223372036854775807L || i6 >= this.f14472d.d(1);
        if (this.f14479m && z5) {
            this.f14480n = true;
            cVarH = q2.d0.f12956f;
        } else {
            cVarH = jB != -9223372036854775807L ? q2.d0.h(false, jB) : q2.d0.f12957g;
        }
        boolean z6 = !cVarH.c();
        this.f14473e.w(pVar, 1, -1, this.f14478l, 0, null, 0L, this.f14476h, iOException, z6);
        if (z6) {
            this.f14472d.a(cVar.f14486a);
        }
        return cVarH;
    }

    @Override // w1.t
    public long l() {
        return -9223372036854775807L;
    }

    @Override // w1.t
    public y0 n() {
        return this.f14474f;
    }

    @Override // w1.t
    public void o(t.a aVar, long j6) {
        aVar.g(this);
    }

    @Override // w1.t
    public long q(o2.j[] jVarArr, boolean[] zArr, r0[] r0VarArr, boolean[] zArr2, long j6) {
        for (int i6 = 0; i6 < jVarArr.length; i6++) {
            r0 r0Var = r0VarArr[i6];
            if (r0Var != null && (jVarArr[i6] == null || !zArr[i6])) {
                this.f14475g.remove(r0Var);
                r0VarArr[i6] = null;
            }
            if (r0VarArr[i6] == null && jVarArr[i6] != null) {
                b bVar = new b();
                this.f14475g.add(bVar);
                r0VarArr[i6] = bVar;
                zArr2[i6] = true;
            }
        }
        return j6;
    }

    public void r() {
        this.f14477k.l();
    }

    @Override // w1.t
    public void s() {
    }

    @Override // w1.t
    public void t(long j6, boolean z5) {
    }

    @Override // w1.t
    public long u(long j6) {
        for (int i6 = 0; i6 < this.f14475g.size(); i6++) {
            ((b) this.f14475g.get(i6)).c();
        }
        return j6;
    }
}
