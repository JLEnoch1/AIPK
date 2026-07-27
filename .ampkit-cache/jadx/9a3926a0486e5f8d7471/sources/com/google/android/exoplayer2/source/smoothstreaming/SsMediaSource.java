package com.google.android.exoplayer2.source.smoothstreaming;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import com.google.android.exoplayer2.drm.v;
import com.google.android.exoplayer2.p;
import com.google.android.exoplayer2.r0;
import com.google.android.exoplayer2.source.smoothstreaming.a;
import com.google.android.exoplayer2.source.smoothstreaming.b;
import com.google.android.exoplayer2.util.s0;
import com.google.android.exoplayer2.w0;
import d2.a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import q2.c0;
import q2.d0;
import q2.e0;
import q2.f0;
import q2.i0;
import q2.l;
import u1.d;
import w1.e0;
import w1.g0;
import w1.i;
import w1.j;
import w1.s;
import w1.t;
import w1.u0;
import w1.v;
import w1.w;

/* JADX INFO: loaded from: classes.dex */
public final class SsMediaSource extends w1.a implements d0.b {
    private d2.a A;
    private Handler B;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f4515g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Uri f4516h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final w0.e f4517k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final w0 f4518l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final l.a f4519m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final b.a f4520n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final i f4521o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final v f4522p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final c0 f4523q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final long f4524r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final e0.a f4525s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final f0.a f4526t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final ArrayList f4527u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private l f4528v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private d0 f4529w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private q2.e0 f4530x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private i0 f4531y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f4532z;

    public static final class Factory implements g0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b.a f4533a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final w f4534b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final l.a f4535c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private i f4536d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private v f4537e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private c0 f4538f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f4539g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private f0.a f4540h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private List f4541i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private Object f4542j;

        public Factory(b.a aVar, l.a aVar2) {
            this.f4533a = (b.a) com.google.android.exoplayer2.util.a.e(aVar);
            this.f4535c = aVar2;
            this.f4534b = new w();
            this.f4538f = new q2.w();
            this.f4539g = 30000L;
            this.f4536d = new j();
            this.f4541i = Collections.emptyList();
        }

        /* JADX WARN: Removed duplicated region for block: B:37:0x008a  */
        @Override // w1.g0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public SsMediaSource c(w0 w0Var) {
            w0.b bVarA;
            w0.b bVarF;
            v vVarA;
            w0 w0VarA = w0Var;
            com.google.android.exoplayer2.util.a.e(w0VarA.f4830b);
            f0.a bVar = this.f4540h;
            if (bVar == null) {
                bVar = new d2.b();
            }
            List list = !w0VarA.f4830b.f4871d.isEmpty() ? w0VarA.f4830b.f4871d : this.f4541i;
            f0.a dVar = !list.isEmpty() ? new d(bVar, list) : bVar;
            w0.e eVar = w0VarA.f4830b;
            boolean z5 = eVar.f4875h == null && this.f4542j != null;
            boolean z6 = eVar.f4871d.isEmpty() && !list.isEmpty();
            if (!z5 || !z6) {
                if (!z5) {
                    if (z6) {
                        bVarA = w0Var.a();
                    }
                    w0 w0Var2 = w0VarA;
                    d2.a aVar = null;
                    l.a aVar2 = this.f4535c;
                    b.a aVar3 = this.f4533a;
                    i iVar = this.f4536d;
                    vVarA = this.f4537e;
                    if (vVarA == null) {
                    }
                    return new SsMediaSource(w0Var2, aVar, aVar2, dVar, aVar3, iVar, vVarA, this.f4538f, this.f4539g);
                }
                bVarF = w0Var.a().f(this.f4542j);
                w0VarA = bVarF.a();
                w0 w0Var22 = w0VarA;
                d2.a aVar4 = null;
                l.a aVar22 = this.f4535c;
                b.a aVar32 = this.f4533a;
                i iVar2 = this.f4536d;
                vVarA = this.f4537e;
                if (vVarA == null) {
                    vVarA = this.f4534b.a(w0Var22);
                }
                return new SsMediaSource(w0Var22, aVar4, aVar22, dVar, aVar32, iVar2, vVarA, this.f4538f, this.f4539g);
            }
            bVarA = w0Var.a().f(this.f4542j);
            bVarF = bVarA.e(list);
            w0VarA = bVarF.a();
            w0 w0Var222 = w0VarA;
            d2.a aVar42 = null;
            l.a aVar222 = this.f4535c;
            b.a aVar322 = this.f4533a;
            i iVar22 = this.f4536d;
            vVarA = this.f4537e;
            if (vVarA == null) {
            }
            return new SsMediaSource(w0Var222, aVar42, aVar222, dVar, aVar322, iVar22, vVarA, this.f4538f, this.f4539g);
        }

        @Override // w1.g0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Factory b(v vVar) {
            this.f4537e = vVar;
            return this;
        }

        @Override // w1.g0
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public Factory d(c0 c0Var) {
            if (c0Var == null) {
                c0Var = new q2.w();
            }
            this.f4538f = c0Var;
            return this;
        }

        @Override // w1.g0
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Factory a(List list) {
            if (list == null) {
                list = Collections.emptyList();
            }
            this.f4541i = list;
            return this;
        }

        public Factory(l.a aVar) {
            this(new a.C0042a(aVar), aVar);
        }
    }

    static {
        r0.a("goog.exo.smoothstreaming");
    }

    private SsMediaSource(w0 w0Var, d2.a aVar, l.a aVar2, f0.a aVar3, b.a aVar4, i iVar, v vVar, c0 c0Var, long j6) {
        com.google.android.exoplayer2.util.a.g(aVar == null || !aVar.f9345d);
        this.f4518l = w0Var;
        w0.e eVar = (w0.e) com.google.android.exoplayer2.util.a.e(w0Var.f4830b);
        this.f4517k = eVar;
        this.A = aVar;
        this.f4516h = eVar.f4868a.equals(Uri.EMPTY) ? null : s0.C(eVar.f4868a);
        this.f4519m = aVar2;
        this.f4526t = aVar3;
        this.f4520n = aVar4;
        this.f4521o = iVar;
        this.f4522p = vVar;
        this.f4523q = c0Var;
        this.f4524r = j6;
        this.f4525s = v(null);
        this.f4515g = aVar != null;
        this.f4527u = new ArrayList();
    }

    private void H() {
        u0 u0Var;
        for (int i6 = 0; i6 < this.f4527u.size(); i6++) {
            ((c) this.f4527u.get(i6)).w(this.A);
        }
        long jMax = Long.MIN_VALUE;
        long jMax2 = Long.MAX_VALUE;
        for (a.b bVar : this.A.f9347f) {
            if (bVar.f9363k > 0) {
                jMax2 = Math.min(jMax2, bVar.e(0));
                jMax = Math.max(jMax, bVar.e(bVar.f9363k - 1) + bVar.c(bVar.f9363k - 1));
            }
        }
        if (jMax2 == Long.MAX_VALUE) {
            long j6 = this.A.f9345d ? -9223372036854775807L : 0L;
            d2.a aVar = this.A;
            boolean z5 = aVar.f9345d;
            u0Var = new u0(j6, 0L, 0L, 0L, true, z5, z5, aVar, this.f4518l);
        } else {
            d2.a aVar2 = this.A;
            if (aVar2.f9345d) {
                long j7 = aVar2.f9349h;
                if (j7 != -9223372036854775807L && j7 > 0) {
                    jMax2 = Math.max(jMax2, jMax - j7);
                }
                long j8 = jMax2;
                long j9 = jMax - j8;
                long jA = j9 - p.a(this.f4524r);
                if (jA < 5000000) {
                    jA = Math.min(5000000L, j9 / 2);
                }
                u0Var = new u0(-9223372036854775807L, j9, j8, jA, true, true, true, this.A, this.f4518l);
            } else {
                long j10 = aVar2.f9348g;
                long j11 = j10 != -9223372036854775807L ? j10 : jMax - jMax2;
                u0Var = new u0(jMax2 + j11, j11, jMax2, 0L, true, false, false, this.A, this.f4518l);
            }
        }
        B(u0Var);
    }

    private void I() {
        if (this.A.f9345d) {
            this.B.postDelayed(new Runnable() { // from class: c2.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.f3383a.J();
                }
            }, Math.max(0L, (this.f4532z + 5000) - SystemClock.elapsedRealtime()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J() {
        if (this.f4529w.i()) {
            return;
        }
        f0 f0Var = new f0(this.f4528v, this.f4516h, 4, this.f4526t);
        this.f4525s.z(new w1.p(f0Var.f12982a, f0Var.f12983b, this.f4529w.n(f0Var, this, this.f4523q.d(f0Var.f12984c))), f0Var.f12984c);
    }

    @Override // w1.a
    protected void A(i0 i0Var) {
        this.f4531y = i0Var;
        this.f4522p.b();
        if (this.f4515g) {
            this.f4530x = new e0.a();
            H();
            return;
        }
        this.f4528v = this.f4519m.a();
        d0 d0Var = new d0("Loader:Manifest");
        this.f4529w = d0Var;
        this.f4530x = d0Var;
        this.B = s0.x();
        J();
    }

    @Override // w1.a
    protected void C() {
        this.A = this.f4515g ? this.A : null;
        this.f4528v = null;
        this.f4532z = 0L;
        d0 d0Var = this.f4529w;
        if (d0Var != null) {
            d0Var.l();
            this.f4529w = null;
        }
        Handler handler = this.B;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.B = null;
        }
        this.f4522p.a();
    }

    @Override // q2.d0.b
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public void p(f0 f0Var, long j6, long j7, boolean z5) {
        w1.p pVar = new w1.p(f0Var.f12982a, f0Var.f12983b, f0Var.f(), f0Var.d(), j6, j7, f0Var.b());
        this.f4523q.a(f0Var.f12982a);
        this.f4525s.q(pVar, f0Var.f12984c);
    }

    @Override // q2.d0.b
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public void m(f0 f0Var, long j6, long j7) {
        w1.p pVar = new w1.p(f0Var.f12982a, f0Var.f12983b, f0Var.f(), f0Var.d(), j6, j7, f0Var.b());
        this.f4523q.a(f0Var.f12982a);
        this.f4525s.t(pVar, f0Var.f12984c);
        this.A = (d2.a) f0Var.e();
        this.f4532z = j6 - j7;
        H();
        I();
    }

    @Override // q2.d0.b
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public d0.c k(f0 f0Var, long j6, long j7, IOException iOException, int i6) {
        w1.p pVar = new w1.p(f0Var.f12982a, f0Var.f12983b, f0Var.f(), f0Var.d(), j6, j7, f0Var.b());
        long jB = this.f4523q.b(new c0.a(pVar, new s(f0Var.f12984c), iOException, i6));
        d0.c cVarH = jB == -9223372036854775807L ? d0.f12957g : d0.h(false, jB);
        boolean z5 = !cVarH.c();
        this.f4525s.x(pVar, f0Var.f12984c, iOException, z5);
        if (z5) {
            this.f4523q.a(f0Var.f12982a);
        }
        return cVarH;
    }

    @Override // w1.v
    public w0 a() {
        return this.f4518l;
    }

    @Override // w1.v
    public void e() {
        this.f4530x.b();
    }

    @Override // w1.v
    public void i(t tVar) {
        ((c) tVar).v();
        this.f4527u.remove(tVar);
    }

    @Override // w1.v
    public t o(v.a aVar, q2.b bVar, long j6) {
        e0.a aVarV = v(aVar);
        c cVar = new c(this.A, this.f4520n, this.f4531y, this.f4521o, this.f4522p, t(aVar), this.f4523q, aVarV, this.f4530x, bVar);
        this.f4527u.add(cVar);
        return cVar;
    }
}
