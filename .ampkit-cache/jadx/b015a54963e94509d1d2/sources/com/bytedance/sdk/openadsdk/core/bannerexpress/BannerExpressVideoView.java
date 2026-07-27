package com.bytedance.sdk.openadsdk.core.bannerexpress;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressVideoView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.bytedance.sdk.openadsdk.core.rn.ed;
import com.bytedance.sdk.openadsdk.core.tj.n;

/* JADX INFO: loaded from: classes3.dex */
public class BannerExpressVideoView extends j {
    public BannerExpressVideoView(Context context, n nVar, com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar) {
        super(context, nVar, xtVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.bannerexpress.j
    public /* bridge */ /* synthetic */ void cw() {
        super.cw();
    }

    @Override // com.bytedance.sdk.openadsdk.core.bannerexpress.j
    public /* bridge */ /* synthetic */ NativeExpressView getCurView() {
        return super.getCurView();
    }

    @Override // com.bytedance.sdk.openadsdk.core.bannerexpress.j
    public /* bridge */ /* synthetic */ NativeExpressView getNextView() {
        return super.getNextView();
    }

    public com.bytedance.sdk.openadsdk.core.multipro.xt.j getVideoModel() {
        NativeExpressView nativeExpressView = this.xt;
        if (nativeExpressView != null) {
            return ((NativeExpressVideoView) nativeExpressView).getVideoModel();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.bannerexpress.j
    protected void j() {
        NativeExpressVideoView nativeExpressVideoView = new NativeExpressVideoView(this.j, this.r, this.up, this.oq);
        this.xt = nativeExpressVideoView;
        addView(nativeExpressVideoView, new ViewGroup.LayoutParams(-1, -1));
    }

    @Override // com.bytedance.sdk.openadsdk.core.bannerexpress.j
    public /* bridge */ /* synthetic */ void r() {
        super.r();
    }

    @Override // com.bytedance.sdk.openadsdk.core.bannerexpress.j
    public /* bridge */ /* synthetic */ void setDuration(int i) {
        super.setDuration(i);
    }

    @Override // com.bytedance.sdk.openadsdk.core.bannerexpress.j
    public /* bridge */ /* synthetic */ void setExpressInteractionListener(com.bytedance.sdk.openadsdk.core.nativeexpress.j jVar) {
        super.setExpressInteractionListener(jVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.bannerexpress.j
    public /* bridge */ /* synthetic */ void setVideoAdListener(com.bytedance.sdk.openadsdk.s.j.xt.j.cw cwVar) {
        super.setVideoAdListener(cwVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.bannerexpress.j
    public /* bridge */ /* synthetic */ void up() {
        super.up();
    }

    @Override // com.bytedance.sdk.openadsdk.core.bannerexpress.j
    public /* bridge */ /* synthetic */ boolean xt() {
        return super.xt();
    }

    @Override // com.bytedance.sdk.openadsdk.core.bannerexpress.j
    public void j(n nVar, com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar) {
        NativeExpressVideoView nativeExpressVideoView = new NativeExpressVideoView(this.j, nVar, xtVar, this.oq);
        this.cw = nativeExpressVideoView;
        nativeExpressVideoView.setExpressInteractionListener(new com.bytedance.sdk.openadsdk.core.nativeexpress.j() { // from class: com.bytedance.sdk.openadsdk.core.bannerexpress.BannerExpressVideoView.1
            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.j
            public void j(View view, int i) {
                BannerExpressVideoView bannerExpressVideoView = BannerExpressVideoView.this;
                com.bytedance.sdk.openadsdk.core.nativeexpress.j jVar = bannerExpressVideoView.m;
                if (jVar != null) {
                    jVar.j(bannerExpressVideoView, i);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.j
            public void j(View view, float f, float f2) {
                BannerExpressVideoView.this.j(f, f2);
                BannerExpressVideoView.this.m();
            }
        });
        ed.j((View) this.cw, 8);
        addView(this.cw, new ViewGroup.LayoutParams(-1, -1));
    }
}
