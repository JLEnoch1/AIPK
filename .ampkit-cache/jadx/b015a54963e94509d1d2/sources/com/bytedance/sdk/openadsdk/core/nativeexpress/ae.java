package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bytedance.sdk.component.adexpress.r.oq;
import com.bytedance.sdk.openadsdk.core.nativeexpress.xt.j;
import com.bytedance.sdk.openadsdk.core.rn;
import com.bytedance.sdk.openadsdk.core.tj.hh;
import com.bytedance.sdk.openadsdk.core.tj.n;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class ae extends com.bytedance.sdk.openadsdk.core.widget.j.r {
    private final com.bytedance.sdk.openadsdk.az.tl g;
    public ArrayList<Integer> j;
    private n oq;
    private boolean qv;
    private com.bytedance.sdk.component.adexpress.xt.jy vl;

    public ae(Context context, rn rnVar, n nVar, com.bytedance.sdk.openadsdk.core.jy.r rVar, boolean z, com.bytedance.sdk.openadsdk.az.tl tlVar, com.bytedance.sdk.component.adexpress.xt.jy jyVar) {
        super(context, rnVar, nVar.fs(), rVar);
        this.j = new ArrayList<>();
        this.oq = nVar;
        this.qv = z;
        this.g = tlVar;
        this.vl = jyVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String r() {
        if (hh.m(this.oq) != null) {
            return hh.m(this.oq).qv();
        }
        if (hh.ae(this.oq) != null) {
            return "v3";
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.j.r, android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        this.m = false;
        super.onPageFinished(webView, str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.j.r, android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        this.ae = false;
        super.onPageStarted(webView, str, bitmap);
        com.bytedance.sdk.component.adexpress.xt.jy jyVar = this.vl;
        if (jyVar == null || !jyVar.s()) {
            return;
        }
        com.bytedance.sdk.component.utils.qv.j(webView, "javascript:window.SDK_INJECT_DATA=" + this.vl.up());
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.j.r, android.webkit.WebViewClient
    @TargetApi(21)
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        try {
            return shouldInterceptRequest(webView, webResourceRequest.getUrl().toString());
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.cw("ExpressClient", "shouldInterceptRequest error1", th);
            return super.shouldInterceptRequest(webView, webResourceRequest);
        }
    }

    public int j() {
        for (Integer num : this.j) {
            if (num.intValue() == 3 || num.intValue() == 2 || num.intValue() == -1) {
                return num.intValue();
            }
        }
        return TextUtils.isEmpty(r()) ? -1 : 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.j.r, android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        try {
            com.bytedance.sdk.openadsdk.az.tl tlVar = this.g;
            if (tlVar != null) {
                tlVar.tl(str);
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            com.bytedance.sdk.component.adexpress.j.xt.j jVarJ = com.bytedance.sdk.openadsdk.core.nativeexpress.xt.j.j(webView, this.oq, str, new j.InterfaceC0344j() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.ae.1
                @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.xt.j.InterfaceC0344j
                public com.bytedance.sdk.component.adexpress.j.xt.j j(String str2, oq.j jVar, String str3) {
                    return com.bytedance.sdk.component.adexpress.j.xt.xt.j(str2, jVar, str3, ae.this.r());
                }

                @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.xt.j.InterfaceC0344j
                public boolean j() {
                    return true;
                }
            });
            j(jCurrentTimeMillis, System.currentTimeMillis(), str, (jVarJ == null || jVarJ.j() == null) ? 2 : 1);
            if (jVarJ != null && jVarJ.getType() != 5) {
                this.j.add(Integer.valueOf(jVarJ.getType()));
            }
            if (jVarJ != null && jVarJ.j() != null) {
                com.bytedance.sdk.openadsdk.az.tl tlVar2 = this.g;
                if (tlVar2 != null) {
                    tlVar2.g(str);
                }
                return jVarJ.j();
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.cw("ExpressClient", "shouldInterceptRequest error2", th);
        }
        return super.shouldInterceptRequest(webView, str);
    }

    private void j(long j, long j2, String str, int i) {
        com.bytedance.sdk.openadsdk.core.jy.r rVar = this.up;
        if (rVar == null || rVar.cw() == null) {
            return;
        }
        oq.j jVarJ = com.bytedance.sdk.component.adexpress.r.oq.j(str);
        if (jVarJ == oq.j.HTML) {
            this.up.cw().j(str, j, j2, i);
        } else if (jVarJ == oq.j.JS) {
            this.up.cw().xt(str, j, j2, i);
        }
    }
}
