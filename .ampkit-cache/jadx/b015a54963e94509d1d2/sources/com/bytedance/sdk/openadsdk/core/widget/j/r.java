package com.bytedance.sdk.openadsdk.core.widget.j;

import android.annotation.TargetApi;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.component.adexpress.up.up;
import com.bytedance.sdk.component.utils.qv;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.component.utils.ws;
import com.bytedance.sdk.component.utils.xt;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.core.jy.m;
import com.bytedance.sdk.openadsdk.core.nativeexpress.ae;
import com.bytedance.sdk.openadsdk.core.oq;
import com.bytedance.sdk.openadsdk.core.qv.tl;
import com.bytedance.sdk.openadsdk.core.rn;
import com.bytedance.sdk.openadsdk.core.rn.kt;
import com.bytedance.sdk.openadsdk.core.rn.la;
import com.bytedance.sdk.openadsdk.core.rn.n;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.gq;
import com.bytedance.sdk.openadsdk.core.tj.p;
import com.bytedance.sdk.openadsdk.core.v;
import com.umeng.commonsdk.framework.UMModuleRegister;
import java.io.File;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes3.dex */
public class r extends WebViewClient implements SSWebView.cw {
    private static final HashSet<String> qv;
    protected final Context cw;
    private com.bytedance.sdk.openadsdk.jy.r j;
    protected final String r;
    protected com.bytedance.sdk.openadsdk.core.jy.r up;
    protected final rn xt;
    protected boolean m = true;
    protected boolean ae = true;
    protected volatile AtomicInteger tl = new AtomicInteger(0);
    private long g = -1;
    private boolean oq = false;

    static {
        HashSet<String> hashSet = new HashSet<>();
        qv = hashSet;
        hashSet.add("png");
        hashSet.add("ico");
        hashSet.add("jpg");
        hashSet.add("gif");
        hashSet.add("svg");
        hashSet.add("jpeg");
    }

    public r(Context context, rn rnVar, String str) {
        this.cw = context;
        this.xt = rnVar;
        this.r = str;
    }

    private boolean j(Uri uri) {
        File fileXt = com.bytedance.sdk.openadsdk.api.plugin.xt.xt(v.getContext());
        if (uri == null) {
            return false;
        }
        try {
            String lastPathSegment = uri.getLastPathSegment();
            if (lastPathSegment == null) {
                return false;
            }
            File canonicalFile = new File(fileXt, lastPathSegment).getCanonicalFile();
            if (canonicalFile.exists()) {
                return !canonicalFile.getPath().startsWith(fileXt.toString());
            }
            return false;
        } catch (Exception e) {
            vl.j(e);
            return false;
        }
    }

    private static String xt(String str) {
        int iLastIndexOf;
        String strSubstring;
        if (str == null || (iLastIndexOf = str.lastIndexOf(46)) < 0 || iLastIndexOf == str.length() - 1 || (strSubstring = str.substring(iLastIndexOf)) == null || !qv.contains(strSubstring.toLowerCase(Locale.getDefault()))) {
            return null;
        }
        return "image/" + strSubstring;
    }

    public void cw() {
        this.oq = true;
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView webView, String str) {
        super.onLoadResource(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        com.bytedance.sdk.openadsdk.core.jy.r rVar = this.up;
        if (rVar != null) {
            rVar.j(webView);
        }
        if (webView != null && this.m) {
            try {
                String strJ = xt.j(v.xt().ed(), this.r);
                if (!TextUtils.isEmpty(strJ)) {
                    qv.j(webView, strJ);
                }
            } catch (Throwable unused) {
            }
        }
        super.onPageFinished(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        com.bytedance.sdk.openadsdk.core.jy.r rVar = this.up;
        if (rVar != null) {
            rVar.j(webView, str, bitmap);
        }
        if (this.ae) {
            xt.j(this.cw).j(true).j(webView);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i, String str, String str2) {
        super.onReceivedError(webView, i, str, str2);
        com.bytedance.sdk.openadsdk.core.jy.r rVar = this.up;
        if (rVar != null) {
            rVar.j(i, str, str2, xt(str2));
        }
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(21)
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        if (this.up == null || webResourceResponse == null) {
            return;
        }
        Uri url = webResourceRequest.getUrl();
        String str = "";
        String string = url != null ? url.toString() : "";
        Map<String, String> requestHeaders = webResourceRequest.getRequestHeaders();
        if (requestHeaders.containsKey("Accept")) {
            str = requestHeaders.get("Accept");
        } else if (requestHeaders.containsKey("accept")) {
            str = requestHeaders.get("accept");
        }
        this.up.j(webResourceResponse.getStatusCode(), String.valueOf(webResourceResponse.getReasonPhrase()), string, str);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        if (sslErrorHandler != null) {
            try {
                sslErrorHandler.cancel();
            } catch (Throwable unused) {
            }
        }
        if (this.up != null) {
            int primaryError = 0;
            String str = "SslError: unknown";
            String url = null;
            if (sslError != null) {
                try {
                    primaryError = sslError.getPrimaryError();
                    str = "SslError: " + String.valueOf(sslError);
                    url = sslError.getUrl();
                } catch (Throwable unused2) {
                }
            }
            this.up.j(primaryError, str, url, xt(url));
        }
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        if (Build.VERSION.SDK_INT < 26) {
            return super.onRenderProcessGone(webView, renderProcessGoneDetail);
        }
        if (renderProcessGoneDetail.didCrash()) {
            vl.r("WebChromeClient", "The WebView rendering process crashed!");
            if (webView != null) {
                ViewGroup viewGroup = (ViewGroup) webView.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(webView);
                }
                webView.destroy();
                up.j().xt();
            }
            return true;
        }
        vl.r("WebChromeClient", "System killed the WebView rendering process to reclaim memory. Recreating...");
        if (webView != null) {
            ViewGroup viewGroup2 = (ViewGroup) webView.getParent();
            if (viewGroup2 != null) {
                viewGroup2.removeView(webView);
            }
            webView.destroy();
            up.j().xt();
        }
        return true;
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        if (webResourceRequest != null && j(webResourceRequest.getUrl())) {
            return null;
        }
        WebResourceResponse webResourceResponseShouldInterceptRequest = super.shouldInterceptRequest(webView, webResourceRequest);
        if (this.j != null) {
            webResourceResponseShouldInterceptRequest = this.j.j(webView, new com.bytedance.sdk.openadsdk.jy.xt(webResourceRequest, null), webResourceResponseShouldInterceptRequest);
        }
        if (j(webView, webResourceRequest)) {
            return new WebResourceResponse("", "", null);
        }
        List<p.cw> listJ = n.j().j(webResourceRequest.getUrl().toString());
        if (listJ == null || listJ.isEmpty()) {
            return webResourceResponseShouldInterceptRequest;
        }
        n nVarJ = n.j();
        String string = webResourceRequest.getUrl().toString();
        com.bytedance.sdk.openadsdk.core.jy.r rVar = this.up;
        return nVarJ.j(webResourceResponseShouldInterceptRequest, string, listJ, rVar != null ? rVar.tl() : null);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        rn rnVar;
        j(str);
        try {
            if (j(webView, str)) {
                return true;
            }
            com.bytedance.sdk.openadsdk.jy.r rVar = this.j;
            if (rVar != null) {
                rVar.j(webView, str);
            }
            Uri uri = Uri.parse(str);
            String lowerCase = uri.getScheme().toLowerCase();
            if ("bytedance".equals(lowerCase)) {
                kt.j(uri, this.xt);
                return true;
            }
            if (oq.i().gx() != null) {
                boolean zJ = false;
                if (((Boolean) oq.i().gx().apply(com.bytedance.sdk.openadsdk.i.r.j().j(15).j(Boolean.class).j(0, new la().j("uri", uri)).xt())).booleanValue()) {
                    rn rnVar2 = this.xt;
                    if (rnVar2 != null && rnVar2.tl() != null) {
                        boolean z = v.xt().sf() != 1;
                        if (com.bytedance.sdk.openadsdk.core.qv.cw.xt.xt.j(str) && z) {
                            com.bytedance.sdk.openadsdk.core.tj.n nVarTl = this.xt.tl();
                            com.bytedance.sdk.openadsdk.core.qv.xt.cw cwVarXt = tl.xt(this.cw, nVarTl, this.xt.ch(), true);
                            if (cwVarXt instanceof com.bytedance.sdk.openadsdk.core.qv.cw.up) {
                                ((com.bytedance.sdk.openadsdk.core.qv.cw.up) cwVarXt).m(true);
                            }
                            cwVarXt.j(nVarTl, false);
                            zJ = true;
                        } else {
                            zJ = com.bytedance.sdk.openadsdk.core.qv.cw.xt.xt.j(uri, this.xt.tl(), this.cw, this.xt.ch(), hashCode());
                        }
                    }
                    com.bytedance.sdk.openadsdk.core.xt.j().j("is_landing_page_open_market", true);
                    if (zJ) {
                        return true;
                    }
                }
            }
            if (!ws.j(str) && (rnVar = this.xt) != null && rnVar.tl() != null) {
                final String strCh = this.xt.ch();
                final com.bytedance.sdk.openadsdk.core.tj.n nVarTl2 = this.xt.tl();
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(uri);
                intent.addFlags(268435456);
                com.bytedance.sdk.openadsdk.core.jy.cw.xt(nVarTl2, strCh, "lp_open_dpl", lowerCase);
                if (!uf.xt(this.cw)) {
                    try {
                        j(this.cw, intent);
                        com.bytedance.sdk.openadsdk.core.jy.cw.j(nVarTl2, strCh, "lp_openurl", (Throwable) null);
                        com.bytedance.sdk.openadsdk.core.jy.cw.j(nVarTl2, strCh, "lp_deeplink_success_realtime", (Throwable) null);
                        m.j().j(nVarTl2, strCh, true);
                    } catch (Throwable th) {
                        com.bytedance.sdk.openadsdk.core.jy.cw.j(nVarTl2, strCh, "lp_openurl_failed", th);
                        com.bytedance.sdk.openadsdk.core.jy.cw.j(nVarTl2, strCh, "lp_deeplink_fail_realtime", th);
                    }
                } else if (uf.j(this.cw, intent)) {
                    com.bytedance.sdk.component.utils.xt.j(this.cw, intent, new xt.j() { // from class: com.bytedance.sdk.openadsdk.core.widget.j.r.1
                        @Override // com.bytedance.sdk.component.utils.xt.j
                        public void j() {
                            com.bytedance.sdk.openadsdk.core.jy.cw.j(nVarTl2, strCh, "lp_openurl", (Throwable) null);
                            com.bytedance.sdk.openadsdk.core.jy.cw.j(nVarTl2, strCh, "lp_deeplink_success_realtime", (Throwable) null);
                        }

                        @Override // com.bytedance.sdk.component.utils.xt.j
                        public void j(Throwable th2) {
                            com.bytedance.sdk.openadsdk.core.jy.cw.j(nVarTl2, strCh, "lp_openurl_failed", th2);
                            com.bytedance.sdk.openadsdk.core.jy.cw.j(nVarTl2, strCh, "lp_deeplink_fail_realtime", th2);
                        }
                    }, TextUtils.equals("main", UMModuleRegister.INNER));
                    m.j().j(nVarTl2, strCh, true);
                } else {
                    com.bytedance.sdk.openadsdk.core.jy.cw.j(nVarTl2, strCh, "lp_openurl_failed", (Throwable) null);
                    com.bytedance.sdk.openadsdk.core.jy.cw.j(nVarTl2, strCh, "lp_deeplink_fail_realtime", (Throwable) null);
                }
                return true;
            }
        } catch (Exception e) {
            vl.xt("WebChromeClient", "shouldOverrideUrlLoading", e);
            rn rnVar3 = this.xt;
            if (rnVar3 != null && rnVar3.g()) {
                return true;
            }
        }
        return super.shouldOverrideUrlLoading(webView, str);
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(23)
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        if (this.up == null || webResourceError == null) {
            return;
        }
        Uri url = webResourceRequest.getUrl();
        String str = "";
        String string = url != null ? url.toString() : "";
        Map<String, String> requestHeaders = webResourceRequest.getRequestHeaders();
        if (requestHeaders.containsKey("Accept")) {
            str = requestHeaders.get("Accept");
        } else if (requestHeaders.containsKey("accept")) {
            str = requestHeaders.get("accept");
        }
        this.up.j(webResourceError.getErrorCode(), String.valueOf(webResourceError.getDescription()), string, str);
    }

    protected boolean j(WebView webView, WebResourceRequest webResourceRequest) {
        return gq.j(webView, this.tl, this.xt, webResourceRequest, false, xt()) && !(this instanceof ae);
    }

    public boolean j(WebView webView, String str) {
        return gq.j(webView, this.tl, this.xt, str, false, xt()) && !(this instanceof ae);
    }

    public boolean xt() {
        return System.currentTimeMillis() - this.g < 1000;
    }

    private void j(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if ((str.contains("weixin://wap/pay") || str.contains("weixin://dl/business/?ticket")) || str.contains("alipays://platformapi/startapp?appId")) {
            com.bytedance.sdk.openadsdk.core.jy.cw.cw(this.xt.tl(), "landingpage", "lp_pay");
        }
    }

    public void xt(boolean z) {
        if (!z || this.oq) {
            this.g = System.currentTimeMillis();
        }
    }

    public r(Context context, rn rnVar, String str, com.bytedance.sdk.openadsdk.core.jy.r rVar) {
        this.cw = context;
        this.xt = rnVar;
        this.r = str;
        this.up = rVar;
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        if (str != null && j(Uri.parse(str))) {
            return null;
        }
        WebResourceResponse webResourceResponseShouldInterceptRequest = super.shouldInterceptRequest(webView, str);
        if (this.j != null) {
            webResourceResponseShouldInterceptRequest = this.j.j(webView, new com.bytedance.sdk.openadsdk.jy.xt(null, str), webResourceResponseShouldInterceptRequest);
        }
        if (j(webView, str)) {
            return new WebResourceResponse("", "", null);
        }
        List<p.cw> listJ = n.j().j(str);
        if (listJ == null || listJ.isEmpty()) {
            return webResourceResponseShouldInterceptRequest;
        }
        n nVarJ = n.j();
        com.bytedance.sdk.openadsdk.core.jy.r rVar = this.up;
        return nVarJ.j(webResourceResponseShouldInterceptRequest, str, listJ, rVar != null ? rVar.tl() : null);
    }

    private void j(Context context, Intent intent) {
        if (intent != null) {
            try {
                ComponentName componentNameResolveActivity = intent.resolveActivity(context.getPackageManager());
                if ((componentNameResolveActivity == null || !componentNameResolveActivity.getPackageName().equals(context.getPackageName())) && (intent.getFlags() & MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_PERFER_VIDEO) == 0) {
                    com.bytedance.sdk.component.utils.xt.j(context, intent, null, TextUtils.equals("main", UMModuleRegister.INNER));
                }
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.bytedance.sdk.component.widget.SSWebView.cw
    public void j(boolean z) {
        rn rnVar = this.xt;
        if (rnVar != null) {
            rnVar.cw(z);
        }
    }

    public r(Context context, rn rnVar, String str, com.bytedance.sdk.openadsdk.core.jy.r rVar, com.bytedance.sdk.openadsdk.jy.r rVar2) {
        this.cw = context;
        this.xt = rnVar;
        this.r = str;
        this.up = rVar;
        this.j = rVar2;
    }
}
