package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.core.rn.ed;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.n;

/* JADX INFO: loaded from: classes3.dex */
public class FullRewardExpressBackupView extends BackupView {
    private FrameLayout az;
    private View jy;
    private NativeExpressView ws;

    public FullRewardExpressBackupView(Context context) {
        super(context);
        this.j = context;
    }

    private void xt() {
        FrameLayout frameLayout = new FrameLayout(this.j);
        this.jy = frameLayout;
        frameLayout.setId(2114387740);
        addView(this.jy);
        FrameLayout frameLayout2 = (FrameLayout) this.jy.findViewById(2114387740);
        this.az = frameLayout2;
        frameLayout2.removeAllViews();
    }

    public FrameLayout getVideoContainer() {
        return this.az;
    }

    public void j(n nVar, NativeExpressView nativeExpressView) {
        setBackgroundColor(-1);
        this.xt = nVar;
        this.ws = nativeExpressView;
        if (uf.tl(nVar) == 7) {
            this.up = "rewarded_video";
        } else {
            this.up = "fullscreen_interstitial_ad";
        }
        j();
        this.ws.addView(this, new ViewGroup.LayoutParams(-2, -2));
    }

    private void j() {
        this.m = ed.cw(this.j, this.ws.getExpectExpressWidth());
        this.ae = ed.cw(this.j, this.ws.getExpectExpressWidth());
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(this.m, this.ae);
        }
        layoutParams.width = this.m;
        layoutParams.height = this.ae;
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            ((FrameLayout.LayoutParams) layoutParams).gravity = 17;
        }
        setLayoutParams(layoutParams);
        xt();
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.BackupView
    protected void j(View view, int i, com.bytedance.sdk.openadsdk.core.tj.x xVar) {
        NativeExpressView nativeExpressView = this.ws;
        if (nativeExpressView != null) {
            nativeExpressView.j(view, i, xVar);
        }
    }
}
