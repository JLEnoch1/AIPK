package w1;

import com.google.android.exoplayer2.y1;
import java.io.IOException;
import java.util.ArrayList;
import w1.v;

/* JADX INFO: loaded from: classes.dex */
public final class e extends g {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final v f14221l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final long f14222m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final long f14223n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final boolean f14224o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final boolean f14225p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f14226q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final ArrayList f14227r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final y1.c f14228s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private a f14229t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private b f14230u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f14231v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f14232w;

    private static final class a extends n {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f14233c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final long f14234d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final long f14235e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final boolean f14236f;

        public a(y1 y1Var, long j6, long j7) throws b {
            super(y1Var);
            boolean z5 = false;
            if (y1Var.i() != 1) {
                throw new b(0);
            }
            y1.c cVarM = y1Var.m(0, new y1.c());
            long jMax = Math.max(0L, j6);
            if (!cVarM.f4973k && jMax != 0 && !cVarM.f4970h) {
                throw new b(1);
            }
            long jMax2 = j7 == Long.MIN_VALUE ? cVarM.f4977o : Math.max(0L, j7);
            long j8 = cVarM.f4977o;
            if (j8 != -9223372036854775807L) {
                jMax2 = jMax2 > j8 ? j8 : jMax2;
                if (jMax > jMax2) {
                    throw new b(2);
                }
            }
            this.f14233c = jMax;
            this.f14234d = jMax2;
            this.f14235e = jMax2 == -9223372036854775807L ? -9223372036854775807L : jMax2 - jMax;
            if (cVarM.f4971i && (jMax2 == -9223372036854775807L || (j8 != -9223372036854775807L && jMax2 == j8))) {
                z5 = true;
            }
            this.f14236f = z5;
        }

        @Override // w1.n, com.google.android.exoplayer2.y1
        public y1.b g(int i6, y1.b bVar, boolean z5) {
            this.f14296b.g(0, bVar, z5);
            long jK = bVar.k() - this.f14233c;
            long j6 = this.f14235e;
            return bVar.m(bVar.f4955a, bVar.f4956b, 0, j6 == -9223372036854775807L ? -9223372036854775807L : j6 - jK, jK);
        }

        @Override // w1.n, com.google.android.exoplayer2.y1
        public y1.c n(int i6, y1.c cVar, long j6) {
            this.f14296b.n(0, cVar, 0L);
            long j7 = cVar.f4978p;
            long j8 = this.f14233c;
            cVar.f4978p = j7 + j8;
            cVar.f4977o = this.f14235e;
            cVar.f4971i = this.f14236f;
            long j9 = cVar.f4976n;
            if (j9 != -9223372036854775807L) {
                long jMax = Math.max(j9, j8);
                cVar.f4976n = jMax;
                long j10 = this.f14234d;
                if (j10 != -9223372036854775807L) {
                    jMax = Math.min(jMax, j10);
                }
                cVar.f4976n = jMax - this.f14233c;
            }
            long jB = com.google.android.exoplayer2.p.b(this.f14233c);
            long j11 = cVar.f4967e;
            if (j11 != -9223372036854775807L) {
                cVar.f4967e = j11 + jB;
            }
            long j12 = cVar.f4968f;
            if (j12 != -9223372036854775807L) {
                cVar.f4968f = j12 + jB;
            }
            return cVar;
        }
    }

    public static final class b extends IOException {
        public static final int REASON_INVALID_PERIOD_COUNT = 0;
        public static final int REASON_NOT_SEEKABLE_TO_START = 1;
        public static final int REASON_START_EXCEEDS_END = 2;
        public final int reason;

        /* JADX WARN: Illegal instructions before constructor call */
        public b(int i6) {
            String strValueOf = String.valueOf(getReasonDescription(i6));
            super(strValueOf.length() != 0 ? "Illegal clipping: ".concat(strValueOf) : new String("Illegal clipping: "));
            this.reason = i6;
        }

        private static String getReasonDescription(int i6) {
            return i6 != 0 ? i6 != 1 ? i6 != 2 ? "unknown" : "start exceeds end" : "not seekable to start" : "invalid period count";
        }
    }

    public e(v vVar, long j6, long j7, boolean z5, boolean z6, boolean z7) {
        com.google.android.exoplayer2.util.a.a(j6 >= 0);
        this.f14221l = (v) com.google.android.exoplayer2.util.a.e(vVar);
        this.f14222m = j6;
        this.f14223n = j7;
        this.f14224o = z5;
        this.f14225p = z6;
        this.f14226q = z7;
        this.f14227r = new ArrayList();
        this.f14228s = new y1.c();
    }

    private void M(y1 y1Var) {
        long j6;
        long j7;
        y1Var.m(0, this.f14228s);
        long jD = this.f14228s.d();
        if (this.f14229t == null || this.f14227r.isEmpty() || this.f14225p) {
            long j8 = this.f14222m;
            long j9 = this.f14223n;
            if (this.f14226q) {
                long jB = this.f14228s.b();
                j8 += jB;
                j9 += jB;
            }
            this.f14231v = jD + j8;
            this.f14232w = this.f14223n != Long.MIN_VALUE ? jD + j9 : Long.MIN_VALUE;
            int size = this.f14227r.size();
            for (int i6 = 0; i6 < size; i6++) {
                ((d) this.f14227r.get(i6)).v(this.f14231v, this.f14232w);
            }
            j6 = j8;
            j7 = j9;
        } else {
            long j10 = this.f14231v - jD;
            j7 = this.f14223n != Long.MIN_VALUE ? this.f14232w - jD : Long.MIN_VALUE;
            j6 = j10;
        }
        try {
            a aVar = new a(y1Var, j6, j7);
            this.f14229t = aVar;
            B(aVar);
        } catch (b e6) {
            this.f14230u = e6;
        }
    }

    @Override // w1.g, w1.a
    protected void A(q2.i0 i0Var) {
        super.A(i0Var);
        J(null, this.f14221l);
    }

    @Override // w1.g, w1.a
    protected void C() {
        super.C();
        this.f14230u = null;
        this.f14229t = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // w1.g
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public long F(Void r7, long j6) {
        if (j6 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        long jB = com.google.android.exoplayer2.p.b(this.f14222m);
        long jMax = Math.max(0L, j6 - jB);
        long j7 = this.f14223n;
        return j7 != Long.MIN_VALUE ? Math.min(com.google.android.exoplayer2.p.b(j7) - jB, jMax) : jMax;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // w1.g
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public void H(Void r12, v vVar, y1 y1Var) {
        if (this.f14230u != null) {
            return;
        }
        M(y1Var);
    }

    @Override // w1.v
    public com.google.android.exoplayer2.w0 a() {
        return this.f14221l.a();
    }

    @Override // w1.g, w1.v
    public void e() throws b {
        b bVar = this.f14230u;
        if (bVar != null) {
            throw bVar;
        }
        super.e();
    }

    @Override // w1.v
    public void i(t tVar) {
        com.google.android.exoplayer2.util.a.g(this.f14227r.remove(tVar));
        this.f14221l.i(((d) tVar).f14208a);
        if (!this.f14227r.isEmpty() || this.f14225p) {
            return;
        }
        M(((a) com.google.android.exoplayer2.util.a.e(this.f14229t)).f14296b);
    }

    @Override // w1.v
    public t o(v.a aVar, q2.b bVar, long j6) {
        d dVar = new d(this.f14221l.o(aVar, bVar, j6), this.f14224o, this.f14231v, this.f14232w);
        this.f14227r.add(dVar);
        return dVar;
    }
}
