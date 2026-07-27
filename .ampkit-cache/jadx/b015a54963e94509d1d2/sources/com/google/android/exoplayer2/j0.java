package com.google.android.exoplayer2;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.media.AudioTrack;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.b;
import com.google.android.exoplayer2.d;
import com.google.android.exoplayer2.e2;
import com.google.android.exoplayer2.h2;
import com.google.android.exoplayer2.k;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.o;
import com.google.android.exoplayer2.t1;
import com.google.android.exoplayer2.u0;
import com.google.android.exoplayer2.util.PriorityTaskManager;
import com.google.android.exoplayer2.video.spherical.SphericalGLSurfaceView;
import com.google.android.exoplayer2.y1;
import com.google.android.exoplayer2.z1;
import com.google.common.collect.ImmutableList;
import com.netease.nimlib.sdk.SDKOptions;
import defpackage.b6;
import defpackage.bs0;
import defpackage.c74;
import defpackage.d20;
import defpackage.d74;
import defpackage.ea0;
import defpackage.et;
import defpackage.ga2;
import defpackage.gl3;
import defpackage.gy0;
import defpackage.h60;
import defpackage.j52;
import defpackage.j74;
import defpackage.km3;
import defpackage.kv1;
import defpackage.kz3;
import defpackage.l60;
import defpackage.lz3;
import defpackage.mf;
import defpackage.p54;
import defpackage.pr0;
import defpackage.pv3;
import defpackage.px;
import defpackage.qx2;
import defpackage.rc1;
import defpackage.rh;
import defpackage.td3;
import defpackage.u74;
import defpackage.w74;
import defpackage.xj;
import defpackage.y53;
import defpackage.y90;
import defpackage.yy1;
import defpackage.z5;
import defpackage.zr0;
import defpackage.zy3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes3.dex */
final class j0 extends com.google.android.exoplayer2.e implements k {
    private final com.google.android.exoplayer2.d A;
    private final e2 B;
    private final j2 C;
    private final k2 D;
    private final long E;
    private int F;
    private boolean G;
    private int H;
    private int I;
    private boolean J;
    private int K;
    private td3 L;
    private gl3 M;
    private boolean N;
    private y1.b O;
    private a1 P;
    private a1 Q;

    @Nullable
    private v0 R;

    @Nullable
    private v0 S;

    @Nullable
    private AudioTrack T;

    @Nullable
    private Object U;

    @Nullable
    private Surface V;

    @Nullable
    private SurfaceHolder W;

    @Nullable
    private SphericalGLSurfaceView X;
    private boolean Y;

    @Nullable
    private TextureView Z;
    private int a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final lz3 f9479b;
    private int b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final y1.b f9480c;
    private km3 c0;
    private final d20 d;

    @Nullable
    private y90 d0;
    private final Context e;

    @Nullable
    private y90 e0;
    private final y1 f;
    private int f0;
    private final c2[] g;
    private com.google.android.exoplayer2.audio.a g0;
    private final kz3 h;
    private float h0;
    private final rc1 i;
    private boolean i0;
    private final u0.f j;
    private l60 j0;
    private final u0 k;
    private boolean k0;
    private final kv1<y1.d> l;
    private boolean l0;
    private final CopyOnWriteArraySet<k.a> m;

    @Nullable
    private PriorityTaskManager m0;
    private final h2.b n;
    private boolean n0;
    private final List<e> o;
    private boolean o0;
    private final boolean p;
    private j p0;
    private final o.a q;
    private w74 q0;
    private final z5 r;
    private a1 r0;
    private final Looper s;
    private w1 s0;
    private final xj t;
    private int t0;
    private final long u;
    private int u0;
    private final long v;
    private long v0;
    private final px w;
    private final c x;
    private final d y;
    private final com.google.android.exoplayer2.b z;

    @RequiresApi(31)
    private static final class b {
        @DoNotInline
        public static qx2 a(Context context, j0 j0Var, boolean z) {
            j52 j52VarA0 = j52.A0(context);
            if (j52VarA0 == null) {
                yy1.i("ExoPlayerImpl", "MediaMetricsService unavailable.");
                return new qx2(LogSessionId.LOG_SESSION_ID_NONE);
            }
            if (z) {
                j0Var.e1(j52VarA0);
            }
            return new qx2(j52VarA0.H0());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class c implements u74, com.google.android.exoplayer2.audio.b, pv3, ga2, SurfaceHolder.Callback, TextureView.SurfaceTextureListener, SphericalGLSurfaceView.b, d.b, b.InterfaceC0424b, e2.b, k.a {
        private c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void N(y1.d dVar) {
            dVar.onMediaMetadataChanged(j0.this.P);
        }

        @Override // com.google.android.exoplayer2.d.b
        public void A(float f) {
            j0.this.h2();
        }

        @Override // com.google.android.exoplayer2.d.b
        public void B(int i) {
            boolean z = j0.this.z();
            j0.this.s2(z, i, j0.u1(z, i));
        }

        @Override // com.google.android.exoplayer2.audio.b
        public /* synthetic */ void C(v0 v0Var) {
            rh.a(this, v0Var);
        }

        @Override // com.google.android.exoplayer2.audio.b
        public void a(Exception exc) {
            j0.this.r.a(exc);
        }

        @Override // defpackage.u74
        public void b(String str) {
            j0.this.r.b(str);
        }

        @Override // defpackage.u74
        public void c(String str, long j, long j2) {
            j0.this.r.c(str, j, j2);
        }

        @Override // com.google.android.exoplayer2.audio.b
        public void d(String str) {
            j0.this.r.d(str);
        }

        @Override // com.google.android.exoplayer2.audio.b
        public void e(String str, long j, long j2) {
            j0.this.r.e(str, j, j2);
        }

        @Override // com.google.android.exoplayer2.audio.b
        public void f(v0 v0Var, @Nullable ea0 ea0Var) {
            j0.this.S = v0Var;
            j0.this.r.f(v0Var, ea0Var);
        }

        @Override // com.google.android.exoplayer2.audio.b
        public void g(long j) {
            j0.this.r.g(j);
        }

        @Override // defpackage.u74
        public void h(Exception exc) {
            j0.this.r.h(exc);
        }

        @Override // defpackage.u74
        public void i(y90 y90Var) {
            j0.this.r.i(y90Var);
            j0.this.R = null;
            j0.this.d0 = null;
        }

        @Override // defpackage.u74
        public void j(y90 y90Var) {
            j0.this.d0 = y90Var;
            j0.this.r.j(y90Var);
        }

        @Override // com.google.android.exoplayer2.audio.b
        public void k(y90 y90Var) {
            j0.this.r.k(y90Var);
            j0.this.S = null;
            j0.this.e0 = null;
        }

        @Override // defpackage.u74
        public void l(int i, long j) {
            j0.this.r.l(i, j);
        }

        @Override // defpackage.u74
        public void m(Object obj, long j) {
            j0.this.r.m(obj, j);
            if (j0.this.U == obj) {
                j0.this.l.l(26, new kv1.a() { // from class: yr0
                    @Override // kv1.a
                    public final void invoke(Object obj2) {
                        ((y1.d) obj2).onRenderedFirstFrame();
                    }
                });
            }
        }

        @Override // defpackage.u74
        public void n(v0 v0Var, @Nullable ea0 ea0Var) {
            j0.this.R = v0Var;
            j0.this.r.n(v0Var, ea0Var);
        }

        @Override // com.google.android.exoplayer2.audio.b
        public void o(Exception exc) {
            j0.this.r.o(exc);
        }

        @Override // defpackage.pv3
        public void onCues(final List<h60> list) {
            j0.this.l.l(27, new kv1.a() { // from class: com.google.android.exoplayer2.m0
                @Override // kv1.a
                public final void invoke(Object obj) {
                    ((y1.d) obj).onCues((List<h60>) list);
                }
            });
        }

        @Override // defpackage.ga2
        public void onMetadata(final Metadata metadata) {
            j0 j0Var = j0.this;
            j0Var.r0 = j0Var.r0.b().K(metadata).H();
            a1 a1VarI1 = j0.this.i1();
            if (!a1VarI1.equals(j0.this.P)) {
                j0.this.P = a1VarI1;
                j0.this.l.i(14, new kv1.a() { // from class: com.google.android.exoplayer2.k0
                    @Override // kv1.a
                    public final void invoke(Object obj) {
                        this.f9495a.N((y1.d) obj);
                    }
                });
            }
            j0.this.l.i(28, new kv1.a() { // from class: com.google.android.exoplayer2.l0
                @Override // kv1.a
                public final void invoke(Object obj) {
                    ((y1.d) obj).onMetadata(metadata);
                }
            });
            j0.this.l.f();
        }

        @Override // com.google.android.exoplayer2.audio.b
        public void onSkipSilenceEnabledChanged(final boolean z) {
            if (j0.this.i0 == z) {
                return;
            }
            j0.this.i0 = z;
            j0.this.l.l(23, new kv1.a() { // from class: com.google.android.exoplayer2.r0
                @Override // kv1.a
                public final void invoke(Object obj) {
                    ((y1.d) obj).onSkipSilenceEnabledChanged(z);
                }
            });
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
            j0.this.m2(surfaceTexture);
            j0.this.b2(i, i2);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            j0.this.n2(null);
            j0.this.b2(0, 0);
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
            j0.this.b2(i, i2);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }

        @Override // defpackage.u74
        public void onVideoSizeChanged(final w74 w74Var) {
            j0.this.q0 = w74Var;
            j0.this.l.l(25, new kv1.a() { // from class: com.google.android.exoplayer2.q0
                @Override // kv1.a
                public final void invoke(Object obj) {
                    ((y1.d) obj).onVideoSizeChanged(w74Var);
                }
            });
        }

        @Override // com.google.android.exoplayer2.audio.b
        public void p(int i, long j, long j2) {
            j0.this.r.p(i, j, j2);
        }

        @Override // com.google.android.exoplayer2.audio.b
        public void q(y90 y90Var) {
            j0.this.e0 = y90Var;
            j0.this.r.q(y90Var);
        }

        @Override // defpackage.u74
        public void r(long j, int i) {
            j0.this.r.r(j, i);
        }

        @Override // com.google.android.exoplayer2.e2.b
        public void s(int i) {
            final j jVarL1 = j0.l1(j0.this.B);
            if (jVarL1.equals(j0.this.p0)) {
                return;
            }
            j0.this.p0 = jVarL1;
            j0.this.l.l(29, new kv1.a() { // from class: com.google.android.exoplayer2.n0
                @Override // kv1.a
                public final void invoke(Object obj) {
                    ((y1.d) obj).onDeviceInfoChanged(jVarL1);
                }
            });
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
            j0.this.b2(i2, i3);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            if (j0.this.Y) {
                j0.this.n2(surfaceHolder.getSurface());
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            if (j0.this.Y) {
                j0.this.n2(null);
            }
            j0.this.b2(0, 0);
        }

        @Override // com.google.android.exoplayer2.b.InterfaceC0424b
        public void t() {
            j0.this.s2(false, -1, 3);
        }

        @Override // com.google.android.exoplayer2.video.spherical.SphericalGLSurfaceView.b
        public void u(Surface surface) {
            j0.this.n2(null);
        }

        @Override // com.google.android.exoplayer2.video.spherical.SphericalGLSurfaceView.b
        public void v(Surface surface) {
            j0.this.n2(surface);
        }

        @Override // com.google.android.exoplayer2.e2.b
        public void w(final int i, final boolean z) {
            j0.this.l.l(30, new kv1.a() { // from class: com.google.android.exoplayer2.o0
                @Override // kv1.a
                public final void invoke(Object obj) {
                    ((y1.d) obj).onDeviceVolumeChanged(i, z);
                }
            });
        }

        @Override // defpackage.u74
        public /* synthetic */ void x(v0 v0Var) {
            j74.a(this, v0Var);
        }

        @Override // com.google.android.exoplayer2.k.a
        public /* synthetic */ void y(boolean z) {
            pr0.a(this, z);
        }

        @Override // com.google.android.exoplayer2.k.a
        public void z(boolean z) {
            j0.this.v2();
        }

        @Override // defpackage.pv3
        public void onCues(final l60 l60Var) {
            j0.this.j0 = l60Var;
            j0.this.l.l(27, new kv1.a() { // from class: com.google.android.exoplayer2.p0
                @Override // kv1.a
                public final void invoke(Object obj) {
                    ((y1.d) obj).onCues(l60Var);
                }
            });
        }
    }

    private static final class d implements d74, et, z1.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        private d74 f9482a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        private et f9483b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        private d74 f9484c;

        @Nullable
        private et d;

        private d() {
        }

        @Override // defpackage.d74
        public void a(long j, long j2, v0 v0Var, @Nullable MediaFormat mediaFormat) {
            d74 d74Var = this.f9484c;
            if (d74Var != null) {
                d74Var.a(j, j2, v0Var, mediaFormat);
            }
            d74 d74Var2 = this.f9482a;
            if (d74Var2 != null) {
                d74Var2.a(j, j2, v0Var, mediaFormat);
            }
        }

        @Override // defpackage.et
        public void b(long j, float[] fArr) {
            et etVar = this.d;
            if (etVar != null) {
                etVar.b(j, fArr);
            }
            et etVar2 = this.f9483b;
            if (etVar2 != null) {
                etVar2.b(j, fArr);
            }
        }

        @Override // defpackage.et
        public void d() {
            et etVar = this.d;
            if (etVar != null) {
                etVar.d();
            }
            et etVar2 = this.f9483b;
            if (etVar2 != null) {
                etVar2.d();
            }
        }

        @Override // com.google.android.exoplayer2.z1.b
        public void j(int i, @Nullable Object obj) {
            if (i == 7) {
                this.f9482a = (d74) obj;
                return;
            }
            if (i == 8) {
                this.f9483b = (et) obj;
                return;
            }
            if (i != 10000) {
                return;
            }
            SphericalGLSurfaceView sphericalGLSurfaceView = (SphericalGLSurfaceView) obj;
            if (sphericalGLSurfaceView == null) {
                this.f9484c = null;
                this.d = null;
            } else {
                this.f9484c = sphericalGLSurfaceView.getVideoFrameMetadataListener();
                this.d = sphericalGLSurfaceView.getCameraMotionListener();
            }
        }
    }

    private static final class e implements f1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f9485a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private h2 f9486b;

        public e(Object obj, h2 h2Var) {
            this.f9485a = obj;
            this.f9486b = h2Var;
        }

        @Override // com.google.android.exoplayer2.f1
        public h2 a() {
            return this.f9486b;
        }

        @Override // com.google.android.exoplayer2.f1
        public Object getUid() {
            return this.f9485a;
        }
    }

    static {
        zr0.a("goog.exo.exoplayer");
    }

    @SuppressLint({"HandlerLeak"})
    public j0(k.b bVar, @Nullable y1 y1Var) {
        d20 d20Var = new d20();
        this.d = d20Var;
        try {
            yy1.f("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [ExoPlayerLib/2.18.5] [" + p54.e + "]");
            Context applicationContext = bVar.f9492a.getApplicationContext();
            this.e = applicationContext;
            z5 z5VarApply = bVar.i.apply(bVar.f9493b);
            this.r = z5VarApply;
            this.m0 = bVar.k;
            this.g0 = bVar.l;
            this.a0 = bVar.q;
            this.b0 = bVar.r;
            this.i0 = bVar.p;
            this.E = bVar.y;
            c cVar = new c();
            this.x = cVar;
            d dVar = new d();
            this.y = dVar;
            Handler handler = new Handler(bVar.j);
            c2[] c2VarArrA = bVar.d.get().a(handler, cVar, cVar, cVar, cVar);
            this.g = c2VarArrA;
            mf.g(c2VarArrA.length > 0);
            kz3 kz3Var = bVar.f.get();
            this.h = kz3Var;
            this.q = bVar.e.get();
            xj xjVar = bVar.h.get();
            this.t = xjVar;
            this.p = bVar.s;
            this.L = bVar.t;
            this.u = bVar.u;
            this.v = bVar.v;
            this.N = bVar.z;
            Looper looper = bVar.j;
            this.s = looper;
            px pxVar = bVar.f9493b;
            this.w = pxVar;
            y1 y1Var2 = y1Var == null ? this : y1Var;
            this.f = y1Var2;
            this.l = new kv1<>(looper, pxVar, new kv1.b() { // from class: com.google.android.exoplayer2.w
                @Override // kv1.b
                public final void a(Object obj, gy0 gy0Var) {
                    this.f10247a.D1((y1.d) obj, gy0Var);
                }
            });
            this.m = new CopyOnWriteArraySet<>();
            this.o = new ArrayList();
            this.M = new gl3.a(0);
            lz3 lz3Var = new lz3(new y53[c2VarArrA.length], new bs0[c2VarArrA.length], i2.f9470b, null);
            this.f9479b = lz3Var;
            this.n = new h2.b();
            y1.b bVarE = new y1.b.a().c(1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 22, 23, 24, 25, 26, 27, 28).d(29, kz3Var.d()).e();
            this.f9480c = bVarE;
            this.O = new y1.b.a().b(bVarE).a(4).a(10).e();
            this.i = pxVar.b(looper, null);
            u0.f fVar = new u0.f() { // from class: com.google.android.exoplayer2.b0
                @Override // com.google.android.exoplayer2.u0.f
                public final void a(u0.e eVar) {
                    this.f9338a.F1(eVar);
                }
            };
            this.j = fVar;
            this.s0 = w1.j(lz3Var);
            z5VarApply.v(y1Var2, looper);
            int i = p54.f25124a;
            u0 u0Var = new u0(c2VarArrA, kz3Var, lz3Var, bVar.g.get(), xjVar, this.F, this.G, z5VarApply, this.L, bVar.w, bVar.x, this.N, looper, pxVar, fVar, i < 31 ? new qx2() : b.a(applicationContext, this, bVar.A), bVar.B);
            this.k = u0Var;
            this.h0 = 1.0f;
            this.F = 0;
            a1 a1Var = a1.I;
            this.P = a1Var;
            this.Q = a1Var;
            this.r0 = a1Var;
            this.t0 = -1;
            if (i < 21) {
                this.f0 = A1(0);
            } else {
                this.f0 = p54.F(applicationContext);
            }
            this.j0 = l60.f23823c;
            this.k0 = true;
            I(z5VarApply);
            xjVar.h(new Handler(looper), z5VarApply);
            f1(cVar);
            long j = bVar.f9494c;
            if (j > 0) {
                u0Var.u(j);
            }
            com.google.android.exoplayer2.b bVar2 = new com.google.android.exoplayer2.b(bVar.f9492a, handler, cVar);
            this.z = bVar2;
            bVar2.b(bVar.o);
            com.google.android.exoplayer2.d dVar2 = new com.google.android.exoplayer2.d(bVar.f9492a, handler, cVar);
            this.A = dVar2;
            dVar2.m(bVar.m ? this.g0 : null);
            e2 e2Var = new e2(bVar.f9492a, handler, cVar);
            this.B = e2Var;
            e2Var.h(p54.g0(this.g0.f9303c));
            j2 j2Var = new j2(bVar.f9492a);
            this.C = j2Var;
            j2Var.a(bVar.n != 0);
            k2 k2Var = new k2(bVar.f9492a);
            this.D = k2Var;
            k2Var.a(bVar.n == 2);
            this.p0 = l1(e2Var);
            this.q0 = w74.e;
            this.c0 = km3.f23406c;
            kz3Var.h(this.g0);
            g2(1, 10, Integer.valueOf(this.f0));
            g2(2, 10, Integer.valueOf(this.f0));
            g2(1, 3, this.g0);
            g2(2, 4, Integer.valueOf(this.a0));
            g2(2, 5, Integer.valueOf(this.b0));
            g2(1, 9, Boolean.valueOf(this.i0));
            g2(2, 7, dVar);
            g2(6, 8, dVar);
            d20Var.e();
        } catch (Throwable th) {
            this.d.e();
            throw th;
        }
    }

    private int A1(int i) {
        AudioTrack audioTrack = this.T;
        if (audioTrack != null && audioTrack.getAudioSessionId() != i) {
            this.T.release();
            this.T = null;
        }
        if (this.T == null) {
            this.T = new AudioTrack(3, 4000, 4, 2, 2, 0, i);
        }
        return this.T.getAudioSessionId();
    }

    private static boolean B1(w1 w1Var) {
        return w1Var.e == 3 && w1Var.l && w1Var.m == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D1(y1.d dVar, gy0 gy0Var) {
        dVar.onEvents(this.f, new y1.c(gy0Var));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F1(final u0.e eVar) {
        this.i.i(new Runnable() { // from class: com.google.android.exoplayer2.z
            @Override // java.lang.Runnable
            public final void run() {
                this.f10269a.E1(eVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void G1(y1.d dVar) {
        dVar.onPlayerError(ExoPlaybackException.createForUnexpected(new ExoTimeoutException(1), 1003));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K1(y1.d dVar) {
        dVar.onAvailableCommandsChanged(this.O);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void L1(w1 w1Var, int i, y1.d dVar) {
        dVar.onTimelineChanged(w1Var.f10251a, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void M1(int i, y1.e eVar, y1.e eVar2, y1.d dVar) {
        dVar.onPositionDiscontinuity(i);
        dVar.onPositionDiscontinuity(eVar, eVar2, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void O1(w1 w1Var, y1.d dVar) {
        dVar.onPlayerErrorChanged(w1Var.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void P1(w1 w1Var, y1.d dVar) {
        dVar.onPlayerError(w1Var.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void Q1(w1 w1Var, y1.d dVar) {
        dVar.onTracksChanged(w1Var.i.d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void S1(w1 w1Var, y1.d dVar) {
        dVar.onLoadingChanged(w1Var.g);
        dVar.onIsLoadingChanged(w1Var.g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void T1(w1 w1Var, y1.d dVar) {
        dVar.onPlayerStateChanged(w1Var.l, w1Var.e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void U1(w1 w1Var, y1.d dVar) {
        dVar.onPlaybackStateChanged(w1Var.e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void V1(w1 w1Var, int i, y1.d dVar) {
        dVar.onPlayWhenReadyChanged(w1Var.l, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void W1(w1 w1Var, y1.d dVar) {
        dVar.onPlaybackSuppressionReasonChanged(w1Var.m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void X1(w1 w1Var, y1.d dVar) {
        dVar.onIsPlayingChanged(B1(w1Var));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void Y1(w1 w1Var, y1.d dVar) {
        dVar.onPlaybackParametersChanged(w1Var.n);
    }

    private w1 Z1(w1 w1Var, h2 h2Var, @Nullable Pair<Object, Long> pair) {
        mf.a(h2Var.u() || pair != null);
        h2 h2Var2 = w1Var.f10251a;
        w1 w1VarI = w1Var.i(h2Var);
        if (h2Var.u()) {
            o.b bVarK = w1.k();
            long jE0 = p54.E0(this.v0);
            w1 w1VarB = w1VarI.c(bVarK, jE0, jE0, jE0, 0L, zy3.d, this.f9479b, ImmutableList.of()).b(bVarK);
            w1VarB.p = w1VarB.r;
            return w1VarB;
        }
        Object obj = w1VarI.f10252b.f23244a;
        boolean z = !obj.equals(((Pair) p54.j(pair)).first);
        o.b bVar = z ? new o.b(pair.first) : w1VarI.f10252b;
        long jLongValue = ((Long) pair.second).longValue();
        long jE02 = p54.E0(H());
        if (!h2Var2.u()) {
            jE02 -= h2Var2.l(obj, this.n).q();
        }
        if (z || jLongValue < jE02) {
            mf.g(!bVar.b());
            w1 w1VarB2 = w1VarI.c(bVar, jLongValue, jLongValue, jLongValue, 0L, z ? zy3.d : w1VarI.h, z ? this.f9479b : w1VarI.i, z ? ImmutableList.of() : w1VarI.j).b(bVar);
            w1VarB2.p = jLongValue;
            return w1VarB2;
        }
        if (jLongValue == jE02) {
            int iF = h2Var.f(w1VarI.k.f23244a);
            if (iF == -1 || h2Var.j(iF, this.n).f9460c != h2Var.l(bVar.f23244a, this.n).f9460c) {
                h2Var.l(bVar.f23244a, this.n);
                long jE = bVar.b() ? this.n.e(bVar.f23245b, bVar.f23246c) : this.n.d;
                w1VarI = w1VarI.c(bVar, w1VarI.r, w1VarI.r, w1VarI.d, jE - w1VarI.r, w1VarI.h, w1VarI.i, w1VarI.j).b(bVar);
                w1VarI.p = jE;
            }
        } else {
            mf.g(!bVar.b());
            long jMax = Math.max(0L, w1VarI.q - (jLongValue - jE02));
            long j = w1VarI.p;
            if (w1VarI.k.equals(w1VarI.f10252b)) {
                j = jLongValue + jMax;
            }
            w1VarI = w1VarI.c(bVar, jLongValue, jLongValue, jLongValue, jMax, w1VarI.h, w1VarI.i, w1VarI.j);
            w1VarI.p = j;
        }
        return w1VarI;
    }

    @Nullable
    private Pair<Object, Long> a2(h2 h2Var, int i, long j) {
        if (h2Var.u()) {
            this.t0 = i;
            if (j == -9223372036854775807L) {
                j = 0;
            }
            this.v0 = j;
            this.u0 = 0;
            return null;
        }
        if (i == -1 || i >= h2Var.t()) {
            i = h2Var.e(this.G);
            j = h2Var.r(i, this.f9416a).d();
        }
        return h2Var.n(this.f9416a, this.n, i, p54.E0(j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b2(final int i, final int i2) {
        if (i == this.c0.b() && i2 == this.c0.a()) {
            return;
        }
        this.c0 = new km3(i, i2);
        this.l.l(24, new kv1.a() { // from class: com.google.android.exoplayer2.l
            @Override // kv1.a
            public final void invoke(Object obj) {
                ((y1.d) obj).onSurfaceSizeChanged(i, i2);
            }
        });
    }

    private long c2(h2 h2Var, o.b bVar, long j) {
        h2Var.l(bVar.f23244a, this.n);
        return j + this.n.q();
    }

    private w1 d2(int i, int i2) {
        int currentMediaItemIndex = getCurrentMediaItemIndex();
        h2 h2VarS = s();
        int size = this.o.size();
        this.H++;
        e2(i, i2);
        h2 h2VarM1 = m1();
        w1 w1VarZ1 = Z1(this.s0, h2VarM1, t1(h2VarS, h2VarM1));
        int i3 = w1VarZ1.e;
        if (i3 != 1 && i3 != 4 && i < i2 && i2 == size && currentMediaItemIndex >= w1VarZ1.f10251a.t()) {
            w1VarZ1 = w1VarZ1.g(4);
        }
        this.k.n0(i, i2, this.M);
        return w1VarZ1;
    }

    private void e2(int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            this.o.remove(i3);
        }
        this.M = this.M.a(i, i2);
    }

    private void f2() {
        if (this.X != null) {
            o1(this.y).m(10000).l(null).k();
            this.X.i(this.x);
            this.X = null;
        }
        TextureView textureView = this.Z;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != this.x) {
                yy1.i("ExoPlayerImpl", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.Z.setSurfaceTextureListener(null);
            }
            this.Z = null;
        }
        SurfaceHolder surfaceHolder = this.W;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(this.x);
            this.W = null;
        }
    }

    private List<t1.c> g1(int i, List<com.google.android.exoplayer2.source.o> list) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            t1.c cVar = new t1.c(list.get(i2), this.p);
            arrayList.add(cVar);
            this.o.add(i2 + i, new e(cVar.f10046b, cVar.f10045a.Y()));
        }
        this.M = this.M.g(i, arrayList.size());
        return arrayList;
    }

    private void g2(int i, int i2, @Nullable Object obj) {
        for (c2 c2Var : this.g) {
            if (c2Var.f() == i) {
                o1(c2Var).m(i2).l(obj).k();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h2() {
        g2(1, 2, Float.valueOf(this.h0 * this.A.g()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public a1 i1() {
        h2 h2VarS = s();
        if (h2VarS.u()) {
            return this.r0;
        }
        return this.r0.b().J(h2VarS.r(getCurrentMediaItemIndex(), this.f9416a).f9463c.e).H();
    }

    private void k2(List<com.google.android.exoplayer2.source.o> list, int i, long j, boolean z) {
        int iE;
        long j2;
        int iS1 = s1();
        long currentPosition = getCurrentPosition();
        this.H++;
        if (!this.o.isEmpty()) {
            e2(0, this.o.size());
        }
        List<t1.c> listG1 = g1(0, list);
        h2 h2VarM1 = m1();
        if (!h2VarM1.u() && i >= h2VarM1.t()) {
            throw new IllegalSeekPositionException(h2VarM1, i, j);
        }
        if (z) {
            j2 = -9223372036854775807L;
            iE = h2VarM1.e(this.G);
        } else if (i == -1) {
            iE = iS1;
            j2 = currentPosition;
        } else {
            iE = i;
            j2 = j;
        }
        w1 w1VarZ1 = Z1(this.s0, h2VarM1, a2(h2VarM1, iE, j2));
        int i2 = w1VarZ1.e;
        if (iE != -1 && i2 != 1) {
            i2 = (h2VarM1.u() || iE >= h2VarM1.t()) ? 4 : 2;
        }
        w1 w1VarG = w1VarZ1.g(i2);
        this.k.N0(listG1, iE, p54.E0(j2), this.M);
        t2(w1VarG, 0, 1, false, (this.s0.f10252b.f23244a.equals(w1VarG.f10252b.f23244a) || this.s0.f10251a.u()) ? false : true, 4, r1(w1VarG), -1, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static j l1(e2 e2Var) {
        return new j(0, e2Var.d(), e2Var.c());
    }

    private void l2(SurfaceHolder surfaceHolder) {
        this.Y = false;
        this.W = surfaceHolder;
        surfaceHolder.addCallback(this.x);
        Surface surface = this.W.getSurface();
        if (surface == null || !surface.isValid()) {
            b2(0, 0);
        } else {
            Rect surfaceFrame = this.W.getSurfaceFrame();
            b2(surfaceFrame.width(), surfaceFrame.height());
        }
    }

    private h2 m1() {
        return new a2(this.o, this.M);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m2(SurfaceTexture surfaceTexture) {
        Surface surface = new Surface(surfaceTexture);
        n2(surface);
        this.V = surface;
    }

    private List<com.google.android.exoplayer2.source.o> n1(List<z0> list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            arrayList.add(this.q.a(list.get(i)));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n2(@Nullable Object obj) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        c2[] c2VarArr = this.g;
        int length = c2VarArr.length;
        int i = 0;
        while (true) {
            z = true;
            if (i >= length) {
                break;
            }
            c2 c2Var = c2VarArr[i];
            if (c2Var.f() == 2) {
                arrayList.add(o1(c2Var).m(1).l(obj).k());
            }
            i++;
        }
        Object obj2 = this.U;
        if (obj2 == null || obj2 == obj) {
            z = false;
        } else {
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((z1) it.next()).a(this.E);
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (TimeoutException unused2) {
            }
            z = false;
            Object obj3 = this.U;
            Surface surface = this.V;
            if (obj3 == surface) {
                surface.release();
                this.V = null;
            }
        }
        this.U = obj;
        if (z) {
            q2(false, ExoPlaybackException.createForUnexpected(new ExoTimeoutException(3), 1003));
        }
    }

    private z1 o1(z1.b bVar) {
        int iS1 = s1();
        u0 u0Var = this.k;
        return new z1(u0Var, bVar, this.s0.f10251a, iS1 == -1 ? 0 : iS1, this.w, u0Var.B());
    }

    private Pair<Boolean, Integer> p1(w1 w1Var, w1 w1Var2, boolean z, int i, boolean z2, boolean z3) {
        h2 h2Var = w1Var2.f10251a;
        h2 h2Var2 = w1Var.f10251a;
        if (h2Var2.u() && h2Var.u()) {
            return new Pair<>(Boolean.FALSE, -1);
        }
        int i2 = 3;
        if (h2Var2.u() != h2Var.u()) {
            return new Pair<>(Boolean.TRUE, 3);
        }
        if (h2Var.r(h2Var.l(w1Var2.f10252b.f23244a, this.n).f9460c, this.f9416a).f9461a.equals(h2Var2.r(h2Var2.l(w1Var.f10252b.f23244a, this.n).f9460c, this.f9416a).f9461a)) {
            return (z && i == 0 && w1Var2.f10252b.d < w1Var.f10252b.d) ? new Pair<>(Boolean.TRUE, 0) : (z && i == 1 && z3) ? new Pair<>(Boolean.TRUE, 2) : new Pair<>(Boolean.FALSE, -1);
        }
        if (z && i == 0) {
            i2 = 1;
        } else if (z && i == 1) {
            i2 = 2;
        } else if (!z2) {
            throw new IllegalStateException();
        }
        return new Pair<>(Boolean.TRUE, Integer.valueOf(i2));
    }

    private void q2(boolean z, @Nullable ExoPlaybackException exoPlaybackException) {
        w1 w1VarB;
        if (z) {
            w1VarB = d2(0, this.o.size()).e(null);
        } else {
            w1 w1Var = this.s0;
            w1VarB = w1Var.b(w1Var.f10252b);
            w1VarB.p = w1VarB.r;
            w1VarB.q = 0L;
        }
        w1 w1VarG = w1VarB.g(1);
        if (exoPlaybackException != null) {
            w1VarG = w1VarG.e(exoPlaybackException);
        }
        w1 w1Var2 = w1VarG;
        this.H++;
        this.k.g1();
        t2(w1Var2, 0, 1, false, w1Var2.f10251a.u() && !this.s0.f10251a.u(), 4, r1(w1Var2), -1, false);
    }

    private long r1(w1 w1Var) {
        return w1Var.f10251a.u() ? p54.E0(this.v0) : w1Var.f10252b.b() ? w1Var.r : c2(w1Var.f10251a, w1Var.f10252b, w1Var.r);
    }

    private void r2() {
        y1.b bVar = this.O;
        y1.b bVarH = p54.H(this.f, this.f9480c);
        this.O = bVarH;
        if (bVarH.equals(bVar)) {
            return;
        }
        this.l.i(13, new kv1.a() { // from class: com.google.android.exoplayer2.a0
            @Override // kv1.a
            public final void invoke(Object obj) {
                this.f9264a.K1((y1.d) obj);
            }
        });
    }

    private int s1() {
        if (this.s0.f10251a.u()) {
            return this.t0;
        }
        w1 w1Var = this.s0;
        return w1Var.f10251a.l(w1Var.f10252b.f23244a, this.n).f9460c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s2(boolean z, int i, int i2) {
        int i3 = 0;
        boolean z2 = z && i != -1;
        if (z2 && i != 1) {
            i3 = 1;
        }
        w1 w1Var = this.s0;
        if (w1Var.l == z2 && w1Var.m == i3) {
            return;
        }
        this.H++;
        w1 w1VarD = w1Var.d(z2, i3);
        this.k.Q0(z2, i3);
        t2(w1VarD, 0, i2, false, false, 5, -9223372036854775807L, -1, false);
    }

    @Nullable
    private Pair<Object, Long> t1(h2 h2Var, h2 h2Var2) {
        long jH = H();
        if (h2Var.u() || h2Var2.u()) {
            boolean z = !h2Var.u() && h2Var2.u();
            int iS1 = z ? -1 : s1();
            if (z) {
                jH = -9223372036854775807L;
            }
            return a2(h2Var2, iS1, jH);
        }
        Pair<Object, Long> pairN = h2Var.n(this.f9416a, this.n, getCurrentMediaItemIndex(), p54.E0(jH));
        Object obj = ((Pair) p54.j(pairN)).first;
        if (h2Var2.f(obj) != -1) {
            return pairN;
        }
        Object objY0 = u0.y0(this.f9416a, this.n, this.F, this.G, obj, h2Var, h2Var2);
        if (objY0 == null) {
            return a2(h2Var2, -1, -9223372036854775807L);
        }
        h2Var2.l(objY0, this.n);
        int i = this.n.f9460c;
        return a2(h2Var2, i, h2Var2.r(i, this.f9416a).d());
    }

    private void t2(final w1 w1Var, final int i, final int i2, boolean z, boolean z2, final int i3, long j, int i4, boolean z3) {
        w1 w1Var2 = this.s0;
        this.s0 = w1Var;
        boolean z4 = !w1Var2.f10251a.equals(w1Var.f10251a);
        Pair<Boolean, Integer> pairP1 = p1(w1Var, w1Var2, z2, i3, z4, z3);
        boolean zBooleanValue = ((Boolean) pairP1.first).booleanValue();
        final int iIntValue = ((Integer) pairP1.second).intValue();
        a1 a1VarI1 = this.P;
        if (zBooleanValue) {
            z0Var = w1Var.f10251a.u() ? null : w1Var.f10251a.r(w1Var.f10251a.l(w1Var.f10252b.f23244a, this.n).f9460c, this.f9416a).f9463c;
            this.r0 = a1.I;
        }
        if (zBooleanValue || !w1Var2.j.equals(w1Var.j)) {
            this.r0 = this.r0.b().L(w1Var.j).H();
            a1VarI1 = i1();
        }
        boolean z5 = !a1VarI1.equals(this.P);
        this.P = a1VarI1;
        boolean z6 = w1Var2.l != w1Var.l;
        boolean z7 = w1Var2.e != w1Var.e;
        if (z7 || z6) {
            v2();
        }
        boolean z8 = w1Var2.g;
        boolean z9 = w1Var.g;
        boolean z10 = z8 != z9;
        if (z10) {
            u2(z9);
        }
        if (z4) {
            this.l.i(0, new kv1.a() { // from class: com.google.android.exoplayer2.g0
                @Override // kv1.a
                public final void invoke(Object obj) {
                    j0.L1(w1Var, i, (y1.d) obj);
                }
            });
        }
        if (z2) {
            final y1.e eVarX1 = x1(i3, w1Var2, i4);
            final y1.e eVarW1 = w1(j);
            this.l.i(11, new kv1.a() { // from class: com.google.android.exoplayer2.o
                @Override // kv1.a
                public final void invoke(Object obj) {
                    j0.M1(i3, eVarX1, eVarW1, (y1.d) obj);
                }
            });
        }
        if (zBooleanValue) {
            this.l.i(1, new kv1.a() { // from class: com.google.android.exoplayer2.p
                @Override // kv1.a
                public final void invoke(Object obj) {
                    ((y1.d) obj).onMediaItemTransition(z0Var, iIntValue);
                }
            });
        }
        if (w1Var2.f != w1Var.f) {
            this.l.i(10, new kv1.a() { // from class: com.google.android.exoplayer2.q
                @Override // kv1.a
                public final void invoke(Object obj) {
                    j0.O1(w1Var, (y1.d) obj);
                }
            });
            if (w1Var.f != null) {
                this.l.i(10, new kv1.a() { // from class: com.google.android.exoplayer2.s
                    @Override // kv1.a
                    public final void invoke(Object obj) {
                        j0.P1(w1Var, (y1.d) obj);
                    }
                });
            }
        }
        lz3 lz3Var = w1Var2.i;
        lz3 lz3Var2 = w1Var.i;
        if (lz3Var != lz3Var2) {
            this.h.e(lz3Var2.e);
            this.l.i(2, new kv1.a() { // from class: com.google.android.exoplayer2.t
                @Override // kv1.a
                public final void invoke(Object obj) {
                    j0.Q1(w1Var, (y1.d) obj);
                }
            });
        }
        if (z5) {
            final a1 a1Var = this.P;
            this.l.i(14, new kv1.a() { // from class: com.google.android.exoplayer2.u
                @Override // kv1.a
                public final void invoke(Object obj) {
                    ((y1.d) obj).onMediaMetadataChanged(a1Var);
                }
            });
        }
        if (z10) {
            this.l.i(3, new kv1.a() { // from class: com.google.android.exoplayer2.v
                @Override // kv1.a
                public final void invoke(Object obj) {
                    j0.S1(w1Var, (y1.d) obj);
                }
            });
        }
        if (z7 || z6) {
            this.l.i(-1, new kv1.a() { // from class: com.google.android.exoplayer2.x
                @Override // kv1.a
                public final void invoke(Object obj) {
                    j0.T1(w1Var, (y1.d) obj);
                }
            });
        }
        if (z7) {
            this.l.i(4, new kv1.a() { // from class: com.google.android.exoplayer2.y
                @Override // kv1.a
                public final void invoke(Object obj) {
                    j0.U1(w1Var, (y1.d) obj);
                }
            });
        }
        if (z6) {
            this.l.i(5, new kv1.a() { // from class: com.google.android.exoplayer2.h0
                @Override // kv1.a
                public final void invoke(Object obj) {
                    j0.V1(w1Var, i2, (y1.d) obj);
                }
            });
        }
        if (w1Var2.m != w1Var.m) {
            this.l.i(6, new kv1.a() { // from class: com.google.android.exoplayer2.i0
                @Override // kv1.a
                public final void invoke(Object obj) {
                    j0.W1(w1Var, (y1.d) obj);
                }
            });
        }
        if (B1(w1Var2) != B1(w1Var)) {
            this.l.i(7, new kv1.a() { // from class: com.google.android.exoplayer2.m
                @Override // kv1.a
                public final void invoke(Object obj) {
                    j0.X1(w1Var, (y1.d) obj);
                }
            });
        }
        if (!w1Var2.n.equals(w1Var.n)) {
            this.l.i(12, new kv1.a() { // from class: com.google.android.exoplayer2.n
                @Override // kv1.a
                public final void invoke(Object obj) {
                    j0.Y1(w1Var, (y1.d) obj);
                }
            });
        }
        if (z) {
            this.l.i(-1, new kv1.a() { // from class: wr0
                @Override // kv1.a
                public final void invoke(Object obj) {
                    ((y1.d) obj).onSeekProcessed();
                }
            });
        }
        r2();
        this.l.f();
        if (w1Var2.o != w1Var.o) {
            Iterator<k.a> it = this.m.iterator();
            while (it.hasNext()) {
                it.next().z(w1Var.o);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int u1(boolean z, int i) {
        return (!z || i == 1) ? 1 : 2;
    }

    private void u2(boolean z) {
        PriorityTaskManager priorityTaskManager = this.m0;
        if (priorityTaskManager != null) {
            if (z && !this.n0) {
                priorityTaskManager.a(0);
                this.n0 = true;
            } else {
                if (z || !this.n0) {
                    return;
                }
                priorityTaskManager.c(0);
                this.n0 = false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v2() {
        int playbackState = getPlaybackState();
        if (playbackState != 1) {
            if (playbackState == 2 || playbackState == 3) {
                this.C.b(z() && !q1());
                this.D.b(z());
                return;
            } else if (playbackState != 4) {
                throw new IllegalStateException();
            }
        }
        this.C.b(false);
        this.D.b(false);
    }

    private y1.e w1(long j) {
        Object obj;
        z0 z0Var;
        Object obj2;
        int iF;
        int currentMediaItemIndex = getCurrentMediaItemIndex();
        if (this.s0.f10251a.u()) {
            obj = null;
            z0Var = null;
            obj2 = null;
            iF = -1;
        } else {
            w1 w1Var = this.s0;
            Object obj3 = w1Var.f10252b.f23244a;
            w1Var.f10251a.l(obj3, this.n);
            iF = this.s0.f10251a.f(obj3);
            obj2 = obj3;
            obj = this.s0.f10251a.r(currentMediaItemIndex, this.f9416a).f9461a;
            z0Var = this.f9416a.f9463c;
        }
        long jI1 = p54.i1(j);
        long jI12 = this.s0.f10252b.b() ? p54.i1(y1(this.s0)) : jI1;
        o.b bVar = this.s0.f10252b;
        return new y1.e(obj, currentMediaItemIndex, z0Var, obj2, iF, jI1, jI12, bVar.f23245b, bVar.f23246c);
    }

    private void w2() {
        this.d.b();
        if (Thread.currentThread() != t().getThread()) {
            String strC = p54.C("Player is accessed on the wrong thread.\nCurrent thread: '%s'\nExpected thread: '%s'\nSee https://exoplayer.dev/issues/player-accessed-on-wrong-thread", Thread.currentThread().getName(), t().getThread().getName());
            if (this.k0) {
                throw new IllegalStateException(strC);
            }
            yy1.j("ExoPlayerImpl", strC, this.l0 ? null : new IllegalStateException());
            this.l0 = true;
        }
    }

    private y1.e x1(int i, w1 w1Var, int i2) {
        int i3;
        Object obj;
        z0 z0Var;
        Object obj2;
        int i4;
        long jY1;
        long jY12;
        h2.b bVar = new h2.b();
        if (w1Var.f10251a.u()) {
            i3 = i2;
            obj = null;
            z0Var = null;
            obj2 = null;
            i4 = -1;
        } else {
            Object obj3 = w1Var.f10252b.f23244a;
            w1Var.f10251a.l(obj3, bVar);
            int i5 = bVar.f9460c;
            int iF = w1Var.f10251a.f(obj3);
            Object obj4 = w1Var.f10251a.r(i5, this.f9416a).f9461a;
            z0Var = this.f9416a.f9463c;
            obj2 = obj3;
            i4 = iF;
            obj = obj4;
            i3 = i5;
        }
        if (i == 0) {
            if (w1Var.f10252b.b()) {
                o.b bVar2 = w1Var.f10252b;
                jY1 = bVar.e(bVar2.f23245b, bVar2.f23246c);
                jY12 = y1(w1Var);
            } else {
                jY1 = w1Var.f10252b.e != -1 ? y1(this.s0) : bVar.e + bVar.d;
                jY12 = jY1;
            }
        } else if (w1Var.f10252b.b()) {
            jY1 = w1Var.r;
            jY12 = y1(w1Var);
        } else {
            jY1 = bVar.e + w1Var.r;
            jY12 = jY1;
        }
        long jI1 = p54.i1(jY1);
        long jI12 = p54.i1(jY12);
        o.b bVar3 = w1Var.f10252b;
        return new y1.e(obj, i3, z0Var, obj2, i4, jI1, jI12, bVar3.f23245b, bVar3.f23246c);
    }

    private static long y1(w1 w1Var) {
        h2.d dVar = new h2.d();
        h2.b bVar = new h2.b();
        w1Var.f10251a.l(w1Var.f10252b.f23244a, bVar);
        return w1Var.f10253c == -9223372036854775807L ? w1Var.f10251a.r(bVar.f9460c, dVar).e() : bVar.q() + w1Var.f10253c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z1, reason: merged with bridge method [inline-methods] */
    public void E1(u0.e eVar) {
        long j;
        boolean z;
        long jC2;
        int i = this.H - eVar.f10064c;
        this.H = i;
        boolean z2 = true;
        if (eVar.d) {
            this.I = eVar.e;
            this.J = true;
        }
        if (eVar.f) {
            this.K = eVar.g;
        }
        if (i == 0) {
            h2 h2Var = eVar.f10063b.f10251a;
            if (!this.s0.f10251a.u() && h2Var.u()) {
                this.t0 = -1;
                this.v0 = 0L;
                this.u0 = 0;
            }
            if (!h2Var.u()) {
                List<h2> listI = ((a2) h2Var).I();
                mf.g(listI.size() == this.o.size());
                for (int i2 = 0; i2 < listI.size(); i2++) {
                    this.o.get(i2).f9486b = listI.get(i2);
                }
            }
            if (this.J) {
                if (eVar.f10063b.f10252b.equals(this.s0.f10252b) && eVar.f10063b.d == this.s0.r) {
                    z2 = false;
                }
                if (z2) {
                    if (h2Var.u() || eVar.f10063b.f10252b.b()) {
                        jC2 = eVar.f10063b.d;
                    } else {
                        w1 w1Var = eVar.f10063b;
                        jC2 = c2(h2Var, w1Var.f10252b, w1Var.d);
                    }
                    j = jC2;
                } else {
                    j = -9223372036854775807L;
                }
                z = z2;
            } else {
                j = -9223372036854775807L;
                z = false;
            }
            this.J = false;
            t2(eVar.f10063b, 1, this.K, false, z, this.I, j, -1, false);
        }
    }

    @Override // com.google.android.exoplayer2.y1
    public long A() {
        w2();
        return SDKOptions.MIN_MSG_TYPING_EVENT_INTERVAL;
    }

    @Override // com.google.android.exoplayer2.y1
    public int B() {
        w2();
        if (this.s0.f10251a.u()) {
            return this.u0;
        }
        w1 w1Var = this.s0;
        return w1Var.f10251a.f(w1Var.f10252b.f23244a);
    }

    @Override // com.google.android.exoplayer2.y1
    public void D(@Nullable TextureView textureView) {
        w2();
        if (textureView == null || textureView != this.Z) {
            return;
        }
        j1();
    }

    @Override // com.google.android.exoplayer2.y1
    public int F() {
        w2();
        if (c()) {
            return this.s0.f10252b.f23246c;
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.y1
    public long G() {
        w2();
        return this.v;
    }

    @Override // com.google.android.exoplayer2.y1
    public long H() {
        w2();
        if (!c()) {
            return getCurrentPosition();
        }
        w1 w1Var = this.s0;
        w1Var.f10251a.l(w1Var.f10252b.f23244a, this.n);
        w1 w1Var2 = this.s0;
        return w1Var2.f10253c == -9223372036854775807L ? w1Var2.f10251a.r(getCurrentMediaItemIndex(), this.f9416a).d() : this.n.p() + p54.i1(this.s0.f10253c);
    }

    @Override // com.google.android.exoplayer2.y1
    public void I(y1.d dVar) {
        this.l.c((y1.d) mf.e(dVar));
    }

    @Override // com.google.android.exoplayer2.y1
    public void J(int i, List<z0> list) {
        w2();
        h1(i, n1(list));
    }

    @Override // com.google.android.exoplayer2.y1
    public void L(@Nullable SurfaceView surfaceView) {
        w2();
        k1(surfaceView == null ? null : surfaceView.getHolder());
    }

    @Override // com.google.android.exoplayer2.y1
    public boolean M() {
        w2();
        return this.G;
    }

    @Override // com.google.android.exoplayer2.y1
    public long N() {
        w2();
        if (this.s0.f10251a.u()) {
            return this.v0;
        }
        w1 w1Var = this.s0;
        if (w1Var.k.d != w1Var.f10252b.d) {
            return w1Var.f10251a.r(getCurrentMediaItemIndex(), this.f9416a).f();
        }
        long j = w1Var.p;
        if (this.s0.k.b()) {
            w1 w1Var2 = this.s0;
            h2.b bVarL = w1Var2.f10251a.l(w1Var2.k.f23244a, this.n);
            long jI = bVarL.i(this.s0.k.f23245b);
            j = jI == Long.MIN_VALUE ? bVarL.d : jI;
        }
        w1 w1Var3 = this.s0;
        return p54.i1(c2(w1Var3.f10251a, w1Var3.k, j));
    }

    @Override // com.google.android.exoplayer2.y1
    public a1 Q() {
        w2();
        return this.P;
    }

    @Override // com.google.android.exoplayer2.y1
    public long R() {
        w2();
        return this.u;
    }

    @Override // com.google.android.exoplayer2.e
    public void Z(int i, long j, int i2, boolean z) {
        w2();
        mf.a(i >= 0);
        this.r.u();
        h2 h2Var = this.s0.f10251a;
        if (h2Var.u() || i < h2Var.t()) {
            this.H++;
            if (c()) {
                yy1.i("ExoPlayerImpl", "seekTo ignored because an ad is playing");
                u0.e eVar = new u0.e(this.s0);
                eVar.b(1);
                this.j.a(eVar);
                return;
            }
            int i3 = getPlaybackState() != 1 ? 2 : 1;
            int currentMediaItemIndex = getCurrentMediaItemIndex();
            w1 w1VarZ1 = Z1(this.s0.g(i3), h2Var, a2(h2Var, i, j));
            this.k.A0(h2Var, i, p54.E0(j));
            t2(w1VarZ1, 0, 1, true, true, 1, r1(w1VarZ1), currentMediaItemIndex, z);
        }
    }

    @Override // com.google.android.exoplayer2.y1
    public void a(@Nullable Surface surface) {
        w2();
        f2();
        n2(surface);
        int i = surface == null ? 0 : -1;
        b2(i, i);
    }

    @Override // com.google.android.exoplayer2.y1
    public x1 b() {
        w2();
        return this.s0.n;
    }

    @Override // com.google.android.exoplayer2.y1
    public boolean c() {
        w2();
        return this.s0.f10252b.b();
    }

    @Override // com.google.android.exoplayer2.y1
    public void d(x1 x1Var) {
        w2();
        if (x1Var == null) {
            x1Var = x1.d;
        }
        if (this.s0.n.equals(x1Var)) {
            return;
        }
        w1 w1VarF = this.s0.f(x1Var);
        this.H++;
        this.k.S0(x1Var);
        t2(w1VarF, 0, 1, false, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // com.google.android.exoplayer2.y1
    public long e() {
        w2();
        return p54.i1(this.s0.q);
    }

    public void e1(b6 b6Var) {
        this.r.D((b6) mf.e(b6Var));
    }

    @Override // com.google.android.exoplayer2.k
    public void f(com.google.android.exoplayer2.source.o oVar) {
        w2();
        i2(Collections.singletonList(oVar));
    }

    public void f1(k.a aVar) {
        this.m.add(aVar);
    }

    @Override // com.google.android.exoplayer2.y1
    public void g(y1.d dVar) {
        w2();
        this.l.k((y1.d) mf.e(dVar));
    }

    @Override // com.google.android.exoplayer2.y1
    public long getBufferedPosition() {
        w2();
        if (!c()) {
            return N();
        }
        w1 w1Var = this.s0;
        return w1Var.k.equals(w1Var.f10252b) ? p54.i1(this.s0.p) : getDuration();
    }

    @Override // com.google.android.exoplayer2.y1
    public int getCurrentMediaItemIndex() {
        w2();
        int iS1 = s1();
        if (iS1 == -1) {
            return 0;
        }
        return iS1;
    }

    @Override // com.google.android.exoplayer2.y1
    public long getCurrentPosition() {
        w2();
        return p54.i1(r1(this.s0));
    }

    @Override // com.google.android.exoplayer2.y1
    public long getDuration() {
        w2();
        if (!c()) {
            return U();
        }
        w1 w1Var = this.s0;
        o.b bVar = w1Var.f10252b;
        w1Var.f10251a.l(bVar.f23244a, this.n);
        return p54.i1(this.n.e(bVar.f23245b, bVar.f23246c));
    }

    @Override // com.google.android.exoplayer2.y1
    public int getPlaybackState() {
        w2();
        return this.s0.e;
    }

    @Override // com.google.android.exoplayer2.y1
    public int getRepeatMode() {
        w2();
        return this.F;
    }

    @Override // com.google.android.exoplayer2.y1
    public w74 getVideoSize() {
        w2();
        return this.q0;
    }

    @Override // com.google.android.exoplayer2.y1
    public void h(@Nullable SurfaceView surfaceView) {
        w2();
        if (surfaceView instanceof c74) {
            f2();
            n2(surfaceView);
            l2(surfaceView.getHolder());
        } else {
            if (!(surfaceView instanceof SphericalGLSurfaceView)) {
                o2(surfaceView == null ? null : surfaceView.getHolder());
                return;
            }
            f2();
            this.X = (SphericalGLSurfaceView) surfaceView;
            o1(this.y).m(10000).l(this.X).k();
            this.X.d(this.x);
            n2(this.X.getVideoSurface());
            l2(surfaceView.getHolder());
        }
    }

    public void h1(int i, List<com.google.android.exoplayer2.source.o> list) {
        w2();
        mf.a(i >= 0);
        int iMin = Math.min(i, this.o.size());
        h2 h2VarS = s();
        this.H++;
        List<t1.c> listG1 = g1(iMin, list);
        h2 h2VarM1 = m1();
        w1 w1VarZ1 = Z1(this.s0, h2VarM1, t1(h2VarS, h2VarM1));
        this.k.l(iMin, listG1, this.M);
        t2(w1VarZ1, 0, 1, false, false, 5, -9223372036854775807L, -1, false);
    }

    public void i2(List<com.google.android.exoplayer2.source.o> list) {
        w2();
        j2(list, true);
    }

    public void j1() {
        w2();
        f2();
        n2(null);
        b2(0, 0);
    }

    public void j2(List<com.google.android.exoplayer2.source.o> list, boolean z) {
        w2();
        k2(list, -1, -9223372036854775807L, z);
    }

    @Override // com.google.android.exoplayer2.y1
    public void k(boolean z) {
        w2();
        int iP = this.A.p(z, getPlaybackState());
        s2(z, iP, u1(z, iP));
    }

    public void k1(@Nullable SurfaceHolder surfaceHolder) {
        w2();
        if (surfaceHolder == null || surfaceHolder != this.W) {
            return;
        }
        j1();
    }

    @Override // com.google.android.exoplayer2.k
    @Nullable
    public v0 l() {
        w2();
        return this.R;
    }

    @Override // com.google.android.exoplayer2.y1
    public i2 m() {
        w2();
        return this.s0.i.d;
    }

    @Override // com.google.android.exoplayer2.y1
    public int o() {
        w2();
        if (c()) {
            return this.s0.f10252b.f23245b;
        }
        return -1;
    }

    public void o2(@Nullable SurfaceHolder surfaceHolder) {
        w2();
        if (surfaceHolder == null) {
            j1();
            return;
        }
        f2();
        this.Y = true;
        this.W = surfaceHolder;
        surfaceHolder.addCallback(this.x);
        Surface surface = surfaceHolder.getSurface();
        if (surface == null || !surface.isValid()) {
            n2(null);
            b2(0, 0);
        } else {
            n2(surface);
            Rect surfaceFrame = surfaceHolder.getSurfaceFrame();
            b2(surfaceFrame.width(), surfaceFrame.height());
        }
    }

    public void p2(boolean z) {
        w2();
        this.A.p(z(), 1);
        q2(z, null);
        this.j0 = new l60(ImmutableList.of(), this.s0.r);
    }

    @Override // com.google.android.exoplayer2.y1
    public void prepare() {
        w2();
        boolean z = z();
        int iP = this.A.p(z, 2);
        s2(z, iP, u1(z, iP));
        w1 w1Var = this.s0;
        if (w1Var.e != 1) {
            return;
        }
        w1 w1VarE = w1Var.e(null);
        w1 w1VarG = w1VarE.g(w1VarE.f10251a.u() ? 4 : 2);
        this.H++;
        this.k.i0();
        t2(w1VarG, 1, 1, false, false, 5, -9223372036854775807L, -1, false);
    }

    public boolean q1() {
        w2();
        return this.s0.o;
    }

    @Override // com.google.android.exoplayer2.y1
    public int r() {
        w2();
        return this.s0.m;
    }

    @Override // com.google.android.exoplayer2.y1
    public void release() {
        AudioTrack audioTrack;
        yy1.f("ExoPlayerImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [ExoPlayerLib/2.18.5] [" + p54.e + "] [" + zr0.b() + "]");
        w2();
        if (p54.f25124a < 21 && (audioTrack = this.T) != null) {
            audioTrack.release();
            this.T = null;
        }
        this.z.b(false);
        this.B.g();
        this.C.b(false);
        this.D.b(false);
        this.A.i();
        if (!this.k.k0()) {
            this.l.l(10, new kv1.a() { // from class: com.google.android.exoplayer2.d0
                @Override // kv1.a
                public final void invoke(Object obj) {
                    j0.G1((y1.d) obj);
                }
            });
        }
        this.l.j();
        this.i.e(null);
        this.t.i(this.r);
        w1 w1VarG = this.s0.g(1);
        this.s0 = w1VarG;
        w1 w1VarB = w1VarG.b(w1VarG.f10252b);
        this.s0 = w1VarB;
        w1VarB.p = w1VarB.r;
        this.s0.q = 0L;
        this.r.release();
        this.h.f();
        f2();
        Surface surface = this.V;
        if (surface != null) {
            surface.release();
            this.V = null;
        }
        if (this.n0) {
            ((PriorityTaskManager) mf.e(this.m0)).c(0);
            this.n0 = false;
        }
        this.j0 = l60.f23823c;
        this.o0 = true;
    }

    @Override // com.google.android.exoplayer2.y1
    public h2 s() {
        w2();
        return this.s0.f10251a;
    }

    @Override // com.google.android.exoplayer2.y1
    public void setRepeatMode(final int i) {
        w2();
        if (this.F != i) {
            this.F = i;
            this.k.U0(i);
            this.l.i(8, new kv1.a() { // from class: com.google.android.exoplayer2.f0
                @Override // kv1.a
                public final void invoke(Object obj) {
                    ((y1.d) obj).onRepeatModeChanged(i);
                }
            });
            r2();
            this.l.f();
        }
    }

    @Override // com.google.android.exoplayer2.y1
    public void setVolume(float f) {
        w2();
        final float fP = p54.p(f, 0.0f, 1.0f);
        if (this.h0 == fP) {
            return;
        }
        this.h0 = fP;
        h2();
        this.l.l(22, new kv1.a() { // from class: com.google.android.exoplayer2.e0
            @Override // kv1.a
            public final void invoke(Object obj) {
                ((y1.d) obj).onVolumeChanged(fP);
            }
        });
    }

    @Override // com.google.android.exoplayer2.y1
    public void stop() {
        w2();
        p2(false);
    }

    @Override // com.google.android.exoplayer2.y1
    public Looper t() {
        return this.s;
    }

    @Override // com.google.android.exoplayer2.y1
    public void v(@Nullable TextureView textureView) {
        w2();
        if (textureView == null) {
            j1();
            return;
        }
        f2();
        this.Z = textureView;
        if (textureView.getSurfaceTextureListener() != null) {
            yy1.i("ExoPlayerImpl", "Replacing existing SurfaceTextureListener.");
        }
        textureView.setSurfaceTextureListener(this.x);
        SurfaceTexture surfaceTexture = textureView.isAvailable() ? textureView.getSurfaceTexture() : null;
        if (surfaceTexture == null) {
            n2(null);
            b2(0, 0);
        } else {
            m2(surfaceTexture);
            b2(textureView.getWidth(), textureView.getHeight());
        }
    }

    @Override // com.google.android.exoplayer2.y1
    @Nullable
    /* JADX INFO: renamed from: v1, reason: merged with bridge method [inline-methods] */
    public ExoPlaybackException j() {
        w2();
        return this.s0.f;
    }

    @Override // com.google.android.exoplayer2.k
    public void w(final com.google.android.exoplayer2.audio.a aVar, boolean z) {
        w2();
        if (this.o0) {
            return;
        }
        if (!p54.c(this.g0, aVar)) {
            this.g0 = aVar;
            g2(1, 3, aVar);
            this.B.h(p54.g0(aVar.f9303c));
            this.l.i(20, new kv1.a() { // from class: com.google.android.exoplayer2.c0
                @Override // kv1.a
                public final void invoke(Object obj) {
                    ((y1.d) obj).onAudioAttributesChanged(aVar);
                }
            });
        }
        this.A.m(z ? aVar : null);
        this.h.h(aVar);
        boolean z2 = z();
        int iP = this.A.p(z2, getPlaybackState());
        s2(z2, iP, u1(z2, iP));
        this.l.f();
    }

    @Override // com.google.android.exoplayer2.y1
    public y1.b y() {
        w2();
        return this.O;
    }

    @Override // com.google.android.exoplayer2.y1
    public boolean z() {
        w2();
        return this.s0.l;
    }
}
