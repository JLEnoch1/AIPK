package com.google.android.exoplayer2;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import com.google.android.exoplayer2.b;
import com.google.android.exoplayer2.j1;
import com.google.android.exoplayer2.m;
import com.google.android.exoplayer2.w1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes.dex */
public class t1 extends n {
    private com.google.android.exoplayer2.decoder.h A;
    private com.google.android.exoplayer2.decoder.h B;
    private int C;
    private com.google.android.exoplayer2.audio.e D;
    private float E;
    private boolean F;
    private List G;
    private boolean H;
    private boolean I;
    private boolean J;
    private boolean K;
    private a1.a L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final n1[] f4570b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final y f4571c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f4572d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final CopyOnWriteArraySet f4573e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final CopyOnWriteArraySet f4574f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final CopyOnWriteArraySet f4575g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final CopyOnWriteArraySet f4576h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final CopyOnWriteArraySet f4577i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final CopyOnWriteArraySet f4578j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final CopyOnWriteArraySet f4579k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final y0.a f4580l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final com.google.android.exoplayer2.b f4581m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final m f4582n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final w1 f4583o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final z1 f4584p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final a2 f4585q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private s0 f4586r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private s0 f4587s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Surface f4588t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f4589u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f4590v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private SurfaceHolder f4591w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private TextureView f4592x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f4593y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f4594z;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f4595a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final r1 f4596b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private com.google.android.exoplayer2.util.c f4597c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private o2.m f4598d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private w1.g0 f4599e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private v0 f4600f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private q2.e f4601g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private y0.a f4602h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private Looper f4603i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private com.google.android.exoplayer2.audio.e f4604j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f4605k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f4606l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private boolean f4607m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private boolean f4608n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f4609o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private boolean f4610p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private s1 f4611q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private boolean f4612r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private boolean f4613s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private boolean f4614t;

        public b(Context context, r1 r1Var) {
            this(context, r1Var, new c1.g());
        }

        static /* synthetic */ com.google.android.exoplayer2.util.a0 b(b bVar) {
            bVar.getClass();
            return null;
        }

        public t1 u() {
            com.google.android.exoplayer2.util.a.g(!this.f4614t);
            this.f4614t = true;
            return new t1(this);
        }

        public b v(q2.e eVar) {
            com.google.android.exoplayer2.util.a.g(!this.f4614t);
            this.f4601g = eVar;
            return this;
        }

        public b w(v0 v0Var) {
            com.google.android.exoplayer2.util.a.g(!this.f4614t);
            this.f4600f = v0Var;
            return this;
        }

        public b(Context context, r1 r1Var, c1.o oVar) {
            this(context, r1Var, new o2.f(context), new w1.k(context, oVar), new q(), q2.q.l(context), new y0.a(com.google.android.exoplayer2.util.c.f4717a));
        }

        public b(Context context, r1 r1Var, o2.m mVar, w1.g0 g0Var, v0 v0Var, q2.e eVar, y0.a aVar) {
            this.f4595a = context;
            this.f4596b = r1Var;
            this.f4598d = mVar;
            this.f4599e = g0Var;
            this.f4600f = v0Var;
            this.f4601g = eVar;
            this.f4602h = aVar;
            this.f4603i = com.google.android.exoplayer2.util.s0.O();
            this.f4604j = com.google.android.exoplayer2.audio.e.f3479f;
            this.f4606l = 0;
            this.f4609o = 1;
            this.f4610p = true;
            this.f4611q = s1.f4227g;
            this.f4597c = com.google.android.exoplayer2.util.c.f4717a;
            this.f4613s = true;
        }
    }

    private final class c implements s2.u, com.google.android.exoplayer2.audio.q, e2.l, n1.f, SurfaceHolder.Callback, TextureView.SurfaceTextureListener, m.b, b.InterfaceC0037b, w1.b, j1.a {
        private c() {
        }

        @Override // s2.u
        public void A(com.google.android.exoplayer2.decoder.h hVar) {
            t1.this.A = hVar;
            Iterator it = t1.this.f4578j.iterator();
            while (it.hasNext()) {
                ((s2.u) it.next()).A(hVar);
            }
        }

        @Override // com.google.android.exoplayer2.audio.q
        public void B(long j6) {
            Iterator it = t1.this.f4579k.iterator();
            while (it.hasNext()) {
                ((com.google.android.exoplayer2.audio.q) it.next()).B(j6);
            }
        }

        @Override // com.google.android.exoplayer2.j1.a
        public /* synthetic */ void C(y1 y1Var, int i6) {
            i1.n(this, y1Var, i6);
        }

        @Override // com.google.android.exoplayer2.audio.q
        public void D(s0 s0Var) {
            t1.this.f4587s = s0Var;
            Iterator it = t1.this.f4579k.iterator();
            while (it.hasNext()) {
                ((com.google.android.exoplayer2.audio.q) it.next()).D(s0Var);
            }
        }

        @Override // com.google.android.exoplayer2.j1.a
        public void E(int i6) {
            t1.this.v0();
        }

        @Override // com.google.android.exoplayer2.j1.a
        public void F(boolean z5, int i6) {
            t1.this.v0();
        }

        @Override // s2.u
        public void G(Surface surface) {
            if (t1.this.f4588t == surface) {
                Iterator it = t1.this.f4573e.iterator();
                while (it.hasNext()) {
                    ((s2.l) it.next()).t();
                }
            }
            Iterator it2 = t1.this.f4578j.iterator();
            while (it2.hasNext()) {
                ((s2.u) it2.next()).G(surface);
            }
        }

        @Override // s2.u
        public void J(com.google.android.exoplayer2.decoder.h hVar) {
            Iterator it = t1.this.f4578j.iterator();
            while (it.hasNext()) {
                ((s2.u) it.next()).J(hVar);
            }
            t1.this.f4586r = null;
            t1.this.A = null;
        }

        @Override // com.google.android.exoplayer2.audio.q
        public void K(String str, long j6, long j7) {
            Iterator it = t1.this.f4579k.iterator();
            while (it.hasNext()) {
                ((com.google.android.exoplayer2.audio.q) it.next()).K(str, j6, j7);
            }
        }

        @Override // n1.f
        public void O(n1.a aVar) {
            Iterator it = t1.this.f4576h.iterator();
            while (it.hasNext()) {
                ((n1.f) it.next()).O(aVar);
            }
        }

        @Override // com.google.android.exoplayer2.j1.a
        public /* synthetic */ void P(boolean z5) {
            i1.a(this, z5);
        }

        @Override // com.google.android.exoplayer2.audio.q
        public void S(int i6, long j6, long j7) {
            Iterator it = t1.this.f4579k.iterator();
            while (it.hasNext()) {
                ((com.google.android.exoplayer2.audio.q) it.next()).S(i6, j6, j7);
            }
        }

        @Override // s2.u
        public void T(int i6, long j6) {
            Iterator it = t1.this.f4578j.iterator();
            while (it.hasNext()) {
                ((s2.u) it.next()).T(i6, j6);
            }
        }

        @Override // s2.u
        public void U(long j6, int i6) {
            Iterator it = t1.this.f4578j.iterator();
            while (it.hasNext()) {
                ((s2.u) it.next()).U(j6, i6);
            }
        }

        @Override // com.google.android.exoplayer2.j1.a
        public /* synthetic */ void V(boolean z5) {
            i1.c(this, z5);
        }

        @Override // com.google.android.exoplayer2.audio.q
        public void a(boolean z5) {
            if (t1.this.F == z5) {
                return;
            }
            t1.this.F = z5;
            t1.this.e0();
        }

        @Override // com.google.android.exoplayer2.audio.q
        public void b(int i6) {
            if (t1.this.C == i6) {
                return;
            }
            t1.this.C = i6;
            t1.this.d0();
        }

        @Override // s2.u
        public void c(int i6, int i7, int i8, float f6) {
            for (s2.l lVar : t1.this.f4573e) {
                if (!t1.this.f4578j.contains(lVar)) {
                    lVar.c(i6, i7, i8, f6);
                }
            }
            Iterator it = t1.this.f4578j.iterator();
            while (it.hasNext()) {
                ((s2.u) it.next()).c(i6, i7, i8, f6);
            }
        }

        @Override // com.google.android.exoplayer2.j1.a
        public /* synthetic */ void d(h1 h1Var) {
            i1.g(this, h1Var);
        }

        @Override // com.google.android.exoplayer2.j1.a
        public /* synthetic */ void e(int i6) {
            i1.i(this, i6);
        }

        @Override // com.google.android.exoplayer2.j1.a
        public /* synthetic */ void f(boolean z5, int i6) {
            i1.k(this, z5, i6);
        }

        @Override // com.google.android.exoplayer2.j1.a
        public /* synthetic */ void g(w1.y0 y0Var, o2.k kVar) {
            i1.p(this, y0Var, kVar);
        }

        @Override // com.google.android.exoplayer2.j1.a
        public /* synthetic */ void h(boolean z5) {
            i1.d(this, z5);
        }

        @Override // com.google.android.exoplayer2.j1.a
        public /* synthetic */ void i(int i6) {
            i1.l(this, i6);
        }

        @Override // com.google.android.exoplayer2.m.b
        public void j(int i6) {
            boolean Z = t1.this.Z();
            t1.this.u0(Z, i6, t1.a0(Z, i6));
        }

        @Override // com.google.android.exoplayer2.audio.q
        public void k(com.google.android.exoplayer2.decoder.h hVar) {
            Iterator it = t1.this.f4579k.iterator();
            while (it.hasNext()) {
                ((com.google.android.exoplayer2.audio.q) it.next()).k(hVar);
            }
            t1.this.f4587s = null;
            t1.this.B = null;
            t1.this.C = 0;
        }

        @Override // com.google.android.exoplayer2.w1.b
        public void l(int i6, boolean z5) {
            Iterator it = t1.this.f4577i.iterator();
            if (it.hasNext()) {
                android.support.v4.media.a.a(it.next());
                throw null;
            }
        }

        @Override // com.google.android.exoplayer2.audio.q
        public void m(com.google.android.exoplayer2.decoder.h hVar) {
            t1.this.B = hVar;
            Iterator it = t1.this.f4579k.iterator();
            while (it.hasNext()) {
                ((com.google.android.exoplayer2.audio.q) it.next()).m(hVar);
            }
        }

        @Override // e2.l
        public void n(List list) {
            t1.this.G = list;
            Iterator it = t1.this.f4575g.iterator();
            while (it.hasNext()) {
                ((e2.l) it.next()).n(list);
            }
        }

        @Override // s2.u
        public void o(String str, long j6, long j7) {
            Iterator it = t1.this.f4578j.iterator();
            while (it.hasNext()) {
                ((s2.u) it.next()).o(str, j6, j7);
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i6, int i7) {
            t1.this.s0(new Surface(surfaceTexture), true);
            t1.this.c0(i6, i7);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            t1.this.s0(null, true);
            t1.this.c0(0, 0);
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i6, int i7) {
            t1.this.c0(i6, i7);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }

        @Override // com.google.android.exoplayer2.j1.a
        public /* synthetic */ void p(y1 y1Var, Object obj, int i6) {
            i1.o(this, y1Var, obj, i6);
        }

        @Override // com.google.android.exoplayer2.w1.b
        public void q(int i6) {
            a1.a aVarW = t1.W(t1.this.f4583o);
            if (aVarW.equals(t1.this.L)) {
                return;
            }
            t1.this.L = aVarW;
            Iterator it = t1.this.f4577i.iterator();
            if (it.hasNext()) {
                android.support.v4.media.a.a(it.next());
                throw null;
            }
        }

        @Override // com.google.android.exoplayer2.j1.a
        public /* synthetic */ void r(t tVar) {
            i1.j(this, tVar);
        }

        @Override // com.google.android.exoplayer2.j1.a
        public void s(boolean z5) {
            t1.Q(t1.this);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i6, int i7, int i8) {
            t1.this.c0(i7, i8);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            t1.this.s0(surfaceHolder.getSurface(), false);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            t1.this.s0(null, false);
            t1.this.c0(0, 0);
        }

        @Override // com.google.android.exoplayer2.b.InterfaceC0037b
        public void t() {
            t1.this.u0(false, -1, 3);
        }

        @Override // com.google.android.exoplayer2.j1.a
        public /* synthetic */ void u() {
            i1.m(this);
        }

        @Override // com.google.android.exoplayer2.m.b
        public void v(float f6) {
            t1.this.m0();
        }

        @Override // com.google.android.exoplayer2.j1.a
        public /* synthetic */ void w(w0 w0Var, int i6) {
            i1.e(this, w0Var, i6);
        }

        @Override // s2.u
        public void y(s0 s0Var) {
            t1.this.f4586r = s0Var;
            Iterator it = t1.this.f4578j.iterator();
            while (it.hasNext()) {
                ((s2.u) it.next()).y(s0Var);
            }
        }
    }

    protected t1(b bVar) {
        y0.a aVar = bVar.f4602h;
        this.f4580l = aVar;
        b.b(bVar);
        this.D = bVar.f4604j;
        this.f4590v = bVar.f4609o;
        this.F = bVar.f4608n;
        c cVar = new c();
        this.f4572d = cVar;
        CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
        this.f4573e = copyOnWriteArraySet;
        CopyOnWriteArraySet copyOnWriteArraySet2 = new CopyOnWriteArraySet();
        this.f4574f = copyOnWriteArraySet2;
        this.f4575g = new CopyOnWriteArraySet();
        this.f4576h = new CopyOnWriteArraySet();
        this.f4577i = new CopyOnWriteArraySet();
        CopyOnWriteArraySet copyOnWriteArraySet3 = new CopyOnWriteArraySet();
        this.f4578j = copyOnWriteArraySet3;
        CopyOnWriteArraySet copyOnWriteArraySet4 = new CopyOnWriteArraySet();
        this.f4579k = copyOnWriteArraySet4;
        Handler handler = new Handler(bVar.f4603i);
        n1[] n1VarArrA = bVar.f4596b.a(handler, cVar, cVar, cVar, cVar);
        this.f4570b = n1VarArrA;
        this.E = 1.0f;
        this.C = 0;
        this.G = Collections.emptyList();
        y yVar = new y(n1VarArrA, bVar.f4598d, bVar.f4599e, bVar.f4600f, bVar.f4601g, aVar, bVar.f4610p, bVar.f4611q, bVar.f4612r, bVar.f4597c, bVar.f4603i);
        this.f4571c = yVar;
        yVar.u(cVar);
        copyOnWriteArraySet3.add(aVar);
        copyOnWriteArraySet.add(aVar);
        copyOnWriteArraySet4.add(aVar);
        copyOnWriteArraySet2.add(aVar);
        T(aVar);
        com.google.android.exoplayer2.b bVar2 = new com.google.android.exoplayer2.b(bVar.f4595a, handler, cVar);
        this.f4581m = bVar2;
        bVar2.b(bVar.f4607m);
        m mVar = new m(bVar.f4595a, handler, cVar);
        this.f4582n = mVar;
        mVar.m(bVar.f4605k ? this.D : null);
        w1 w1Var = new w1(bVar.f4595a, handler, cVar);
        this.f4583o = w1Var;
        w1Var.h(com.google.android.exoplayer2.util.s0.c0(this.D.f3482c));
        z1 z1Var = new z1(bVar.f4595a);
        this.f4584p = z1Var;
        z1Var.a(bVar.f4606l != 0);
        a2 a2Var = new a2(bVar.f4595a);
        this.f4585q = a2Var;
        a2Var.a(bVar.f4606l == 2);
        this.L = W(w1Var);
        if (!bVar.f4613s) {
            yVar.A();
        }
        l0(1, 3, this.D);
        l0(2, 4, Integer.valueOf(this.f4590v));
        l0(1, 101, Boolean.valueOf(this.F));
    }

    static /* synthetic */ com.google.android.exoplayer2.util.a0 Q(t1 t1Var) {
        t1Var.getClass();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static a1.a W(w1 w1Var) {
        return new a1.a(0, w1Var.d(), w1Var.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int a0(boolean z5, int i6) {
        return (!z5 || i6 == 1) ? 1 : 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c0(int i6, int i7) {
        if (i6 == this.f4593y && i7 == this.f4594z) {
            return;
        }
        this.f4593y = i6;
        this.f4594z = i7;
        Iterator it = this.f4573e.iterator();
        while (it.hasNext()) {
            ((s2.l) it.next()).M(i6, i7);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d0() {
        for (com.google.android.exoplayer2.audio.g gVar : this.f4574f) {
            if (!this.f4579k.contains(gVar)) {
                gVar.b(this.C);
            }
        }
        Iterator it = this.f4579k.iterator();
        while (it.hasNext()) {
            ((com.google.android.exoplayer2.audio.q) it.next()).b(this.C);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e0() {
        for (com.google.android.exoplayer2.audio.g gVar : this.f4574f) {
            if (!this.f4579k.contains(gVar)) {
                gVar.a(this.F);
            }
        }
        Iterator it = this.f4579k.iterator();
        while (it.hasNext()) {
            ((com.google.android.exoplayer2.audio.q) it.next()).a(this.F);
        }
    }

    private void j0() {
        TextureView textureView = this.f4592x;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != this.f4572d) {
                com.google.android.exoplayer2.util.n.h("SimpleExoPlayer", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.f4592x.setSurfaceTextureListener(null);
            }
            this.f4592x = null;
        }
        SurfaceHolder surfaceHolder = this.f4591w;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(this.f4572d);
            this.f4591w = null;
        }
    }

    private void l0(int i6, int i7, Object obj) {
        for (n1 n1Var : this.f4570b) {
            if (n1Var.i() == i6) {
                this.f4571c.y(n1Var).n(i7).m(obj).l();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m0() {
        l0(1, 2, Float.valueOf(this.E * this.f4582n.g()));
    }

    private void r0(s2.j jVar) {
        l0(2, 8, jVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s0(Surface surface, boolean z5) {
        ArrayList arrayList = new ArrayList();
        for (n1 n1Var : this.f4570b) {
            if (n1Var.i() == 2) {
                arrayList.add(this.f4571c.y(n1Var).n(1).m(surface).l());
            }
        }
        Surface surface2 = this.f4588t;
        if (surface2 != null && surface2 != surface) {
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((k1) it.next()).a();
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
            if (this.f4589u) {
                this.f4588t.release();
            }
        }
        this.f4588t = surface;
        this.f4589u = z5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u0(boolean z5, int i6, int i7) {
        int i8 = 0;
        boolean z6 = z5 && i6 != -1;
        if (z6 && i6 != 1) {
            i8 = 1;
        }
        this.f4571c.Z(z6, i8, i7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v0() {
        boolean Z;
        a2 a2Var;
        int iB0 = b0();
        if (iB0 == 1) {
            Z = false;
            this.f4584p.b(false);
            a2Var = this.f4585q;
        } else if (iB0 == 2 || iB0 == 3) {
            this.f4584p.b(Z());
            a2Var = this.f4585q;
            Z = Z();
        } else {
            if (iB0 != 4) {
                throw new IllegalStateException();
            }
            Z = false;
            this.f4584p.b(false);
            a2Var = this.f4585q;
        }
        a2Var.b(Z);
    }

    private void w0() {
        if (Looper.myLooper() != X()) {
            if (this.H) {
                throw new IllegalStateException("Player is accessed on the wrong thread. See https://exoplayer.dev/issues/player-accessed-on-wrong-thread");
            }
            com.google.android.exoplayer2.util.n.i("SimpleExoPlayer", "Player is accessed on the wrong thread. See https://exoplayer.dev/issues/player-accessed-on-wrong-thread", this.I ? null : new IllegalStateException());
            this.I = true;
        }
    }

    public void S(j1.a aVar) {
        com.google.android.exoplayer2.util.a.e(aVar);
        this.f4571c.u(aVar);
    }

    public void T(n1.f fVar) {
        com.google.android.exoplayer2.util.a.e(fVar);
        this.f4576h.add(fVar);
    }

    public void U(s2.l lVar) {
        com.google.android.exoplayer2.util.a.e(lVar);
        this.f4573e.add(lVar);
    }

    public void V() {
        w0();
        r0(null);
    }

    public Looper X() {
        return this.f4571c.B();
    }

    public long Y() {
        w0();
        return this.f4571c.D();
    }

    public boolean Z() {
        w0();
        return this.f4571c.F();
    }

    @Override // com.google.android.exoplayer2.j1
    public boolean a() {
        w0();
        return this.f4571c.a();
    }

    @Override // com.google.android.exoplayer2.j1
    public long b() {
        w0();
        return this.f4571c.b();
    }

    public int b0() {
        w0();
        return this.f4571c.G();
    }

    @Override // com.google.android.exoplayer2.j1
    public long c() {
        w0();
        return this.f4571c.c();
    }

    @Override // com.google.android.exoplayer2.j1
    public void d(int i6, long j6) {
        w0();
        this.f4580l.d0();
        this.f4571c.d(i6, j6);
    }

    @Override // com.google.android.exoplayer2.j1
    public int e() {
        w0();
        return this.f4571c.e();
    }

    @Override // com.google.android.exoplayer2.j1
    public int f() {
        w0();
        return this.f4571c.f();
    }

    public void f0() {
        w0();
        boolean Z = Z();
        int iP = this.f4582n.p(Z, 2);
        u0(Z, iP, a0(Z, iP));
        this.f4571c.R();
    }

    @Override // com.google.android.exoplayer2.j1
    public void g(List list, boolean z5) {
        w0();
        this.f4580l.e0();
        this.f4571c.g(list, z5);
    }

    public void g0(w1.v vVar) {
        h0(vVar, true, true);
    }

    @Override // com.google.android.exoplayer2.j1
    public int h() {
        w0();
        return this.f4571c.h();
    }

    public void h0(w1.v vVar, boolean z5, boolean z6) {
        w0();
        o0(Collections.singletonList(vVar), z5 ? 0 : -1, -9223372036854775807L);
        f0();
    }

    @Override // com.google.android.exoplayer2.j1
    public y1 i() {
        w0();
        return this.f4571c.i();
    }

    public void i0() {
        w0();
        this.f4581m.b(false);
        this.f4583o.g();
        this.f4584p.b(false);
        this.f4585q.b(false);
        this.f4582n.i();
        this.f4571c.S();
        j0();
        Surface surface = this.f4588t;
        if (surface != null) {
            if (this.f4589u) {
                surface.release();
            }
            this.f4588t = null;
        }
        if (this.J) {
            android.support.v4.media.a.a(com.google.android.exoplayer2.util.a.e(null));
            throw null;
        }
        this.G = Collections.emptyList();
        this.K = true;
    }

    @Override // com.google.android.exoplayer2.j1
    public int j() {
        w0();
        return this.f4571c.j();
    }

    @Override // com.google.android.exoplayer2.j1
    public long k() {
        w0();
        return this.f4571c.k();
    }

    public void k0() {
        w0();
        f0();
    }

    @Override // com.google.android.exoplayer2.n
    public void n(w0 w0Var) {
        w0();
        this.f4580l.e0();
        this.f4571c.n(w0Var);
    }

    public void n0(w1.v vVar) {
        w0();
        this.f4580l.e0();
        this.f4571c.U(vVar);
    }

    @Override // com.google.android.exoplayer2.n
    public void o(List list) {
        w0();
        this.f4580l.e0();
        this.f4571c.o(list);
    }

    public void o0(List list, int i6, long j6) {
        w0();
        this.f4580l.e0();
        this.f4571c.W(list, i6, j6);
    }

    public void p0(boolean z5) {
        w0();
        int iP = this.f4582n.p(z5, b0());
        u0(z5, iP, a0(z5, iP));
    }

    public void q0(h1 h1Var) {
        w0();
        this.f4571c.a0(h1Var);
    }

    public void t0(TextureView textureView) {
        w0();
        j0();
        if (textureView != null) {
            V();
        }
        this.f4592x = textureView;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != null) {
                com.google.android.exoplayer2.util.n.h("SimpleExoPlayer", "Replacing existing SurfaceTextureListener.");
            }
            textureView.setSurfaceTextureListener(this.f4572d);
            SurfaceTexture surfaceTexture = textureView.isAvailable() ? textureView.getSurfaceTexture() : null;
            if (surfaceTexture != null) {
                s0(new Surface(surfaceTexture), true);
                c0(textureView.getWidth(), textureView.getHeight());
                return;
            }
        }
        s0(null, true);
        c0(0, 0);
    }
}
