package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import b2.f;
import b2.j;
import com.google.android.exoplayer2.drm.v;
import com.google.android.exoplayer2.r0;
import com.google.android.exoplayer2.w0;
import java.util.Collections;
import java.util.List;
import q2.c0;
import q2.i0;
import q2.l;
import w1.e0;
import w1.g0;
import w1.u0;
import w1.v;
import w1.w;

/* JADX INFO: loaded from: classes.dex */
public final class HlsMediaSource extends w1.a implements j.e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final h f4355g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final w0 f4356h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final w0.e f4357k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final g f4358l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final w1.i f4359m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final v f4360n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final c0 f4361o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final boolean f4362p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f4363q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final boolean f4364r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final b2.j f4365s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private i0 f4366t;

    public static final class Factory implements g0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final g f4367a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final w f4368b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private h f4369c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private b2.i f4370d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private j.a f4371e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private w1.i f4372f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private v f4373g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private c0 f4374h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f4375i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f4376j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f4377k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private List f4378l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private Object f4379m;

        public Factory(g gVar) {
            this.f4367a = (g) com.google.android.exoplayer2.util.a.e(gVar);
            this.f4368b = new w();
            this.f4370d = new b2.a();
            this.f4371e = b2.c.f3037s;
            this.f4369c = h.f4418a;
            this.f4374h = new q2.w();
            this.f4372f = new w1.j();
            this.f4376j = 1;
            this.f4378l = Collections.emptyList();
        }

        public HlsMediaSource e(Uri uri) {
            return c(new w0.b().g(uri).d("application/x-mpegURL").a());
        }

        /* JADX WARN: Removed duplicated region for block: B:33:0x007c  */
        @Override // w1.g0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public HlsMediaSource c(w0 w0Var) {
            w0.b bVarA;
            w0.b bVarF;
            v vVarA;
            com.google.android.exoplayer2.util.a.e(w0Var.f4830b);
            b2.i dVar = this.f4370d;
            List list = w0Var.f4830b.f4871d.isEmpty() ? this.f4378l : w0Var.f4830b.f4871d;
            if (!list.isEmpty()) {
                dVar = new b2.d(dVar, list);
            }
            w0.e eVar = w0Var.f4830b;
            boolean z5 = eVar.f4875h == null && this.f4379m != null;
            boolean z6 = eVar.f4871d.isEmpty() && !list.isEmpty();
            if (!z5 || !z6) {
                if (!z5) {
                    if (z6) {
                        bVarA = w0Var.a();
                    }
                    w0 w0Var2 = w0Var;
                    g gVar = this.f4367a;
                    h hVar = this.f4369c;
                    w1.i iVar = this.f4372f;
                    vVarA = this.f4373g;
                    if (vVarA == null) {
                    }
                    c0 c0Var = this.f4374h;
                    return new HlsMediaSource(w0Var2, gVar, hVar, iVar, vVarA, c0Var, this.f4371e.a(this.f4367a, c0Var, dVar), this.f4375i, this.f4376j, this.f4377k);
                }
                bVarF = w0Var.a().f(this.f4379m);
                w0Var = bVarF.a();
                w0 w0Var22 = w0Var;
                g gVar2 = this.f4367a;
                h hVar2 = this.f4369c;
                w1.i iVar2 = this.f4372f;
                vVarA = this.f4373g;
                if (vVarA == null) {
                    vVarA = this.f4368b.a(w0Var22);
                }
                c0 c0Var2 = this.f4374h;
                return new HlsMediaSource(w0Var22, gVar2, hVar2, iVar2, vVarA, c0Var2, this.f4371e.a(this.f4367a, c0Var2, dVar), this.f4375i, this.f4376j, this.f4377k);
            }
            bVarA = w0Var.a().f(this.f4379m);
            bVarF = bVarA.e(list);
            w0Var = bVarF.a();
            w0 w0Var222 = w0Var;
            g gVar22 = this.f4367a;
            h hVar22 = this.f4369c;
            w1.i iVar22 = this.f4372f;
            vVarA = this.f4373g;
            if (vVarA == null) {
            }
            c0 c0Var22 = this.f4374h;
            return new HlsMediaSource(w0Var222, gVar22, hVar22, iVar22, vVarA, c0Var22, this.f4371e.a(this.f4367a, c0Var22, dVar), this.f4375i, this.f4376j, this.f4377k);
        }

        @Override // w1.g0
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public Factory b(v vVar) {
            this.f4373g = vVar;
            return this;
        }

        @Override // w1.g0
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Factory d(c0 c0Var) {
            if (c0Var == null) {
                c0Var = new q2.w();
            }
            this.f4374h = c0Var;
            return this;
        }

        @Override // w1.g0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Factory a(List list) {
            if (list == null) {
                list = Collections.emptyList();
            }
            this.f4378l = list;
            return this;
        }

        public Factory(l.a aVar) {
            this(new c(aVar));
        }
    }

    static {
        r0.a("goog.exo.hls");
    }

    private HlsMediaSource(w0 w0Var, g gVar, h hVar, w1.i iVar, v vVar, c0 c0Var, b2.j jVar, boolean z5, int i6, boolean z6) {
        this.f4357k = (w0.e) com.google.android.exoplayer2.util.a.e(w0Var.f4830b);
        this.f4356h = w0Var;
        this.f4358l = gVar;
        this.f4355g = hVar;
        this.f4359m = iVar;
        this.f4360n = vVar;
        this.f4361o = c0Var;
        this.f4365s = jVar;
        this.f4362p = z5;
        this.f4363q = i6;
        this.f4364r = z6;
    }

    @Override // w1.a
    protected void A(i0 i0Var) {
        this.f4366t = i0Var;
        this.f4360n.b();
        this.f4365s.l(this.f4357k.f4868a, v(null), this);
    }

    @Override // w1.a
    protected void C() {
        this.f4365s.stop();
        this.f4360n.a();
    }

    @Override // w1.v
    public w0 a() {
        return this.f4356h;
    }

    @Override // w1.v
    public void e() {
        this.f4365s.e();
    }

    @Override // b2.j.e
    public void h(b2.f fVar) {
        u0 u0Var;
        long j6;
        long jB = fVar.f3097m ? com.google.android.exoplayer2.p.b(fVar.f3090f) : -9223372036854775807L;
        int i6 = fVar.f3088d;
        long j7 = (i6 == 2 || i6 == 1) ? jB : -9223372036854775807L;
        long j8 = fVar.f3089e;
        i iVar = new i((b2.e) com.google.android.exoplayer2.util.a.e(this.f4365s.c()), fVar);
        if (this.f4365s.a()) {
            long j9 = fVar.f3090f - this.f4365s.j();
            long j10 = fVar.f3096l ? j9 + fVar.f3100p : -9223372036854775807L;
            List list = fVar.f3099o;
            if (j8 != -9223372036854775807L) {
                j6 = j8;
            } else if (list.isEmpty()) {
                j6 = 0;
            } else {
                int iMax = Math.max(0, list.size() - 3);
                long j11 = fVar.f3100p - (fVar.f3095k * 2);
                while (iMax > 0 && ((f.a) list.get(iMax)).f3106f > j11) {
                    iMax--;
                }
                j6 = ((f.a) list.get(iMax)).f3106f;
            }
            u0Var = new u0(j7, jB, -9223372036854775807L, j10, fVar.f3100p, j9, j6, true, !fVar.f3096l, true, iVar, this.f4356h);
        } else {
            long j12 = j8 == -9223372036854775807L ? 0L : j8;
            long j13 = fVar.f3100p;
            u0Var = new u0(j7, jB, -9223372036854775807L, j13, j13, 0L, j12, true, false, false, iVar, this.f4356h);
        }
        B(u0Var);
    }

    @Override // w1.v
    public void i(w1.t tVar) {
        ((l) tVar).B();
    }

    @Override // w1.v
    public w1.t o(v.a aVar, q2.b bVar, long j6) {
        e0.a aVarV = v(aVar);
        return new l(this.f4355g, this.f4365s, this.f4358l, this.f4366t, this.f4360n, t(aVar), this.f4361o, aVarV, bVar, this.f4359m, this.f4362p, this.f4363q, this.f4364r);
    }
}
