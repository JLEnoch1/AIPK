package com.bytedance.sdk.openadsdk.core.g.j.xt;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.webkit.DownloadListener;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.core.c;
import com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.rn;
import com.bytedance.sdk.openadsdk.core.rn.ed;
import com.bytedance.sdk.openadsdk.core.rn.kt;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.ln;
import com.bytedance.sdk.openadsdk.core.tj.n;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.android.agoo.common.AgooConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@com.bytedance.sdk.component.qv.xt.xt
public class g implements com.bytedance.sdk.component.qv.j.j.cw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @com.bytedance.sdk.component.qv.xt.j(j = "end_card_width")
    private int f8145a;
    protected com.bytedance.sdk.openadsdk.core.widget.j.r ae;

    @com.bytedance.sdk.component.qv.xt.j(j = "end_card_param")
    private com.bytedance.sdk.openadsdk.core.g.j.cw.j ch;
    private boolean ed;

    @com.bytedance.sdk.component.qv.xt.j(j = "close_button")
    private View f;
    private double gq;

    @com.bytedance.sdk.component.qv.xt.j(j = "web_view")
    private WeakReference<SSWebView> i;

    @com.bytedance.sdk.component.qv.xt.j(j = "activity")
    protected TTBaseVideoActivity j;

    @com.bytedance.sdk.component.qv.xt.j(j = "is_reward")
    private boolean kt;

    @com.bytedance.sdk.component.qv.xt.j(j = "end_card_height")
    private int l;
    private double la;
    protected String m;

    @com.bytedance.sdk.component.qv.xt.j(j = "event_tag")
    private String mi;

    @com.bytedance.sdk.component.qv.xt.j(j = AgooConstants.ACTION_TYPE)
    private int p;
    protected rn r;
    private double rn;

    @com.bytedance.sdk.component.qv.xt.j(j = "orientation")
    private int s;

    @com.bytedance.sdk.component.qv.xt.j(j = "extra_map")
    private Map<String, Object> tj;
    com.bytedance.sdk.openadsdk.core.jy.r tl;
    private String uf;
    protected com.bytedance.sdk.openadsdk.core.jy.tl up;

    @com.bytedance.sdk.component.qv.xt.j(j = "download_listener")
    private DownloadListener v;

    @com.bytedance.sdk.component.qv.xt.j(j = "material_meta")
    private n w;
    private double wq;

    @com.bytedance.sdk.component.qv.xt.j(j = "show_type")
    private int x;
    private final Map<String, Bitmap> h = new HashMap();
    int xt = 0;
    int cw = 0;
    int g = 0;
    String oq = "";
    protected boolean qv = false;
    protected boolean vl = false;
    protected final AtomicBoolean jy = new AtomicBoolean(true);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Handler f8146c = new Handler(Looper.myLooper()) { // from class: com.bytedance.sdk.openadsdk.core.g.j.xt.g.1
        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) {
            super.handleMessage(message);
            switch (message.what) {
                case 1:
                    g.this.jy();
                    break;
                case 2:
                    g.this.up();
                    break;
                case 3:
                    g.this.ae();
                    break;
                case 4:
                    g.this.tl();
                    break;
                case 5:
                    g.this.g();
                    break;
                case 6:
                    g.this.oq();
                    break;
                case 7:
                    g.this.qv();
                    break;
                case 8:
                    g.this.vl();
                    break;
                case 9:
                    g.this.ws();
                    break;
                case 10:
                    g.this.az();
                    break;
                case 11:
                    g.this.av();
                    break;
                case 12:
                    g.this.i();
                    break;
                case 13:
                    g.this.w();
                    break;
                case 14:
                    g.this.mi();
                    break;
            }
        }
    };
    protected AtomicBoolean ws = new AtomicBoolean(false);
    protected com.bytedance.sdk.openadsdk.core.w.j az = new com.bytedance.sdk.openadsdk.core.w.j() { // from class: com.bytedance.sdk.openadsdk.core.g.j.xt.g.6
        @Override // com.bytedance.sdk.openadsdk.core.w.j
        public int j() {
            SSWebView sSWebView = g.this.i != null ? (SSWebView) g.this.i.get() : null;
            int measuredHeight = sSWebView != null ? sSWebView.getMeasuredHeight() : -1;
            return measuredHeight <= 0 ? ed.up((Context) g.this.j) : measuredHeight;
        }

        @Override // com.bytedance.sdk.openadsdk.core.w.j
        public int xt() {
            SSWebView sSWebView = g.this.i != null ? (SSWebView) g.this.i.get() : null;
            int measuredWidth = sSWebView != null ? sSWebView.getMeasuredWidth() : -1;
            return measuredWidth <= 0 ? ed.r((Context) g.this.j) : measuredWidth;
        }
    };
    protected com.bytedance.sdk.openadsdk.core.w.m av = new com.bytedance.sdk.openadsdk.core.w.m() { // from class: com.bytedance.sdk.openadsdk.core.g.j.xt.g.7
        @Override // com.bytedance.sdk.openadsdk.core.w.m
        public void j() {
            SSWebView sSWebView = g.this.i != null ? (SSWebView) g.this.i.get() : null;
            if (sSWebView == null) {
                return;
            }
            sSWebView.onPause();
        }

        @Override // com.bytedance.sdk.openadsdk.core.w.m
        public void xt() {
            SSWebView sSWebView = g.this.i != null ? (SSWebView) g.this.i.get() : null;
            if (sSWebView == null) {
                return;
            }
            sSWebView.pauseTimers();
        }
    };
    private final com.bytedance.sdk.openadsdk.core.w.xt gx = new com.bytedance.sdk.openadsdk.core.w.xt() { // from class: com.bytedance.sdk.openadsdk.core.g.j.xt.g.8
        @Override // com.bytedance.sdk.openadsdk.core.w.xt
        public void j(boolean z, int i, String str) {
            if (z) {
                g gVar = g.this;
                gVar.vl = true;
                if (gVar.ed) {
                    g gVar2 = g.this;
                    gVar2.j(gVar2.la, g.this.gq, g.this.rn, g.this.wq, g.this.uf);
                    g.this.ed = false;
                }
            }
            if (ln.oq(g.this.w)) {
                g.this.j(z, i, str);
            }
        }
    };
    private final com.bytedance.sdk.openadsdk.qv.j n = new com.bytedance.sdk.openadsdk.qv.j() { // from class: com.bytedance.sdk.openadsdk.core.g.j.xt.g.9
        @Override // com.bytedance.sdk.openadsdk.qv.j
        public void j() {
            g.this.j.tl(1);
        }
    };

    private void f() {
        WeakReference<SSWebView> weakReference;
        if (this.ws.getAndSet(true) || (weakReference = this.i) == null) {
            return;
        }
        try {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(weakReference.get(), "translationY", ed.up((Context) this.j), 0.0f);
            objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
            objectAnimatorOfFloat.setDuration(1000L);
            objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.sdk.openadsdk.core.g.j.xt.g.3
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    g.this.ws.set(false);
                }
            });
            objectAnimatorOfFloat.start();
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.j(th);
        }
    }

    private void kt() {
        com.bytedance.sdk.openadsdk.core.g.j.cw.j jVar = this.ch;
        if (jVar == null) {
            return;
        }
        jVar.j(new com.bytedance.sdk.openadsdk.core.g.j.cw.j() { // from class: com.bytedance.sdk.openadsdk.core.g.j.xt.g.10
        });
    }

    private void tj() {
        this.m = ln.tl(this.w);
        float fUo = this.w.uo();
        if (TextUtils.isEmpty(this.m)) {
            return;
        }
        if (this.s == 1) {
            if (this.m.contains("?")) {
                this.m += "&orientation=portrait";
            } else {
                this.m += "?orientation=portrait";
            }
        }
        if (this.m.contains("?")) {
            this.m += "&height=" + this.l + "&width=" + this.f8145a + "&aspect_ratio=" + fUo;
        } else {
            this.m += "?height=" + this.l + "&width=" + this.f8145a + "&aspect_ratio=" + fUo;
        }
        this.m = com.bytedance.sdk.openadsdk.core.component.reward.up.j.j(this.m);
    }

    private void v() {
        WeakReference<SSWebView> weakReference;
        final SSWebView sSWebView;
        if (this.ws.getAndSet(true) || (weakReference = this.i) == null || (sSWebView = weakReference.get()) == null) {
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(sSWebView, "translationY", 0.0f, ed.up((Context) this.j));
        objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        objectAnimatorOfFloat.setDuration(1000L);
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.sdk.openadsdk.core.g.j.xt.g.4
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                ed.j((View) sSWebView, 8);
                g.this.ws.set(false);
            }
        });
        objectAnimatorOfFloat.start();
    }

    private void x() {
        rn rnVar = this.r;
        if (rnVar == null) {
            return;
        }
        rnVar.j(new SSWebView.xt() { // from class: com.bytedance.sdk.openadsdk.core.g.j.xt.g.5
            @Override // com.bytedance.sdk.component.widget.SSWebView.xt
            public void j(int i) {
                rn rnVar2 = g.this.r;
                if (rnVar2 != null) {
                    rnVar2.j(i);
                }
            }
        });
    }

    public void av() {
        com.bytedance.sdk.openadsdk.core.jy.tl tlVar = this.up;
        if (tlVar != null) {
            tlVar.qv();
        }
    }

    public void az() {
        com.bytedance.sdk.openadsdk.core.jy.tl tlVar = this.up;
        if (tlVar != null) {
            tlVar.g();
        }
    }

    public void g() {
        this.up = null;
    }

    public void i() {
        com.bytedance.sdk.openadsdk.core.jy.tl tlVar = this.up;
        if (tlVar != null) {
            tlVar.vl();
        }
    }

    public void jy() {
        WeakReference<SSWebView> weakReference = this.i;
        SSWebView sSWebView = weakReference != null ? weakReference.get() : null;
        if (sSWebView != null) {
            c.j(this.j, sSWebView);
            c.j(sSWebView);
            sSWebView.destroy();
        }
        WeakReference<SSWebView> weakReference2 = this.i;
        if (weakReference2 != null) {
            weakReference2.clear();
        }
        rn rnVar = this.r;
        if (rnVar != null) {
            rnVar.l();
        }
        com.bytedance.sdk.openadsdk.core.jy.tl tlVar = this.up;
        if (tlVar != null) {
            tlVar.j(true);
            this.up.av();
        }
        com.bytedance.sdk.openadsdk.core.jy.r rVar = this.tl;
        if (rVar != null) {
            rVar.m();
        }
        this.h.clear();
    }

    public void mi() {
        SSWebView sSWebView;
        WeakReference<SSWebView> weakReference = this.i;
        if (weakReference == null || (sSWebView = weakReference.get()) == null) {
            return;
        }
        sSWebView.loadUrl("about:blank");
    }

    public void oq() {
        WeakReference<SSWebView> weakReference = this.i;
        SSWebView sSWebView = weakReference != null ? weakReference.get() : null;
        if (sSWebView != null) {
            sSWebView.onResume();
        }
        rn rnVar = this.r;
        if (rnVar != null) {
            rnVar.s();
            if (sSWebView != null) {
                if (sSWebView.getVisibility() == 0) {
                    this.r.m(true);
                    j(true);
                    j(false, true);
                } else {
                    this.r.m(false);
                    j(false);
                    j(true, false);
                }
            }
        }
        com.bytedance.sdk.openadsdk.core.jy.r rVar = this.tl;
        if (rVar != null) {
            rVar.r();
        }
        com.bytedance.sdk.openadsdk.core.widget.j.r rVar2 = this.ae;
        if (rVar2 != null) {
            rVar2.xt(false);
        }
    }

    public void qv() {
        WeakReference<SSWebView> weakReference = this.i;
        SSWebView sSWebView = weakReference != null ? weakReference.get() : null;
        if (sSWebView != null) {
            sSWebView.onPause();
        }
        rn rnVar = this.r;
        if (rnVar != null) {
            rnVar.a();
            this.r.m(false);
            j(false);
            j(true, false);
        }
        com.bytedance.sdk.openadsdk.core.widget.j.r rVar = this.ae;
        if (rVar != null) {
            rVar.cw();
        }
    }

    public void vl() {
        com.bytedance.sdk.openadsdk.core.jy.r rVar = this.tl;
        if (rVar != null) {
            rVar.up();
        }
    }

    public void w() {
        com.bytedance.sdk.openadsdk.core.jy.tl tlVar = this.up;
        if (tlVar != null) {
            tlVar.cw();
            this.up.r();
        }
    }

    public void ws() {
        SSWebView sSWebView;
        WeakReference<SSWebView> weakReference = this.i;
        if (weakReference == null || (sSWebView = weakReference.get()) == null) {
            return;
        }
        sSWebView.onResume();
        sSWebView.resumeTimers();
        ed.j((View) sSWebView, 1.0f);
        x();
    }

    public void ae() {
        com.bytedance.sdk.openadsdk.core.jy.r rVar = this.tl;
        if (rVar != null) {
            rVar.j(System.currentTimeMillis());
        }
    }

    public void cw() {
        SSWebView sSWebView;
        WeakReference<SSWebView> weakReference = this.i;
        if (weakReference == null || (sSWebView = weakReference.get()) == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.widget.j.r rVar = new com.bytedance.sdk.openadsdk.core.widget.j.r(this.j, this.r, this.w.fs(), this.tl) { // from class: com.bytedance.sdk.openadsdk.core.g.j.xt.g.13
            @Override // com.bytedance.sdk.openadsdk.core.widget.j.r, android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                com.bytedance.sdk.openadsdk.core.jy.tl tlVar = g.this.up;
                if (tlVar != null) {
                    tlVar.ae();
                }
                super.onPageFinished(webView, str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.j.r, android.webkit.WebViewClient
            public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                com.bytedance.sdk.openadsdk.core.jy.tl tlVar = g.this.up;
                if (tlVar != null) {
                    tlVar.m();
                }
                super.onPageStarted(webView, str, bitmap);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.j.r, android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i, String str, String str2) {
                g.this.jy.set(false);
                g gVar = g.this;
                gVar.g = i;
                gVar.oq = str;
                if (gVar.up != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        if (Build.VERSION.SDK_INT >= 23) {
                            jSONObject.put("code", i);
                            jSONObject.put("msg", str);
                        }
                        g.this.up.xt(jSONObject);
                    } catch (JSONException unused) {
                    }
                }
                super.onReceivedError(webView, i, str, str2);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.j.r, android.webkit.WebViewClient
            @TargetApi(21)
            public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                if (g.this.up != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("code", webResourceResponse.getStatusCode());
                        jSONObject.put("msg", webResourceResponse.getReasonPhrase());
                        g.this.up.xt(jSONObject);
                    } catch (JSONException unused) {
                    }
                }
                if (g.this.m.equals(String.valueOf(webResourceRequest.getUrl()))) {
                    if (webResourceRequest.isForMainFrame()) {
                        g.this.jy.set(false);
                    }
                    if (webResourceResponse != null) {
                        g.this.g = webResourceResponse.getStatusCode();
                        g.this.oq = "onReceivedHttpError";
                    }
                }
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.j.r, android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                WebResourceResponse webResourceResponseJ = g.this.j(str);
                return webResourceResponseJ != null ? webResourceResponseJ : super.shouldInterceptRequest(webView, str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.j.r, android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
                try {
                    String string = webResourceRequest.getUrl().toString();
                    if (g.this.w != null) {
                        WebResourceResponse webResourceResponseJ = g.this.j(string);
                        if (webResourceResponseJ != null) {
                            return webResourceResponseJ;
                        }
                        if (TextUtils.isEmpty(g.this.w.el())) {
                            return super.shouldInterceptRequest(webView, string);
                        }
                        g.this.xt++;
                        return super.shouldInterceptRequest(webView, string);
                    }
                    return super.shouldInterceptRequest(webView, string);
                } catch (Throwable unused) {
                    return super.shouldInterceptRequest(webView, webResourceRequest);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.j.r, android.webkit.WebViewClient
            @TargetApi(23)
            public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                if (webResourceRequest.isForMainFrame()) {
                    g.this.jy.set(false);
                }
                if (g.this.up != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        if (Build.VERSION.SDK_INT >= 23) {
                            jSONObject.put("code", webResourceError.getErrorCode());
                            jSONObject.put("msg", webResourceError.getDescription());
                        }
                        g.this.up.xt(jSONObject);
                    } catch (JSONException unused) {
                    }
                }
                g.this.g = webResourceError.getErrorCode();
                g.this.oq = String.valueOf(webResourceError.getDescription());
                super.onReceivedError(webView, webResourceRequest, webResourceError);
            }
        };
        this.ae = rVar;
        sSWebView.setWebViewClient(rVar);
        j(sSWebView);
        sSWebView.setBackgroundColor(-1);
        sSWebView.setDisplayZoomControls(false);
        sSWebView.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.j.cw(this.r, this.tl) { // from class: com.bytedance.sdk.openadsdk.core.g.j.xt.g.2
            @Override // com.bytedance.sdk.openadsdk.core.widget.j.cw, android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                super.onProgressChanged(webView, i);
            }
        });
        sSWebView.setDownloadListener(this.v);
    }

    public void m() {
        SSWebView sSWebView;
        WeakReference<SSWebView> weakReference = this.i;
        if (weakReference == null || (sSWebView = weakReference.get()) == null) {
            return;
        }
        ed.j((View) sSWebView, 0);
        if (this.x == 1) {
            ed.j((View) sSWebView, 0.0f);
        }
        if (this.x == 2) {
            f();
        }
        rn rnVar = this.r;
        if (rnVar != null) {
            rnVar.j(uf.av(this.w), false);
        }
        j(true);
        xt(true);
        j(false, true);
    }

    protected boolean r() {
        String str = this.m;
        if (str == null) {
            return false;
        }
        try {
            return Uri.parse(str).getQueryParameterNames().contains("show_landingpage");
        } catch (Exception unused) {
            return false;
        }
    }

    public void tl() {
        if (this.j.e() instanceof com.bytedance.sdk.openadsdk.core.component.reward.r.g) {
            v();
            return;
        }
        WeakReference<SSWebView> weakReference = this.i;
        if (weakReference == null) {
            return;
        }
        ed.j((View) weakReference.get(), 8);
    }

    public void up() {
        SSWebView sSWebView;
        WeakReference<SSWebView> weakReference = this.i;
        if (weakReference == null || (sSWebView = weakReference.get()) == null || this.qv) {
            return;
        }
        sSWebView.loadUrl(this.m);
        this.qv = true;
    }

    public void xt() {
        SSWebView sSWebView;
        WeakReference<SSWebView> weakReference = this.i;
        if (weakReference == null || (sSWebView = weakReference.get()) == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        com.bytedance.sdk.openadsdk.core.jy.tl tlVar = new com.bytedance.sdk.openadsdk.core.jy.tl(this.mi, this.w, jSONObject);
        this.up = tlVar;
        tlVar.j(jSONObject, "webview_source", (Object) 2);
        com.bytedance.sdk.openadsdk.core.jy.r rVarXt = new com.bytedance.sdk.openadsdk.core.jy.r(this.w, sSWebView).xt(true);
        this.tl = rVarXt;
        rVarXt.j(true);
        tj();
        this.tl.j(r() ? "landingpage_endcard" : this.kt ? "reward_endcard" : "fullscreen_endcard");
        rn rnVar = new rn(this.j) { // from class: com.bytedance.sdk.openadsdk.core.g.j.xt.g.12
        };
        this.r = rnVar;
        rnVar.xt(sSWebView).j(this.w).xt(this.w.fs()).cw(this.w.os()).cw(this.kt ? 7 : 5).j(this.az).r(uf.av(this.w)).j(sSWebView).xt(com.bytedance.sdk.openadsdk.core.qv.cw.oq.j(this.w)).j(this.up).j(this.mi).j(this.tj).j(this.av).j(this.f).j(this.n);
        this.r.j(this.gx);
    }

    @Override // com.bytedance.sdk.component.qv.j.j.cw
    public boolean j(Map<String, Object> map, Map<String, Object> map2, com.bytedance.sdk.component.qv.j.j jVar) {
        if (this.p != 0) {
            m();
            return true;
        }
        j();
        xt();
        cw();
        kt();
        return true;
    }

    public void j(boolean z, int i, String str) {
        com.bytedance.sdk.openadsdk.core.jy.tl tlVar = this.up;
        if (tlVar == null) {
            return;
        }
        if (z) {
            tlVar.xt();
        } else {
            tlVar.j(i, str);
        }
    }

    protected void j() {
        final SSWebView sSWebView;
        WeakReference<SSWebView> weakReference = this.i;
        if (weakReference == null || (sSWebView = weakReference.get()) == null) {
            return;
        }
        sSWebView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.sdk.openadsdk.core.g.j.xt.g.11
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                SSWebView sSWebView2 = sSWebView;
                if (sSWebView2 == null || sSWebView2.getViewTreeObserver() == null) {
                    return;
                }
                sSWebView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                int measuredWidth = sSWebView.getMeasuredWidth();
                int measuredHeight = sSWebView.getMeasuredHeight();
                if (sSWebView.getVisibility() == 0) {
                    g.this.j(measuredWidth, measuredHeight);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(int i, int i2) {
        if (this.r == null || this.j.isFinishing()) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(MediaFormat.KEY_WIDTH, i);
            jSONObject.put(MediaFormat.KEY_HEIGHT, i2);
            this.r.j("resize", jSONObject);
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
    }

    protected void j(SSWebView sSWebView) {
        if (sSWebView == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.widget.j.xt.j(this.j).j(false).xt(false).j(sSWebView);
        kt.j(sSWebView, h.xt, n.r(this.w));
        ed.j((com.bytedance.sdk.component.jy.cw) sSWebView);
        int i = Build.VERSION.SDK_INT;
        sSWebView.setMixedContentMode(0);
        if (i < 24) {
            sSWebView.setLayerType(0, null);
        }
    }

    public void xt(boolean z) {
        if (this.r == null || this.j.isFinishing()) {
            return;
        }
        try {
            this.r.m(z);
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
    }

    public void j(boolean z) {
        if (this.r == null || this.j.isFinishing()) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("viewStatus", z ? 1 : 0);
            this.r.j("viewableChange", jSONObject);
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
    }

    public void j(boolean z, boolean z2) {
        if (this.r == null || this.j.isFinishing()) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("endcard_mute", z);
            jSONObject.put("endcard_show", z2);
            this.r.j("endcard_control_event", jSONObject);
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
    }

    public void j(double d, double d2, double d3, double d4, String str) {
        if (this.r == null || this.j.isFinishing()) {
            return;
        }
        if (!this.vl) {
            this.la = d;
            this.gq = d2;
            this.wq = d4;
            this.rn = d3;
            this.uf = str;
            this.ed = true;
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("x", d);
            jSONObject.put("y", d2);
            jSONObject.put(MediaFormat.KEY_WIDTH, d3);
            jSONObject.put(MediaFormat.KEY_HEIGHT, d4);
            jSONObject.put("videoFrameKey", str);
            this.r.j("endcardTransform", jSONObject);
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public WebResourceResponse j(String str) {
        if (!str.startsWith("csjclientimg://")) {
            return null;
        }
        Bitmap bitmap = this.h.get(str.replace("csjclientimg://", ""));
        if (bitmap == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        return new WebResourceResponse("text/html", "UTF-8", new ByteArrayInputStream(byteArrayOutputStream.toByteArray()));
    }
}
