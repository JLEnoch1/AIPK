package com.bytedance.sdk.openadsdk.core.component.reward.endcard;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.webkit.DownloadListener;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import com.bykv.vk.openvk.component.video.j.up.xt;
import com.bytedance.sdk.component.adexpress.xt.ws;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity;
import com.bytedance.sdk.openadsdk.core.component.reward.endcard.layout.AbstractEndCardFrameLayout;
import com.bytedance.sdk.openadsdk.core.component.reward.r.up;
import com.bytedance.sdk.openadsdk.core.jy.tl;
import com.bytedance.sdk.openadsdk.core.qv.cw.oq;
import com.bytedance.sdk.openadsdk.core.rn;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.e;
import com.bytedance.sdk.openadsdk.core.tj.ln;
import com.bytedance.sdk.openadsdk.core.tj.n;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class xt extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.bytedance.sdk.openadsdk.core.w.xt f8129a;
    private final Map<String, Bitmap> ch;
    private String gq;
    private double h;
    private double l;
    private double la;
    private double p;
    private boolean rn;
    private final com.bytedance.sdk.openadsdk.qv.j s;

    public xt(TTBaseVideoActivity tTBaseVideoActivity, n nVar, String str, int i, int i2, boolean z, AbstractEndCardFrameLayout abstractEndCardFrameLayout) {
        super(tTBaseVideoActivity, nVar, str, i, i2, z);
        this.ch = new HashMap();
        this.s = new com.bytedance.sdk.openadsdk.qv.j() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.endcard.xt.1
            @Override // com.bytedance.sdk.openadsdk.qv.j
            public void j() {
                xt.this.j.tl(1);
            }
        };
        this.f8129a = new com.bytedance.sdk.openadsdk.core.w.xt() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.endcard.xt.2
            @Override // com.bytedance.sdk.openadsdk.core.w.xt
            public void j(boolean z2, int i3, String str2) {
                if (z2) {
                    xt xtVar = xt.this;
                    xtVar.av = true;
                    if (xtVar.rn) {
                        xt xtVar2 = xt.this;
                        xtVar2.j(xtVar2.l, xt.this.p, xt.this.h, xt.this.la, xt.this.gq);
                        xt.this.rn = false;
                    }
                }
                if (ln.oq(xt.this.xt)) {
                    xt.this.j(z2, i3, str2);
                }
            }
        };
        this.ae = abstractEndCardFrameLayout.getEndCardWebView();
        j();
    }

    private void p() {
        this.oq = ln.tl(this.xt);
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
        } else {
            this.oq += "?height=" + this.tj + "&width=" + this.kt + "&aspect_ratio=" + fUo;
        }
        this.oq = com.bytedance.sdk.openadsdk.core.component.reward.up.j.j(this.oq);
    }

    protected boolean a() {
        String str = this.oq;
        if (str == null) {
            return false;
        }
        try {
            return Uri.parse(str).getQueryParameterNames().contains("show_landingpage");
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.endcard.j
    public void az() {
        super.az();
        this.ch.clear();
    }

    public void l() {
        SSWebView sSWebView;
        if (this.az || (sSWebView = this.ae) == null || sSWebView.getWebView() == null) {
            return;
        }
        this.ae.loadUrl(this.oq);
        this.az = true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.endcard.j
    public String x() {
        return "endcard";
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.endcard.j
    public void j(boolean z, Map<String, Object> map, View view) {
        if (this.ae == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        tl tlVar = new tl(this.cw, this.xt, jSONObject);
        this.g = tlVar;
        tlVar.j(jSONObject, "webview_source", (Object) 2);
        com.bytedance.sdk.openadsdk.core.jy.r rVarXt = new com.bytedance.sdk.openadsdk.core.jy.r(this.xt, this.ae).xt(true);
        this.vl = rVarXt;
        rVarXt.j(true);
        p();
        this.vl.j(a() ? "landingpage_endcard" : z ? "reward_endcard" : "fullscreen_endcard");
        rn rnVar = new rn(this.j);
        this.tl = rnVar;
        rnVar.xt(this.ae).j(this.xt).xt(this.xt.fs()).cw(this.xt.os()).cw(z ? 7 : 5).j(this.v).r(uf.av(this.xt)).j(this.ae).xt(oq.j(this.xt)).j(this.g).j(this.cw).j(map).j(this.x).j(view).j(this.s);
        this.tl.j(this.f8129a);
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.endcard.j
    public void j(DownloadListener downloadListener, com.bytedance.sdk.openadsdk.core.xt.xt xtVar) {
        if (this.ae == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.widget.j.r rVar = new com.bytedance.sdk.openadsdk.core.widget.j.r(this.j, this.tl, this.xt.fs(), this.vl) { // from class: com.bytedance.sdk.openadsdk.core.component.reward.endcard.xt.3
            @Override // com.bytedance.sdk.openadsdk.core.widget.j.r, android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                tl tlVar = xt.this.g;
                if (tlVar != null) {
                    tlVar.ae();
                }
                super.onPageFinished(webView, str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.j.r, android.webkit.WebViewClient
            public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                tl tlVar = xt.this.g;
                if (tlVar != null) {
                    tlVar.m();
                }
                super.onPageStarted(webView, str, bitmap);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.j.r, android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i, String str, String str2) {
                xt.this.i.set(false);
                xt.this.w = this.tl;
                xt xtVar2 = xt.this;
                xtVar2.jy = i;
                xtVar2.ws = str;
                if (xtVar2.g != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        if (Build.VERSION.SDK_INT >= 23) {
                            jSONObject.put("code", i);
                            jSONObject.put("msg", str);
                        }
                        xt.this.g.xt(jSONObject);
                    } catch (JSONException unused) {
                    }
                }
                super.onReceivedError(webView, i, str, str2);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.j.r, android.webkit.WebViewClient
            @TargetApi(21)
            public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                if (xt.this.g != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("code", webResourceResponse.getStatusCode());
                        jSONObject.put("msg", webResourceResponse.getReasonPhrase());
                        xt.this.g.xt(jSONObject);
                    } catch (JSONException unused) {
                    }
                }
                if (xt.this.oq.equals(String.valueOf(webResourceRequest.getUrl()))) {
                    if (webResourceRequest.isForMainFrame()) {
                        xt.this.i.set(false);
                        xt.this.w = this.tl;
                    }
                    if (webResourceResponse != null) {
                        xt.this.jy = webResourceResponse.getStatusCode();
                        xt.this.ws = "onReceivedHttpError";
                    }
                }
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.j.r, android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                WebResourceResponse webResourceResponseJ = xt.this.j(str);
                return webResourceResponseJ != null ? webResourceResponseJ : super.shouldInterceptRequest(webView, str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.j.r, android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
                try {
                    String string = webResourceRequest.getUrl().toString();
                    xt xtVar2 = xt.this;
                    if (xtVar2.xt != null) {
                        WebResourceResponse webResourceResponseJ = xtVar2.j(string);
                        if (webResourceResponseJ != null) {
                            return webResourceResponseJ;
                        }
                        if (TextUtils.isEmpty(xt.this.xt.el())) {
                            return super.shouldInterceptRequest(webView, string);
                        }
                        xt.this.up++;
                        return super.shouldInterceptRequest(webView, string);
                    }
                    return super.shouldInterceptRequest(webView, string);
                } catch (Throwable th) {
                    vl.cw("CommonEndCard", "shouldInterceptRequest error1", th);
                    return super.shouldInterceptRequest(webView, webResourceRequest);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.j.r, android.webkit.WebViewClient
            @TargetApi(23)
            public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                if (webResourceRequest.isForMainFrame()) {
                    xt.this.i.set(false);
                    xt.this.w = this.tl;
                }
                if (xt.this.g != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        if (Build.VERSION.SDK_INT >= 23) {
                            jSONObject.put("code", webResourceError.getErrorCode());
                            jSONObject.put("msg", webResourceError.getDescription());
                        }
                        xt.this.g.xt(jSONObject);
                    } catch (JSONException unused) {
                    }
                }
                xt.this.jy = webResourceError.getErrorCode();
                xt.this.ws = String.valueOf(webResourceError.getDescription());
                super.onReceivedError(webView, webResourceRequest, webResourceError);
            }
        };
        this.qv = rVar;
        this.ae.setWebViewClient(rVar);
        j(this.ae);
        this.ae.setBackgroundColor(-1);
        this.ae.setDisplayZoomControls(false);
        this.ae.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.j.cw(this.tl, this.vl) { // from class: com.bytedance.sdk.openadsdk.core.component.reward.endcard.xt.4
            @Override // com.bytedance.sdk.openadsdk.core.widget.j.cw, android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                super.onProgressChanged(webView, i);
            }
        });
        this.ae.setDownloadListener(downloadListener);
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.endcard.j
    public void j(int i) {
        super.j(i);
        j(true);
        cw(true);
        j(false, true);
    }

    public void j(double d, double d2, double d3, double d4, String str) {
        if (this.tl == null || this.j.isFinishing()) {
            return;
        }
        if (!this.av) {
            this.l = d;
            this.p = d2;
            this.la = d4;
            this.h = d3;
            this.gq = str;
            this.rn = true;
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("x", d);
            jSONObject.put("y", d2);
            jSONObject.put(MediaFormat.KEY_WIDTH, d3);
            jSONObject.put(MediaFormat.KEY_HEIGHT, d4);
            jSONObject.put("videoFrameKey", str);
            this.tl.j("endcardTransform", jSONObject);
        } catch (JSONException unused) {
        }
    }

    public void j(ws wsVar) {
        double dTl;
        double dG;
        double d;
        double dAe;
        if (e.x(this.xt)) {
            double d2 = this.kt;
            double d3 = this.tj;
            if (wsVar == null || !this.j.e().ae() || (wsVar.tl() == 0.0d && wsVar.g() == 0.0d)) {
                dTl = d2;
                dG = d3;
                d = 0.0d;
                dAe = 0.0d;
            } else {
                double dM = wsVar.m();
                d = dM;
                dAe = wsVar.ae();
                dTl = wsVar.tl();
                dG = wsVar.g();
            }
            j(d, dAe, dTl, dG, null);
            if (this.j.e() instanceof up) {
                return;
            }
            final double d4 = d;
            final double d5 = dAe;
            final double d6 = dTl;
            final double d7 = dG;
            com.bykv.vk.openvk.component.video.j.up.xt.j(2147483647L, ln.j(this.xt), new xt.InterfaceC0187xt() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.endcard.xt.5
                @Override // com.bykv.vk.openvk.component.video.j.up.xt.InterfaceC0187xt
                public void j(Bitmap bitmap) {
                    if (bitmap != null) {
                        String strValueOf = String.valueOf(bitmap.hashCode());
                        xt.this.ch.put(strValueOf, bitmap);
                        xt.this.j(d4, d5, d6, d7, strValueOf);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public WebResourceResponse j(String str) {
        if (!str.startsWith("csjclientimg://")) {
            return null;
        }
        Bitmap bitmap = this.ch.get(str.replace("csjclientimg://", ""));
        if (bitmap == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        return new WebResourceResponse("text/html", "UTF-8", new ByteArrayInputStream(byteArrayOutputStream.toByteArray()));
    }
}
