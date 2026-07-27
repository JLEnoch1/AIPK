package com.bytedance.sdk.openadsdk.core.video.nativevideo;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.core.view.ViewCompat;
import com.bykv.vk.openvk.component.video.api.j;
import com.bykv.vk.openvk.component.video.api.r.cw;
import com.bykv.vk.openvk.component.video.api.r.xt;
import com.bytedance.android.metrics.LiveMetrics;
import com.bytedance.sdk.component.utils.ch;
import com.bytedance.sdk.component.utils.kt;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.component.utils.tl;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.component.utils.ws;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.multipro.xt.j;
import com.bytedance.sdk.openadsdk.core.rn.ed;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.kc;
import com.bytedance.sdk.openadsdk.core.tj.ln;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.v;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView;
import com.bytedance.sdk.openadsdk.core.widget.az;
import com.bytedance.sdk.openadsdk.i.cw.xt.jy;
import com.bytedance.sdk.openadsdk.l.oq;
import com.bytedance.sdk.openadsdk.m.cw.i;
import com.bytedance.sdk.openadsdk.res.layout.TTViewStub;
import com.bytedance.sdk.openadsdk.res.layout.video.LayoutVideoDetail;
import com.bytedance.sdk.openadsdk.upie.video.lottie.UpieVideoView;
import com.bytedance.sdk.openadsdk.widget.TTProgressBar;
import com.umeng.analytics.pro.cj;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class r extends com.bytedance.sdk.openadsdk.core.video.j.j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f8182b;
    private int e;
    private boolean gq;
    private final boolean h;
    private int k;
    private String la;
    private WeakReference<cw.r> n;
    private WeakReference<j> nd;
    private int ol;
    private cw.j p;
    private Map<String, Object> q;
    private int rh;
    private boolean rn;
    private ViewGroup s;
    private long sm;
    private WeakReference<cw.xt> wq;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f8181a = 0;
    private long l = 0;
    private boolean uf = false;
    private boolean ed = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f8183c = true;
    private volatile boolean gx = false;
    private int hh = 0;
    private boolean z = false;
    private boolean hl = true;
    private j.InterfaceC0183j qb = new j.InterfaceC0183j() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.r.1
        @Override // com.bykv.vk.openvk.component.video.api.j.InterfaceC0183j
        public void cw(com.bykv.vk.openvk.component.video.api.j jVar) {
            r.this.kc();
        }

        @Override // com.bykv.vk.openvk.component.video.api.j.InterfaceC0183j
        public void j(com.bykv.vk.openvk.component.video.api.j jVar) {
            ((com.bytedance.sdk.openadsdk.core.video.j.j) r.this).j.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.r.1.1
                @Override // java.lang.Runnable
                public void run() {
                    r.this.e();
                }
            });
            r.this.j(4);
            r.this.cw(4);
        }

        @Override // com.bykv.vk.openvk.component.video.api.j.InterfaceC0183j
        public void xt(com.bykv.vk.openvk.component.video.api.j jVar) {
            if (!r.this.h || oq.j(((com.bytedance.sdk.openadsdk.core.video.j.j) r.this).m)) {
                r.this.xq();
            }
            ((com.bytedance.sdk.openadsdk.core.video.j.j) r.this).j.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.r.1.3
                @Override // java.lang.Runnable
                public void run() {
                    if (r.this.n != null && r.this.n.get() != null) {
                        ((cw.r) r.this.n.get()).p_();
                    }
                    if (((com.bytedance.sdk.openadsdk.core.video.j.j) r.this).up != null && (!r.this.k() || !v.xt().px())) {
                        ((com.bytedance.sdk.openadsdk.core.video.j.j) r.this).up.xt();
                    }
                    ((com.bytedance.sdk.openadsdk.core.video.j.j) r.this).j.removeCallbacks(r.this.ch);
                }
            });
        }

        @Override // com.bykv.vk.openvk.component.video.api.j.InterfaceC0183j
        public void xt(com.bykv.vk.openvk.component.video.api.j jVar, int i) {
        }

        @Override // com.bykv.vk.openvk.component.video.api.j.InterfaceC0183j
        public void j(com.bykv.vk.openvk.component.video.api.j jVar, long j2) {
            ((com.bytedance.sdk.openadsdk.core.video.j.j) r.this).j.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.r.1.2
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.video.j.j) r.this).up != null) {
                        if (r.this.k() && v.xt().px()) {
                            ((com.bytedance.sdk.openadsdk.core.video.j.j) r.this).up.a();
                        } else {
                            ((com.bytedance.sdk.openadsdk.core.video.j.j) r.this).up.xt();
                        }
                        ((com.bytedance.sdk.openadsdk.core.video.j.j) r.this).j.removeCallbacks(r.this.ch);
                        r.this.z = false;
                    }
                    if (r.this.nd != null && r.this.nd.get() != null) {
                        ((j) r.this.nd.get()).C_();
                    }
                    ((com.bytedance.sdk.openadsdk.core.video.j.j) r.this).j.removeCallbacks(r.this.ch);
                }
            });
            r.this.xq();
            r.this.f8182b = System.currentTimeMillis();
            r.this.rr();
        }

        @Override // com.bykv.vk.openvk.component.video.api.j.InterfaceC0183j
        public void j(com.bykv.vk.openvk.component.video.api.j jVar, final com.bykv.vk.openvk.component.video.api.cw.xt xtVar) {
            ((com.bytedance.sdk.openadsdk.core.video.j.j) r.this).j.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.r.1.4
                /* JADX WARN: Removed duplicated region for block: B:27:0x00d6  */
                /* JADX WARN: Removed duplicated region for block: B:30:0x00eb  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void run() {
                    int iJ = xtVar.j();
                    int iXt = xtVar.xt();
                    r.this.j(iJ, iXt, xtVar.cw(), (JSONArray) null);
                    vl.r("NativeVideoController", "CALLBACK_ON_ERROR、、before isVideoPlaying、、、、、");
                    if (!r.this.hh() || iXt == -1004) {
                        vl.r("NativeVideoController", "出错后 errorcode,extra、、、、、、、" + iJ + Constants.ACCEPT_TIME_SEPARATOR_SP + iXt);
                        if (!r.this.r(iJ, iXt) && !com.bytedance.sdk.openadsdk.core.video.cw.j.j(((com.bytedance.sdk.openadsdk.core.video.j.j) r.this).m)) {
                            if (iJ == 1 && (iXt == -19 || iXt == -38)) {
                                if (((com.bytedance.sdk.openadsdk.core.video.j.j) r.this).up != null) {
                                    ((com.bytedance.sdk.openadsdk.core.video.j.j) r.this).up.j2(((com.bytedance.sdk.openadsdk.core.video.j.j) r.this).m, ((com.bytedance.sdk.openadsdk.core.video.j.j) r.this).g, false);
                                }
                            }
                            if (((com.bytedance.sdk.openadsdk.core.video.j.j) r.this).up != null) {
                                ((com.bytedance.sdk.openadsdk.core.video.j.j) r.this).up.xt();
                            }
                            if (r.this.p != null) {
                                r.this.p.xt(r.this.l, com.bykv.vk.openvk.component.video.j.up.j.j(((com.bytedance.sdk.openadsdk.core.video.j.j) r.this).ae, ((com.bytedance.sdk.openadsdk.core.video.j.j) r.this).av));
                            }
                            if (r.this.n != null || r.this.n.get() == null || r.this.hh()) {
                                return;
                            }
                            ((cw.r) r.this.n.get()).j(iJ, iXt);
                            return;
                        }
                        vl.r("NativeVideoController", "出错后展示结果页、、、、、、、");
                        if (((com.bytedance.sdk.openadsdk.core.video.j.j) r.this).up != null) {
                            ((com.bytedance.sdk.openadsdk.core.video.j.j) r.this).up.j2(((com.bytedance.sdk.openadsdk.core.video.j.j) r.this).m, ((com.bytedance.sdk.openadsdk.core.video.j.j) r.this).g, false);
                        }
                        r.this.cw(true);
                        r.this.oq();
                        if (((com.bytedance.sdk.openadsdk.core.video.j.j) r.this).up != null) {
                        }
                        if (r.this.p != null) {
                        }
                        if (r.this.n != null) {
                        }
                    }
                }
            });
            r.this.j(xtVar.j(), xtVar.cw());
        }

        @Override // com.bykv.vk.openvk.component.video.api.j.InterfaceC0183j
        public void j(com.bykv.vk.openvk.component.video.api.j jVar, boolean z) {
            ((com.bytedance.sdk.openadsdk.core.video.j.j) r.this).j.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.r.1.5
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.video.j.j) r.this).up != null) {
                        ((com.bytedance.sdk.openadsdk.core.video.j.j) r.this).up.xt();
                    }
                }
            });
        }

        @Override // com.bykv.vk.openvk.component.video.api.j.InterfaceC0183j
        public void j(com.bykv.vk.openvk.component.video.api.j jVar, final int i, final int i2) {
            ((com.bytedance.sdk.openadsdk.core.video.j.j) r.this).j.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.r.1.6
                @Override // java.lang.Runnable
                public void run() {
                    r.this.xt(i, i2);
                }
            });
        }

        @Override // com.bykv.vk.openvk.component.video.api.j.InterfaceC0183j
        public void j(com.bykv.vk.openvk.component.video.api.j jVar, int i, int i2, int i3) {
            ((com.bytedance.sdk.openadsdk.core.video.j.j) r.this).j.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.r.1.7
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.video.j.j) r.this).up != null) {
                        ((com.bytedance.sdk.openadsdk.core.video.j.j) r.this).up.v();
                        ((com.bytedance.sdk.openadsdk.core.video.j.j) r.this).j.postDelayed(r.this.ch, 8000L);
                        r.this.z = true;
                    }
                }
            });
        }

        @Override // com.bykv.vk.openvk.component.video.api.j.InterfaceC0183j
        public void j(com.bykv.vk.openvk.component.video.api.j jVar, int i) {
            ((com.bytedance.sdk.openadsdk.core.video.j.j) r.this).j.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.r.1.8
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.video.j.j) r.this).up != null) {
                        ((com.bytedance.sdk.openadsdk.core.video.j.j) r.this).up.xt();
                    }
                    ((com.bytedance.sdk.openadsdk.core.video.j.j) r.this).j.removeCallbacks(r.this.ch);
                    r.this.z = false;
                }
            });
        }

        @Override // com.bykv.vk.openvk.component.video.api.j.InterfaceC0183j
        public void j(com.bykv.vk.openvk.component.video.api.j jVar, final long j2, final long j3) {
            if (Math.abs(j2 - ((com.bytedance.sdk.openadsdk.core.video.j.j) r.this).ae) < 50) {
                return;
            }
            ((com.bytedance.sdk.openadsdk.core.video.j.j) r.this).j.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.r.1.9
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.video.j.j) r.this).v != null) {
                        ((com.bytedance.sdk.openadsdk.core.video.j.j) r.this).v.j(j2, j3);
                    }
                    r.this.xt(j2, j3);
                }
            });
        }

        @Override // com.bykv.vk.openvk.component.video.api.j.InterfaceC0183j
        public void j(com.bykv.vk.openvk.component.video.api.j jVar, JSONObject jSONObject, String str) {
            if (com.bytedance.sdk.openadsdk.core.oq.i().z()) {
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
            com.bytedance.sdk.openadsdk.core.jy.cw.j((Context) ((com.bytedance.sdk.openadsdk.core.video.j.j) r.this).g.get(), ((com.bytedance.sdk.openadsdk.core.video.j.j) r.this).m, r.this.la, "pangle_live_sdk_monitor", jSONObject);
        }
    };
    private int ya = 0;
    Runnable ch = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.r.4
        @Override // java.lang.Runnable
        public void run() {
            if (((com.bytedance.sdk.openadsdk.core.video.j.j) r.this).up != null) {
                ((com.bytedance.sdk.openadsdk.core.video.j.j) r.this).up.j2(((com.bytedance.sdk.openadsdk.core.video.j.j) r.this).m, ((com.bytedance.sdk.openadsdk.core.video.j.j) r.this).g, false);
                ((com.bytedance.sdk.openadsdk.core.video.j.j) r.this).up.xt();
                r.this.cw(true);
                vl.r("NativeVideoController", "出错后展示结果页、、、、、、、showAdCard");
            }
        }
    };
    private final ch.j xq = new ch.j() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.r.6
        @Override // com.bytedance.sdk.component.utils.ch.j
        public void j(Context context, Intent intent, boolean z, int i) {
            r.this.cw(context, i);
        }
    };
    private boolean ff = false;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.video.nativevideo.r$9, reason: invalid class name */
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

    public interface j {
        void C_();

        void g();

        void j(int i);
    }

    public r(Context context, ViewGroup viewGroup, n nVar, String str, boolean z, boolean z2, boolean z3) {
        this.la = "embeded_ad";
        this.gq = false;
        this.rn = true;
        this.rh = 0;
        this.ol = 0;
        this.k = 1;
        this.k = ws.cw(context);
        j(z);
        this.la = str;
        try {
            this.rh = viewGroup.getWidth();
            this.ol = viewGroup.getHeight();
        } catch (Throwable unused) {
        }
        this.s = viewGroup;
        this.g = new WeakReference<>(context);
        this.m = nVar;
        j(context);
        this.h = true;
        this.gq = z2;
        this.rn = z3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean r(int i, int i2) {
        boolean z = i == -1010 || i == -1007 || i == -1004 || i == -110 || i == 100 || i == 200 || i == 60008;
        if (i2 == 1 || i2 == 700 || i2 == 800) {
            return true;
        }
        return z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.j.j
    public boolean a() {
        return true;
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw
    public boolean cw() {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.j.j, com.bykv.vk.openvk.component.video.api.r.cw
    public boolean r() {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.j.j, com.bykv.vk.openvk.component.video.api.r.cw
    public boolean up() {
        return false;
    }

    private void aq() {
        m mVar = this.up;
        if (mVar != null) {
            mVar.r(0);
            this.up.j(false, false);
            this.up.cw(false);
            this.up.up();
            this.up.ae();
        }
    }

    private boolean b() {
        n nVar = this.m;
        if (com.bytedance.sdk.openadsdk.up.j.xt(nVar)) {
            com.bykv.vk.openvk.component.video.api.renderview.xt xtVarV = v();
            if (xtVarV == null) {
                if (this.qb != null) {
                    StringBuilder sb = new StringBuilder("创建lottie播放器时，iRenderView为null, mediaLayout is null: ");
                    sb.append(this.up == null);
                    this.qb.j((com.bykv.vk.openvk.component.video.api.j) null, new com.bykv.vk.openvk.component.video.api.cw.xt(60008, 10005, sb.toString()));
                }
                vl.r("tag_video_play", "[video] invoke NativeVideoController#playVideo error: iRenderView为null");
                return false;
            }
            this.r = new com.bytedance.sdk.openadsdk.upie.video.lottie.j(xtVarV, com.bytedance.sdk.openadsdk.up.j.g(nVar), new com.bykv.vk.openvk.component.video.j.r.r(String.valueOf(uf.tl(this.m))), ln.i(nVar));
        } else if (com.bytedance.sdk.openadsdk.up.j.cw(nVar)) {
            com.bykv.vk.openvk.component.video.api.renderview.xt xtVarV2 = v();
            if (xtVarV2 == null) {
                if (this.qb != null) {
                    StringBuilder sb2 = new StringBuilder("创建Upie播放器时，iRenderView为null, mediaLayout is null: ");
                    sb2.append(this.up == null);
                    this.qb.j((com.bykv.vk.openvk.component.video.api.j) null, new com.bykv.vk.openvk.component.video.api.cw.xt(60008, 10005, sb2.toString()));
                }
                vl.r("tag_video_play", "[video] invoke NativeVideoController#playVideo error: iRenderView为null");
                return false;
            }
            int iTl = uf.tl(this.m);
            this.r = new com.bytedance.sdk.openadsdk.upie.video.lottie.xt((h.r() && this.f.w() == 1) ? new com.bytedance.sdk.component.vl.xt.xt(v.getContext(), String.valueOf(iTl)) : new com.bykv.vk.openvk.component.video.j.r.r(String.valueOf(iTl)), com.bytedance.sdk.openadsdk.up.j.g(nVar), xtVarV2);
        } else {
            int iTl2 = uf.tl(this.m);
            if (com.bytedance.sdk.openadsdk.core.video.cw.j.j(this.m)) {
                this.r = new com.bytedance.sdk.component.vl.j.j(v.getContext(), a(), (long) ln.m(this.m), v.xt().pz(), null);
            } else if (h.r() && this.f.w() == 1) {
                this.r = new com.bytedance.sdk.component.vl.xt.xt(v.getContext(), String.valueOf(iTl2));
            } else {
                this.r = new com.bykv.vk.openvk.component.video.j.r.r(String.valueOf(iTl2));
            }
        }
        return true;
    }

    private boolean cw(int i, int i2) {
        return i < i2 && ry();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        m mVar;
        this.ya++;
        if (l() && (mVar = this.up) != null) {
            mVar.xt();
            cw.j jVar = this.p;
            if (jVar != null) {
                jVar.j(this.l, com.bykv.vk.openvk.component.video.j.up.j.j(this.ae, this.av));
            }
            this.l = System.currentTimeMillis() - this.f8181a;
            this.up.up(true);
            boolean zJ = com.bytedance.sdk.openadsdk.core.video.cw.j.j(this.m);
            int iYa = this.m.ya();
            boolean z = iYa <= 0;
            boolean z2 = !z && this.ya >= iYa;
            boolean zCw = uf.cw(this.m);
            if (!zCw || z2 || zJ) {
                this.up.j2(this.m, this.g, true);
            }
            if (!this.tj.j(64) || q() || qb()) {
                this.tj.cw(64);
                long j2 = this.av;
                xt(j2, j2);
                long j3 = this.av;
                this.ae = j3;
                this.tl = j3;
                i.j jVar2 = new i.j();
                jVar2.j(qv());
                jVar2.cw(ws());
                jVar2.xt(vl());
                jVar2.m(jy());
                com.bytedance.sdk.openadsdk.m.xt.r.r(this.up, jVar2);
            }
            if (!this.vl && this.kt) {
                up(this.up, null);
            }
            this.mi = true;
            if (zJ) {
                return;
            }
            if (zCw && (z || this.ya < iYa)) {
                ch();
                return;
            }
            if (!(oq.j(this.m) && (((ws() / 1000) > 10L ? 1 : ((ws() / 1000) == 10L ? 0 : -1)) < 0)) || this.ya >= 2) {
                return;
            }
            ch();
        }
    }

    private boolean ff() {
        kc kcVarBw;
        if (!k()) {
            return false;
        }
        n nVar = this.m;
        return nVar == null || (kcVarBw = nVar.bw()) == null || kcVarBw.j() != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean k() {
        return TextUtils.equals(this.la, "splash_ad") || TextUtils.equals(this.la, "cache_splash_ad");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kc() {
        m mVar;
        if (!this.gx || (mVar = this.up) == null || mVar.cw() == null) {
            return;
        }
        this.gx = false;
        this.up.cw().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.r.5
            @Override // java.lang.Runnable
            public void run() {
                if (((com.bytedance.sdk.openadsdk.core.video.j.j) r.this).f == null) {
                    return;
                }
                ((com.bytedance.sdk.openadsdk.core.video.j.j) r.this).f.xt(((com.bytedance.sdk.openadsdk.core.video.j.j) r.this).m.fs());
                ((com.bytedance.sdk.openadsdk.core.video.j.j) r.this).f.xt(r.this.rh);
                ((com.bytedance.sdk.openadsdk.core.video.j.j) r.this).f.cw(r.this.ol);
                ((com.bytedance.sdk.openadsdk.core.video.j.j) r.this).f.j((List<String>) null);
                ((com.bytedance.sdk.openadsdk.core.video.j.j) r.this).f.cw(((com.bytedance.sdk.openadsdk.core.video.j.j) r.this).m.os());
                ((com.bytedance.sdk.openadsdk.core.video.j.j) r.this).f.j(0L);
                ((com.bytedance.sdk.openadsdk.core.video.j.j) r.this).f.xt(r.this.mi());
                ((com.bytedance.sdk.openadsdk.core.video.j.j) r.this).f.j(((com.bytedance.sdk.openadsdk.core.video.j.j) r.this).f.up());
                r rVar = r.this;
                rVar.j(((com.bytedance.sdk.openadsdk.core.video.j.j) rVar).f);
                r.this.cw(false);
            }
        });
    }

    private boolean q() {
        return this.ya > 0 && uf.cw(this.m);
    }

    private boolean qb() {
        return this.ya > 0 && oq.j(this.m);
    }

    private void r(com.bykv.vk.openvk.component.video.api.cw.r rVar) {
        if (rVar == null) {
            j("model is null");
            return;
        }
        final long jCw = cw(rVar);
        if (this.r != null) {
            n nVar = this.m;
            if (nVar != null) {
                rVar.r(String.valueOf(uf.g(nVar)));
            }
            rVar.r(0);
            this.r.j(rVar);
            this.r.j(gq());
        }
        this.f8181a = System.currentTimeMillis();
        if (TextUtils.isEmpty(rVar.av())) {
            j("url is null");
        } else {
            m mVar = this.up;
            if (mVar != null) {
                mVar.up(8);
                this.up.up(0);
            }
            boolean zCw = uf.cw(this.m);
            m mVar2 = this.up;
            boolean zXt = mVar2 != null ? com.bytedance.sdk.openadsdk.core.uf.xt(mVar2.j, 50, 9) : true;
            Runnable runnable = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.r.3
                @Override // java.lang.Runnable
                public void run() {
                    r.this.tj.j();
                    r.this.rh();
                    r.this.f8181a = System.currentTimeMillis();
                    if (((com.bytedance.sdk.openadsdk.core.video.j.j) r.this).up != null) {
                        ((com.bytedance.sdk.openadsdk.core.video.j.j) r.this).up.r(0);
                    }
                    if (((com.bytedance.sdk.openadsdk.core.video.j.j) r.this).r != null && ((com.bytedance.sdk.openadsdk.core.video.j.j) r.this).ae == 0) {
                        ((com.bytedance.sdk.openadsdk.core.video.j.j) r.this).r.j(true, jCw, ((com.bytedance.sdk.openadsdk.core.video.j.j) r.this).i);
                    } else if (((com.bytedance.sdk.openadsdk.core.video.j.j) r.this).r != null) {
                        ((com.bytedance.sdk.openadsdk.core.video.j.j) r.this).r.j(true, ((com.bytedance.sdk.openadsdk.core.video.j.j) r.this).ae, ((com.bytedance.sdk.openadsdk.core.video.j.j) r.this).i);
                    }
                }
            };
            if (!zCw || zXt) {
                j(runnable);
            } else {
                xt(runnable);
                tl(true);
                WeakReference<j> weakReference = this.nd;
                if (weakReference != null && weakReference.get() != null) {
                    this.nd.get().g();
                }
            }
        }
        if (this.vl) {
            z();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void rr() {
        if (com.bytedance.sdk.openadsdk.core.video.cw.j.j(this.m) && !TextUtils.isEmpty(this.la)) {
            boolean zJ = this.tj.j(1024);
            long jLongValue = this.tj.xt(1).longValue();
            if (zJ) {
                return;
            }
            this.tj.cw(1024);
            if (this.la.equals("embeded_ad")) {
                com.bytedance.sdk.openadsdk.core.jy.cw.j(this.m, "embeded_ad", System.currentTimeMillis() - jLongValue, com.bytedance.sdk.openadsdk.m.xt.r.j(this.up));
            } else if (this.la.equals("draw_ad")) {
                com.bytedance.sdk.openadsdk.core.jy.cw.j(this.m, "draw_ad", System.currentTimeMillis() - jLongValue, com.bytedance.sdk.openadsdk.m.xt.r.j(this.up));
            }
        }
    }

    private boolean ry() {
        n nVar = this.m;
        return nVar != null && nVar.ry() == 1 && "draw_ad".equals(this.la) && this.s != null;
    }

    private void sm() {
        com.bykv.vk.openvk.component.video.api.cw.r rVar;
        vl.j("NativeVideoController", "resumeVideo:  mIsSurfaceValid = ", Boolean.valueOf(this.oq));
        com.bykv.vk.openvk.component.video.api.j jVar = this.r;
        if (jVar != null) {
            if (jVar.ws() && !ya()) {
                if (this.oq || (((rVar = this.f) != null && rVar.ae()) || com.bytedance.sdk.openadsdk.up.j.xt(this.m))) {
                    ed();
                } else {
                    xt(this.x);
                }
                vl.j("NativeVideoController", "resumeVideo: isPaused = true , mIsSurfaceValid = ", Boolean.valueOf(this.oq));
            } else if (ya()) {
                this.ae = com.bytedance.sdk.openadsdk.core.oq.i().k();
                com.bytedance.sdk.openadsdk.core.oq.i().j(-1L);
                this.r.j(this.ae);
                this.r.xt();
            } else {
                this.r.j(false, this.ae, this.i);
            }
        }
        if (this.tj.j(2)) {
            i.j jVar2 = new i.j();
            jVar2.j(qv());
            jVar2.cw(ws());
            jVar2.xt(vl());
            xt(w(), jVar2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xq() {
        if (!this.tj.j(2) || q()) {
            i.j jVar = new i.j();
            if (k()) {
                this.f8183c = true;
            }
            jVar.xt(this.f8183c);
            jVar.cw(ws());
            this.tj.cw(2);
            com.bytedance.sdk.openadsdk.m.xt.r.j(this.up, jVar);
        }
    }

    private boolean ya() {
        return this.vl && com.bytedance.sdk.openadsdk.core.oq.i().k() > 0;
    }

    private void zz() {
        if (l()) {
            g(!this.kt);
            if (this.g.get() instanceof Activity) {
                m mVar = this.up;
                if (mVar != null) {
                    mVar.xt(this.s);
                    this.up.cw(false);
                }
                m(1);
                WeakReference<cw.xt> weakReference = this.wq;
                cw.xt xtVar = weakReference != null ? weakReference.get() : null;
                if (xtVar != null) {
                    xtVar.j(this.kt);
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

    @Override // com.bykv.vk.openvk.component.video.api.r.cw
    public int az() {
        return com.bykv.vk.openvk.component.video.j.up.j.j(this.tl, this.av);
    }

    public void ch() {
        if (ws.cw(v.getContext()) == 0) {
            return;
        }
        m mVar = this.up;
        if (mVar != null) {
            mVar.j();
        }
        cw(false);
        if (this.r != null) {
            this.tj.j();
            rh();
            this.r.j();
            xq();
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw
    public boolean f() {
        return this.z;
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw
    public void g() {
        j(true, 3);
    }

    public boolean hh() {
        com.bykv.vk.openvk.component.video.api.j jVar = this.r;
        return jVar != null && jVar.jy();
    }

    public void hl() {
        if (this.ff) {
            this.ff = false;
            try {
                ch.j(this.xq);
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw
    public int jy() {
        if (i() == null) {
            return 0;
        }
        return i().i();
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw
    public void m() {
        com.bykv.vk.openvk.component.video.api.j jVar = this.r;
        if (jVar != null) {
            jVar.cw();
        }
        if ((!this.tj.j(64) || q()) && this.tj.j(2)) {
            i.j jVar2 = new i.j();
            jVar2.j(qv());
            jVar2.cw(ws());
            jVar2.xt(vl());
            j(this.up, jVar2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.j.j
    protected Map<String, Object> ol() {
        return this.q;
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw
    public void oq() {
        cw(ws() == 0 ? -2 : -1);
        com.bykv.vk.openvk.component.video.api.j jVar = this.r;
        if (jVar != null) {
            jVar.up();
            this.r = null;
        }
        n nVar = this.m;
        int iYa = nVar == null ? 2 : nVar.ya();
        boolean z = iYa > 0 && this.ya == iYa;
        if (!uf.cw(this.m) || z) {
            try {
                this.up.j2(this.m, this.g, true);
            } catch (Exception e) {
                vl.r("NativeVideoController", e.getMessage());
            }
        }
        l lVar = this.j;
        if (lVar != null) {
            lVar.removeCallbacksAndMessages(null);
        }
        List<Runnable> list = this.qv;
        if (list != null) {
            list.clear();
        }
        hl();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.core.video.j.j
    public void rh() {
        if (this.g == null) {
            return;
        }
        this.tj.cw(1);
        com.bytedance.sdk.openadsdk.m.xt.r.j(this.m, this.up, this.f, this.f8183c);
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw
    public boolean tj() {
        return this.f8183c;
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw
    public void tl() {
        m mVar = this.up;
        if (mVar != null) {
            mVar.j();
        }
        m mVar2 = this.up;
        if (mVar2 != null) {
            mVar2.x();
        }
        sm();
    }

    public void up(int i) {
        this.e = i;
    }

    protected com.bykv.vk.openvk.component.video.api.renderview.xt v() {
        m mVar;
        WeakReference<Context> weakReference = this.g;
        if (weakReference == null || weakReference.get() == null) {
            return null;
        }
        if ((this.g.get().getResources().getConfiguration().orientation == 1 || com.bytedance.sdk.openadsdk.up.j.j(this.m)) && (mVar = this.up) != null) {
            return mVar.i();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.j.j, com.bykv.vk.openvk.component.video.api.r.cw
    public long vl() {
        if (i() == null) {
            return 0L;
        }
        return i().av();
    }

    public boolean x() {
        com.bykv.vk.openvk.component.video.api.j jVar = this.r;
        return jVar == null || jVar.g();
    }

    public void z() {
        if (this.ff || !this.hl) {
            return;
        }
        this.ff = true;
        ch.j(this.xq, v.getContext().getApplicationContext());
    }

    private View xt(Context context) {
        Resources resources = context.getResources();
        RelativeLayout relativeLayout = new RelativeLayout(context);
        relativeLayout.setId(2114387720);
        relativeLayout.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        RelativeLayout relativeLayout2 = new RelativeLayout(context);
        ViewGroup.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        relativeLayout2.setId(2114387906);
        relativeLayout2.setBackgroundColor(0);
        relativeLayout2.setGravity(17);
        relativeLayout2.setLayoutParams(layoutParams);
        relativeLayout.addView(relativeLayout2);
        ImageView imageView = new ImageView(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
        imageView.setId(2114387657);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setLayoutParams(layoutParams2);
        relativeLayout2.addView(imageView);
        TTProgressBar tTProgressBar = new TTProgressBar(context);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams((int) TypedValue.applyDimension(1, 60.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 60.0f, resources.getDisplayMetrics()));
        tTProgressBar.setId(2114387637);
        layoutParams3.addRule(13, -1);
        tTProgressBar.setLayoutParams(layoutParams3);
        tTProgressBar.setIndeterminateDrawable(kt.cw(context, "tt_video_loading_progress_bar"));
        relativeLayout2.addView(tTProgressBar);
        View viewXt = new com.bytedance.sdk.openadsdk.res.layout.video.r().xt(context);
        viewXt.setId(2114387694);
        viewXt.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        relativeLayout.addView(viewXt);
        ImageView imageView2 = new ImageView(context);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        imageView2.setId(2114387632);
        layoutParams4.addRule(13, -1);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        kt.j(context, "tt_play_movebar_textpage", imageView2);
        imageView2.setVisibility(8);
        imageView2.setLayoutParams(layoutParams4);
        relativeLayout.addView(imageView2);
        TTProgressBar tTProgressBar2 = new TTProgressBar(context, null, kt.tl(context, "tt_Widget_ProgressBar_Horizontal"));
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, (int) TypedValue.applyDimension(1, 1.5f, resources.getDisplayMetrics()));
        tTProgressBar2.setMax(100);
        tTProgressBar2.setId(2114387659);
        tTProgressBar2.setBackgroundColor(0);
        tTProgressBar2.setIndeterminateDrawable(null);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#A5FFFFFF"));
        float fCw = ed.cw(context, 1.0f);
        gradientDrawable.setCornerRadius(fCw);
        int iCw = ed.cw(context, 2.0f);
        gradientDrawable.setSize(-1, iCw);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(Color.parseColor("#FFFFFFFF"));
        gradientDrawable2.setCornerRadius(fCw);
        gradientDrawable2.setSize(-1, iCw);
        ClipDrawable clipDrawable = new ClipDrawable(gradientDrawable2, 3, 1);
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        gradientDrawable3.setColor(Color.parseColor("#FFF85959"));
        gradientDrawable3.setCornerRadius(fCw);
        gradientDrawable3.setSize(-1, iCw);
        tTProgressBar2.setProgressDrawable(new LayerDrawable(new Drawable[]{gradientDrawable, clipDrawable, new ClipDrawable(gradientDrawable3, 3, 1)}));
        tTProgressBar2.setVisibility(8);
        layoutParams5.addRule(12, -1);
        tTProgressBar2.setLayoutParams(layoutParams5);
        relativeLayout.addView(tTProgressBar2);
        View tTViewStub = new TTViewStub(context, new com.bytedance.sdk.openadsdk.res.layout.video.m());
        ViewGroup.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-1, -1);
        tTViewStub.setId(2114387750);
        tTViewStub.setLayoutParams(layoutParams6);
        relativeLayout.addView(tTViewStub);
        View tTViewStub2 = new TTViewStub(context, new com.bytedance.sdk.openadsdk.res.layout.video.xt());
        ViewGroup.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-1, -1);
        tTViewStub2.setId(2114387672);
        tTViewStub2.setLayoutParams(layoutParams7);
        relativeLayout.addView(tTViewStub2);
        View tTViewStub3 = new TTViewStub(context, new com.bytedance.sdk.openadsdk.res.layout.video.ae());
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams8.addRule(13, -1);
        tTViewStub3.setId(2114387834);
        tTViewStub3.setLayoutParams(layoutParams8);
        relativeLayout.addView(tTViewStub3);
        return relativeLayout;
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

    @Override // com.bykv.vk.openvk.component.video.api.r.j
    public void up(com.bykv.vk.openvk.component.video.api.r.xt xtVar, View view) {
        j(xtVar, view, false);
    }

    private boolean ae(int i) {
        m mVar = this.up;
        return mVar != null && mVar.cw(i);
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw
    public void up(boolean z) {
        this.hl = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cw(Context context, int i) {
        xt(context, i);
        if (i == 4) {
            this.az = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean tl(int i) {
        n nVar;
        int iCw = ws.cw(v.getContext());
        if (iCw == 0) {
            m();
            this.az = true;
            m mVar = this.up;
            if (mVar != null) {
                mVar.j2(this.m, this.g, false);
            }
        }
        if (iCw != 4 && iCw != 0) {
            m mVar2 = this.up;
            if (mVar2 != null) {
                mVar2.j();
            }
            m();
            this.az = true;
            this.uf = false;
            m mVar3 = this.up;
            if (mVar3 != null && (nVar = this.m) != null) {
                return mVar3.j(i, ln.ws(nVar), this.rn);
            }
        } else if (iCw == 4) {
            this.az = false;
            m mVar4 = this.up;
            if (mVar4 != null) {
                mVar4.kt();
            }
        }
        return true;
    }

    public void j(n nVar) {
        this.m = nVar;
    }

    public void m(boolean z) {
        m mVar = this.up;
        if (mVar != null) {
            mVar.j();
        }
        m mVar2 = this.up;
        if (mVar2 != null && z) {
            mVar2.x();
        }
        sm();
    }

    public void j(com.bytedance.sdk.openadsdk.f.j.xt.j.j jVar) {
        m mVar = this.up;
        if (mVar != null) {
            mVar.j(jVar);
        }
    }

    public void j(final NativeVideoTsView.j jVar) {
        m mVar;
        if (!this.vl || (mVar = this.up) == null) {
            return;
        }
        mVar.j(new NativeVideoTsView.j() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.r.2
            @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView.j
            public void j(View view, int i) {
                NativeVideoTsView.j jVar2 = jVar;
                if (jVar2 != null) {
                    jVar2.j(view, i);
                }
            }
        });
    }

    public void j(jy jyVar) {
        m mVar;
        if (!this.vl || (mVar = this.up) == null) {
            return;
        }
        mVar.j(jyVar);
    }

    public void m(int i) {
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

    public void j(int i, int i2) {
        if (i == 0 || i2 == 0) {
            return;
        }
        this.rh = i;
        this.ol = i2;
    }

    @SuppressLint({"InflateParams"})
    private void j(Context context) {
        EnumSet<xt.j> enumSetNoneOf = EnumSet.noneOf(xt.j.class);
        enumSetNoneOf.add(xt.j.hideCloseBtn);
        enumSetNoneOf.add(xt.j.hideBackBtn);
        try {
            m mVarJ = j(context, enumSetNoneOf);
            this.up = mVarJ;
            if (mVarJ != null) {
                mVarJ.j((com.bykv.vk.openvk.component.video.api.r.j) this);
                this.up.j((j.InterfaceC0343j) this);
            }
        } catch (Throwable th) {
            vl.r("NativeVideoController", th.getMessage());
        }
    }

    protected m j(Context context, EnumSet<xt.j> enumSet) {
        View layoutVideoDetail;
        if (this.vl) {
            layoutVideoDetail = xt(context);
        } else {
            layoutVideoDetail = new LayoutVideoDetail(context);
        }
        View view = layoutVideoDetail;
        if (view == null) {
            return null;
        }
        if (this.vl) {
            return new m(context, view, true, enumSet, this.m, this, gx(), null);
        }
        return new up(context, view, true, enumSet, this.m, this, false);
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.j
    public void r(com.bykv.vk.openvk.component.video.api.r.xt xtVar, View view) {
        if (this.kt) {
            g(false);
            m mVar = this.up;
            if (mVar != null) {
                mVar.xt(this.s);
            }
            m(1);
            return;
        }
        j(1);
        j(true, 3);
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw
    public void j(cw.r rVar) {
        this.n = new WeakReference<>(rVar);
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw
    public boolean j(com.bykv.vk.openvk.component.video.api.cw.r rVar) {
        rVar.av();
        if (TextUtils.isEmpty(rVar.av())) {
            j("url is null");
            vl.r("tag_video_play", "[video] play video stop , because no video info");
            return false;
        }
        this.f = rVar;
        this.i = rVar.qv();
        this.ae = rVar.oq();
        if (rVar.oq() > 0) {
            long jOq = rVar.oq();
            this.ae = jOq;
            long j2 = this.tl;
            if (j2 > jOq) {
                jOq = j2;
            }
            this.tl = jOq;
        }
        m mVar = this.up;
        if (mVar != null) {
            mVar.j();
            if (this.ya == 0) {
                this.up.ae();
            }
            this.up.cw(rVar.tl(), rVar.g());
            this.up.cw(this.s);
            this.up.j(rVar.tl(), rVar.g());
        }
        try {
            if (this.r == null) {
                if (!b()) {
                    j("create video error");
                    return false;
                }
                this.r.j(this.qb);
            }
            s();
            this.l = 0L;
            r(rVar);
            return true;
        } catch (Throwable th) {
            j(th.getMessage());
            vl.r("tag_video_play", "[video] invoke NativeVideoController#playVideo cause exception :" + th.toString());
            return false;
        }
    }

    public r(Context context, ViewGroup viewGroup, n nVar, String str, boolean z, boolean z2) {
        this.la = "embeded_ad";
        this.gq = false;
        this.rn = true;
        this.rh = 0;
        this.ol = 0;
        this.k = 1;
        this.k = ws.cw(context);
        try {
            this.rh = viewGroup.getWidth();
            this.ol = viewGroup.getHeight();
        } catch (Throwable unused) {
        }
        this.s = viewGroup;
        this.la = str;
        this.g = new WeakReference<>(context);
        this.m = nVar;
        j(context);
        this.h = true;
        this.gq = z;
        this.rn = z2;
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw
    public void r(boolean z) {
        this.f8183c = z;
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw
    public void j(cw.xt xtVar) {
        this.wq = new WeakReference<>(xtVar);
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw
    public void j(cw.j jVar) {
        this.p = jVar;
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw
    public void j(Map<String, Object> map) {
        com.bykv.vk.openvk.component.video.api.j jVar = this.r;
        if (jVar != null) {
            jVar.cw();
        }
        if ((!this.tj.j(64) || q()) && this.tj.j(2)) {
            i.j jVar2 = new i.j();
            jVar2.j(qv());
            jVar2.cw(ws());
            jVar2.xt(vl());
            if (map != null) {
                jVar2.j(map);
            }
            j(this.up, jVar2);
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw
    public void j(long j2) {
        this.ae = j2;
        long j3 = this.tl;
        if (j3 > j2) {
            j2 = j3;
        }
        this.tl = j2;
        m mVar = this.up;
        if (mVar != null) {
            mVar.j();
        }
        com.bykv.vk.openvk.component.video.api.j jVar = this.r;
        if (jVar != null) {
            jVar.j(true, this.ae, this.i);
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw
    public void j(boolean z, int i) {
        if (this.vl) {
            j(1);
        }
        long jWs = ws();
        if ((!this.tj.j(64) || q()) && this.tj.j(1) && jWs > 0) {
            if (z) {
                i.j jVar = new i.j();
                jVar.j(qv());
                jVar.cw(jWs);
                jVar.xt(vl());
                jVar.up(i);
                jVar.m(jy());
                this.tj.cw(32);
                com.bytedance.sdk.openadsdk.m.xt.r.j(this.up, jVar, this.q, !this.tj.j(2) ? 1 : 0);
            } else {
                i.j jVar2 = new i.j();
                jVar2.j(qv());
                jVar2.cw(jWs);
                jVar2.xt(vl());
                j(this.up, jVar2);
            }
        }
        oq();
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw
    public void xt(Map<String, Object> map) {
        this.q = map;
    }

    protected void xt(int i, int i2) {
        com.bykv.vk.openvk.component.video.api.j jVar;
        ViewGroup viewGroup;
        int iRound;
        int iRound2;
        ViewGroup.LayoutParams layoutParams;
        try {
            WeakReference<Context> weakReference = this.g;
            if (weakReference != null && weakReference.get() != null && v() != null && (jVar = this.r) != null && (viewGroup = this.s) != null && viewGroup != null) {
                if (i < 0 && i2 < 0) {
                    i = jVar.qv();
                    i2 = this.r.vl();
                }
                int width = this.s.getWidth();
                int height = this.s.getHeight();
                if (width > 0 && height > 0 && i2 > 0 && i > 0) {
                    if (i == i2) {
                        iRound2 = width > height ? height : width;
                        iRound = iRound2;
                    } else if (i > i2) {
                        iRound = (int) Math.round((((double) width) * 1.0d) / ((double) ((i * 1.0f) / i2)));
                        iRound2 = width;
                    } else if (ff()) {
                        iRound = 0;
                        iRound2 = 0;
                    } else {
                        iRound2 = (int) Math.round(((double) (height * 1.0f)) / ((double) ((i2 * 1.0f) / i)));
                        iRound = height;
                    }
                    if (iRound > height || iRound <= 0) {
                        iRound = height;
                    }
                    if (xt(i, i2, iRound2, width)) {
                        iRound2 = width;
                    }
                    if (ff()) {
                        j(i, i2, width, height);
                        return;
                    }
                    RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(iRound2, iRound);
                    layoutParams2.addRule(13);
                    Object objV = v();
                    if (objV instanceof TextureView) {
                        ((TextureView) objV).setLayoutParams(layoutParams2);
                    } else if (objV instanceof UpieVideoView) {
                        ((UpieVideoView) objV).setLayoutParams(layoutParams2);
                    } else if (objV instanceof SurfaceView) {
                        ((SurfaceView) objV).setLayoutParams(layoutParams2);
                    }
                    if (!cw(i, i2) || (layoutParams = this.s.getLayoutParams()) == null) {
                        return;
                    }
                    layoutParams.height = iRound;
                    layoutParams.width = iRound2;
                    this.s.setLayoutParams(layoutParams);
                    m mVar = this.up;
                    if (mVar != null) {
                        mVar.j(layoutParams.width, layoutParams.height);
                        return;
                    }
                    return;
                }
                return;
            }
            WeakReference<Context> weakReference2 = this.g;
            if (weakReference2 != null) {
                weakReference2.get();
            }
            v();
        } catch (Throwable unused) {
        }
    }

    private void j(int i, int i2, int i3, int i4) {
        Matrix matrix;
        if (i3 == 0 || i4 == 0) {
            return;
        }
        float f = i3;
        float f2 = i;
        float f3 = f / f2;
        float f4 = i4;
        float f5 = i2;
        float f6 = f4 / f5;
        try {
            Object objV = v();
            if (objV instanceof TextureView) {
                matrix = ((TextureView) objV).getMatrix();
            } else if (objV instanceof UpieVideoView) {
                matrix = ((UpieVideoView) objV).getMatrix();
            } else {
                matrix = objV instanceof SurfaceView ? ((SurfaceView) objV).getMatrix() : null;
            }
            float fMax = Math.max(f3, f6);
            if (matrix == null) {
                matrix = new Matrix();
            } else {
                matrix.reset();
            }
            matrix.preTranslate((i3 - i) / 2, (i4 - i2) / 2);
            matrix.preScale(f2 / f, f5 / f4);
            matrix.postScale(fMax, fMax, i3 / 2, i4 / 2);
            if (objV instanceof TextureView) {
                ((TextureView) objV).setTransform(matrix);
                ((TextureView) objV).postInvalidate();
            } else if (objV instanceof UpieVideoView) {
                if (Build.VERSION.SDK_INT >= 29) {
                    ((UpieVideoView) objV).setAnimationMatrix(matrix);
                }
                ((UpieVideoView) objV).postInvalidate();
            } else if (objV instanceof SurfaceView) {
                if (Build.VERSION.SDK_INT >= 29) {
                    ((SurfaceView) objV).setAnimationMatrix(matrix);
                }
                ((SurfaceView) objV).postInvalidate();
            }
        } catch (Exception unused) {
        }
    }

    private boolean xt(int i, int i2, int i3, int i4) {
        return (i3 > i4 && !cw(i, i2)) || i3 <= 0;
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.j
    public void xt(com.bykv.vk.openvk.component.video.api.r.xt xtVar, int i) {
        m mVar = this.up;
        if (mVar != null) {
            mVar.m();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xt(long j2, long j3) {
        this.ae = j2;
        this.av = j3;
        m mVar = this.up;
        if (mVar != null) {
            mVar.j(j2, j3);
            this.up.xt(com.bykv.vk.openvk.component.video.j.up.j.j(j2, j3));
        }
        try {
            cw.j jVar = this.p;
            if (jVar != null) {
                jVar.j(j2, j3);
            }
        } catch (Throwable th) {
            vl.cw("NativeVideoController", "onProgressUpdate error: ", th);
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.j
    public void j(com.bykv.vk.openvk.component.video.api.r.xt xtVar, View view) {
        if (this.r == null || !l()) {
            return;
        }
        if (this.r.jy()) {
            m();
            m mVar = this.up;
            if (mVar != null) {
                mVar.xt(true, false);
                this.up.m();
                return;
            }
            return;
        }
        if (!this.r.ws()) {
            m mVar2 = this.up;
            if (mVar2 != null) {
                mVar2.cw(this.s);
            }
            j(this.ae);
            m mVar3 = this.up;
            if (mVar3 != null) {
                mVar3.xt(false, false);
                return;
            }
            return;
        }
        m(false);
        m mVar4 = this.up;
        if (mVar4 != null) {
            mVar4.xt(false, false);
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.j
    public void xt(com.bykv.vk.openvk.component.video.api.r.xt xtVar, View view) {
        xt(xtVar, view, false, false);
    }

    public void xt(com.bykv.vk.openvk.component.video.api.r.xt xtVar, View view, boolean z, boolean z2) {
        if (l()) {
            g(!this.kt);
            if (this.g.get() instanceof Activity) {
                if (this.kt) {
                    m(z ? 8 : 0);
                    m mVar = this.up;
                    if (mVar != null) {
                        mVar.j(this.s);
                        this.up.cw(false);
                    }
                } else {
                    m(1);
                    m mVar2 = this.up;
                    if (mVar2 != null) {
                        mVar2.xt(this.s);
                        this.up.cw(false);
                    }
                }
                WeakReference<cw.xt> weakReference = this.wq;
                cw.xt xtVar2 = weakReference != null ? weakReference.get() : null;
                if (xtVar2 != null) {
                    xtVar2.j(this.kt);
                }
            }
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.j
    public void j(com.bykv.vk.openvk.component.video.api.r.xt xtVar, int i) {
        if (this.r == null) {
            return;
        }
        j(this.sm, ae(i));
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.j
    public void j(com.bykv.vk.openvk.component.video.api.r.xt xtVar, int i, boolean z) {
        if (l()) {
            long j2 = (long) (((((long) i) * r0) * 1.0f) / 100.0f);
            if (this.av > 0) {
                this.sm = (int) j2;
            } else {
                this.sm = 0L;
            }
            m mVar = this.up;
            if (mVar != null) {
                mVar.j(this.sm);
            }
        }
    }

    private void xt(Context context, int i) {
        if (!l() || context == null || this.k == i) {
            return;
        }
        this.k = i;
        if (i != 4 && i != 0) {
            this.uf = false;
        }
        if (!this.uf && !kt() && this.gq) {
            tl.xt().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.r.7
                @Override // java.lang.Runnable
                public void run() {
                    r.this.tl(2);
                }
            });
        }
        WeakReference<j> weakReference = this.nd;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.nd.get().j(this.k);
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.j
    public void j(com.bykv.vk.openvk.component.video.api.r.xt xtVar, View view, boolean z, boolean z2) {
        if (this.vl) {
            m();
        }
        if (this.up == null) {
            return;
        }
        if (z && !this.vl && !x()) {
            this.up.xt(!hh(), false);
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

    @Override // com.bykv.vk.openvk.component.video.api.r.cw
    public void xt(com.bykv.vk.openvk.component.video.api.cw.r rVar) {
        this.f = rVar;
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw
    public void xt() {
        if (this.r != null) {
            cw(false);
            this.r.j();
        }
    }

    public void j(com.bykv.vk.openvk.component.video.api.r.xt xtVar, View view, boolean z) {
        zz();
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.j
    public void j() {
        if (ws.cw(v.getContext()) == 0) {
            return;
        }
        this.gx = true;
        if (this.r == null) {
            oq();
            kc();
        } else {
            oq();
        }
    }

    private void j(long j2, boolean z) {
        if (this.r == null) {
            return;
        }
        if (z) {
            aq();
        }
        this.r.j(j2);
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
            this.uf = true;
        }
    }

    public void j(Context context, int i) {
        xt(context, i);
        if (i == 4) {
            this.az = false;
            tl.xt().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.r.8
                @Override // java.lang.Runnable
                public void run() {
                    r.this.tl();
                }
            });
        }
    }

    public void j(j jVar) {
        this.nd = new WeakReference<>(jVar);
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw
    public void j(int i) {
        if (com.bytedance.sdk.openadsdk.core.video.cw.j.j(this.m)) {
            if (this.f8182b <= 0) {
                this.f8182b = System.currentTimeMillis();
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f8182b;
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
                if (this.la.equals("embeded_ad")) {
                    com.bytedance.sdk.openadsdk.core.jy.cw.j(this.m, "embeded_ad", jCurrentTimeMillis, jSONObject, com.bytedance.sdk.openadsdk.m.xt.r.j(this.up));
                } else if (this.la.equals("draw_ad")) {
                    com.bytedance.sdk.openadsdk.core.jy.cw.j(this.m, "draw_ad", jCurrentTimeMillis, jSONObject, com.bytedance.sdk.openadsdk.m.xt.r.j(this.up));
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
            if (this.la.equals("embeded_ad")) {
                com.bytedance.sdk.openadsdk.core.jy.cw.j(this.m, "embeded_ad", i, str, com.bytedance.sdk.openadsdk.m.xt.r.j(this.up));
            } else if (this.la.equals("draw_ad")) {
                com.bytedance.sdk.openadsdk.core.jy.cw.j(this.m, "draw_ad", i, str, com.bytedance.sdk.openadsdk.m.xt.r.j(this.up));
            }
        }
    }
}
