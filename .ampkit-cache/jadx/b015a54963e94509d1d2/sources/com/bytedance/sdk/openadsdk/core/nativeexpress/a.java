package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.view.ViewGroup;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.core.rn;
import com.bytedance.sdk.openadsdk.core.rn.gq;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.uf;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public class a implements SSWebView.xt {
    private rn cw;
    private SSWebView j;
    private n xt;

    public a(SSWebView sSWebView, rn rnVar, n nVar) {
        this.j = sSWebView;
        this.xt = nVar;
        this.cw = rnVar;
    }

    private boolean j() {
        SSWebView sSWebView = this.j;
        if (sSWebView == null) {
            return false;
        }
        return uf.xt(sSWebView, 50, com.bytedance.sdk.openadsdk.core.rn.uf.tl(this.xt));
    }

    @Override // com.bytedance.sdk.component.widget.SSWebView.xt
    public void j(final int i) {
        boolean zJ = j();
        com.bytedance.sdk.component.utils.vl.xt("xeasy", "wv:".concat(String.valueOf(zJ)));
        if (zJ) {
            if (com.bytedance.sdk.openadsdk.core.v.xt().oq()) {
                SSWebView sSWebView = this.j;
                if (sSWebView != null) {
                    gq.j((WeakReference<ViewGroup>) new WeakReference((ViewGroup) sSWebView.getParent()), new com.bytedance.sdk.openadsdk.core.xt.cw() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.a.1
                        @Override // com.bytedance.sdk.openadsdk.core.xt.cw
                        public void j() {
                            if (a.this.cw != null) {
                                a.this.cw.j(i);
                            }
                        }
                    });
                    return;
                }
                return;
            }
            rn rnVar = this.cw;
            if (rnVar != null) {
                rnVar.j(i);
            }
        }
    }
}
