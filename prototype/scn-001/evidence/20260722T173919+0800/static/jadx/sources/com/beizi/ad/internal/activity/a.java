package com.beizi.ad.internal.activity;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.content.MutableContextWrapper;
import android.graphics.Rect;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.ConsoleMessage;
import android.webkit.CookieSyncManager;
import android.webkit.DownloadListener;
import android.webkit.GeolocationPermissions;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.VideoView;
import com.beizi.ad.AdActivity;
import com.beizi.ad.internal.h.o;
import com.beizi.ad.internal.h.u;
import com.beizi.ad.internal.view.AdViewImpl;
import com.beizi.ad.internal.view.h;
import com.beizi.ad.lance.a.m;
import com.beizi.fusion.R;
import com.taobao.accs.common.Constants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import xyz.adscope.common.v2.conn.http.CommonHeader;

/* JADX INFO: loaded from: classes2.dex */
public class a implements AdActivity.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static LinkedList<WebView> f6404a = new LinkedList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Activity f6405b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private WebView f6406c;
    private ImageView d;
    private boolean e;
    private boolean f;
    private String g;
    private boolean h;
    private boolean i;
    private boolean j;

    public a(Activity activity, boolean z, boolean z2, String str, int i) {
        this.f6405b = activity;
        this.e = z;
        this.f = z2;
        this.g = str;
        this.j = i == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        try {
            if (this.j && !this.h && !TextUtils.isEmpty(this.g)) {
                this.h = true;
                Uri uri = Uri.parse(this.g);
                if (uri.getScheme() == null || !uri.getScheme().equals("bzopen") || TextUtils.isEmpty(uri.getHost()) || uri.getPathSegments().size() <= 0) {
                    if (this.g.startsWith("hwpps://landingpage")) {
                        Intent intent = new Intent();
                        intent.setData(uri);
                        intent.addFlags(268435456);
                        this.f6405b.startActivity(intent);
                        return;
                    }
                    if (this.g.startsWith("intent")) {
                        Intent uri2 = Intent.parseUri(this.g, 1);
                        uri2.addFlags(268435456);
                        this.f6405b.startActivity(uri2);
                        return;
                    } else {
                        Intent intent2 = new Intent("android.intent.action.VIEW", uri);
                        intent2.addFlags(805339136);
                        this.f6405b.startActivity(intent2);
                        return;
                    }
                }
                Intent intent3 = new Intent();
                intent3.setAction("android.intent.action.MAIN");
                intent3.setFlags(268435456);
                intent3.addCategory("android.intent.category.LAUNCHER");
                String queryParameter = uri.getQueryParameter(Constants.KEY_FLAGS);
                if (!TextUtils.isEmpty(queryParameter)) {
                    try {
                        if (queryParameter.startsWith("0x") || queryParameter.startsWith("0X")) {
                            intent3.setFlags(Integer.parseInt(queryParameter.substring(2), 16));
                        } else {
                            intent3.setFlags(Integer.parseInt(queryParameter));
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                intent3.setComponent(new ComponentName(uri.getHost(), uri.getPathSegments().get(0)));
                String queryParameter2 = uri.getQueryParameter("rect");
                if (!TextUtils.isEmpty(queryParameter2)) {
                    try {
                        String[] strArrSplit = queryParameter2.split(com.xiaomi.mipush.sdk.Constants.COLON_SEPARATOR);
                        if (strArrSplit.length == 4) {
                            Rect rect = new Rect();
                            rect.set(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[2]), Integer.parseInt(strArrSplit[3]));
                            intent3.setSourceBounds(rect);
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
                this.f6405b.startActivity(intent3);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        Activity activity = this.f6405b;
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // com.beizi.ad.AdActivity.a
    public void d() {
    }

    @Override // com.beizi.ad.AdActivity.a
    public void e() {
    }

    @Override // com.beizi.ad.AdActivity.a
    public WebView f() {
        return this.f6406c;
    }

    @Override // com.beizi.ad.AdActivity.a
    public void c() {
        WebView webView = this.f6406c;
        if (webView == null) {
            return;
        }
        u.a(webView);
        this.f6406c.destroy();
    }

    @Override // com.beizi.ad.AdActivity.a
    public void b() {
        m.a("lance", "...........................backPressed...........................");
        if (this.f6406c.canGoBack()) {
            this.f6406c.goBack();
            m.a("lance", " mWebView.goBack()");
        } else {
            h();
        }
    }

    @Override // com.beizi.ad.AdActivity.a
    @SuppressLint({"SetJavaScriptEnabled", "NewApi"})
    @TargetApi(17)
    public void a() {
        this.f6405b.setTheme(R.style.BeiZiTheme);
        this.f6405b.setContentView(R.layout.activity_in_app_browser);
        WebView webViewPoll = f6404a.poll();
        this.f6406c = webViewPoll;
        if (webViewPoll != null && webViewPoll.getSettings() != null) {
            if (this.f6406c.getContext() instanceof MutableContextWrapper) {
                ((MutableContextWrapper) this.f6406c.getContext()).setBaseContext(this.f6405b);
            }
            WebView webView = (WebView) this.f6405b.findViewById(R.id.web_view);
            webView.getSettings().setSavePassword(false);
            ViewGroup.LayoutParams layoutParams = webView.getLayoutParams();
            ViewGroup viewGroup = (ViewGroup) webView.getParent();
            int iIndexOfChild = viewGroup.indexOfChild(webView);
            viewGroup.removeView(webView);
            u.a(this.f6406c);
            this.f6406c.setLayoutParams(layoutParams);
            this.f6406c.getSettings().setUseWideViewPort(true);
            this.f6406c.getSettings().setLoadWithOverviewMode(true);
            this.f6406c.getSettings().setJavaScriptEnabled(true);
            this.f6406c.getSettings().setGeolocationEnabled(false);
            WebView.setWebContentsDebuggingEnabled(false);
            viewGroup.addView(this.f6406c, iIndexOfChild);
            final ProgressBar progressBar = (ProgressBar) this.f6405b.findViewById(R.id.progress_bar);
            try {
                String stringExtra = this.f6405b.getIntent().getStringExtra("bridgeid");
                if (stringExtra != null) {
                    for (Pair<String, AdViewImpl.c> pair : AdViewImpl.c.f6848a) {
                        if (((String) pair.first).equals(stringExtra)) {
                            AdViewImpl.c.f6848a.remove(pair);
                        }
                    }
                }
                if (this.j) {
                    this.f6406c.setOnTouchListener(new View.OnTouchListener() { // from class: com.beizi.ad.internal.activity.a.1
                        @Override // android.view.View.OnTouchListener
                        public boolean onTouch(View view, MotionEvent motionEvent) {
                            if (motionEvent.getAction() != 0) {
                                return false;
                            }
                            a.this.i = true;
                            return false;
                        }
                    });
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            this.f6406c.setDownloadListener(new DownloadListener() { // from class: com.beizi.ad.internal.activity.a.2
                @Override // android.webkit.DownloadListener
                public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                }
            });
            this.f6406c.setWebViewClient(new WebViewClient() { // from class: com.beizi.ad.internal.activity.a.3
                @Override // android.webkit.WebViewClient
                public void onPageFinished(WebView webView2, String str) {
                    CookieSyncManager cookieSyncManager = CookieSyncManager.getInstance();
                    if (cookieSyncManager != null) {
                        cookieSyncManager.sync();
                    }
                    a.this.g();
                }

                @Override // android.webkit.WebViewClient
                public boolean shouldOverrideUrlLoading(WebView webView2, WebResourceRequest webResourceRequest) {
                    try {
                        Uri url = webResourceRequest.getUrl();
                        if (url == null) {
                            return false;
                        }
                        String string = url.toString();
                        if (!string.startsWith("http")) {
                            if (a.this.b(string)) {
                                a.this.a(string);
                            }
                            return true;
                        }
                        Map<String, String> requestHeaders = webResourceRequest.getRequestHeaders();
                        if (requestHeaders == null || requestHeaders.size() == 0) {
                            requestHeaders = new HashMap<>();
                        }
                        requestHeaders.put(CommonHeader.HEADER_KEY_X_REQUEST, "");
                        webView2.loadUrl(string, requestHeaders);
                        return true;
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        return true;
                    }
                }

                @Override // android.webkit.WebViewClient
                public boolean shouldOverrideUrlLoading(WebView webView2, String str) {
                    if (str.startsWith("http")) {
                        return false;
                    }
                    if (!a.this.b(str)) {
                        return true;
                    }
                    a.this.a(str);
                    return true;
                }
            });
            this.f6406c.setWebChromeClient(new h(this.f6405b) { // from class: com.beizi.ad.internal.activity.a.4
                @Override // com.beizi.ad.internal.view.a, android.webkit.WebChromeClient
                public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
                    return true;
                }

                @Override // com.beizi.ad.internal.view.h, android.webkit.WebChromeClient
                public void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
                    if (callback != null) {
                        try {
                            callback.invoke(str, false, false);
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                    }
                }

                @Override // com.beizi.ad.internal.view.a, android.webkit.WebChromeClient
                public boolean onJsAlert(WebView webView2, String str, String str2, JsResult jsResult) {
                    jsResult.confirm();
                    return true;
                }

                @Override // android.webkit.WebChromeClient
                public void onProgressChanged(WebView webView2, int i) {
                    if (i < 100 && progressBar.getVisibility() == 8) {
                        progressBar.setVisibility(0);
                    }
                    progressBar.setProgress(i);
                    if (i == 100) {
                        progressBar.setVisibility(8);
                    }
                }

                @Override // com.beizi.ad.internal.view.h, android.webkit.WebChromeClient
                public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
                    super.onShowCustomView(view, customViewCallback);
                    if (view instanceof FrameLayout) {
                        FrameLayout frameLayout = (FrameLayout) view;
                        if (frameLayout.getFocusedChild() instanceof VideoView) {
                            VideoView videoView = (VideoView) frameLayout.getFocusedChild();
                            frameLayout.removeView(videoView);
                            if (a.this.f6406c.getContext() instanceof Activity) {
                                ((Activity) a.this.f6406c.getContext()).setContentView(videoView);
                            }
                            videoView.start();
                        }
                    }
                }
            });
            ImageView imageView = (ImageView) this.f6405b.findViewById(R.id.close_iv);
            this.d = imageView;
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.beizi.ad.internal.activity.a.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    a.this.h();
                }
            });
            return;
        }
        h();
    }

    private boolean c(String str) {
        List<String> listN = com.beizi.ad.internal.h.a().n();
        if (listN != null && listN.size() > 0) {
            Iterator<String> it = listN.iterator();
            while (it.hasNext()) {
                if (str.contains(it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean b(String str) {
        return !c(str) || this.e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        if (this.j) {
            if (this.h && !this.i) {
                return;
            } else {
                this.h = true;
            }
        }
        Uri uri = o.a(str) ? null : Uri.parse(str);
        if (uri == null) {
            return;
        }
        Intent intent = new Intent("android.intent.action.VIEW", uri);
        intent.setFlags(268435456);
        try {
            this.f6405b.startActivity(intent);
            c();
            h();
        } catch (Exception unused) {
        }
    }
}
