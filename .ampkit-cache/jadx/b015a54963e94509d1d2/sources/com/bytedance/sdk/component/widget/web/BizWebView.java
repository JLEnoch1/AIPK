package com.bytedance.sdk.component.widget.web;

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.webkit.DownloadListener;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.bytedance.sdk.component.jy.cw;
import com.bytedance.sdk.component.jy.xt;
import com.bytedance.sdk.component.utils.tl;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public class BizWebView extends MultiWebview implements cw {
    public BizWebView(Context context) {
        super(context);
    }

    private void xt(Runnable runnable) {
        tl.xt().post(runnable);
    }

    @Override // com.bytedance.sdk.component.widget.web.MultiWebview
    public void G_() {
        super.G_();
    }

    @Override // com.bytedance.sdk.component.jy.cw
    public void addJavascriptInterface(final Object obj, final String str) {
        if (this.xt != null) {
            this.xt.addJavascriptInterface(obj, str);
        } else if (this.j.get() < 3) {
            xt(new Runnable() { // from class: com.bytedance.sdk.component.widget.web.BizWebView.3
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.xt != null) {
                        BizWebView.this.xt.addJavascriptInterface(obj, str);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.component.jy.cw
    public boolean canGoBack() {
        if (this.xt != null) {
            if (this.xt.canGoBack()) {
                return true;
            }
            if (getWebViewCount() > 1 && j() != null) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.sdk.component.jy.cw
    public void clearCache(boolean z) {
        if (this.xt != null) {
            this.xt.clearCache(z);
        }
    }

    @Override // com.bytedance.sdk.component.jy.cw
    public void clearHistory() {
        if (this.xt != null) {
            this.xt.clearHistory();
        }
    }

    @Override // com.bytedance.sdk.component.jy.cw
    public void clearView() {
        if (this.xt != null) {
            this.xt.clearView();
        }
    }

    @Override // android.view.View, com.bytedance.sdk.component.jy.cw
    public void computeScroll() {
        if (this.xt != null) {
            this.xt.computeScroll();
            return;
        }
        AtomicInteger atomicInteger = this.j;
        if (atomicInteger == null || atomicInteger.get() >= 3) {
            return;
        }
        post(new Runnable() { // from class: com.bytedance.sdk.component.widget.web.BizWebView.28
            @Override // java.lang.Runnable
            public void run() {
                if (BizWebView.this.xt != null) {
                    BizWebView.this.xt.computeScroll();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.component.widget.web.MultiWebview, com.bytedance.sdk.component.jy.cw
    public void destroy() {
        super.destroy();
    }

    @Override // com.bytedance.sdk.component.jy.cw
    public void evaluateJavascript(final String str, final ValueCallback<String> valueCallback) {
        if (this.xt != null) {
            this.xt.evaluateJavascript(str, valueCallback);
        } else if (this.j.get() < 3) {
            xt(new Runnable() { // from class: com.bytedance.sdk.component.widget.web.BizWebView.7
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.xt != null) {
                        BizWebView.this.xt.evaluateJavascript(str, valueCallback);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.component.jy.cw
    public int getContentHeight() {
        if (this.xt != null) {
            return this.xt.getContentHeight();
        }
        return 0;
    }

    @Override // com.bytedance.sdk.component.jy.cw
    public int getProgress() {
        if (this.xt != null) {
            return this.xt.getProgress();
        }
        return 0;
    }

    @Override // com.bytedance.sdk.component.jy.cw
    public String getUrl() {
        return this.xt != null ? this.xt.getUrl() : "";
    }

    @Override // com.bytedance.sdk.component.jy.cw
    public String getUserAgentString() {
        return this.xt != null ? this.xt.getUserAgentString() : "";
    }

    @Override // com.bytedance.sdk.component.jy.cw
    public View getView() {
        return this;
    }

    @Override // com.bytedance.sdk.component.jy.cw
    public WebView getWebView() {
        if (this.xt != null) {
            return this.xt.getWebView();
        }
        if (up()) {
            return null;
        }
        long j = 500;
        while (this.j.get() < 3 && j > 0) {
            try {
                Thread.sleep(10L);
                j -= 10;
            } catch (Exception unused) {
            }
        }
        if (this.xt != null) {
            return this.xt.getWebView();
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.jy.cw
    public void goBack() {
        if (this.xt != null) {
            this.xt.goBack();
        }
    }

    @Override // com.bytedance.sdk.component.jy.cw
    public void j(String str, String str2, Object obj) {
        if (this.xt != null) {
            this.xt.j(str, str2, obj);
        }
    }

    @Override // com.bytedance.sdk.component.jy.cw
    public void loadUrl(final String str) {
        if (this.xt != null) {
            this.xt.loadUrl(str);
        } else if (this.j.get() < 3) {
            xt(new Runnable() { // from class: com.bytedance.sdk.component.widget.web.BizWebView.22
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.xt != null) {
                        BizWebView.this.xt.loadUrl(str);
                    }
                }
            });
        }
    }

    public void onPause() {
        if (this.xt != null) {
            this.xt.onPause();
        }
    }

    @Override // com.bytedance.sdk.component.jy.cw
    public void onResume() {
        if (this.xt != null) {
            this.xt.onResume();
        }
    }

    @Override // com.bytedance.sdk.component.jy.cw
    public void pauseTimers() {
        if (this.xt != null) {
            this.xt.pauseTimers();
        }
    }

    @Override // com.bytedance.sdk.component.jy.cw
    public void removeJavascriptInterface(String str) {
        cw cwVar = this.xt;
        if (cwVar != null) {
            cwVar.removeJavascriptInterface(str);
        }
    }

    @Override // com.bytedance.sdk.component.jy.cw
    public void resumeTimers() {
        if (this.xt != null) {
            this.xt.resumeTimers();
        }
    }

    @Override // com.bytedance.sdk.component.jy.cw
    public void setAllowFileAccess(final boolean z) {
        if (this.xt != null) {
            this.xt.setAllowFileAccess(z);
        } else if (this.j.get() < 3) {
            xt(new Runnable() { // from class: com.bytedance.sdk.component.widget.web.BizWebView.20
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.xt != null) {
                        BizWebView.this.xt.setAllowFileAccess(z);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.component.jy.cw
    public void setAllowFileAccessFromFileURLs(final boolean z) {
        if (this.xt != null) {
            this.xt.setAllowFileAccessFromFileURLs(z);
        } else if (this.j.get() < 3) {
            xt(new Runnable() { // from class: com.bytedance.sdk.component.widget.web.BizWebView.23
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.xt != null) {
                        BizWebView.this.xt.setAllowFileAccessFromFileURLs(z);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.component.jy.cw
    public void setAllowUniversalAccessFromFileURLs(final boolean z) {
        if (this.xt != null) {
            this.xt.setAllowUniversalAccessFromFileURLs(z);
        } else if (this.j.get() < 3) {
            xt(new Runnable() { // from class: com.bytedance.sdk.component.widget.web.BizWebView.24
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.xt != null) {
                        BizWebView.this.xt.setAllowFileAccessFromFileURLs(z);
                    }
                }
            });
        }
    }

    @Override // android.view.View, com.bytedance.sdk.component.jy.cw
    public void setAlpha(final float f) {
        super.setAlpha(f);
        if (this.xt != null) {
            this.xt.setAlpha(f);
            return;
        }
        AtomicInteger atomicInteger = this.j;
        if (atomicInteger == null || atomicInteger.get() >= 3) {
            return;
        }
        post(new Runnable() { // from class: com.bytedance.sdk.component.widget.web.BizWebView.32
            @Override // java.lang.Runnable
            public void run() {
                if (BizWebView.this.xt != null) {
                    BizWebView.this.xt.setAlpha(f);
                }
            }
        });
    }

    @Override // com.bytedance.sdk.component.jy.cw
    public void setAppCacheEnabled(final boolean z) {
        if (this.xt != null) {
            this.xt.setAppCacheEnabled(z);
        } else if (this.j.get() < 3) {
            xt(new Runnable() { // from class: com.bytedance.sdk.component.widget.web.BizWebView.8
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.xt != null) {
                        BizWebView.this.xt.setAppCacheEnabled(z);
                    }
                }
            });
        }
    }

    @Override // android.view.View, com.bytedance.sdk.component.jy.cw
    public void setBackgroundColor(final int i) {
        super.setBackgroundColor(i);
        if (this.xt != null) {
            this.xt.setBackgroundColor(i);
            return;
        }
        AtomicInteger atomicInteger = this.j;
        if (atomicInteger == null || atomicInteger.get() >= 3) {
            return;
        }
        post(new Runnable() { // from class: com.bytedance.sdk.component.widget.web.BizWebView.27
            @Override // java.lang.Runnable
            public void run() {
                if (BizWebView.this.xt != null) {
                    BizWebView.this.xt.setBackgroundColor(i);
                }
            }
        });
    }

    @Override // android.view.View, com.bytedance.sdk.component.jy.cw
    public void setBackgroundResource(final int i) {
        if (this.xt != null) {
            this.xt.setBackgroundResource(i);
            return;
        }
        AtomicInteger atomicInteger = this.j;
        if (atomicInteger == null || atomicInteger.get() >= 3) {
            return;
        }
        post(new Runnable() { // from class: com.bytedance.sdk.component.widget.web.BizWebView.35
            @Override // java.lang.Runnable
            public void run() {
                if (BizWebView.this.xt != null) {
                    BizWebView.this.xt.setBackgroundResource(i);
                }
            }
        });
    }

    @Override // com.bytedance.sdk.component.jy.cw
    public void setBlockNetworkImage(final boolean z) {
        if (this.xt != null) {
            this.xt.setBlockNetworkImage(z);
        } else if (this.j.get() < 3) {
            xt(new Runnable() { // from class: com.bytedance.sdk.component.widget.web.BizWebView.21
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.xt != null) {
                        BizWebView.this.xt.setBlockNetworkImage(z);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.component.jy.cw
    public void setBuiltInZoomControls(final boolean z) {
        if (this.xt != null) {
            this.xt.setBuiltInZoomControls(z);
        } else if (this.j.get() < 3) {
            xt(new Runnable() { // from class: com.bytedance.sdk.component.widget.web.BizWebView.13
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.xt != null) {
                        BizWebView.this.xt.setBuiltInZoomControls(z);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.component.jy.cw
    public void setCacheMode(final int i) {
        if (this.xt != null) {
            this.xt.setCacheMode(i);
        } else if (this.j.get() < 3) {
            xt(new Runnable() { // from class: com.bytedance.sdk.component.widget.web.BizWebView.6
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.xt != null) {
                        BizWebView.this.xt.setCacheMode(i);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.component.jy.cw
    public void setDatabaseEnabled(final boolean z) {
        if (this.xt != null) {
            this.xt.setDatabaseEnabled(z);
        } else if (this.j.get() < 3) {
            xt(new Runnable() { // from class: com.bytedance.sdk.component.widget.web.BizWebView.19
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.xt != null) {
                        BizWebView.this.xt.setDatabaseEnabled(z);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.component.jy.cw
    public void setDefaultFontSize(final int i) {
        if (this.xt != null) {
            this.xt.setDefaultFontSize(i);
        } else if (this.j.get() < 3) {
            xt(new Runnable() { // from class: com.bytedance.sdk.component.widget.web.BizWebView.17
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.xt != null) {
                        BizWebView.this.xt.setDefaultFontSize(i);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.component.jy.cw
    public void setDefaultTextEncodingName(final String str) {
        if (this.xt != null) {
            this.xt.setDefaultTextEncodingName(str);
        } else if (this.j.get() < 3) {
            xt(new Runnable() { // from class: com.bytedance.sdk.component.widget.web.BizWebView.16
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.xt != null) {
                        BizWebView.this.xt.setDefaultTextEncodingName(str);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.component.jy.cw
    public void setDisplayZoomControls(final boolean z) {
        if (this.xt != null) {
            this.xt.setDisplayZoomControls(z);
        } else if (this.j.get() < 3) {
            xt(new Runnable() { // from class: com.bytedance.sdk.component.widget.web.BizWebView.5
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.xt != null) {
                        BizWebView.this.xt.setDisplayZoomControls(z);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.component.jy.cw
    public void setDomStorageEnabled(final boolean z) {
        if (this.xt != null) {
            this.xt.setDomStorageEnabled(z);
        } else if (this.j.get() < 3) {
            xt(new Runnable() { // from class: com.bytedance.sdk.component.widget.web.BizWebView.12
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.xt != null) {
                        BizWebView.this.xt.setDomStorageEnabled(z);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.component.jy.cw
    public void setDownloadListener(final DownloadListener downloadListener) {
        if (this.xt != null) {
            this.xt.setDownloadListener(downloadListener);
        } else if (this.j.get() < 3) {
            xt(new Runnable() { // from class: com.bytedance.sdk.component.widget.web.BizWebView.38
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.xt != null) {
                        BizWebView.this.xt.setDownloadListener(downloadListener);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.component.jy.cw
    public void setJavaScriptCanOpenWindowsAutomatically(final boolean z) {
        if (this.xt != null) {
            this.xt.setJavaScriptCanOpenWindowsAutomatically(z);
        } else if (this.j.get() < 3) {
            xt(new Runnable() { // from class: com.bytedance.sdk.component.widget.web.BizWebView.11
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.xt != null) {
                        BizWebView.this.xt.setJavaScriptCanOpenWindowsAutomatically(z);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.component.jy.cw
    public void setJavaScriptEnabled(final boolean z) {
        if (this.xt != null) {
            this.xt.setJavaScriptEnabled(z);
        } else if (this.j.get() < 3) {
            xt(new Runnable() { // from class: com.bytedance.sdk.component.widget.web.BizWebView.4
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.xt != null) {
                        BizWebView.this.xt.setJavaScriptEnabled(z);
                    }
                }
            });
        }
    }

    @Override // android.view.View, com.bytedance.sdk.component.jy.cw
    public void setLayerType(final int i, final Paint paint) {
        if (this.xt != null) {
            this.xt.setLayerType(i, paint);
            return;
        }
        AtomicInteger atomicInteger = this.j;
        if (atomicInteger == null || atomicInteger.get() >= 3) {
            return;
        }
        post(new Runnable() { // from class: com.bytedance.sdk.component.widget.web.BizWebView.29
            @Override // java.lang.Runnable
            public void run() {
                if (BizWebView.this.xt != null) {
                    BizWebView.this.xt.setLayerType(i, paint);
                }
            }
        });
    }

    @Override // com.bytedance.sdk.component.jy.cw
    public void setLayoutAlgorithm(final WebSettings.LayoutAlgorithm layoutAlgorithm) {
        if (this.xt != null) {
            this.xt.setLayoutAlgorithm(layoutAlgorithm);
        } else if (this.j.get() < 3) {
            xt(new Runnable() { // from class: com.bytedance.sdk.component.widget.web.BizWebView.14
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.xt != null) {
                        BizWebView.this.xt.setLayoutAlgorithm(layoutAlgorithm);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.component.jy.cw
    public void setLoadWithOverviewMode(final boolean z) {
        if (this.xt != null) {
            this.xt.setLoadWithOverviewMode(z);
        } else if (this.j.get() < 3) {
            xt(new Runnable() { // from class: com.bytedance.sdk.component.widget.web.BizWebView.15
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.xt != null) {
                        BizWebView.this.xt.setLoadWithOverviewMode(z);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.component.jy.cw
    public void setMediaPlaybackRequiresUserGesture(final boolean z) {
        if (this.xt != null) {
            this.xt.setMediaPlaybackRequiresUserGesture(z);
        } else if (this.j.get() < 3) {
            xt(new Runnable() { // from class: com.bytedance.sdk.component.widget.web.BizWebView.26
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.xt != null) {
                        BizWebView.this.xt.setMediaPlaybackRequiresUserGesture(z);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.component.jy.cw
    public void setMixedContentMode(final int i) {
        if (this.xt != null) {
            this.xt.setMixedContentMode(i);
        } else if (this.j.get() < 3) {
            xt(new Runnable() { // from class: com.bytedance.sdk.component.widget.web.BizWebView.18
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.xt != null) {
                        BizWebView.this.xt.setMixedContentMode(i);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.component.jy.cw
    public void setNetworkAvailable(final boolean z) {
        if (this.xt != null) {
            this.xt.setNetworkAvailable(z);
            return;
        }
        AtomicInteger atomicInteger = this.j;
        if (atomicInteger == null || atomicInteger.get() >= 3) {
            return;
        }
        xt(new Runnable() { // from class: com.bytedance.sdk.component.widget.web.BizWebView.1
            @Override // java.lang.Runnable
            public void run() {
                if (BizWebView.this.xt != null) {
                    BizWebView.this.xt.setNetworkAvailable(z);
                }
            }
        });
    }

    @Override // android.view.View, com.bytedance.sdk.component.jy.cw
    public void setOnScrollChangeListener(final View.OnScrollChangeListener onScrollChangeListener) {
        if (this.xt != null) {
            this.xt.setOnScrollChangeListener(onScrollChangeListener);
            return;
        }
        AtomicInteger atomicInteger = this.j;
        if (atomicInteger == null || atomicInteger.get() >= 3) {
            return;
        }
        post(new Runnable() { // from class: com.bytedance.sdk.component.widget.web.BizWebView.33
            @Override // java.lang.Runnable
            public void run() {
                if (BizWebView.this.xt != null) {
                    BizWebView.this.xt.setOnScrollChangeListener(onScrollChangeListener);
                }
            }
        });
    }

    @Override // android.view.View, com.bytedance.sdk.component.jy.cw
    public void setOverScrollMode(final int i) {
        super.setOverScrollMode(i);
        if (this.xt != null) {
            this.xt.setOverScrollMode(i);
            return;
        }
        AtomicInteger atomicInteger = this.j;
        if (atomicInteger == null || atomicInteger.get() >= 3) {
            return;
        }
        post(new Runnable() { // from class: com.bytedance.sdk.component.widget.web.BizWebView.30
            @Override // java.lang.Runnable
            public void run() {
                if (BizWebView.this.xt != null) {
                    BizWebView.this.xt.setOverScrollMode(i);
                }
            }
        });
    }

    @Override // com.bytedance.sdk.component.jy.cw
    public void setSavePassword(final boolean z) {
        if (this.xt != null) {
            this.xt.setSavePassword(z);
        } else if (this.j.get() < 3) {
            xt(new Runnable() { // from class: com.bytedance.sdk.component.widget.web.BizWebView.25
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.xt != null) {
                        BizWebView.this.xt.setSavePassword(z);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.component.jy.cw
    public void setSupportZoom(final boolean z) {
        if (this.xt != null) {
            this.xt.setSupportZoom(z);
        } else if (this.j.get() < 3) {
            xt(new Runnable() { // from class: com.bytedance.sdk.component.widget.web.BizWebView.9
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.xt != null) {
                        BizWebView.this.xt.setSupportZoom(z);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.component.jy.xt
    public void setTouchEventListener(final xt.j jVar) {
        if (this.xt != null) {
            this.xt.setTouchEventListener(jVar);
            return;
        }
        AtomicInteger atomicInteger = this.j;
        if (atomicInteger == null || atomicInteger.get() >= 3) {
            return;
        }
        post(new Runnable() { // from class: com.bytedance.sdk.component.widget.web.BizWebView.34
            @Override // java.lang.Runnable
            public void run() {
                if (BizWebView.this.xt != null) {
                    BizWebView.this.xt.setTouchEventListener(jVar);
                }
            }
        });
    }

    @Override // com.bytedance.sdk.component.jy.cw
    public void setUseWideViewPort(final boolean z) {
        if (this.xt != null) {
            this.xt.setUseWideViewPort(z);
        } else if (this.j.get() < 3) {
            xt(new Runnable() { // from class: com.bytedance.sdk.component.widget.web.BizWebView.10
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.xt != null) {
                        BizWebView.this.xt.setUseWideViewPort(z);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.component.jy.cw
    public void setUserAgentString(final String str) {
        if (this.xt != null) {
            this.xt.setUserAgentString(str);
        } else if (this.j.get() < 3) {
            xt(new Runnable() { // from class: com.bytedance.sdk.component.widget.web.BizWebView.36
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.xt != null) {
                        BizWebView.this.xt.setUserAgentString(str);
                    }
                }
            });
        }
    }

    @Override // android.view.View, com.bytedance.sdk.component.jy.cw
    public void setVisibility(final int i) {
        super.setVisibility(i);
        if (this.xt != null) {
            this.xt.setVisibility(i);
            return;
        }
        AtomicInteger atomicInteger = this.j;
        if (atomicInteger == null || atomicInteger.get() >= 3) {
            return;
        }
        post(new Runnable() { // from class: com.bytedance.sdk.component.widget.web.BizWebView.31
            @Override // java.lang.Runnable
            public void run() {
                if (BizWebView.this.xt != null) {
                    BizWebView.this.xt.setVisibility(i);
                }
            }
        });
    }

    @Override // com.bytedance.sdk.component.jy.cw
    public void setWebChromeClient(final WebChromeClient webChromeClient) {
        if (this.xt != null) {
            this.xt.setWebChromeClient(webChromeClient);
        } else if (this.j.get() < 3) {
            xt(new Runnable() { // from class: com.bytedance.sdk.component.widget.web.BizWebView.2
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.xt != null) {
                        BizWebView.this.xt.setWebChromeClient(webChromeClient);
                    }
                }
            });
        }
    }

    public void setWebViewClient(final WebViewClient webViewClient) {
        if (this.xt != null) {
            this.xt.setWebViewClient(webViewClient);
        } else if (this.j.get() < 3) {
            xt(new Runnable() { // from class: com.bytedance.sdk.component.widget.web.BizWebView.37
                @Override // java.lang.Runnable
                public void run() {
                    if (BizWebView.this.xt != null) {
                        BizWebView.this.xt.setWebViewClient(webViewClient);
                    }
                }
            });
        }
    }
}
