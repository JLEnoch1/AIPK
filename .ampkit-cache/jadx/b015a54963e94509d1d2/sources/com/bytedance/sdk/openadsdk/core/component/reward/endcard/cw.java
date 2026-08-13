package com.bytedance.sdk.openadsdk.core.component.reward.endcard;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.webkit.DownloadListener;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import com.bykv.vk.component.ttvideo.ILivePlayer;
import com.bytedance.sdk.component.j.m;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.az.ae;
import com.bytedance.sdk.openadsdk.az.tl;
import com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity;
import com.bytedance.sdk.openadsdk.core.component.reward.endcard.layout.AbstractEndCardFrameLayout;
import com.bytedance.sdk.openadsdk.core.component.reward.r.g;
import com.bytedance.sdk.openadsdk.core.component.reward.view.PlayableEndcardFrameLayout;
import com.bytedance.sdk.openadsdk.core.component.reward.view.lp.RewardLpBottomView;
import com.bytedance.sdk.openadsdk.core.component.reward.xt.xt;
import com.bytedance.sdk.openadsdk.core.jy.r;
import com.bytedance.sdk.openadsdk.core.jy.up;
import com.bytedance.sdk.openadsdk.core.oq;
import com.bytedance.sdk.openadsdk.core.rn;
import com.bytedance.sdk.openadsdk.core.rn.ed;
import com.bytedance.sdk.openadsdk.core.rn.tj;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.e;
import com.bytedance.sdk.openadsdk.core.tj.kt;
import com.bytedance.sdk.openadsdk.core.tj.ln;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.v;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class cw extends com.bytedance.sdk.openadsdk.core.component.reward.endcard.j implements l.j, r.xt {
    private static final ae.j hh = new ae.j() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.endcard.cw.2
        @Override // com.bytedance.sdk.openadsdk.az.ae.j
        public void j(String str, String str2, Throwable th) {
            vl.cw(str, str2, th);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final AtomicBoolean f8126a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DownloadListener f8127b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private PlayableEndcardFrameLayout f8128c;
    protected final AtomicBoolean ch;
    private com.bytedance.sdk.openadsdk.core.xt.xt e;
    private xt.InterfaceC0323xt ed;
    private com.bytedance.sdk.openadsdk.core.ugeno.cw.cw gq;
    private RewardLpBottomView gx;
    private final AtomicBoolean h;
    private com.bytedance.sdk.openadsdk.core.w.xt hl;
    final l l;
    private FrameLayout la;
    private final com.bytedance.sdk.openadsdk.core.playable.j n;
    private com.bytedance.sdk.openadsdk.core.multipro.xt.j nd;
    private xt.j ol;
    long p;
    private String q;
    private final j rh;
    private up rn;
    protected final AtomicBoolean s;
    private boolean uf;
    private tl wq;
    private final com.bytedance.sdk.openadsdk.core.w.r z;

    public interface j {
        void j(WebView webView, String str);

        void j(WebView webView, String str, Bitmap bitmap);
    }

    public cw(TTBaseVideoActivity tTBaseVideoActivity, n nVar, String str, int i, int i2, boolean z, AbstractEndCardFrameLayout abstractEndCardFrameLayout) {
        super(tTBaseVideoActivity, nVar, str, i, i2, z);
        this.ch = new AtomicBoolean(false);
        this.s = new AtomicBoolean(false);
        this.f8126a = new AtomicBoolean(false);
        this.h = new AtomicBoolean(false);
        this.l = new l(Looper.getMainLooper(), this);
        this.p = 0L;
        this.rh = new j() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.endcard.cw.1
            @Override // com.bytedance.sdk.openadsdk.core.component.reward.endcard.cw.j
            public void j(WebView webView, String str2) {
                if (cw.this.j.e() instanceof g) {
                    return;
                }
                cw.this.l.removeMessages(101);
                if (cw.this.ch.getAndSet(true)) {
                    return;
                }
                if (tj.cw(cw.this.xt) || cw.this.uf) {
                    if (cw.this.f()) {
                        cw.this.j(0);
                    } else if (cw.this.ol != null) {
                        cw.this.ol.j();
                    }
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.component.reward.endcard.cw.j
            public void j(WebView webView, String str2, Bitmap bitmap) {
                if (tj.cw(cw.this.xt)) {
                    if (cw.this.xt.fv() == 1 || kt.qv(cw.this.xt)) {
                        cw.this.l.sendEmptyMessageDelayed(101, ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT);
                    }
                    if (cw.this.s.getAndSet(true)) {
                        return;
                    }
                    cw.this.p = System.currentTimeMillis();
                    cw.this.ed.j();
                }
            }
        };
        this.z = new com.bytedance.sdk.openadsdk.core.w.r() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.endcard.cw.3
            @Override // com.bytedance.sdk.openadsdk.core.w.r
            public void cw() {
                if (!kt.j(cw.this.xt) || kt.qv(cw.this.xt)) {
                    return;
                }
                cw.this.j.j(1);
            }

            @Override // com.bytedance.sdk.openadsdk.core.w.r
            public void j() {
                cw.this.tl.g(true);
                if (kt.qv(cw.this.xt)) {
                    cw.this.ed.xt();
                }
                cw.this.j.cw(0);
            }

            @Override // com.bytedance.sdk.openadsdk.core.w.r
            public void xt() {
                if (e.qv(cw.this.xt)) {
                    cw.this.j.r(3);
                }
            }
        };
        this.hl = new com.bytedance.sdk.openadsdk.core.w.xt() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.endcard.cw.4
            @Override // com.bytedance.sdk.openadsdk.core.w.xt
            public void j(boolean z2, int i3, String str2) {
                if (z2) {
                    cw.this.av = true;
                }
            }
        };
        this.ae = abstractEndCardFrameLayout.getPlayableWebView();
        this.la = (FrameLayout) this.j.findViewById(2114387925);
        this.f8128c = (PlayableEndcardFrameLayout) this.j.findViewById(2114387681);
        this.gx = (RewardLpBottomView) this.j.findViewById(2114387830);
        this.n = new com.bytedance.sdk.openadsdk.core.playable.j(this.cw, tTBaseVideoActivity, nVar, tj.cw(this.xt) ? 2 : 1, tTBaseVideoActivity.e().rn(), abstractEndCardFrameLayout.getVideoArea());
        j();
    }

    private void c() {
        this.l.sendMessage(xt(3));
        xt.j jVar = this.ol;
        if (jVar != null) {
            jVar.j();
        }
        this.j.cw(0);
    }

    private void ed() {
        this.oq = tj.j(this.xt);
        float fUo = this.xt.uo();
        if (TextUtils.isEmpty(this.oq)) {
            return;
        }
        if (this.mi == 1) {
            if (this.oq.contains("?")) {
                this.oq += "&orientation=portrait";
            } else {
                this.oq += "?orientation=portrait";
            }
        }
        if (this.oq.contains("?")) {
            this.oq += "&height=" + this.tj + "&width=" + this.kt + "&aspect_ratio=" + fUo;
            return;
        }
        this.oq += "?height=" + this.tj + "&width=" + this.kt + "&aspect_ratio=" + fUo;
    }

    private void gx() {
        if (this.j.hl() == null) {
            return;
        }
        long jAv = !this.j.hl().j() ? this.j.hl().av() : 0L;
        boolean zJy = this.j.hl().jy();
        if (!(this.j.e() instanceof g)) {
            tl tlVar = this.wq;
            zJy = tlVar != null && tlVar.ae();
        }
        this.n.j(jAv, zJy);
    }

    private void uf() {
        RewardLpBottomView rewardLpBottomView;
        if (!tj.ae(this.xt)) {
            this.gx = null;
            return;
        }
        if (kt.r(this.xt)) {
            this.gx = null;
            return;
        }
        if (!kt.up(this.xt)) {
            this.gx = null;
        } else {
            if (this.f8128c == null || (rewardLpBottomView = this.gx) == null) {
                return;
            }
            rewardLpBottomView.j(this.xt, this.cw);
            this.f8128c.j(new PlayableEndcardFrameLayout.j() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.endcard.cw.6
                @Override // com.bytedance.sdk.openadsdk.core.component.reward.view.PlayableEndcardFrameLayout.j
                public void j() {
                    if (cw.this.gx != null) {
                        cw.this.gx.xt();
                    }
                    TTBaseVideoActivity tTBaseVideoActivity = cw.this.j;
                    if (tTBaseVideoActivity != null) {
                        tTBaseVideoActivity.g(1);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void wq() {
        this.av = true;
        this.f8126a.set(true);
        this.l.sendMessage(xt(4));
        TTBaseVideoActivity tTBaseVideoActivity = this.j;
        if (tTBaseVideoActivity != null) {
            tTBaseVideoActivity.vl(8);
        }
        xt.InterfaceC0323xt interfaceC0323xt = this.ed;
        if (interfaceC0323xt != null) {
            interfaceC0323xt.j();
        }
    }

    public void a() throws JSONException {
        SSWebView sSWebView;
        if (this.az || (sSWebView = this.ae) == null || sSWebView.getWebView() == null) {
            return;
        }
        this.ae.loadUrl(this.oq);
        this.az = true;
        tl tlVar = this.wq;
        if (tlVar != null) {
            tlVar.m(this.oq);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.endcard.j
    public void az() {
        super.az();
        tl tlVar = this.wq;
        if (tlVar != null) {
            tlVar.rn();
        }
        com.bytedance.sdk.openadsdk.core.jy.r rVar = this.vl;
        if (rVar != null) {
            rVar.j((r.xt) null);
        }
        this.n.r();
        com.bytedance.sdk.openadsdk.core.ugeno.cw.cw cwVar = this.gq;
        if (cwVar != null) {
            cwVar.r();
        }
        up upVar = this.rn;
        if (upVar != null) {
            upVar.r();
        }
        this.f8127b = null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.endcard.j
    public void ch() {
        super.ch();
        this.n.cw();
        com.bytedance.sdk.openadsdk.core.ugeno.cw.cw cwVar = this.gq;
        if (cwVar != null) {
            cwVar.cw();
        }
    }

    public boolean gq() {
        return !this.f8126a.get();
    }

    public boolean h() {
        rn rnVar = this.tl;
        if (rnVar != null) {
            return rnVar.oq();
        }
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.endcard.j
    public void jy() throws JSONException {
        super.jy();
        tl tlVar = this.wq;
        if (tlVar != null) {
            tlVar.xt(false);
        }
        com.bytedance.sdk.openadsdk.core.ugeno.cw.cw cwVar = this.gq;
        if (cwVar != null) {
            cwVar.xt();
        }
    }

    public void l() throws JSONException {
        j(true);
        tl tlVar = this.wq;
        if (tlVar != null) {
            tlVar.xt(true);
        }
        cw(true);
        j(false, true);
        com.bytedance.sdk.openadsdk.core.widget.j.r rVar = this.qv;
        if (rVar != null) {
            rVar.xt(false);
        }
    }

    public rn la() {
        return this.tl;
    }

    public long p() {
        return System.currentTimeMillis() - this.p;
    }

    public void rn() {
        if (this.ae == null || this.wq != null) {
            return;
        }
        if (oq.i().z()) {
            ae.j(hh);
        }
        com.bytedance.sdk.openadsdk.core.mi.cw cwVar = new com.bytedance.sdk.openadsdk.core.mi.cw();
        r rVar = new r(this.xt, this.cw, this.z);
        com.bytedance.sdk.openadsdk.core.mi.up upVar = new com.bytedance.sdk.openadsdk.core.mi.up(this.tl);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("cid", this.xt.fs());
            jSONObject.put(MediationConstant.EXTRA_LOG_EXTRA, this.xt.os());
        } catch (Throwable unused) {
        }
        HashSet hashSet = new HashSet();
        hashSet.add("subscribe_app_ad");
        hashSet.add("adInfo");
        hashSet.add("webview_time_track");
        hashSet.add("download_app_ad");
        tl tlVarJ = cwVar.j(v.getContext(), this.ae, upVar, rVar, hashSet, tl.j.LAND_PAGE).up(this.oq).r(com.bytedance.sdk.openadsdk.core.tl.j.ae()).j(com.bytedance.sdk.openadsdk.core.tl.j.j()).up(jSONObject).j("sdkEdition", com.bytedance.sdk.openadsdk.core.tl.j.cw()).xt(com.bytedance.sdk.openadsdk.core.tl.j.up()).cw(com.bytedance.sdk.openadsdk.core.tl.j.r()).j(10L).xt(10L).cw(false).j(false);
        this.wq = tlVarJ;
        Set<String> setOq = tlVarJ.oq();
        if (this.tl == null || setOq == null || setOq.size() <= 0) {
            return;
        }
        final WeakReference weakReference = new WeakReference(this.wq);
        Iterator<String> it = setOq.iterator();
        while (it.hasNext()) {
            this.tl.m().j(it.next(), (com.bytedance.sdk.component.j.up<?, ?>) new com.bytedance.sdk.component.j.up<JSONObject, JSONObject>() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.endcard.cw.8
                @Override // com.bytedance.sdk.component.j.up
                public JSONObject j(JSONObject jSONObject2, m mVar) throws Exception {
                    try {
                        tl tlVar = (tl) weakReference.get();
                        if (tlVar == null) {
                            return null;
                        }
                        return tlVar.r(j(), jSONObject2);
                    } catch (Throwable unused2) {
                        return null;
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.endcard.j
    public void vl() throws JSONException {
        super.vl();
        if (this.wq != null && ed.r(this.ae)) {
            this.wq.xt(true);
        }
        com.bytedance.sdk.openadsdk.core.ugeno.cw.cw cwVar = this.gq;
        if (cwVar != null) {
            cwVar.cw();
        }
        up upVar = this.rn;
        if (upVar != null) {
            upVar.cw();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.endcard.j
    public void ws() {
        super.ws();
        up upVar = this.rn;
        if (upVar != null) {
            upVar.j(0);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.endcard.j
    public String x() {
        return "playable";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xt(boolean z, Map<String, Object> map, View view) {
        SSWebView sSWebView = this.ae;
        if (sSWebView == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.jy.r rVarXt = new com.bytedance.sdk.openadsdk.core.jy.r(this.xt, sSWebView).xt(true);
        this.vl = rVarXt;
        rVarXt.j(this);
        this.vl.j(true);
        this.vl.j(z ? "reward_endcard" : "fullscreen_endcard");
        rn rnVar = new rn(this.j);
        this.tl = rnVar;
        rnVar.xt(this.ae).j(this.xt).xt(this.xt.fs()).cw(this.xt.os()).cw(z ? 7 : 5).j(this.v).r(uf.av(this.xt)).j(this.ae).xt(com.bytedance.sdk.openadsdk.core.qv.cw.oq.j(this.xt)).j(this.cw).j(map).j(this.x).j(view).j(this.z);
        if (!tj.cw(this.xt)) {
            this.tl.tl(true);
        }
        this.tl.j(this.hl);
        uf();
        ed();
        rn();
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.endcard.j
    public void m() {
        SSWebView sSWebView = this.ae;
        if (sSWebView != null && sSWebView.getVisibility() == 0) {
            this.ed.cw().j(true);
        }
        super.m();
        this.n.j();
        tl tlVar = this.wq;
        if (tlVar != null) {
            tlVar.xt(false);
        }
        j(true, false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.endcard.j
    public void r(boolean z) {
        super.r(z);
        if (!z) {
            this.n.xt();
        }
        com.bytedance.sdk.openadsdk.core.ugeno.cw.cw cwVar = this.gq;
        if (cwVar != null) {
            cwVar.xt();
        }
    }

    public void up(boolean z) {
        if (this.tl == null || this.j.isFinishing()) {
            return;
        }
        try {
            this.tl.ae(z);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("isReward", z);
            this.tl.j("isVerifyReward", jSONObject);
        } catch (Exception e) {
            vl.j(e);
        }
    }

    public void j(com.bytedance.sdk.openadsdk.core.multipro.xt.j jVar) {
        this.nd = jVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.endcard.j
    public void j(boolean z, Map<String, Object> map, View view) {
        if (uf.kt(this.xt) && this.la != null) {
            j(map, view);
        } else {
            xt(z, map, view);
        }
    }

    public void m(boolean z) {
        if (this.tl == null || this.j.isFinishing()) {
            return;
        }
        this.uf = z;
    }

    private void j(final Map<String, Object> map, final View view) {
        up upVar = new up(this.xt);
        this.rn = upVar;
        upVar.j(true);
        this.rn.j();
        this.la.setVisibility(0);
        TTBaseVideoActivity tTBaseVideoActivity = this.j;
        FrameLayout frameLayout = this.la;
        up upVar2 = this.rn;
        n nVar = this.xt;
        String str = this.cw;
        com.bytedance.sdk.openadsdk.core.ugeno.cw.cw cwVar = new com.bytedance.sdk.openadsdk.core.ugeno.cw.cw(tTBaseVideoActivity, frameLayout, upVar2, nVar, str, uf.xt(str), this.nd);
        this.gq = cwVar;
        cwVar.j();
        this.gq.j(new com.bytedance.sdk.openadsdk.core.ugeno.r.j() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.endcard.cw.5
            @Override // com.bytedance.sdk.openadsdk.core.ugeno.r.j
            public void j(View view2) {
                cw.this.wq();
            }

            @Override // com.bytedance.sdk.openadsdk.core.ugeno.r.j
            public void j(int i) {
                cw.this.gq = null;
                com.bytedance.sdk.component.utils.tl.xt().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.endcard.cw.5.1
                    @Override // java.lang.Runnable
                    public void run() throws JSONException {
                        if (cw.this.la != null) {
                            cw.this.la.setVisibility(8);
                        }
                        AnonymousClass5 anonymousClass5 = AnonymousClass5.this;
                        cw cwVar2 = cw.this;
                        cwVar2.az = false;
                        cwVar2.xt(cwVar2.r, map, view);
                        cw cwVar3 = cw.this;
                        cwVar3.xt(cwVar3.f8127b, cw.this.e);
                        cw.this.f8127b = null;
                        cw.this.a();
                    }
                });
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.endcard.j
    public void j(DownloadListener downloadListener, com.bytedance.sdk.openadsdk.core.xt.xt xtVar) {
        this.f8127b = downloadListener;
        this.e = xtVar;
        xt(downloadListener, xtVar);
    }

    private void j(com.bytedance.sdk.openadsdk.core.xt.xt xtVar) {
        RewardLpBottomView rewardLpBottomView;
        if (!tj.ae(this.xt) || (rewardLpBottomView = this.gx) == null) {
            return;
        }
        rewardLpBottomView.setDownLoadClickListener(xtVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.endcard.j
    public void j(int i) {
        super.j(i);
        gx();
    }

    public void j(xt.InterfaceC0323xt interfaceC0323xt) {
        this.ed = interfaceC0323xt;
    }

    @Override // com.bytedance.sdk.component.utils.l.j
    public void j(Message message) throws JSONException {
        int i = message.what;
        if (i == 101) {
            c();
            return;
        }
        if (i != 102) {
            return;
        }
        if (!this.h.getAndSet(true) && ln.ws(this.xt) != null) {
            tj.j(this.xt);
        }
        this.l.removeMessages(102);
        this.ed.cw().j(true);
        this.j.ya();
        int i2 = message.arg1;
        if (i2 == 2) {
            xt.j jVar = this.ol;
            if (jVar != null) {
                jVar.j();
                return;
            }
            return;
        }
        if (i2 == 0 || i2 == 1) {
            l();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xt(DownloadListener downloadListener, com.bytedance.sdk.openadsdk.core.xt.xt xtVar) {
        if (this.ae == null) {
            return;
        }
        this.e = null;
        com.bytedance.sdk.openadsdk.core.widget.j.r rVar = new com.bytedance.sdk.openadsdk.core.widget.j.r(this.j, this.tl, this.xt.fs(), this.vl) { // from class: com.bytedance.sdk.openadsdk.core.component.reward.endcard.cw.7
            @Override // com.bytedance.sdk.openadsdk.core.widget.j.r, android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) throws JSONException {
                if (cw.this.wq != null && str != null && !str.contains("about:blank")) {
                    cw.this.wq.ae(str);
                }
                super.onPageFinished(webView, str);
                cw.this.rh.j(webView, str);
                if (cw.this.gx != null) {
                    cw.this.gx.j();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.j.r, android.webkit.WebViewClient
            public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                super.onPageStarted(webView, str, bitmap);
                cw.this.f8126a.set(true);
                cw.this.rh.j(webView, str, bitmap);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.j.r, android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i, String str, String str2) throws JSONException {
                cw.this.i.set(false);
                cw.this.w = this.tl;
                cw cwVar = cw.this;
                cwVar.jy = i;
                cwVar.ws = str;
                if (cwVar.wq != null) {
                    cw.this.wq.j(i, str, str2);
                }
                super.onReceivedError(webView, i, str, str2);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.j.r, android.webkit.WebViewClient
            @TargetApi(21)
            public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                if (cw.this.wq != null) {
                    try {
                        cw.this.wq.j(webResourceRequest.isForMainFrame(), webResourceRequest.getUrl().toString(), webResourceResponse.getStatusCode());
                    } catch (Throwable unused) {
                    }
                }
                if (cw.this.oq.equals(String.valueOf(webResourceRequest.getUrl()))) {
                    if (webResourceRequest.isForMainFrame()) {
                        cw.this.i.set(false);
                        cw.this.w = this.tl;
                    }
                    if (webResourceResponse != null) {
                        cw.this.jy = webResourceResponse.getStatusCode();
                        cw.this.ws = "onReceivedHttpError";
                    }
                }
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.j.r, android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                return super.shouldInterceptRequest(webView, str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.j.r, android.webkit.WebViewClient
            @TargetApi(21)
            public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
                try {
                    String string = webResourceRequest.getUrl().toString();
                    n nVar = cw.this.xt;
                    if (nVar == null) {
                        return super.shouldInterceptRequest(webView, string);
                    }
                    if (TextUtils.isEmpty(nVar.el())) {
                        return super.shouldInterceptRequest(webView, string);
                    }
                    cw.this.up++;
                    return super.shouldInterceptRequest(webView, string);
                } catch (Throwable th) {
                    vl.cw("PlayableEndCard", "shouldInterceptRequest error1", th);
                    return super.shouldInterceptRequest(webView, webResourceRequest);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.j.r, android.webkit.WebViewClient
            @TargetApi(23)
            public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                if (webResourceRequest.isForMainFrame()) {
                    cw.this.i.set(false);
                    cw.this.w = this.tl;
                }
                cw.this.jy = webResourceError.getErrorCode();
                cw.this.ws = String.valueOf(webResourceError.getDescription());
                super.onReceivedError(webView, webResourceRequest, webResourceError);
            }
        };
        this.qv = rVar;
        this.ae.setWebViewClient(rVar);
        this.ae.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.j.cw(this.tl, this.vl));
        j(this.ae);
        this.ae.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        this.ae.setDisplayZoomControls(false);
        this.ae.setDownloadListener(downloadListener);
        j(xtVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.jy.r.xt
    public void j(String str) {
        if (TextUtils.isEmpty(this.q)) {
            this.q = str;
        }
        if (TextUtils.equals(this.q, str)) {
            return;
        }
        this.q = str;
        this.j.g(1);
    }

    public void xt(int i, int i2) {
        if (this.tl == null || this.j.isFinishing()) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("skip_remain_time", i);
            if (this.r) {
                jSONObject.put("reward_remain_time", i2);
            }
            this.tl.j("reward_button_status", jSONObject);
        } catch (Exception e) {
            vl.j(e);
        }
    }

    public void j(xt.j jVar) {
        this.ol = jVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.endcard.j
    public void j(Map<String, Object> map) {
        com.bytedance.sdk.openadsdk.core.jy.tl tlVar = this.g;
        if (tlVar != null) {
            tlVar.oq();
        }
        if (map == null || !tj.cw(this.xt)) {
            return;
        }
        map.put("duration", Long.valueOf(p()));
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.endcard.j
    public void xt(boolean z) {
        tl tlVar = this.wq;
        if (tlVar != null) {
            tlVar.j(z);
        }
        this.n.j(z);
    }

    private Message xt(int i) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 102;
        messageObtain.arg1 = i;
        return messageObtain;
    }
}
