package com.beizi.ad.internal.view;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ProgressDialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.MutableContextWrapper;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Handler;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Pair;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.webkit.CookieManager;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.Toast;
import com.beizi.ad.AdActivity;
import com.beizi.ad.internal.h.o;
import com.beizi.ad.internal.h.u;
import com.beizi.ad.internal.h.x;
import com.beizi.ad.internal.j;
import com.beizi.ad.internal.k;
import com.beizi.ad.internal.video.AdVideoView;
import com.beizi.ad.internal.view.AdViewImpl;
import com.beizi.ad.internal.view.f;
import com.beizi.ad.lance.a.m;
import com.beizi.ad.model.f;
import com.beizi.fusion.R;
import com.google.android.material.badge.BadgeDrawable;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.umeng.analytics.pro.cj;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import org.android.agoo.message.MessageService;
import xyz.adscope.common.v2.conn.http.CommonHeader;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"ViewConstructor"})
public class AdWebView extends WebView implements com.beizi.ad.internal.view.c {
    private boolean A;
    private boolean B;
    private boolean C;
    private boolean D;
    private int E;
    private long F;
    private float G;
    private float H;
    private boolean I;
    private HttpURLConnection J;
    private InputStream K;
    private final Runnable L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f6849a;
    public com.beizi.ad.internal.f.c ad;
    public AdViewImpl adViewImpl;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected String f6850b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f6851c;
    private boolean d;
    private boolean e;
    private f f;
    private int g;
    public GestureDetector gestureDetector;
    private int h;
    private boolean i;
    private int j;
    private int k;
    private int l;
    private int m;
    public AdVideoView mAdVideoView;
    private int n;
    private boolean o;
    private boolean p;
    private Handler q;
    private boolean r;
    private int s;
    private ProgressDialog t;
    private boolean u;
    private boolean v;
    private int w;
    private int x;
    private int y;
    private boolean z;

    private class a extends WebViewClient {
        private a() {
        }

        @Override // android.webkit.WebViewClient
        public void onLoadResource(WebView webView, String str) {
            if (str.startsWith("http")) {
                try {
                    WebView.HitTestResult hitTestResult = AdWebView.this.getHitTestResult();
                    if (hitTestResult == null || hitTestResult.getExtra() == null) {
                        return;
                    }
                    if (hitTestResult.getExtra().equals(str)) {
                        int type = hitTestResult.getType();
                        if (type == 1 || type == 6 || type == 7 || type == 8) {
                            AdWebView.this.b(str);
                            webView.stopLoading();
                            AdWebView.this.c();
                        }
                    }
                } catch (NullPointerException unused) {
                }
            }
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            AdWebView adWebView = AdWebView.this;
            if (adWebView.ad.f6534a == k.SPLASH) {
                adWebView.visible();
            }
            if (AdWebView.this.i) {
                return;
            }
            webView.evaluateJavascript("javascript:window.mraid.util.pageFinished()", null);
            if (AdWebView.this.e) {
                f fVar = AdWebView.this.f;
                AdWebView adWebView2 = AdWebView.this;
                fVar.a(adWebView2, adWebView2.f6850b);
                AdWebView.this.i();
            }
            AdWebView.this.i = true;
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i, String str, String str2) {
            AdViewImpl adViewImpl = AdWebView.this.adViewImpl;
            if (adViewImpl == null || adViewImpl.getAdDispatcher() == null) {
                return;
            }
            AdWebView.this.adViewImpl.getAdDispatcher().a(2);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            AdWebView.this.h();
            AdViewImpl adViewImpl = AdWebView.this.adViewImpl;
            if (adViewImpl == null || adViewImpl.getAdDispatcher() == null) {
                return;
            }
            AdWebView.this.adViewImpl.getAdDispatcher().a(2);
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
            return AdWebView.this.a(webResourceRequest);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            AdViewImpl adViewImpl;
            m.a("lance", "Loading:::::::::::::::::::::::" + str);
            if (str.startsWith(HXBridgeUtil.JAVASCRIPT_STR)) {
                return false;
            }
            if (str.startsWith("mraid://")) {
                if (AdWebView.this.e) {
                    AdWebView.this.f.a(str, AdWebView.this.v);
                } else {
                    String host = Uri.parse(str).getHost();
                    if (host != null && host.equals(cj.q)) {
                        AdWebView.this.fireMRAIDEnabled();
                    } else if (host != null && host.equals("open")) {
                        AdWebView.this.f.a(str, AdWebView.this.v);
                    }
                }
                return true;
            }
            if (!str.startsWith("BeiZi://")) {
                AdWebView.this.b(str);
                AdWebView.this.c();
                return true;
            }
            try {
                String host2 = Uri.parse(str).getHost();
                if (!TextUtils.isEmpty(host2) && !"ClosePage".equals(host2)) {
                    AdWebView adWebView = AdWebView.this;
                    if (adWebView.ad != null && (adViewImpl = adWebView.adViewImpl) != null && adViewImpl.getAdParameters() != null) {
                        AdWebView adWebView2 = AdWebView.this;
                        adWebView2.ad.a(adWebView2, "", "", "", "", "", "", adWebView2.f6851c, adWebView2.adViewImpl.getAdParameters().a());
                        AdWebView.this.f6851c = true;
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            com.beizi.ad.internal.view.b.a(AdWebView.this, str);
            return true;
        }
    }

    public interface b {
        void a();
    }

    private class c extends WebView {
        @SuppressLint({"SetJavaScriptEnabled"})
        public c(Context context) {
            super(new MutableContextWrapper(context));
            x.a(this);
            setWebViewClient(new WebViewClient() { // from class: com.beizi.ad.internal.view.AdWebView.c.1

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                private boolean f6865c = false;

                @Override // android.webkit.WebViewClient
                public void onPageFinished(WebView webView, String str) {
                    u.a(c.this);
                    if (AdWebView.this.t != null && AdWebView.this.t.isShowing()) {
                        AdWebView.this.t.dismiss();
                    }
                    if (this.f6865c) {
                        this.f6865c = false;
                        c.this.destroy();
                        AdWebView.this.k();
                    } else {
                        c.this.setVisibility(0);
                        c cVar = c.this;
                        AdWebView.this.a(cVar);
                    }
                }

                @Override // android.webkit.WebViewClient
                public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                    boolean zH = AdWebView.this.h(str);
                    this.f6865c = zH;
                    if (zH && AdWebView.this.t != null && AdWebView.this.t.isShowing()) {
                        AdWebView.this.t.dismiss();
                    }
                    return this.f6865c;
                }
            });
        }
    }

    public AdWebView(AdViewImpl adViewImpl) {
        super(new MutableContextWrapper(adViewImpl.getContext()));
        this.d = false;
        this.ad = null;
        this.mAdVideoView = null;
        this.f6849a = false;
        this.o = false;
        this.p = false;
        this.q = new Handler();
        this.r = false;
        this.u = false;
        this.v = false;
        this.y = -1;
        this.z = false;
        this.A = false;
        this.B = false;
        this.C = false;
        this.D = false;
        this.E = 0;
        this.f6851c = false;
        this.J = null;
        this.K = null;
        this.L = new Runnable() { // from class: com.beizi.ad.internal.view.AdWebView.5
            @Override // java.lang.Runnable
            public void run() {
                if (AdWebView.this.r) {
                    return;
                }
                AdWebView.this.f();
                AdWebView.this.q.postDelayed(this, 1000L);
            }
        };
        setBackgroundColor(0);
        this.adViewImpl = adViewImpl;
        this.f6850b = f.f6916a[f.b.STARTING_DEFAULT.ordinal()];
        a();
        b();
        setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        AdViewImpl adViewImpl = this.adViewImpl;
        if (adViewImpl == null || !(adViewImpl instanceof InterstitialAdViewImpl)) {
            return;
        }
        ((InterstitialAdViewImpl) adViewImpl).g();
    }

    private void setCreativeHeight(int i) {
        this.m = i;
    }

    private void setCreativeWidth(int i) {
        this.l = i;
    }

    public boolean IsVideoWifiOnly() {
        return this.D;
    }

    public void closeWebResourceRequestConnection() {
        try {
            InputStream inputStream = this.K;
            if (inputStream != null) {
                inputStream.close();
            }
            HttpURLConnection httpURLConnection = this.J;
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.webkit.WebView, com.beizi.ad.internal.view.c
    public void destroy() {
        setVisibility(4);
        u.a(this);
        super.destroy();
        removeAllViews();
        j();
    }

    @Override // com.beizi.ad.internal.view.c
    public boolean failed() {
        return this.d;
    }

    public void fireMRAIDEnabled() {
        if (this.e) {
            return;
        }
        this.e = true;
        if (this.i) {
            this.f.a(this, this.f6850b);
            i();
        }
    }

    public HashMap<String, Object> getAdExtras() {
        com.beizi.ad.internal.f.c cVar = this.ad;
        if (cVar == null) {
            return null;
        }
        return cVar.j();
    }

    public int getAutoCloseTime() {
        return this.x;
    }

    public Context getContextFromMutableContext() {
        return getContext() instanceof MutableContextWrapper ? ((MutableContextWrapper) getContext()).getBaseContext() : getContext();
    }

    @Override // com.beizi.ad.internal.view.c
    public int getCreativeHeight() {
        return this.m;
    }

    public int getCreativeLeft() {
        return this.j;
    }

    public int getCreativeTop() {
        return this.k;
    }

    @Override // com.beizi.ad.internal.view.c
    public int getCreativeWidth() {
        return this.l;
    }

    protected f getMRAIDImplementation() {
        return this.f;
    }

    public int getOrientation() {
        return this.s;
    }

    public com.beizi.ad.internal.view.c getRealDisplayable() {
        AdVideoView adVideoView;
        return (!this.C || (adVideoView = this.mAdVideoView) == null) ? this : adVideoView;
    }

    @Override // com.beizi.ad.internal.view.c
    public int getRefreshInterval() {
        return this.n;
    }

    public int getShowCloseBtnTime() {
        return this.w;
    }

    boolean getUserInteraction() {
        return this.v;
    }

    @Override // com.beizi.ad.internal.view.c
    public View getView() {
        return this;
    }

    public void handleClickView(MotionEvent motionEvent, long j, long j2) {
        AdViewImpl adViewImpl = this.adViewImpl;
        if (adViewImpl == null || adViewImpl.getAdDispatcher() == null || this.adViewImpl.isRewardedVideo()) {
            return;
        }
        this.E++;
        this.adViewImpl.getAdDispatcher().d();
        this.ad.a(this.adViewImpl.getOpensNativeBrowser());
        this.ad.b(this.adViewImpl.isCloseMarketDialog());
        if (motionEvent == null) {
            this.ad.a(this, MessageService.MSG_DB_COMPLETE, "200", "105", "206", String.valueOf(j), String.valueOf(j2), this.f6851c, this.adViewImpl.getAdParameters().a());
        } else {
            this.ad.a(this, motionEvent.getX() + "", motionEvent.getY() + "", motionEvent.getRawX() + "", motionEvent.getRawY() + "", String.valueOf(j), String.valueOf(j2), this.f6851c, this.adViewImpl.getAdParameters().a());
        }
        this.f6851c = true;
    }

    public boolean isAutoPlay() {
        return this.z;
    }

    public boolean isMRAIDUseCustomClose() {
        return this.u;
    }

    public boolean isMuted() {
        return this.A;
    }

    public boolean isVideoFullScreen() {
        return this.B;
    }

    public void loadAd(com.beizi.ad.internal.f.c cVar) {
        int i;
        if (cVar == null) {
            return;
        }
        this.ad = cVar;
        setCreativeHeight(cVar.c());
        setCreativeWidth(cVar.d());
        setCreativeLeft(cVar.u());
        setCreativeTop(cVar.t());
        setRefreshInterval(cVar.w());
        if (cVar.o()) {
            this.w = cVar.r();
        } else {
            this.w = -1;
        }
        if (!cVar.n() || cVar.s() == 0) {
            this.x = -1;
        } else {
            this.x = cVar.s();
        }
        if (this.w == -1 && this.x == -1 && cVar.x() != f.a.ADP_IVIDEO) {
            this.w = 0;
        } else {
            int i2 = this.w;
            if (i2 != -1 && (i = this.x) != -1 && i2 > i) {
                this.w = i;
            }
        }
        this.z = cVar.p();
        this.A = cVar.m();
        this.B = cVar.k();
        this.s = cVar.v();
        this.D = cVar.l();
        this.y = -1;
        setInitialScale((int) ((com.beizi.ad.internal.h.a().i() * 100.0f) + 0.5f));
        loadAdAt(0);
    }

    public boolean loadAdAt(int i) {
        int creativeHeight;
        int creativeWidth;
        com.beizi.ad.internal.f.c cVar = this.ad;
        if (cVar != null && this.y != i) {
            if (!cVar.b().isEmpty() && this.ad.b().size() > i) {
                Pair<j, String> pair = this.ad.b().get(i);
                if (o.a((String) pair.second)) {
                    h();
                    return false;
                }
                if (pair.first == j.VIDEO) {
                    if (this.mAdVideoView == null) {
                        this.mAdVideoView = new AdVideoView(this);
                    }
                    this.mAdVideoView.transferAd(this, (String) pair.second);
                    this.C = true;
                    String strB = com.beizi.ad.lance.a.b.b("aHR0cDovL2Fib3V0OmJsYW5r");
                    if (!TextUtils.isEmpty(strB)) {
                        loadUrl(strB, com.beizi.ad.lance.a.j.a());
                    }
                } else {
                    a(this.ad.j());
                    String strF = f(e(d((String) pair.second)));
                    float fG = com.beizi.ad.internal.h.a().g();
                    float fH = com.beizi.ad.internal.h.a().h();
                    float fI = com.beizi.ad.internal.h.a().i();
                    if (getCreativeWidth() == -1 && getCreativeHeight() == -1) {
                        creativeWidth = -1;
                        creativeHeight = -1;
                    } else {
                        creativeHeight = (int) ((getCreativeHeight() * fI) + 0.5f);
                        creativeWidth = (int) ((getCreativeWidth() * fI) + 0.5f);
                    }
                    if (getCreativeLeft() == 0 && getCreativeTop() == 0) {
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(creativeWidth, creativeHeight, 17);
                        k kVar = this.ad.f6534a;
                        if (kVar == k.SPLASH) {
                            setLayoutParams(new FrameLayout.LayoutParams(-1, -1, 17));
                        } else if (kVar == k.BANNER) {
                            a(new FrameLayout.LayoutParams(-2, -1, 17));
                        } else {
                            a(layoutParams);
                        }
                    } else {
                        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(creativeWidth, creativeHeight, BadgeDrawable.TOP_START);
                        layoutParams2.setMargins((int) ((getCreativeLeft() * fG) + 0.5f), (int) ((getCreativeTop() * fH) + 0.5f), 0, 0);
                        if (this.ad.f6534a == k.SPLASH) {
                            setLayoutParams(new FrameLayout.LayoutParams(-1, -1, 17));
                        } else {
                            a(layoutParams2);
                        }
                    }
                    loadDataWithBaseURL(null, strF, "text/html", "UTF-8", null);
                    this.C = false;
                }
                this.y = i;
                return true;
            }
            h();
        }
        return false;
    }

    public boolean loadAdBy(int i) {
        return loadAdAt(this.y + i);
    }

    @Override // android.webkit.WebView, android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        f();
    }

    @Override // com.beizi.ad.internal.view.c
    public void onDestroy() {
        destroy();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ProgressDialog progressDialog = this.t;
        if (progressDialog == null || !progressDialog.isShowing()) {
            return;
        }
        this.t.dismiss();
    }

    @Override // android.webkit.WebView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    @Override // android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.v = true;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.F = System.currentTimeMillis();
            this.G = motionEvent.getX();
            this.H = motionEvent.getY();
            this.I = true;
        } else if (action == 1) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = this.F;
            if (jCurrentTimeMillis - j < 1000 && this.I) {
                handleClickView(motionEvent, j, jCurrentTimeMillis);
            }
        } else if (action == 2 && this.I && a(this.G, this.H, motionEvent.getX(), motionEvent.getY()) > 15.0f) {
            this.I = false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.webkit.WebView, android.view.View
    public void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        a(getWindowVisibility(), i);
    }

    @Override // android.webkit.WebView, android.view.View
    protected void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        a(i, getVisibility());
    }

    public void resize(int i, int i2, int i3, int i4, f.a aVar, boolean z) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(getLayoutParams());
        f fVar = this.f;
        if (!fVar.d) {
            this.g = layoutParams.width;
            this.h = layoutParams.height;
        }
        float f = displayMetrics.density;
        int i5 = (int) (((double) (i2 * f)) + 0.5d);
        int i6 = (int) (((double) (i * f)) + 0.5d);
        layoutParams.height = i5;
        layoutParams.width = i6;
        layoutParams.gravity = 17;
        AdViewImpl adViewImpl = this.adViewImpl;
        if (adViewImpl != null) {
            adViewImpl.a(i6, i5, i3, i4, aVar, z, fVar);
        }
        AdViewImpl adViewImpl2 = this.adViewImpl;
        if (adViewImpl2 != null) {
            adViewImpl2.f();
        }
        setLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void scrollTo(int i, int i2) {
        super.scrollTo(0, 0);
    }

    public void setCreativeLeft(int i) {
        this.j = i;
    }

    public void setCreativeTop(int i) {
        this.k = i;
    }

    public void setMRAIDUseCustomClose(boolean z) {
        this.u = z;
    }

    public void setRefreshInterval(int i) {
        this.n = i;
    }

    public boolean shouldDisplayButton() {
        if (this.ad.x() == f.a.ADP_BANNER) {
            return false;
        }
        if (this.ad.x() == f.a.ADP_IVIDEO) {
            if (this.ad.b().get(this.y).first != j.VIDEO) {
                return false;
            }
        } else if (this.y != 0) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.beizi.ad.internal.view.c
    public void visible() {
        Handler handler;
        AdViewImpl adViewImpl;
        setVisibility(0);
        this.adViewImpl.showAdLogo(this);
        this.adViewImpl.addDownloadTextView(this);
        k kVar = k.BANNER;
        if (kVar.equals(this.adViewImpl.getMediaType())) {
            AdViewImpl adViewImpl2 = this.adViewImpl;
            adViewImpl2.showBannerCloseBtn(adViewImpl2);
        }
        if (shouldDisplayButton() && (adViewImpl = this.adViewImpl) != null) {
            if (adViewImpl.getMediaType() == k.INTERSTITIAL) {
                this.adViewImpl.addInterstitialCloseButton(getShowCloseBtnTime(), getAutoCloseTime(), this, this.ad.x() == f.a.ADP_IVIDEO);
            } else {
                this.adViewImpl.isLoadToShow(this);
            }
        }
        AdViewImpl adViewImpl3 = this.adViewImpl;
        if (adViewImpl3 == null || adViewImpl3.getAdDispatcher() == null || this.adViewImpl.getMediaType() != kVar || (handler = this.q) == null) {
            return;
        }
        handler.postDelayed(new Runnable() { // from class: com.beizi.ad.internal.view.AdWebView.3
            @Override // java.lang.Runnable
            public void run() {
                AdWebView.this.adViewImpl.getAdDispatcher().a();
                AdWebView adWebView = AdWebView.this;
                com.beizi.ad.internal.f.c cVar = adWebView.ad;
                if (cVar != null) {
                    cVar.a(adWebView, adWebView.adViewImpl.getAdParameters().a());
                }
            }
        }, 500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String e(String str) {
        if (o.a(str)) {
            return str;
        }
        Resources resources = getResources();
        StringBuilder sb = new StringBuilder("<html><head><script>");
        if (resources == null || !o.a(sb, o.f6632b) || !o.a(sb, o.f6631a) || !o.a(sb)) {
            return str;
        }
        sb.append("</script></head>");
        return str.replaceFirst("<html>", Matcher.quoteReplacement(sb.toString()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String f(String str) {
        return !o.a(str) ? str.replaceFirst("<head>", Matcher.quoteReplacement(new StringBuilder("<head><meta name=\"viewport\" content=\"width=device-width,initial-scale=1.0,user-scalable=no\"/>").toString())) : str;
    }

    private boolean g(String str) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
        intent.setFlags(268435456);
        try {
            this.adViewImpl.getContext().startActivity(intent);
            return true;
        } catch (ActivityNotFoundException unused) {
            if (this.e) {
                Toast.makeText(this.adViewImpl.getContext(), R.string.beizi_action_cant_be_completed, 0).show();
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean h(String str) {
        String strB = com.beizi.ad.lance.a.b.b("aHR0cDovL2Fib3V0OmJsYW5r");
        if (str.startsWith("http") || str.startsWith(strB)) {
            return false;
        }
        return g(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        if (this.p) {
            this.r = false;
            this.q.removeCallbacks(this.L);
            this.q.post(this.L);
        }
    }

    private void j() {
        this.r = true;
        this.q.removeCallbacks(this.L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String d(String str) {
        if (o.a(str)) {
            return str;
        }
        str.trim();
        if (str.startsWith("<html>")) {
            return str;
        }
        return "<html><body style='padding:0;margin:0;'>" + str + "</body></html>";
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    protected void b() {
        this.f = new f(this);
        try {
            if (getContextFromMutableContext() instanceof Activity) {
                setWebChromeClient(new h(this));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        setWebViewClient(new a());
    }

    void c() {
        AdViewImpl adViewImpl = this.adViewImpl;
        if (adViewImpl != null) {
            adViewImpl.f();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        this.d = true;
    }

    protected void c(String str) {
        evaluateJavascript(str, null);
    }

    protected void f() {
        if (getContextFromMutableContext() instanceof Activity) {
            int[] iArr = new int[2];
            getLocationOnScreen(iArr);
            boolean z = false;
            int i = iArr[0];
            int width = getWidth() + i;
            int i2 = iArr[1];
            int height = getHeight() + i2;
            int[] iArrA = u.a((Activity) getContextFromMutableContext());
            if (width > 0 && i < iArrA[0] && height > 0 && i2 < iArrA[1]) {
                z = true;
            }
            this.o = z;
            f fVar = this.f;
            if (fVar != null) {
                fVar.b();
                this.f.a(i, i2, getWidth(), getHeight());
                this.f.a(getContext().getResources().getConfiguration().orientation);
            }
        }
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    protected void a() {
        try {
            getSettings().setJavaScriptEnabled(true);
            getSettings().setJavaScriptCanOpenWindowsAutomatically(true);
            getSettings().setBuiltInZoomControls(false);
            getSettings().setEnableSmoothTransition(true);
            getSettings().setLightTouchEnabled(false);
            getSettings().setPluginState(WebSettings.PluginState.ON);
            getSettings().setLoadsImagesAutomatically(true);
            getSettings().setSavePassword(false);
            getSettings().setSupportZoom(false);
            getSettings().setUseWideViewPort(false);
            getSettings().setMediaPlaybackRequiresUserGesture(false);
            getSettings().setMixedContentMode(0);
            WebView.setWebContentsDebuggingEnabled(false);
            getSettings().setAllowFileAccess(false);
            getSettings().setAllowContentAccess(false);
            getSettings().setAllowFileAccessFromFileURLs(false);
            getSettings().setAllowUniversalAccessFromFileURLs(false);
            getSettings().setGeolocationEnabled(false);
            CookieManager cookieManager = CookieManager.getInstance();
            if (cookieManager != null) {
                cookieManager.setAcceptThirdPartyCookies(this, true);
            }
            setHorizontalScrollbarOverlay(false);
            setHorizontalScrollBarEnabled(false);
            setVerticalScrollbarOverlay(false);
            setVerticalScrollBarEnabled(false);
            if (this.B) {
                setBackgroundColor(0);
            }
            setScrollBarStyle(0);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    void b(String str) {
        if (!this.adViewImpl.getOpensNativeBrowser()) {
            if (h(str)) {
                return;
            }
            try {
                if (this.adViewImpl.getLoadsInBackground()) {
                    final c cVar = new c(getContext());
                    cVar.loadUrl(str, com.beizi.ad.lance.a.j.a());
                    cVar.setVisibility(8);
                    this.adViewImpl.addView(cVar);
                    if (this.adViewImpl.getShowLoadingIndicator()) {
                        ProgressDialog progressDialog = new ProgressDialog(getContextFromMutableContext());
                        this.t = progressDialog;
                        progressDialog.setCancelable(true);
                        this.t.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.beizi.ad.internal.view.AdWebView.2
                            @Override // android.content.DialogInterface.OnCancelListener
                            public void onCancel(DialogInterface dialogInterface) {
                                cVar.stopLoading();
                            }
                        });
                        this.t.setMessage(getContext().getResources().getString(R.string.beizi_loading));
                        this.t.setProgressStyle(0);
                        this.t.show();
                    }
                } else {
                    WebView webView = new WebView(new MutableContextWrapper(getContext()));
                    x.a(webView);
                    webView.loadUrl(str, com.beizi.ad.lance.a.j.a());
                    a(webView);
                }
                return;
            } catch (Exception unused) {
                return;
            }
        }
        g(str);
        k();
    }

    void d() {
        AdViewImpl adViewImpl = this.adViewImpl;
        if (adViewImpl != null) {
            adViewImpl.c();
        }
    }

    boolean g() {
        return this.o && this.p;
    }

    void e() {
        AdViewImpl adViewImpl = this.adViewImpl;
        if (adViewImpl != null) {
            adViewImpl.a(this.g, this.h, this.f);
        }
    }

    public void handleClickView(com.beizi.ad.model.d dVar, long j, long j2, int i) {
        AdViewImpl adViewImpl = this.adViewImpl;
        if (adViewImpl == null || adViewImpl.getAdDispatcher() == null || this.adViewImpl.isRewardedVideo()) {
            return;
        }
        this.E++;
        this.adViewImpl.getAdDispatcher().d();
        this.ad.a(this.adViewImpl.getOpensNativeBrowser());
        this.ad.b(this.adViewImpl.isCloseMarketDialog());
        this.ad.a(this, dVar, String.valueOf(j), String.valueOf(j2), this.f6851c, this.adViewImpl.getAdParameters().a(), i);
        this.f6851c = true;
    }

    private void a(FrameLayout.LayoutParams layoutParams) {
        AdViewImpl adViewImpl = this.adViewImpl;
        if (adViewImpl instanceof BannerAdViewImpl) {
            if (((BannerAdViewImpl) adViewImpl).getResizeAdToFitContainer()) {
                setLayoutParams(new FrameLayout.LayoutParams(-1, -1, 17));
                return;
            } else {
                setLayoutParams(layoutParams);
                return;
            }
        }
        setLayoutParams(layoutParams);
    }

    private void a(HashMap map) {
        if (!map.isEmpty() && map.containsKey("MRAID")) {
            this.e = ((Boolean) map.get("MRAID")).booleanValue();
        }
    }

    protected void a(final String str) {
        new com.beizi.ad.internal.h.d(false, true) { // from class: com.beizi.ad.internal.view.AdWebView.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.beizi.ad.internal.h.d, android.os.AsyncTask
            /* JADX INFO: renamed from: a */
            public void onPostExecute(com.beizi.ad.internal.h.e eVar) {
                if (eVar.a()) {
                    AdWebView.this.loadDataWithBaseURL(null, AdWebView.this.f(AdWebView.this.e(AdWebView.this.d(eVar.c()))), "text/html", "UTF-8", null);
                    AdWebView.this.fireMRAIDEnabled();
                }
            }

            @Override // com.beizi.ad.internal.h.d
            protected String a() {
                return str;
            }
        }.execute(new Void[0]);
    }

    private static float a(float f, float f2, float f3, float f4) {
        float f5 = f - f3;
        float f6 = f2 - f4;
        return a((float) Math.sqrt((f5 * f5) + (f6 * f6)));
    }

    private static float a(float f) {
        return f / com.beizi.ad.internal.h.a().j().density;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public WebResourceResponse a(WebResourceRequest webResourceRequest) {
        try {
            Map<String, String> requestHeaders = webResourceRequest.getRequestHeaders();
            String str = "*/*";
            if (requestHeaders != null && requestHeaders.size() > 0 && requestHeaders.containsKey("Accept")) {
                str = requestHeaders.get("Accept");
            }
            Uri url = webResourceRequest.getUrl();
            if (url == null) {
                return null;
            }
            String string = url.toString();
            if (!string.startsWith("http")) {
                return null;
            }
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(string).openConnection();
            this.J = httpURLConnection;
            httpURLConnection.setRequestMethod(webResourceRequest.getMethod());
            this.J.setRequestProperty(CommonHeader.HEADER_KEY_X_REQUEST, "");
            this.J.setRequestProperty("Accept", str);
            this.J.setRequestProperty("User-Agent", com.beizi.ad.internal.h.a().e);
            this.K = this.J.getInputStream();
            return new WebResourceResponse(str, "UTF-8", this.K);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(WebView webView) {
        Intent intent = new Intent(this.adViewImpl.getContext(), (Class<?>) AdActivity.a());
        intent.setFlags(268435456);
        intent.putExtra("ACTIVITY_TYPE", "BROWSER");
        com.beizi.ad.internal.activity.a.f6404a.add(webView);
        if (this.adViewImpl.getBrowserStyle() != null) {
            String str = "" + super.hashCode();
            intent.putExtra("bridgeid", str);
            AdViewImpl.c.f6848a.add(new Pair<>(str, this.adViewImpl.getBrowserStyle()));
        }
        try {
            this.adViewImpl.getContext().startActivity(intent);
            k();
        } catch (ActivityNotFoundException unused) {
            com.beizi.ad.internal.activity.a.f6404a.remove();
        }
    }

    private void a(int i, int i2) {
        if (i == 0 && i2 == 0) {
            x.b(this);
            this.p = true;
            if (this.e && this.i) {
                i();
            }
        } else {
            x.c(this);
            this.p = false;
            j();
        }
        f fVar = this.f;
        if (fVar != null) {
            fVar.b();
        }
    }

    void a(int i, int i2, boolean z, final f fVar, final boolean z2, final AdActivity.b bVar) {
        int i3 = i;
        int i4 = i2;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(getLayoutParams());
        if (!this.f.d) {
            this.g = layoutParams.width;
            this.h = layoutParams.height;
        }
        if (i4 == -1 && i3 == -1 && this.adViewImpl != null) {
            this.f6849a = true;
        }
        if (i4 != -1) {
            i4 = (int) (((double) (i4 * displayMetrics.density)) + 0.5d);
        }
        int i5 = i4;
        if (i3 != -1) {
            i3 = (int) (((double) (i3 * displayMetrics.density)) + 0.5d);
        }
        int i6 = i3;
        layoutParams.height = i5;
        layoutParams.width = i6;
        layoutParams.gravity = 17;
        b bVar2 = this.f6849a ? new b() { // from class: com.beizi.ad.internal.view.AdWebView.4
            @Override // com.beizi.ad.internal.view.AdWebView.b
            public void a() {
                f fVar2 = fVar;
                if (fVar2 == null || fVar2.c() == null) {
                    return;
                }
                AdWebView.this.a(fVar.c(), z2, bVar);
                AdViewImpl.setMRAIDFullscreenListener(null);
            }
        } : null;
        AdViewImpl adViewImpl = this.adViewImpl;
        if (adViewImpl != null) {
            adViewImpl.a(i6, i5, z, fVar, bVar2);
            this.adViewImpl.f();
        }
        setLayoutParams(layoutParams);
    }

    protected void a(Activity activity, boolean z, AdActivity.b bVar) {
        AdActivity.b bVar2 = AdActivity.b.none;
        if (bVar != bVar2) {
            AdActivity.a(activity, bVar);
        }
        if (z) {
            AdActivity.b(activity);
        } else if (bVar == bVar2) {
            AdActivity.a(activity);
        }
    }
}
