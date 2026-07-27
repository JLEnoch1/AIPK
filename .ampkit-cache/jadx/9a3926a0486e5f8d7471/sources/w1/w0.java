package w1;

import android.net.Uri;
import com.google.android.exoplayer2.w0;
import com.google.android.exoplayer2.y1;
import q2.l;
import w1.v;

/* JADX INFO: loaded from: classes.dex */
public final class w0 extends w1.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final q2.o f14492g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final l.a f14493h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final com.google.android.exoplayer2.s0 f14494k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final long f14495l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final q2.c0 f14496m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final boolean f14497n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final y1 f14498o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final com.google.android.exoplayer2.w0 f14499p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private q2.i0 f14500q;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final l.a f14501a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private q2.c0 f14502b = new q2.w();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f14503c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Object f14504d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f14505e;

        public b(l.a aVar) {
            this.f14501a = (l.a) com.google.android.exoplayer2.util.a.e(aVar);
        }

        public w0 a(w0.f fVar, long j6) {
            return new w0(this.f14505e, fVar, this.f14501a, j6, this.f14502b, this.f14503c, this.f14504d);
        }
    }

    private w0(String str, w0.f fVar, l.a aVar, long j6, q2.c0 c0Var, boolean z5, Object obj) {
        this.f14493h = aVar;
        this.f14495l = j6;
        this.f14496m = c0Var;
        this.f14497n = z5;
        new w0.b().g(Uri.EMPTY);
        throw null;
    }

    @Override // w1.a
    protected void A(q2.i0 i0Var) {
        this.f14500q = i0Var;
        B(this.f14498o);
    }

    @Override // w1.a
    protected void C() {
    }

    @Override // w1.v
    public com.google.android.exoplayer2.w0 a() {
        return this.f14499p;
    }

    @Override // w1.v
    public void e() {
    }

    @Override // w1.v
    public void i(t tVar) {
        ((v0) tVar).r();
    }

    @Override // w1.v
    public t o(v.a aVar, q2.b bVar, long j6) {
        return new v0(this.f14492g, this.f14493h, this.f14500q, this.f14494k, this.f14495l, this.f14496m, v(aVar), this.f14497n);
    }
}
