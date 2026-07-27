package com.bytedance.sdk.openadsdk.core.bannerexpress;

import android.content.Context;
import com.bytedance.sdk.openadsdk.core.tj.n;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public class cw extends xt {
    public cw(Context context, n nVar, com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar) {
        super(context, nVar, xtVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.bannerexpress.xt
    protected void j(Context context, n nVar, com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar) {
        ((xt) this).j = new BannerExpressVideoView(context, nVar, xtVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.xt
    public com.bytedance.sdk.openadsdk.core.multipro.xt.j qv() {
        WeakReference<BannerExpressBackupView> weakReference = this.ae;
        if (weakReference != null && weakReference.get() != null) {
            return this.ae.get().getVideoModel();
        }
        j jVar = ((xt) this).j;
        if (jVar != null) {
            return ((BannerExpressVideoView) jVar).getVideoModel();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.xt, com.bytedance.sdk.openadsdk.i.cw.xt.ws
    public void j(com.bytedance.sdk.openadsdk.s.j.xt.j.cw cwVar) {
        j jVar = ((xt) this).j;
        if (jVar != null) {
            jVar.setVideoAdListener(cwVar);
        }
    }
}
