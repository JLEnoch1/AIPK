package com.bytedance.sdk.component.adexpress.up;

import android.app.Activity;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.component.sdk.annotation.UiThread;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import com.bytedance.sdk.component.adexpress.xt.ae;
import com.bytedance.sdk.component.adexpress.xt.jy;
import com.bytedance.sdk.component.adexpress.xt.qv;
import com.bytedance.sdk.component.adexpress.xt.tl;
import com.bytedance.sdk.component.adexpress.xt.ws;
import com.bytedance.sdk.component.widget.SSWebView;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class j implements com.bytedance.sdk.component.adexpress.j, com.bytedance.sdk.component.adexpress.theme.j, qv, com.bytedance.sdk.component.adexpress.xt.r<SSWebView> {
    private String ae;
    protected SSWebView cw;
    private volatile ae g;
    protected JSONObject j;
    private boolean jy;
    private Context m;
    private boolean oq;
    private tl qv;
    private String tl;
    private jy vl;
    private int ws;
    protected boolean xt;
    protected int r = 8;
    protected AtomicBoolean up = new AtomicBoolean(false);
    private boolean az = false;

    public j(Context context, jy jyVar, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver) {
        this.oq = false;
        this.m = context;
        this.vl = jyVar;
        this.ae = jyVar.m();
        themeStatusBroadcastReceiver.j(this);
        if (com.bytedance.sdk.component.adexpress.r.j()) {
            vl();
            return;
        }
        SSWebView sSWebViewJy = jy();
        this.cw = sSWebViewJy;
        if (sSWebViewJy != null) {
            this.oq = true;
        } else if (com.bytedance.sdk.component.adexpress.r.getContext() != null) {
            this.cw = new SSWebView(com.bytedance.sdk.component.adexpress.r.getContext());
        }
    }

    private SSWebView jy() {
        return this.vl.s() ? up.j().j(this.m, this.ae) : up.j().xt(this.m, this.ae);
    }

    private void vl() {
        if (this.m == null && com.bytedance.sdk.component.adexpress.r.getContext() != null) {
            this.m = com.bytedance.sdk.component.adexpress.r.getContext();
        }
        if (this.m != null) {
            SSWebView sSWebViewJy = jy();
            this.cw = sSWebViewJy;
            if (sSWebViewJy == null) {
                this.cw = new SSWebView(new MutableContextWrapper(this.m.getApplicationContext()));
            } else {
                this.oq = true;
            }
        }
    }

    private void ws() {
        if (this.vl.s()) {
            up.j().xt(this.cw);
        } else {
            up.j().cw(this.cw);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.xt.r
    public int cw() {
        return 0;
    }

    protected void g() {
    }

    public void j(String str) {
        this.tl = str;
    }

    protected void j(boolean z, int i) {
    }

    public abstract void m();

    protected void oq() {
    }

    public jy qv() {
        return this.vl;
    }

    public void r() {
        if (this.up.get()) {
            return;
        }
        this.up.set(true);
        m();
        if (this.cw.getParent() != null) {
            ((ViewGroup) this.cw.getParent()).removeView(this.cw);
        }
        if (this.xt) {
            ws();
        } else {
            up.j().up(this.cw);
        }
    }

    public void tl() {
        g();
        Activity activityJ = com.bytedance.sdk.component.utils.xt.j(this.cw);
        if (activityJ != null) {
            this.ws = xt(activityJ);
        }
    }

    public void up() {
        if (j() == null) {
            return;
        }
        try {
            j().getWebView().resumeTimers();
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.xt.r
    /* JADX INFO: renamed from: xt, reason: merged with bridge method [inline-methods] */
    public SSWebView ae() {
        return j();
    }

    public abstract void xt(int i);

    private int xt(Activity activity) {
        return activity.hashCode();
    }

    public SSWebView j() {
        return this.cw;
    }

    public void j(tl tlVar) {
        this.qv = tlVar;
    }

    @Override // com.bytedance.sdk.component.adexpress.xt.r
    public void j(ae aeVar) {
        this.g = aeVar;
        if (j() != null && j().getWebView() != null) {
            if (TextUtils.isEmpty(this.tl)) {
                this.g.j(102, "url is empty");
                return;
            }
            if (!this.vl.s()) {
                if (!this.az && !com.bytedance.sdk.component.adexpress.j.xt.xt.j(this.j)) {
                    ae aeVar2 = this.g;
                    StringBuilder sb = new StringBuilder("data null is ");
                    sb.append(this.j == null);
                    aeVar2.j(103, sb.toString());
                    return;
                }
                if (this.az && !com.bytedance.sdk.component.adexpress.j.xt.xt.cw(this.j)) {
                    ae aeVar3 = this.g;
                    StringBuilder sb2 = new StringBuilder("choice ad data null is ");
                    sb2.append(this.j == null);
                    aeVar3.j(103, sb2.toString());
                    return;
                }
            } else if (cw() == 9 && !com.bytedance.sdk.component.adexpress.j.xt.xt.xt(this.j)) {
                ae aeVar4 = this.g;
                StringBuilder sb3 = new StringBuilder("data null is ");
                sb3.append(this.j == null);
                aeVar4.j(103, sb3.toString());
                return;
            }
            this.vl.ae().xt(this.oq);
            if (this.oq) {
                try {
                    this.cw.clearView();
                    this.vl.ae().ae();
                    com.bytedance.sdk.component.utils.qv.j(this.cw.getWebView(), "javascript:window.SDK_RESET_RENDER();window.SDK_TRIGGER_RENDER();");
                    return;
                } catch (Exception e) {
                    up.j().up(this.cw);
                    this.g.j(102, "load exception is " + e.getMessage());
                    return;
                }
            }
            SSWebView sSWebViewJ = j();
            sSWebViewJ.clearView();
            this.vl.ae().ae();
            sSWebViewJ.loadUrl(this.tl);
            return;
        }
        ae aeVar5 = this.g;
        StringBuilder sb4 = new StringBuilder("SSWebview null is ");
        sb4.append(j() == null);
        sb4.append(" or Webview is null");
        aeVar5.j(102, sb4.toString());
    }

    public void j(boolean z) {
        this.jy = z;
    }

    @Override // com.bytedance.sdk.component.adexpress.xt.qv
    public void j(final ws wsVar) {
        if (wsVar == null) {
            if (this.g != null) {
                this.g.j(105, "renderResult is null");
                return;
            }
            return;
        }
        boolean zCw = wsVar.cw();
        final float fR = (float) wsVar.r();
        final float fUp = (float) wsVar.up();
        if (cw() == 0 && (fR <= 0.0f || fUp <= 0.0f)) {
            if (this.g != null) {
                this.g.j(105, "width is " + fR + "height is " + fUp);
                return;
            }
            return;
        }
        this.xt = zCw;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            j(wsVar, fR, fUp);
        } else {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.up.j.1
                @Override // java.lang.Runnable
                public void run() {
                    j.this.j(wsVar, fR, fUp);
                }
            });
        }
    }

    protected void j(ws wsVar, float f, float f2) {
        j(this.xt, wsVar.qv());
        boolean z = this.xt;
        if (z && !this.jy) {
            j(f, f2);
            xt(this.r);
            if (this.g != null) {
                this.g.j(j(), wsVar);
                return;
            }
            return;
        }
        if (!z) {
            up.j().up(this.cw);
        }
        j(wsVar.qv(), wsVar.oq());
    }

    @Override // com.bytedance.sdk.component.adexpress.xt.qv
    public void j(View view, int i, com.bytedance.sdk.component.adexpress.cw cwVar) {
        tl tlVar = this.qv;
        if (tlVar != null) {
            tlVar.j(view, i, cwVar);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.xt.qv
    public void j(View view, int i, com.bytedance.sdk.component.adexpress.cw cwVar, int i2) {
        tl tlVar = this.qv;
        if (tlVar != null) {
            tlVar.j(view, i, cwVar, i2);
        }
    }

    @UiThread
    protected void j(float f, float f2) {
        this.vl.ae().tl();
        if (com.bytedance.sdk.component.adexpress.r.j() && cw() == 9) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) j().getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new FrameLayout.LayoutParams(-1, -1);
            }
            layoutParams.width = -1;
            layoutParams.height = -1;
            j().setLayoutParams(layoutParams);
            return;
        }
        int iJ = (int) com.bytedance.sdk.component.adexpress.r.tl.j(this.m, f);
        int iJ2 = (int) com.bytedance.sdk.component.adexpress.r.tl.j(this.m, f2);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) j().getLayoutParams();
        if (layoutParams2 == null) {
            layoutParams2 = new FrameLayout.LayoutParams(iJ, iJ2);
        }
        layoutParams2.width = iJ;
        layoutParams2.height = iJ2;
        j().setLayoutParams(layoutParams2);
    }

    private void j(int i, String str) {
        if (this.g != null) {
            this.g.j(i, str);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.j
    public void j(Activity activity) {
        if (this.ws == 0 || activity == null || activity.hashCode() != this.ws) {
            return;
        }
        r();
        oq();
    }
}
