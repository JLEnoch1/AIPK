package com.bytedance.sdk.component.widget.web;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.webkit.DownloadListener;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.jy.cw;
import com.bytedance.sdk.component.jy.j;
import com.bytedance.sdk.component.jy.xt;
import com.bytedance.sdk.component.utils.tl;
import java.util.Deque;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public class MultiWebview extends FrameLayout implements com.bytedance.sdk.component.jy.j {
    public static com.bytedance.sdk.component.widget.j r = null;
    private static int up = 1;
    private j.InterfaceC0288j ae;
    protected WebViewImpl cw;
    private Map<cw, Set<String>> g;
    protected final AtomicInteger j;
    private long m;
    private Deque<cw> tl;
    protected volatile cw xt;

    public MultiWebview(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public cw ae() {
        if (this.tl.size() < 2) {
            this.xt = this.cw;
            return null;
        }
        cw cwVarPollLast = this.tl.pollLast();
        if (cwVarPollLast != null) {
            removeView(cwVarPollLast.getView());
            cwVarPollLast.destroy();
            this.g.remove(cwVarPollLast);
        }
        cw last = this.tl.getLast();
        if (last != null) {
            last.setVisibility(0);
            last.onResume();
            this.xt = last;
        }
        return cwVarPollLast;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        while (true) {
            cw cwVarJ = j();
            if (cwVarJ == null) {
                break;
            } else {
                removeView(cwVarJ.getView());
            }
        }
        WebViewImpl webViewImpl = this.cw;
        if (webViewImpl != null) {
            webViewImpl.xt();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r() {
        if (this.cw == null) {
            return;
        }
        removeAllViews();
        setBackground(null);
        try {
            this.cw.getView().setId(2064056317);
        } catch (Throwable unused) {
        }
        addView(this.cw.getView(), new FrameLayout.LayoutParams(-1, -1));
        this.tl.add(this.cw);
        this.xt = this.cw;
    }

    public static void setExceptionReport(com.bytedance.sdk.component.widget.j jVar) {
        r = jVar;
    }

    public static void setMaxWebViewCount(int i) {
        up = i + 1;
    }

    public void G_() {
        this.g.clear();
        this.ae = null;
        j(new Runnable() { // from class: com.bytedance.sdk.component.widget.web.MultiWebview.2
            @Override // java.lang.Runnable
            public void run() {
                MultiWebview.this.m();
            }
        });
    }

    public void destroy() {
        while (true) {
            cw cwVarPollLast = this.tl.pollLast();
            if (cwVarPollLast == null) {
                this.cw = null;
                this.xt = null;
                this.g.clear();
                this.ae = null;
                return;
            }
            cwVarPollLast.destroy();
        }
    }

    public long getCreateDuration() {
        return this.m;
    }

    public cw getCurrentWebView() {
        return this.xt;
    }

    public int getWebViewCount() {
        return this.tl.size();
    }

    protected boolean up() {
        return Looper.getMainLooper() == Looper.myLooper();
    }

    public MultiWebview(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private cw cw() {
        String name = Thread.currentThread().getName();
        try {
            return new WebViewImpl(this, getContext());
        } catch (Throwable th) {
            com.bytedance.sdk.component.widget.j jVar = r;
            if (jVar == null) {
                return null;
            }
            jVar.j(name, th);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public cw xt(String str) {
        cw cwVarCw = cw();
        if (cwVarCw != null) {
            cw cwVar = this.xt;
            this.tl.add(cwVarCw);
            this.xt = cwVarCw;
            addView(cwVarCw.getView(), new FrameLayout.LayoutParams(-1, -1));
            j(cwVarCw);
            cwVarCw.loadUrl(str);
            if (cwVar != null) {
                cwVar.onPause();
                cwVar.setVisibility(8);
            }
        }
        return cwVarCw;
    }

    public MultiWebview(final Context context, final AttributeSet attributeSet, final int i) {
        super(context, attributeSet, i);
        AtomicInteger atomicInteger = new AtomicInteger();
        this.j = atomicInteger;
        this.tl = new LinkedList();
        this.g = new ConcurrentHashMap();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        atomicInteger.set(1);
        if (up()) {
            this.cw = j(context, attributeSet, i);
            r();
            this.m = System.currentTimeMillis() - jCurrentTimeMillis;
            return;
        }
        j(new Runnable() { // from class: com.bytedance.sdk.component.widget.web.MultiWebview.1
            @Override // java.lang.Runnable
            public void run() {
                MultiWebview multiWebview = MultiWebview.this;
                multiWebview.cw = multiWebview.j(context, attributeSet, i);
                MultiWebview.this.r();
                MultiWebview.this.m = System.currentTimeMillis() - jCurrentTimeMillis;
            }
        }, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public WebViewImpl j(Context context, AttributeSet attributeSet, int i) {
        WebViewImpl webViewImpl;
        try {
            this.j.set(2);
            if (i == 0) {
                webViewImpl = new WebViewImpl(this, context, attributeSet);
            } else {
                webViewImpl = new WebViewImpl(this, context, attributeSet, i);
            }
            this.j.set(3);
            return webViewImpl;
        } catch (Throwable th) {
            this.j.set(4);
            if (r == null) {
                return null;
            }
            r.j(Thread.currentThread().getName(), th);
            return null;
        }
    }

    @Override // com.bytedance.sdk.component.jy.j
    public void xt(cw cwVar, String str) {
        Set<String> set;
        if (cwVar == null || str == null || (set = this.g.get(cwVar)) == null) {
            return;
        }
        set.remove(str);
    }

    @Override // com.bytedance.sdk.component.jy.j
    public int j(final String str) {
        cw cwVarXt;
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (up == 1) {
            return 2;
        }
        if (getWebViewCount() >= up) {
            return 1;
        }
        if (up()) {
            cwVarXt = xt(str);
        } else {
            final cw[] cwVarArr = new cw[1];
            final Object obj = new Object();
            j(new Runnable() { // from class: com.bytedance.sdk.component.widget.web.MultiWebview.3
                @Override // java.lang.Runnable
                public void run() {
                    cwVarArr[0] = MultiWebview.this.xt(str);
                    synchronized (obj) {
                        obj.notifyAll();
                    }
                }
            });
            try {
                if (cwVarArr[0] == null) {
                    synchronized (obj) {
                        obj.wait(2500L);
                    }
                }
            } catch (InterruptedException unused) {
            }
            cwVarXt = cwVarArr[0];
        }
        return cwVarXt != null ? 0 : -999;
    }

    private void j(cw cwVar) {
        j jVar;
        Object objJ;
        WebViewImpl webViewImpl = this.cw;
        if (webViewImpl == null || cwVar == null) {
            return;
        }
        Integer backgroundColor = webViewImpl.getBackgroundColor();
        if (backgroundColor != null) {
            cwVar.setBackgroundColor(backgroundColor.intValue());
        }
        Boolean allowFileAccess = webViewImpl.getAllowFileAccess();
        if (allowFileAccess != null) {
            cwVar.setAllowFileAccess(allowFileAccess.booleanValue());
        }
        Boolean databaseEnabled = webViewImpl.getDatabaseEnabled();
        if (databaseEnabled != null) {
            cwVar.setDatabaseEnabled(databaseEnabled.booleanValue());
        }
        Boolean appCacheEnabled = webViewImpl.getAppCacheEnabled();
        if (appCacheEnabled != null) {
            cwVar.setAppCacheEnabled(appCacheEnabled.booleanValue());
        }
        Boolean domStorageEnabled = webViewImpl.getDomStorageEnabled();
        if (domStorageEnabled != null) {
            cwVar.setDomStorageEnabled(domStorageEnabled.booleanValue());
        }
        Boolean supportZoom = webViewImpl.getSupportZoom();
        if (supportZoom != null) {
            cwVar.setSupportZoom(supportZoom.booleanValue());
        }
        Boolean builtInZoomControls = webViewImpl.getBuiltInZoomControls();
        if (builtInZoomControls != null) {
            cwVar.setBuiltInZoomControls(builtInZoomControls.booleanValue());
        }
        Boolean useWideViewPort = webViewImpl.getUseWideViewPort();
        if (useWideViewPort != null) {
            cwVar.setUseWideViewPort(useWideViewPort.booleanValue());
        }
        WebSettings.LayoutAlgorithm layoutAlgorithm = webViewImpl.getLayoutAlgorithm();
        if (layoutAlgorithm != null) {
            cwVar.setLayoutAlgorithm(layoutAlgorithm);
        }
        Boolean javaScriptEnabled = webViewImpl.getJavaScriptEnabled();
        if (javaScriptEnabled != null) {
            cwVar.setJavaScriptEnabled(javaScriptEnabled.booleanValue());
        }
        Boolean javaScriptCanOpenWindowsAutomatically = webViewImpl.getJavaScriptCanOpenWindowsAutomatically();
        if (javaScriptCanOpenWindowsAutomatically != null) {
            cwVar.setJavaScriptCanOpenWindowsAutomatically(javaScriptCanOpenWindowsAutomatically.booleanValue());
        }
        View.OnScrollChangeListener onScrollChangeListener = webViewImpl.getOnScrollChangeListener();
        if (onScrollChangeListener != null) {
            cwVar.setOnScrollChangeListener(onScrollChangeListener);
        }
        Boolean mediaPlaybackRequiresUserGesture = webViewImpl.getMediaPlaybackRequiresUserGesture();
        if (mediaPlaybackRequiresUserGesture != null) {
            cwVar.setMediaPlaybackRequiresUserGesture(mediaPlaybackRequiresUserGesture.booleanValue());
        }
        Boolean savePassword = webViewImpl.getSavePassword();
        if (savePassword != null) {
            cwVar.setSavePassword(savePassword.booleanValue());
        }
        Boolean allowFileAccessFromFileURLs = webViewImpl.getAllowFileAccessFromFileURLs();
        if (allowFileAccessFromFileURLs != null) {
            cwVar.setAllowFileAccessFromFileURLs(allowFileAccessFromFileURLs.booleanValue());
        }
        Boolean allowUniversalAccessFromFileURLs = webViewImpl.getAllowUniversalAccessFromFileURLs();
        if (allowUniversalAccessFromFileURLs != null) {
            cwVar.setAllowUniversalAccessFromFileURLs(allowUniversalAccessFromFileURLs.booleanValue());
        }
        Boolean blockNetworkImage = webViewImpl.getBlockNetworkImage();
        if (blockNetworkImage != null) {
            cwVar.setBlockNetworkImage(blockNetworkImage.booleanValue());
        }
        Integer defaultFontSize = webViewImpl.getDefaultFontSize();
        if (defaultFontSize != null) {
            cwVar.setDefaultFontSize(defaultFontSize.intValue());
        }
        String defaultTextEncodingName = webViewImpl.getDefaultTextEncodingName();
        if (defaultTextEncodingName != null) {
            cwVar.setDefaultTextEncodingName(defaultTextEncodingName);
        }
        Integer cacheMode = webViewImpl.getCacheMode();
        if (cacheMode != null) {
            cwVar.setCacheMode(cacheMode.intValue());
        }
        Boolean displayZoomControls = webViewImpl.getDisplayZoomControls();
        if (displayZoomControls != null) {
            cwVar.setDisplayZoomControls(displayZoomControls.booleanValue());
        }
        Boolean loadWithOverviewMod = webViewImpl.getLoadWithOverviewMod();
        if (loadWithOverviewMod != null) {
            cwVar.setLoadWithOverviewMode(loadWithOverviewMod.booleanValue());
        }
        String userAgentString = webViewImpl.getUserAgentString();
        if (userAgentString != null) {
            cwVar.setUserAgentString(userAgentString);
        }
        xt.j onTouchEventListener = webViewImpl.getOnTouchEventListener();
        if (onTouchEventListener != null) {
            cwVar.setTouchEventListener(onTouchEventListener);
        }
        DownloadListener downloadListener = webViewImpl.getDownloadListener();
        if (downloadListener != null) {
            cwVar.setDownloadListener(downloadListener);
        }
        WebChromeClient chromeClient = webViewImpl.getChromeClient();
        if (chromeClient != null) {
            cwVar.setWebChromeClient(chromeClient);
        }
        com.bytedance.sdk.component.widget.xt client = webViewImpl.getClient();
        if (client != null) {
            cwVar.setWebViewClient(client.j());
        }
        Map<String, j> javascriptInterfaces = webViewImpl.getJavascriptInterfaces();
        if (javascriptInterfaces != null) {
            for (String str : javascriptInterfaces.keySet()) {
                if (str != null && (jVar = javascriptInterfaces.get(str)) != null && (objJ = jVar.j()) != null) {
                    cwVar.addJavascriptInterface(objJ, str);
                }
            }
        }
    }

    @Override // com.bytedance.sdk.component.jy.j
    public cw j() {
        if (up()) {
            return ae();
        }
        final cw[] cwVarArr = new cw[1];
        final Object obj = new Object();
        j(new Runnable() { // from class: com.bytedance.sdk.component.widget.web.MultiWebview.4
            @Override // java.lang.Runnable
            public void run() {
                cwVarArr[0] = MultiWebview.this.ae();
                synchronized (obj) {
                    obj.notifyAll();
                }
            }
        });
        try {
            if (cwVarArr[0] == null) {
                synchronized (obj) {
                    obj.wait(2500L);
                }
            }
        } catch (InterruptedException unused) {
        }
        return cwVarArr[0];
    }

    @Override // com.bytedance.sdk.component.jy.j
    public void j(cw cwVar, String str, String str2, Object obj) {
        if (str2 == null || cwVar == null) {
            return;
        }
        for (cw cwVar2 : this.g.keySet()) {
            if (cwVar2 != null && cwVar != cwVar2) {
                Set<String> set = this.g.get(cwVar2);
                if (set == null) {
                    return;
                }
                if (set.contains(str2)) {
                    cwVar2.j(str, str2, obj);
                }
            }
        }
    }

    @Override // com.bytedance.sdk.component.jy.j
    public void j(cw cwVar, String str) {
        if (cwVar == null || str == null) {
            return;
        }
        Set<String> hashSet = this.g.get(cwVar);
        if (hashSet == null) {
            hashSet = new HashSet<>();
            this.g.put(cwVar, hashSet);
        }
        hashSet.add(str);
    }

    protected void j(Runnable runnable) {
        j(runnable, false);
    }

    protected void j(final Runnable runnable, boolean z) {
        if (up()) {
            runnable.run();
        } else if (z) {
            post(new Runnable() { // from class: com.bytedance.sdk.component.widget.web.MultiWebview.5
                @Override // java.lang.Runnable
                public void run() {
                    if (MultiWebview.this.up()) {
                        runnable.run();
                    } else {
                        tl.xt().post(runnable);
                    }
                }
            });
        } else {
            tl.xt().post(runnable);
        }
    }
}
