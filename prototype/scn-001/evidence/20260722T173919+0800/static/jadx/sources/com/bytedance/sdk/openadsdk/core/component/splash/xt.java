package com.bytedance.sdk.openadsdk.core.component.splash;

import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.core.component.splash.ae;
import com.bytedance.sdk.openadsdk.core.tj.n;

/* JADX INFO: loaded from: classes3.dex */
abstract class xt {
    protected n cw;
    protected Context j;
    protected ae.j r;
    protected ViewGroup xt;

    xt() {
    }

    public abstract String j();

    public void j(Context context, ViewGroup viewGroup, n nVar) {
        this.j = context;
        this.xt = viewGroup;
        this.cw = nVar;
    }

    public abstract void j(com.bytedance.sdk.openadsdk.core.xt.j jVar);

    public void j(boolean z) {
    }

    public void xt() {
        ae.j jVar = this.r;
        if (jVar != null) {
            jVar.xt();
        }
    }

    public void j(com.bytedance.sdk.openadsdk.core.video.nativevideo.r rVar, ae.j jVar) {
        com.bytedance.sdk.openadsdk.core.jy.cw.cw(this.cw, "splash_ad", j());
        this.xt.setVisibility(0);
        this.r = jVar;
    }
}
