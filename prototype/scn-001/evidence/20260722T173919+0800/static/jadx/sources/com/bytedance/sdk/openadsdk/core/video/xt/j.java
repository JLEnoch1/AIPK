package com.bytedance.sdk.openadsdk.core.video.xt;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.bykv.vk.openvk.component.video.api.j;
import com.bykv.vk.openvk.component.video.api.r.cw;
import com.bykv.vk.openvk.component.video.api.r.xt;
import com.bykv.vk.openvk.component.video.j.r.r;
import com.bytedance.android.metrics.LiveMetrics;
import com.bytedance.sdk.component.utils.ch;
import com.bytedance.sdk.component.utils.tl;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.component.utils.ws;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.jy.j;
import com.bytedance.sdk.openadsdk.core.oq;
import com.bytedance.sdk.openadsdk.core.rn.ed;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.hh;
import com.bytedance.sdk.openadsdk.core.tj.kt;
import com.bytedance.sdk.openadsdk.core.tj.ln;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.v;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.m;
import com.bytedance.sdk.openadsdk.core.widget.az;
import com.bytedance.sdk.openadsdk.res.layout.video.LayoutVideoPlayLayoutForLive;
import com.bytedance.sdk.openadsdk.upie.video.lottie.UpieVideoView;
import com.umeng.analytics.pro.cj;
import java.lang.ref.WeakReference;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class j extends com.bytedance.sdk.openadsdk.core.video.j.j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f8187b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private cw.j f8188c;
    public long ch;
    private long hl;
    protected com.bytedance.sdk.openadsdk.core.xt.j la;
    private InterfaceC0371j n;
    private final int ol;
    private int q;
    private int qb;
    private WeakReference<cw.xt> rh;
    protected ViewGroup s;
    private int sm;
    private long ya;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected long f8186a = 0;
    protected boolean l = false;
    protected boolean p = false;
    protected Map<String, Object> h = null;
    private final AtomicInteger rn = new AtomicInteger(0);
    private final AtomicInteger wq = new AtomicInteger(0);
    private long uf = 0;
    private long ed = 0;
    private final Runnable gx = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.xt.j.1
        @Override // java.lang.Runnable
        public void run() {
            if (j.this.f8188c != null) {
                j.this.f8188c.j();
            }
            if (j.this.n != null) {
                j.this.n.xt();
            }
        }
    };
    private boolean nd = false;
    private boolean hh = false;
    private boolean z = true;
    private boolean e = false;
    j.InterfaceC0183j gq = new j.InterfaceC0183j() { // from class: com.bytedance.sdk.openadsdk.core.video.xt.j.2
        @Override // com.bykv.vk.openvk.component.video.api.j.InterfaceC0183j
        public void cw(com.bykv.vk.openvk.component.video.api.j jVar) {
            vl.j("BaseVideoController", "IVideoPlayerCallback onRelease: ");
        }

        @Override // com.bykv.vk.openvk.component.video.api.j.InterfaceC0183j
        public void j(com.bykv.vk.openvk.component.video.api.j jVar) {
            vl.j("BaseVideoController", "IVideoPlayerCallback onCompletion: ");
            ((com.bytedance.sdk.openadsdk.core.video.j.j) j.this).j.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.xt.j.2.1
                @Override // java.lang.Runnable
                public void run() {
                    j.this.m(false);
                }
            });
            j.this.j(4);
            j.this.cw(4);
        }

        @Override // com.bykv.vk.openvk.component.video.api.j.InterfaceC0183j
        public void xt(com.bykv.vk.openvk.component.video.api.j jVar) {
            vl.j("BaseVideoController", "IVideoPlayerCallback onPrepared: ");
            ((com.bytedance.sdk.openadsdk.core.video.j.j) j.this).j.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.xt.j.2.3
                @Override // java.lang.Runnable
                public void run() {
                    ((com.bytedance.sdk.openadsdk.core.video.j.j) j.this).j.removeCallbacks(j.this.gx);
                    if (((com.bytedance.sdk.openadsdk.core.video.j.j) j.this).up != null) {
                        j.this.m(0);
                        ((com.bytedance.sdk.openadsdk.core.video.j.j) j.this).up.xt();
                    }
                }
            });
        }

        @Override // com.bykv.vk.openvk.component.video.api.j.InterfaceC0183j
        public void xt(com.bykv.vk.openvk.component.video.api.j jVar, int i) {
            vl.j("BaseVideoController", "IVideoPlayerCallback onBufferingUpdate: ");
        }

        @Override // com.bykv.vk.openvk.component.video.api.j.InterfaceC0183j
        public void j(com.bykv.vk.openvk.component.video.api.j jVar, long j) {
            vl.j("BaseVideoController", "IVideoPlayerCallback onRenderStart: ");
            ((com.bytedance.sdk.openadsdk.core.video.j.j) j.this).j.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.xt.j.2.2
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.video.j.j) j.this).up != null) {
                        j.this.m(0);
                        ((com.bytedance.sdk.openadsdk.core.video.j.j) j.this).up.xt();
                        ((com.bytedance.sdk.openadsdk.core.video.j.j) j.this).j.removeCallbacks(j.this.gx);
                        j.this.hh = false;
                    }
                }
            });
            j.this.j(j, false);
            j.this.hl = System.currentTimeMillis();
            j.this.ff();
            if (j.this.n != null) {
                j.this.n.cw();
            }
        }

        @Override // com.bykv.vk.openvk.component.video.api.j.InterfaceC0183j
        public void j(final com.bykv.vk.openvk.component.video.api.j jVar, final com.bykv.vk.openvk.component.video.api.cw.xt xtVar) {
            if (xtVar == null) {
                return;
            }
            vl.j("BaseVideoController", "IVideoPlayerCallback video_pip_big_error onError: code:" + xtVar.j() + " msg:" + xtVar.cw());
            ((com.bytedance.sdk.openadsdk.core.video.j.j) j.this).j.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.xt.j.2.4
                @Override // java.lang.Runnable
                public void run() {
                    com.bykv.vk.openvk.component.video.api.j jVar2;
                    com.bykv.vk.openvk.component.video.api.j jVar3;
                    int iKt;
                    int iJ = xtVar.j();
                    if (iJ == 308 && (jVar2 = ((com.bytedance.sdk.openadsdk.core.video.j.j) j.this).r) != null && jVar2 != (jVar3 = jVar) && (jVar3 instanceof r) && ((iKt = ((r) jVar3).kt()) == 200 || iKt == 203)) {
                        vl.r("BaseVideoController", "ignore errorCode:" + iJ + " state:" + iKt);
                        return;
                    }
                    j.this.j(iJ, xtVar.xt(), xtVar.cw(), (JSONArray) null);
                    ((com.bytedance.sdk.openadsdk.core.video.j.j) j.this).j.removeCallbacks(j.this.gx);
                    if (((com.bytedance.sdk.openadsdk.core.video.j.j) j.this).up != null) {
                        j.this.m(0);
                        ((com.bytedance.sdk.openadsdk.core.video.j.j) j.this).up.xt();
                    }
                    if (j.this.f8188c != null) {
                        j.this.f8188c.xt(j.this.ed, com.bykv.vk.openvk.component.video.j.up.j.j(((com.bytedance.sdk.openadsdk.core.video.j.j) j.this).ae, j.this.ch));
                    }
                    if (j.this.n != null) {
                        j.this.n.j(iJ, xtVar.cw());
                    }
                }
            });
            j.this.j(xtVar.j(), xtVar.cw());
        }

        @Override // com.bykv.vk.openvk.component.video.api.j.InterfaceC0183j
        public void j(com.bykv.vk.openvk.component.video.api.j jVar, boolean z) {
            vl.j("BaseVideoController", "IVideoPlayerCallback onSeekCompletion: ");
            ((com.bytedance.sdk.openadsdk.core.video.j.j) j.this).j.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.xt.j.2.5
                @Override // java.lang.Runnable
                public void run() {
                    ((com.bytedance.sdk.openadsdk.core.video.j.j) j.this).j.removeCallbacks(j.this.gx);
                    if (((com.bytedance.sdk.openadsdk.core.video.j.j) j.this).up != null) {
                        j.this.m(0);
                        ((com.bytedance.sdk.openadsdk.core.video.j.j) j.this).up.xt();
                    }
                }
            });
        }

        @Override // com.bykv.vk.openvk.component.video.api.j.InterfaceC0183j
        public void j(com.bykv.vk.openvk.component.video.api.j jVar, int i, int i2) {
            vl.j("BaseVideoController", "IVideoPlayerCallback onVideoSizeChanged: ");
            j.this.q = i;
            j.this.qb = i2;
            j.this.ry();
        }

        @Override // com.bykv.vk.openvk.component.video.api.j.InterfaceC0183j
        public void j(com.bykv.vk.openvk.component.video.api.j jVar, int i, int i2, int i3) {
            vl.j("BaseVideoController", "IVideoPlayerCallback onBufferStart: ");
            ((com.bytedance.sdk.openadsdk.core.video.j.j) j.this).j.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.xt.j.2.6
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.video.j.j) j.this).up != null) {
                        j.this.m(8);
                        ((com.bytedance.sdk.openadsdk.core.video.j.j) j.this).up.v();
                        j.this.b();
                        j.this.hh = true;
                    }
                }
            });
        }

        @Override // com.bykv.vk.openvk.component.video.api.j.InterfaceC0183j
        public void j(com.bykv.vk.openvk.component.video.api.j jVar, int i) {
            vl.j("BaseVideoController", "IVideoPlayerCallback onBufferEnd: ");
            ((com.bytedance.sdk.openadsdk.core.video.j.j) j.this).j.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.xt.j.2.7
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.video.j.j) j.this).up != null) {
                        j.this.m(0);
                        ((com.bytedance.sdk.openadsdk.core.video.j.j) j.this).up.xt();
                        ((com.bytedance.sdk.openadsdk.core.video.j.j) j.this).j.removeCallbacks(j.this.gx);
                        j.this.hh = false;
                    }
                }
            });
        }

        @Override // com.bykv.vk.openvk.component.video.api.j.InterfaceC0183j
        public void j(final com.bykv.vk.openvk.component.video.api.j jVar, final long j, final long j2) {
            if (Math.abs(j - ((com.bytedance.sdk.openadsdk.core.video.j.j) j.this).ae) < 50) {
                return;
            }
            vl.j("BaseVideoController", "IVideoPlayerCallback onPlayPositionUpdate: current = ", Long.valueOf(j), "; duration=", Long.valueOf(j2));
            ((com.bytedance.sdk.openadsdk.core.video.j.j) j.this).j.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.xt.j.2.8
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.video.j.j) j.this).v != null) {
                        ((com.bytedance.sdk.openadsdk.core.video.j.j) j.this).v.j(j, j2);
                    }
                    j.this.xt(j, j2);
                    if (((com.bytedance.sdk.openadsdk.core.video.j.j) j.this).m.to() != 2 || j2 <= 60000 || j < 60000 || ((com.bytedance.sdk.openadsdk.core.video.j.j) j.this).ws) {
                        return;
                    }
                    ((com.bytedance.sdk.openadsdk.core.video.j.j) j.this).ws = true;
                    jVar.r();
                    j.this.m(false);
                }
            });
        }

        @Override // com.bykv.vk.openvk.component.video.api.j.InterfaceC0183j
        public void j(com.bykv.vk.openvk.component.video.api.j jVar, JSONObject jSONObject, String str) {
            if (oq.i().z()) {
                jSONObject.optString(cj.r);
                jSONObject.optString("sdk_dns_analysis_end");
                jSONObject.optString("player_dns_analysis_end");
                jSONObject.optString("tcp_connect_end");
                jSONObject.optString("tcp_first_package_end");
                jSONObject.optString("first_video_package_end");
                jSONObject.optString("first_frame_video_decode_end");
                jSONObject.optString("first_frame_render_end");
                jSONObject.optLong("first_frame_render_end");
                jSONObject.optLong(cj.r);
            }
            com.bytedance.sdk.openadsdk.core.jy.cw.j((Context) ((com.bytedance.sdk.openadsdk.core.video.j.j) j.this).g.get(), ((com.bytedance.sdk.openadsdk.core.video.j.j) j.this).m, j.this.f8187b, "pangle_live_sdk_monitor", jSONObject);
        }
    };
    private final ch.j xq = new ch.j() { // from class: com.bytedance.sdk.openadsdk.core.video.xt.j.3
        @Override // com.bytedance.sdk.component.utils.ch.j
        public void j(Context context, Intent intent, boolean z, int i) {
            j.this.j(context, i);
        }
    };
    private boolean k = false;
    private long ff = 0;
    private AtomicBoolean ry = new AtomicBoolean(false);

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.video.xt.j$9, reason: invalid class name */
    static /* synthetic */ class AnonymousClass9 {
        static final /* synthetic */ int[] j;

        static {
            int[] iArr = new int[az.j.values().length];
            j = iArr;
            try {
                iArr[az.j.PAUSE_VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                j[az.j.RELEASE_VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                j[az.j.START_VIDEO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.video.xt.j$j, reason: collision with other inner class name */
    public interface InterfaceC0371j {
        void cw();

        void j();

        void j(int i, String str);

        void j(long j, long j2);

        void xt();
    }

    protected j(Context context, ViewGroup viewGroup, n nVar, com.bytedance.sdk.openadsdk.core.xt.j jVar) {
        this.sm = 1;
        this.sm = ws.cw(context);
        this.s = viewGroup;
        this.g = new WeakReference<>(context);
        this.m = nVar;
        this.la = jVar;
        j(context);
        this.ol = uf.g(this.m);
        this.f8187b = uf.xt(this.m);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.j.j
    public boolean a() {
        return true;
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw
    public void j(cw.r rVar) {
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw
    public void r(boolean z) {
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw
    public boolean tj() {
        return false;
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.j
    public void up(com.bykv.vk.openvk.component.video.api.r.xt xtVar, View view) {
    }

    protected abstract int v();

    protected boolean v_() {
        n nVar = this.m;
        return nVar == null || nVar.uo() == 100.0f;
    }

    private void ae(boolean z) {
        if (!this.tj.j(64) || cw() || r()) {
            this.tj.cw(64);
            if (!rn() || this.m == null) {
                long j = this.ch;
                xt(j, j);
                long j2 = this.ch;
                this.ae = j2;
                this.tl = j2;
                n();
                return;
            }
            if (!z) {
                long j3 = this.ch;
                xt(j3, j3);
                long j4 = this.ch;
                this.ae = j4;
                this.tl = j4;
                return;
            }
            n();
            if (this.m.tz() != 8) {
                this.tj.j();
                rh();
                j(0L, true);
            }
        }
    }

    private void aq() {
        m mVar = this.up;
        if (mVar != null) {
            mVar.r(0);
            this.up.j(false, false);
            this.up.cw(false);
            this.up.up();
            m(8);
            this.up.ae();
        }
    }

    private com.bykv.vk.openvk.component.video.api.renderview.xt kc() {
        m mVar;
        WeakReference<Context> weakReference = this.g;
        if (weakReference == null || weakReference.get() == null || (mVar = this.up) == null) {
            return null;
        }
        return mVar.i();
    }

    private void qv(boolean z) {
        if (this.n != null) {
            if (!rn() || z) {
                this.n.j();
            }
        }
    }

    private boolean x() {
        n nVar = this.m;
        if (com.bytedance.sdk.openadsdk.up.j.xt(nVar)) {
            com.bykv.vk.openvk.component.video.api.renderview.xt xtVarKc = kc();
            if (xtVarKc == null) {
                if (this.gq != null) {
                    StringBuilder sb = new StringBuilder("创建lottie播放器时，iRenderView为null, mediaLayout is null: ");
                    sb.append(this.up == null);
                    this.gq.j((com.bykv.vk.openvk.component.video.api.j) null, new com.bykv.vk.openvk.component.video.api.cw.xt(60008, 10005, sb.toString()));
                }
                vl.r("BaseVideoController", "[video] invoke NativeVideoController#playVideo error: iRenderView为null");
                return false;
            }
            this.r = new com.bytedance.sdk.openadsdk.upie.video.lottie.j(xtVarKc, com.bytedance.sdk.openadsdk.up.j.g(nVar), new r(String.valueOf(uf.tl(this.m))), ln.i(nVar));
        } else if (com.bytedance.sdk.openadsdk.up.j.cw(nVar)) {
            com.bykv.vk.openvk.component.video.api.renderview.xt xtVarKc2 = kc();
            if (xtVarKc2 == null) {
                if (this.gq != null) {
                    StringBuilder sb2 = new StringBuilder("创建Upie播放器时，iRenderView为null, mediaLayout is null: ");
                    sb2.append(this.up == null);
                    this.gq.j((com.bykv.vk.openvk.component.video.api.j) null, new com.bykv.vk.openvk.component.video.api.cw.xt(60008, 10005, sb2.toString()));
                }
                vl.r("BaseVideoController", "[video] invoke NativeVideoController#playVideo error: iRenderView为null");
                return false;
            }
            int iTl = uf.tl(this.m);
            this.r = new com.bytedance.sdk.openadsdk.upie.video.lottie.xt((h.r() && this.f.w() == 1) ? new com.bytedance.sdk.component.vl.xt.xt(v.getContext(), String.valueOf(iTl)) : new r(String.valueOf(iTl)), com.bytedance.sdk.openadsdk.up.j.g(nVar), xtVarKc2);
        } else {
            int iTl2 = uf.tl(this.m);
            if (com.bytedance.sdk.openadsdk.core.video.cw.j.j(this.m)) {
                this.r = new com.bytedance.sdk.component.vl.j.j(v.getContext(), a(), (long) ln.m(this.m), v.xt().pz(), null);
            } else if (h.r() && this.f.w() == 1) {
                this.r = new com.bytedance.sdk.component.vl.xt.xt(v.getContext(), String.valueOf(iTl2));
            } else {
                this.r = new r(String.valueOf(iTl2));
            }
        }
        return true;
    }

    private boolean zz() throws Throwable {
        n nVar;
        WeakReference<Context> weakReference = this.g;
        return weakReference == null || weakReference.get() == null || kc() == null || this.r == null || (nVar = this.m) == null || hh.m(nVar) != null || hh.ae(this.m) != null || this.m.kc() == 1;
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw
    public int az() {
        return com.bykv.vk.openvk.component.video.j.up.j.j(this.tl, this.ch);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void b() {
        /*
            r5 = this;
            int r0 = r5.v()
            r1 = 2
            if (r0 == r1) goto L20
            r1 = 1
            if (r0 == r1) goto L20
            r1 = 5
            if (r0 != r1) goto Le
            goto L20
        Le:
            r2 = 3
            if (r0 != r2) goto L2a
            com.bytedance.sdk.openadsdk.core.p.oq r0 = com.bytedance.sdk.openadsdk.core.v.xt()
            int r1 = r5.ol
            java.lang.String r1 = java.lang.String.valueOf(r1)
            int r1 = r0.g(r1)
            goto L2a
        L20:
            com.bytedance.sdk.openadsdk.core.p.oq r0 = com.bytedance.sdk.openadsdk.core.v.xt()
            int r0 = r0.ym()
            int r1 = r0 * 1000
        L2a:
            com.bytedance.sdk.component.utils.l r0 = r5.j
            java.lang.Runnable r2 = r5.gx
            r0.removeCallbacks(r2)
            com.bytedance.sdk.component.utils.l r0 = r5.j
            java.lang.Runnable r2 = r5.gx
            long r3 = (long) r1
            r0.postDelayed(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.video.xt.j.b():void");
    }

    public void e() {
        if (!this.tj.j(64) || cw() || r()) {
            if (this.tj.j(2) || com.bytedance.sdk.openadsdk.l.oq.j(this.m)) {
                nd();
            }
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw
    public boolean f() {
        return this.hh;
    }

    protected void ff() {
        if (com.bytedance.sdk.openadsdk.core.video.cw.j.j(this.m)) {
            int iV = v();
            boolean zJ = this.tj.j(1024);
            long jLongValue = this.tj.xt(1).longValue();
            if (zJ) {
                return;
            }
            this.tj.cw(1024);
            if (iV == 1) {
                com.bytedance.sdk.openadsdk.core.jy.cw.j(this.m, "rewarded_video", System.currentTimeMillis() - jLongValue, com.bytedance.sdk.openadsdk.m.xt.r.j(this.up));
            } else if (iV == 2) {
                com.bytedance.sdk.openadsdk.core.jy.cw.j(this.m, "fullscreen_interstitial_ad", System.currentTimeMillis() - jLongValue, com.bytedance.sdk.openadsdk.m.xt.r.j(this.up));
            }
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw
    public void g() {
        com.bykv.vk.openvk.component.video.api.j jVar = this.r;
        if (jVar != null) {
            jVar.up();
            this.r = null;
        }
        m mVar = this.up;
        if (mVar != null) {
            mVar.g();
        }
        this.j.removeCallbacks(this.gx);
        this.j.removeCallbacksAndMessages(null);
        this.f8188c = null;
        this.n = null;
    }

    public long hh() {
        return this.ff;
    }

    public int hl() {
        return com.bytedance.sdk.openadsdk.l.oq.j(this.m) ? this.wq.get() : this.rn.get();
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw
    public int jy() {
        com.bykv.vk.openvk.component.video.api.j jVar = this.r;
        if (jVar == null) {
            return 0;
        }
        return jVar.i();
    }

    public boolean k() {
        return rn() ? xq() : cw();
    }

    protected void m(boolean z) {
        if (l() && this.up != null) {
            this.j.removeCallbacks(this.gx);
            m(0);
            this.up.xt();
            this.ed = System.currentTimeMillis() - this.uf;
            this.up.up(true);
            if (uf.m(this.m)) {
                this.up.j2(this.m, this.g, true);
            } else {
                this.up.s();
            }
            ae(z);
            if (!z) {
                this.ry.set(true);
            }
            cw.j jVar = this.f8188c;
            if (jVar != null) {
                jVar.j(this.ed, com.bykv.vk.openvk.component.video.j.up.j.j(this.ae, this.ch));
            }
            qv(z);
            this.mi = true;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.j.j
    protected Map<String, Object> ol() {
        HashMap map = new HashMap();
        Map<String, Object> map2 = this.h;
        if (map2 != null) {
            for (Map.Entry<String, Object> entry : map2.entrySet()) {
                map.put(entry.getKey(), entry.getValue());
            }
        }
        for (Map.Entry<String, Object> entry2 : uf.j(this.f8186a, this.m, i()).entrySet()) {
            map.put(entry2.getKey(), entry2.getValue());
        }
        return map;
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw
    public void oq() {
        cw(-1);
        g();
    }

    public boolean q() {
        return this.e;
    }

    public boolean qb() {
        return this.ry.get();
    }

    public void ry() {
        this.j.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.xt.j.8
            @Override // java.lang.Runnable
            public void run() {
                if (kt.r(((com.bytedance.sdk.openadsdk.core.video.j.j) j.this).m) || !j.this.v_()) {
                    j jVar = j.this;
                    jVar.j(jVar.q, j.this.qb);
                    return;
                }
                if (com.bytedance.sdk.openadsdk.core.video.cw.j.j(((com.bytedance.sdk.openadsdk.core.video.j.j) j.this).m) && ((com.bytedance.sdk.openadsdk.core.video.j.j) j.this).m.zw() == 2 && j.this.v_()) {
                    return;
                }
                if (!j.this.v_()) {
                    j jVar2 = j.this;
                    jVar2.j(jVar2.q, j.this.qb);
                    return;
                }
                if (((com.bytedance.sdk.openadsdk.core.video.j.j) j.this).m != null && ((com.bytedance.sdk.openadsdk.core.video.j.j) j.this).m.ry() == 0) {
                    j jVar3 = j.this;
                    jVar3.r(jVar3.q, j.this.qb);
                } else if (((com.bytedance.sdk.openadsdk.core.video.j.j) j.this).m == null || ((com.bytedance.sdk.openadsdk.core.video.j.j) j.this).m.ry() != 2) {
                    j jVar4 = j.this;
                    jVar4.cw(jVar4.q, j.this.qb);
                } else {
                    j jVar5 = j.this;
                    jVar5.xt(jVar5.q, j.this.qb);
                }
            }
        });
    }

    public boolean sm() {
        com.bykv.vk.openvk.component.video.api.j jVar = this.r;
        return jVar != null && jVar.jy();
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw
    public void tl() {
        com.bykv.vk.openvk.component.video.api.cw.r rVar;
        m mVar = this.up;
        if (mVar != null) {
            mVar.j();
            this.up.kt();
            this.up.x();
        }
        vl.j("BaseVideoController", "resumeVideo:  mIsSurfaceValid = ", Boolean.valueOf(this.oq));
        com.bykv.vk.openvk.component.video.api.j jVar = this.r;
        if (jVar != null) {
            if (jVar.ws()) {
                if (this.oq || (((rVar = this.f) != null && rVar.ae()) || com.bytedance.sdk.openadsdk.up.j.xt(this.m))) {
                    ed();
                } else {
                    xt(this.x);
                }
                vl.j("BaseVideoController", "resumeVideo: isPaused = true , mIsSurfaceValid = ", Boolean.valueOf(this.oq));
            } else {
                this.r.j(false, this.ae, this.i);
            }
        }
        if (!this.tj.j(64) || cw() || r()) {
            if (this.tj.j(2) || com.bytedance.sdk.openadsdk.l.oq.j(this.m)) {
                nd();
            }
        }
    }

    public long up(long j) {
        long jWs = ws();
        long jWq = (j - wq()) + (jWs * ((long) hl()));
        long j2 = this.ff;
        if (jWq < j2) {
            return j2;
        }
        this.ff = jWq;
        return jWq;
    }

    public boolean xq() {
        boolean zCw = cw();
        if (!zCw || hl() >= 2) {
            return zCw;
        }
        return this.ff >= ws() - 400;
    }

    public boolean ya() {
        return this.r.g();
    }

    public void z() {
        n nVar = this.m;
        if (nVar != null) {
            new j.C0338j().xt("auto_replay").j(uf.xt(nVar)).up(this.m.fs()).r(this.m.os()).j(new com.bytedance.sdk.openadsdk.m.j.j() { // from class: com.bytedance.sdk.openadsdk.core.video.xt.j.4
                @Override // com.bytedance.sdk.openadsdk.m.j.j
                public void j(JSONObject jSONObject) throws JSONException {
                    com.bykv.vk.openvk.component.video.api.cw.cw cwVarCh;
                    JSONObject jSONObject2 = new JSONObject();
                    if (com.bytedance.sdk.openadsdk.l.oq.j(((com.bytedance.sdk.openadsdk.core.video.j.j) j.this).m)) {
                        jSONObject2.put("is_audio", 1);
                    }
                    if (((com.bytedance.sdk.openadsdk.core.video.j.j) j.this).f != null && (cwVarCh = ((com.bytedance.sdk.openadsdk.core.video.j.j) j.this).f.ch()) != null && cwVarCh.ae() > 0.0d) {
                        jSONObject2.put(cj.r, cwVarCh.ae());
                    }
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.j.j, com.bykv.vk.openvk.component.video.api.r.cw
    public boolean r() {
        if (com.bytedance.sdk.openadsdk.l.oq.j(this.m)) {
            return ((double) this.wq.get()) <= ((double) ln.av(this.m).ae());
        }
        return super.r();
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw
    public boolean cw() {
        return this.rn.get() > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cw(int i, int i2) {
        try {
            vl.j("changeVideoSize", "changeVideoSize start.......mMaterialMeta.getAdSlot()=" + this.m.rr());
            if (zz()) {
                return;
            }
            vl.j("changeVideoSize", "changeVideoSize start check condition complete ... go ..");
            int[] iArrXt = ed.xt(v.getContext());
            boolean z = false;
            boolean z2 = this.m.zw() == 1;
            float f = iArrXt[0];
            float f2 = iArrXt[1];
            float f3 = i;
            float f4 = i2;
            if (z2) {
                if (f3 > f4) {
                    j(f, f2, f3, f4, true);
                    return;
                }
            } else if (f3 < f4) {
                j(f, f2, f3, f4, false);
                return;
            }
            float f5 = f3 / f4;
            float f6 = f / f2;
            if (z2) {
                if (f6 < 0.5625f && f5 == 0.5625f) {
                    f3 = (9.0f * f2) / 16.0f;
                    f4 = f2;
                    z = true;
                }
            } else if (f6 > 1.7777778f && f5 == 1.7777778f) {
                f4 = (9.0f * f) / 16.0f;
                f3 = f;
                z = true;
            }
            vl.j("changeVideoSize", "适配后宽高：videoHeight=" + f4 + ",videoWidth=" + f3);
            if (z) {
                f = f3;
                f2 = f4;
            } else {
                vl.j("changeVideoSize", " 屏幕比例和视频比例相同，以及其他情况都按照屏幕宽高播放，videoHeight=" + f2 + "，videoWidth=" + f);
            }
            int i3 = (int) f;
            int i4 = (int) f2;
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i3, i4);
            layoutParams.addRule(13);
            Object objKc = kc();
            if ((objKc instanceof TextureView) || (objKc instanceof UpieVideoView)) {
                if (objKc instanceof TextureView) {
                    ((TextureView) objKc).setLayoutParams(layoutParams);
                } else {
                    ((UpieVideoView) objKc).setLayoutParams(layoutParams);
                }
                ViewGroup.LayoutParams layoutParams2 = this.s.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = i4;
                    layoutParams2.width = i3;
                    this.s.setLayoutParams(layoutParams2);
                }
            }
        } catch (Throwable th) {
            vl.cw("changeVideoSize", "changeSize error", th);
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw
    public void xt() {
        if (this.r != null) {
            if (!up()) {
                this.rn.getAndAdd(1);
                z();
            }
            this.wq.getAndAdd(1);
            if (!rn()) {
                this.tj.j();
                rh();
                j(0L, true);
            }
            cw(false);
            this.r.j();
        }
    }

    private void r(com.bykv.vk.openvk.component.video.api.cw.r rVar) throws Exception {
        if (rVar == null) {
            j("model is null");
            return;
        }
        this.f = rVar;
        final long jCw = cw(rVar);
        if (this.r != null) {
            n nVar = this.m;
            if (nVar != null) {
                rVar.r(String.valueOf(uf.g(nVar)));
            }
            rVar.r(1);
            this.r.j(rVar);
            this.r.j(gq());
        }
        this.uf = System.currentTimeMillis();
        if (!TextUtils.isEmpty(rVar.av())) {
            this.up.up(8);
            this.up.up(0);
            j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.xt.j.5
                @Override // java.lang.Runnable
                public void run() {
                    if (j.this.tj.r(1)) {
                        j.this.j("multi play_start");
                        return;
                    }
                    j.this.tj.j();
                    if (!j.this.rn() || !j.this.xq()) {
                        j.this.rh();
                    }
                    j.this.uf = System.currentTimeMillis();
                    ((com.bytedance.sdk.openadsdk.core.video.j.j) j.this).up.r(0);
                    if (((com.bytedance.sdk.openadsdk.core.video.j.j) j.this).r != null && ((com.bytedance.sdk.openadsdk.core.video.j.j) j.this).ae == 0) {
                        ((com.bytedance.sdk.openadsdk.core.video.j.j) j.this).r.j(true, jCw, ((com.bytedance.sdk.openadsdk.core.video.j.j) j.this).i);
                    } else if (((com.bytedance.sdk.openadsdk.core.video.j.j) j.this).r != null) {
                        ((com.bytedance.sdk.openadsdk.core.video.j.j) j.this).r.j(true, ((com.bytedance.sdk.openadsdk.core.video.j.j) j.this).ae, ((com.bytedance.sdk.openadsdk.core.video.j.j) j.this).i);
                    }
                }
            });
            return;
        }
        j("url is null");
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.j.j, com.bykv.vk.openvk.component.video.api.r.cw
    public boolean up() {
        if (com.bytedance.sdk.openadsdk.l.oq.j(this.m)) {
            return ((double) this.wq.get()) < ((double) ln.av(this.m).ae());
        }
        return super.r();
    }

    @SuppressLint({"InflateParams"})
    private void j(Context context) {
        EnumSet enumSetNoneOf = EnumSet.noneOf(xt.j.class);
        enumSetNoneOf.add(xt.j.hideCloseBtn);
        enumSetNoneOf.add(xt.j.hideBackBtn);
        m mVar = new m(context.getApplicationContext(), new LayoutVideoPlayLayoutForLive(context), true, enumSetNoneOf, this.m, this, this.la);
        this.up = mVar;
        mVar.j((com.bykv.vk.openvk.component.video.api.r.j) this);
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw
    public void up(boolean z) {
        this.z = z;
    }

    public void up(int i) {
        if (l()) {
            boolean z = i == 0 || i == 8;
            Context context = this.g.get();
            if (context instanceof Activity) {
                Activity activity = (Activity) context;
                try {
                    activity.setRequestedOrientation(i);
                } catch (Throwable unused) {
                }
                if (!z) {
                    activity.getWindow().setFlags(1024, 1024);
                } else {
                    activity.getWindow().clearFlags(1024);
                }
            }
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw
    public void ae() {
        com.bykv.vk.openvk.component.video.api.j jVar = this.r;
        if (jVar != null) {
            jVar.cw();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean tl(int i) {
        n nVar;
        int iCw = ws.cw(v.getContext());
        if (iCw != 4 && iCw != 0) {
            m();
            this.az = true;
            this.nd = false;
            m mVar = this.up;
            if (mVar != null && (nVar = this.m) != null) {
                return mVar.j(i, ln.ws(nVar), true);
            }
        } else if (iCw == 4) {
            this.az = false;
            m mVar2 = this.up;
            if (mVar2 != null) {
                mVar2.kt();
            }
        }
        return true;
    }

    public void j(long j, boolean z) {
        if (this.tj.j(2)) {
            return;
        }
        this.f8186a = j;
        oq(z);
        this.p = true;
    }

    private boolean ae(int i) {
        return this.up.cw(i);
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw
    public void xt(Map<String, Object> map) {
        this.h = map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xt(int i, int i2) {
        try {
            WeakReference<Context> weakReference = this.g;
            if (weakReference != null && weakReference.get() != null && kc() != null && this.r != null && this.m != null) {
                int[] iArrXt = ed.xt(v.getContext());
                boolean z = this.m.zw() == 1;
                float f = iArrXt[0];
                float f2 = iArrXt[1];
                float f3 = i;
                float f4 = i2;
                if (z) {
                    if (f3 > f4) {
                        j(f, f2, f3, f4, true);
                        return;
                    }
                    f2 = (f4 * f) / f3;
                } else {
                    if (f3 < f4) {
                        j(f, f2, f3, f4, false);
                        return;
                    }
                    f = (f3 * f2) / f4;
                }
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) f, (int) f2);
                layoutParams.addRule(13);
                if (this.s != null) {
                    Object objKc = kc();
                    if (objKc instanceof TextureView) {
                        ((TextureView) objKc).setLayoutParams(layoutParams);
                    } else if (objKc instanceof UpieVideoView) {
                        ((UpieVideoView) objKc).setLayoutParams(layoutParams);
                    }
                }
            }
        } catch (Throwable th) {
            vl.cw("changeVideoSize", "changeVideoSizeByWidth error", th);
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw
    public void m() {
        com.bykv.vk.openvk.component.video.api.j jVar = this.r;
        if (jVar != null) {
            jVar.cw();
        }
        if (!this.tj.j(64) || cw() || r()) {
            if (this.tj.j(2) || com.bytedance.sdk.openadsdk.l.oq.j(this.m)) {
                cw((Map<String, Object>) null);
            }
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw
    public boolean j(com.bykv.vk.openvk.component.video.api.cw.r rVar) {
        if (rVar == null) {
            j("model is null");
            return false;
        }
        com.bykv.vk.openvk.component.video.api.j jVar = this.r;
        if (jVar != null && jVar.ws()) {
            this.r.xt();
            return true;
        }
        this.f = rVar;
        rVar.av();
        if (TextUtils.isEmpty(rVar.av())) {
            vl.r("BaseVideoController", "No video info");
            j("url is null");
            return false;
        }
        this.l = (rVar.av().startsWith("http") || com.bytedance.sdk.openadsdk.core.video.cw.j.j(this.m)) ? false : true;
        this.i = rVar.qv();
        if (rVar.oq() > 0) {
            long jOq = rVar.oq();
            this.ae = jOq;
            long j = this.tl;
            if (j > jOq) {
                jOq = j;
            }
            this.tl = jOq;
        }
        m mVar = this.up;
        if (mVar != null) {
            mVar.j();
            m(8);
            this.up.ae();
            this.up.cw(rVar.tl(), rVar.g());
            this.up.cw(this.s);
        }
        try {
            if (this.r == null) {
                if (!x()) {
                    j("create video error");
                    return false;
                }
                this.r.j(this.gq);
            }
            s();
            this.ed = 0L;
            r(rVar);
            return true;
        } catch (Throwable th) {
            j(th.getMessage());
            vl.r("BaseVideoController", "create video error:" + th.getMessage());
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r(int i, int i2) {
        n nVar;
        try {
            WeakReference<Context> weakReference = this.g;
            if (weakReference != null && weakReference.get() != null && kc() != null && this.r != null && (nVar = this.m) != null) {
                boolean z = nVar.zw() == 1;
                int[] iArrXt = ed.xt(v.getContext());
                j(iArrXt[0], iArrXt[1], i, i2, z);
            }
        } catch (Throwable unused) {
        }
    }

    protected void m(int i) {
        Object obj;
        if (this.g == null || !com.bytedance.sdk.openadsdk.core.video.cw.j.j(this.m) || this.g.get() == null || (obj = (Context) this.g.get()) == null || !(obj instanceof com.bytedance.sdk.openadsdk.core.tl.xt)) {
            return;
        }
        ((com.bytedance.sdk.openadsdk.core.tl.xt) obj).j(i == 0);
    }

    private void cw(long j, long j2) {
        if (rn()) {
            final int iTz = this.m.tz();
            if (xt(iTz)) {
                long jWq = wq();
                if (k() && j >= jWq - 200 && this.ry.get() && Math.abs(j - j2) > 200) {
                    this.ry.set(false);
                    this.j.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.xt.j.6
                        @Override // java.lang.Runnable
                        public void run() {
                            j.this.m(true);
                            if (iTz == 8) {
                                j.this.i().r();
                            }
                        }
                    });
                }
            }
        }
        up(j);
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.j
    public void r(com.bykv.vk.openvk.component.video.api.r.xt xtVar, View view) {
        if (this.kt) {
            g(false);
            m mVar = this.up;
            if (mVar != null) {
                mVar.xt(this.s);
            }
            up(1);
            return;
        }
        j(1);
        j(true, 3);
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.j
    public void xt(com.bykv.vk.openvk.component.video.api.r.xt xtVar, int i) {
        m mVar = this.up;
        if (mVar != null) {
            mVar.m();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xt(long j, long j2) {
        this.ae = j;
        this.ch = j2;
        this.up.j(j, j2);
        int iJ = com.bykv.vk.openvk.component.video.j.up.j.j(j, j2);
        if (!cw() && !r()) {
            this.up.xt(iJ);
        } else {
            this.up.xt(100);
        }
        cw(j, j2);
        try {
            cw.j jVar = this.f8188c;
            if (jVar != null) {
                jVar.j(j, j2);
            }
            InterfaceC0371j interfaceC0371j = this.n;
            if (interfaceC0371j != null) {
                interfaceC0371j.j(j, j2);
            }
        } catch (Throwable th) {
            vl.cw("BaseVideoController", "onProgressUpdate error: ", th);
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.j
    public void cw(com.bykv.vk.openvk.component.video.api.r.xt xtVar, View view) {
        m mVar = this.up;
        if (mVar != null) {
            mVar.g();
        }
        j(1);
        j(true, 3);
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw
    public void j(cw.xt xtVar) {
        this.rh = new WeakReference<>(xtVar);
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw
    public void j(cw.j jVar) {
        this.f8188c = jVar;
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.j
    public void xt(com.bykv.vk.openvk.component.video.api.r.xt xtVar, View view) {
        xt(xtVar, view, false, false);
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw
    public void j(Map<String, Object> map) {
        com.bykv.vk.openvk.component.video.api.j jVar = this.r;
        if (jVar != null) {
            jVar.cw();
        }
        if (!this.tj.j(64) || cw() || r()) {
            if (this.tj.j(2) || com.bytedance.sdk.openadsdk.l.oq.j(this.m)) {
                cw(map);
            }
        }
    }

    public void xt(com.bykv.vk.openvk.component.video.api.r.xt xtVar, View view, boolean z, boolean z2) {
        if (l()) {
            g(!this.kt);
            if (this.g.get() instanceof Activity) {
                if (this.kt) {
                    up(z ? 8 : 0);
                    m mVar = this.up;
                    if (mVar != null) {
                        mVar.j(this.s);
                        this.up.cw(false);
                    }
                } else {
                    up(1);
                    m mVar2 = this.up;
                    if (mVar2 != null) {
                        mVar2.xt(this.s);
                        this.up.cw(false);
                    }
                }
                WeakReference<cw.xt> weakReference = this.rh;
                cw.xt xtVar2 = weakReference != null ? weakReference.get() : null;
                if (xtVar2 != null) {
                    xtVar2.j(this.kt);
                }
            }
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw
    public void j(long j) {
        this.ae = Math.max(j, i().mi());
        this.tl = Math.max(this.tl, qv());
        m mVar = this.up;
        if (mVar != null) {
            mVar.j();
        }
        com.bykv.vk.openvk.component.video.api.j jVar = this.r;
        if (jVar != null) {
            jVar.j(false, this.ae, this.i);
            this.r.j(this.ae);
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw
    public void j(boolean z, int i) {
        cw(i);
        g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(int i, int i2) {
        ViewGroup viewGroup;
        try {
            if (kc() != null && this.r != null && (viewGroup = this.s) != null) {
                float f = i;
                float f2 = i2;
                float width = viewGroup.getWidth();
                float f3 = f / (width * 1.0f);
                float height = this.s.getHeight();
                if (f3 <= f2 / (height * 1.0f)) {
                    width = f * (height / (f2 * 1.0f));
                } else {
                    height = f2 * (width / (f * 1.0f));
                }
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) width, (int) height);
                layoutParams.addRule(13);
                Object objKc = kc();
                if (objKc instanceof TextureView) {
                    ((TextureView) objKc).setLayoutParams(layoutParams);
                } else if (objKc instanceof UpieVideoView) {
                    ((UpieVideoView) objKc).setLayoutParams(layoutParams);
                }
            }
        } catch (Throwable th) {
            vl.cw("changeVideoSize", "changeVideoSizeSupportInteraction error", th);
        }
    }

    private void xt(long j, boolean z) {
        if (this.r == null) {
            return;
        }
        if (z) {
            aq();
        }
        this.r.j(j);
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw
    public void xt(com.bykv.vk.openvk.component.video.api.cw.r rVar) {
        this.f = rVar;
    }

    private void j(float f, float f2, float f3, float f4, boolean z) {
        RelativeLayout.LayoutParams layoutParams;
        if (f3 <= 0.0f || f4 <= 0.0f) {
            try {
                f3 = ln.r(this.m);
                f4 = ln.cw(this.m);
            } catch (Throwable unused) {
                return;
            }
        }
        if (f4 > 0.0f && f3 > 0.0f) {
            if (z) {
                if (f3 < f4) {
                    return;
                }
                layoutParams = new RelativeLayout.LayoutParams((int) f, (int) ((f4 * f) / f3));
            } else if (f3 > f4) {
                return;
            } else {
                layoutParams = new RelativeLayout.LayoutParams((int) ((f3 * f2) / f4), (int) f2);
            }
            layoutParams.addRule(13);
            Object objKc = kc();
            if (objKc instanceof TextureView) {
                ((TextureView) objKc).setLayoutParams(layoutParams);
            } else if (objKc instanceof UpieVideoView) {
                ((UpieVideoView) objKc).setLayoutParams(layoutParams);
            }
            this.e = true;
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.j
    public void j(com.bykv.vk.openvk.component.video.api.r.xt xtVar, View view) {
        if (this.r == null || !l()) {
            return;
        }
        if (this.r.jy()) {
            m();
            this.up.xt(true, false);
            this.up.m();
            return;
        }
        if (!this.r.ws()) {
            m mVar = this.up;
            if (mVar != null) {
                mVar.cw(this.s);
            }
            j(this.ae);
            m mVar2 = this.up;
            if (mVar2 != null) {
                mVar2.xt(false, false);
                return;
            }
            return;
        }
        tl();
        m mVar3 = this.up;
        if (mVar3 != null) {
            mVar3.xt(false, false);
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.j
    public void j(com.bykv.vk.openvk.component.video.api.r.xt xtVar, int i) {
        if (this.r == null) {
            return;
        }
        xt(this.ya, ae(i));
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.j
    public void j(com.bykv.vk.openvk.component.video.api.r.xt xtVar, int i, boolean z) {
        if (l()) {
            long j = (long) (((((long) i) * r0) * 1.0f) / 100.0f);
            if (this.ch > 0) {
                this.ya = (int) j;
            } else {
                this.ya = 0L;
            }
            m mVar = this.up;
            if (mVar != null) {
                mVar.j(this.ya);
            }
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.j
    public void j(com.bykv.vk.openvk.component.video.api.r.xt xtVar, View view, boolean z, boolean z2) {
        if (this.vl) {
            m();
        }
        if (z && !this.vl && !ya()) {
            this.up.xt(!sm(), false);
            this.up.j(z2, true, false);
        }
        com.bykv.vk.openvk.component.video.api.j jVar = this.r;
        if (jVar != null && jVar.jy()) {
            this.up.m();
            this.up.up();
        } else {
            this.up.m();
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.j
    public void j() {
        m mVar = this.up;
        if (mVar != null) {
            mVar.up();
            this.up.j();
        }
        m mVar2 = this.up;
        if (mVar2 != null) {
            mVar2.x();
        }
        j(-1L);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.xt
    public void j(az.j jVar, String str) {
        int i = AnonymousClass9.j[jVar.ordinal()];
        if (i == 1) {
            m();
            return;
        }
        if (i == 2) {
            j(true, 3);
        } else {
            if (i != 3) {
                return;
            }
            tl();
            this.az = false;
            this.nd = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(Context context, int i) {
        if (l() && this.sm != i) {
            if (!this.nd) {
                tl.xt().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.xt.j.7
                    @Override // java.lang.Runnable
                    public void run() {
                        j.this.tl(2);
                    }
                });
            }
            this.sm = i;
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw
    public void j(int i) {
        if (com.bytedance.sdk.openadsdk.core.video.cw.j.j(this.m)) {
            int iV = v();
            long jCurrentTimeMillis = System.currentTimeMillis() - this.hl;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("close_reason", Integer.valueOf(i));
                jSONObject.putOpt("buffer_count", Integer.valueOf(jy()));
                jSONObject.putOpt("buffer_time", Long.valueOf(vl()));
            } catch (Exception e) {
                vl.j(e);
            }
            if (!this.tj.j(512)) {
                this.tj.cw(512);
                if (iV == 1) {
                    com.bytedance.sdk.openadsdk.core.jy.cw.j(this.m, "rewarded_video", jCurrentTimeMillis, jSONObject, com.bytedance.sdk.openadsdk.m.xt.r.j(this.up));
                } else if (iV == 2) {
                    com.bytedance.sdk.openadsdk.core.jy.cw.j(this.m, "fullscreen_interstitial_ad", jCurrentTimeMillis, jSONObject, com.bytedance.sdk.openadsdk.m.xt.r.j(this.up));
                }
            }
            if (com.bytedance.sdk.openadsdk.core.video.cw.j.j(this.m)) {
                if (com.bytedance.sdk.openadsdk.core.live.xt.j().j(this.m)) {
                    com.bytedance.sdk.openadsdk.core.live.xt.j().j(LiveMetrics.EVENT_LIVESDK_LIVE_WINDOW_DURATION_V2, this.m, jCurrentTimeMillis);
                } else {
                    com.bytedance.sdk.openadsdk.core.video.cw.j.j(LiveMetrics.EVENT_LIVESDK_LIVE_WINDOW_DURATION_V2, this.m, jCurrentTimeMillis);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(int i, String str) {
        if (com.bytedance.sdk.openadsdk.core.video.cw.j.j(this.m)) {
            int iV = v();
            if (iV == 1) {
                com.bytedance.sdk.openadsdk.core.jy.cw.j(this.m, "rewarded_video", i, str, com.bytedance.sdk.openadsdk.m.xt.r.j(this.up));
            } else if (iV == 2) {
                com.bytedance.sdk.openadsdk.core.jy.cw.j(this.m, "fullscreen_interstitial_ad", i, str, com.bytedance.sdk.openadsdk.m.xt.r.j(this.up));
            }
        }
    }

    public void j(InterfaceC0371j interfaceC0371j) {
        this.n = interfaceC0371j;
    }
}
