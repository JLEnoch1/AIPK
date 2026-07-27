package com.bytedance.sdk.component.adexpress.up;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import com.bytedance.component.sdk.annotation.UiThread;
import com.bytedance.sdk.component.j.ch;
import com.bytedance.sdk.component.utils.tl;
import com.bytedance.sdk.component.widget.SSWebView;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class up {
    private static int ae = 10;
    private static volatile up g = null;
    private static int m = 10;
    private static final byte[] up = new byte[0];
    private final AtomicBoolean tl = new AtomicBoolean(false);
    private final List<SSWebView> j = new ArrayList();
    private final List<SSWebView> xt = new ArrayList();
    private final WeakHashMap<com.bytedance.sdk.component.jy.cw, cw> cw = new WeakHashMap<>();
    private final WeakHashMap<com.bytedance.sdk.component.jy.cw, r> r = new WeakHashMap<>();

    private up() {
        com.bytedance.sdk.component.adexpress.j.j.cw cwVarCw = com.bytedance.sdk.component.adexpress.j.j.j.j().cw();
        if (cwVarCw != null) {
            m = cwVarCw.tl();
            ae = cwVarCw.g();
        }
    }

    public static up j() {
        if (g == null) {
            synchronized (up.class) {
                if (g == null) {
                    g = new up();
                }
            }
        }
        return g;
    }

    @UiThread
    public void cw(SSWebView sSWebView) {
        if (sSWebView == null) {
            return;
        }
        sSWebView.G_();
        m(sSWebView);
        r(sSWebView);
    }

    public void m(SSWebView sSWebView) {
        cw cwVar;
        if (sSWebView == null || (cwVar = this.cw.get(sSWebView)) == null) {
            return;
        }
        cwVar.j(null);
    }

    public void r(SSWebView sSWebView) {
        if (sSWebView == null) {
            return;
        }
        if (this.j.size() >= m) {
            sSWebView.destroy();
        } else {
            if (this.j.contains(sSWebView)) {
                return;
            }
            this.j.add(sSWebView);
            cw();
        }
    }

    public boolean up(SSWebView sSWebView) {
        if (sSWebView == null) {
            return false;
        }
        sSWebView.destroy();
        return true;
    }

    @UiThread
    public void xt(SSWebView sSWebView) {
        if (sSWebView == null) {
            return;
        }
        sSWebView.G_();
        m(sSWebView);
        j(sSWebView);
    }

    public int up() {
        return this.j.size() + r();
    }

    public int cw() {
        return this.j.size();
    }

    public SSWebView xt(Context context, String str) {
        SSWebView sSWebViewRemove;
        if (cw() <= 0 || (sSWebViewRemove = this.j.remove(0)) == null) {
            return null;
        }
        cw();
        return sSWebViewRemove;
    }

    public int r() {
        return this.xt.size();
    }

    public SSWebView j(Context context, String str) {
        SSWebView sSWebViewRemove;
        if (r() <= 0 || (sSWebViewRemove = this.xt.remove(0)) == null) {
            return null;
        }
        this.xt.size();
        return sSWebViewRemove;
    }

    public void xt() {
        for (SSWebView sSWebView : this.j) {
            if (sSWebView != null) {
                sSWebView.destroy();
            }
        }
        this.j.clear();
        for (SSWebView sSWebView2 : this.xt) {
            if (sSWebView2 != null) {
                sSWebView2.destroy();
            }
        }
        this.xt.clear();
        synchronized (this.r) {
            this.r.clear();
        }
    }

    public void j(SSWebView sSWebView) {
        if (sSWebView == null) {
            return;
        }
        if (this.xt.size() >= ae) {
            sSWebView.destroy();
        } else {
            if (this.xt.contains(sSWebView)) {
                return;
            }
            this.xt.add(sSWebView);
            this.xt.size();
        }
    }

    @SuppressLint({"JavascriptInterface"})
    public void j(SSWebView sSWebView, xt xtVar) {
        if (sSWebView == null || xtVar == null) {
            return;
        }
        cw cwVar = this.cw.get(sSWebView);
        if (cwVar != null) {
            cwVar.j(xtVar);
        } else {
            cwVar = new cw(xtVar);
            this.cw.put(sSWebView, cwVar);
        }
        sSWebView.addJavascriptInterface(cwVar, "SDK_INJECT_GLOBAL");
    }

    private static void j(Runnable runnable) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            runnable.run();
        } else {
            tl.xt().post(runnable);
        }
    }

    @SuppressLint({"JavascriptInterface"})
    public void j(final com.bytedance.sdk.component.jy.cw cwVar, ch chVar, final String str) {
        final r rVar;
        if (cwVar == null || chVar == null || TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (this.r) {
            rVar = this.r.get(cwVar);
            if (rVar != null) {
                rVar.j(chVar);
            } else {
                rVar = new r(chVar);
                this.r.put(cwVar, rVar);
            }
        }
        j(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.up.up.1
            @Override // java.lang.Runnable
            public void run() {
                cwVar.addJavascriptInterface(rVar, str);
            }
        });
    }

    public void j(final com.bytedance.sdk.component.jy.cw cwVar, final String str) {
        if (cwVar == null || TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (this.r) {
            r rVar = this.r.get(cwVar);
            if (rVar != null) {
                rVar.j(null);
            }
        }
        j(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.up.up.2
            @Override // java.lang.Runnable
            public void run() {
                cwVar.removeJavascriptInterface(str);
            }
        });
    }
}
