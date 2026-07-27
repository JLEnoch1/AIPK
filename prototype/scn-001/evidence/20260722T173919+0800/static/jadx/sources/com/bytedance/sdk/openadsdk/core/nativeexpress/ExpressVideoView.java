package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.rn.ed;
import com.bytedance.sdk.openadsdk.core.tj.ln;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView;

/* JADX INFO: loaded from: classes3.dex */
public class ExpressVideoView extends NativeVideoTsView implements View.OnClickListener {
    private boolean f;
    protected int j;
    private boolean tj;
    private boolean v;
    public ImageView xt;

    public ExpressVideoView(Context context, n nVar, String str, boolean z) {
        super(context, nVar, false, false, str, false, false);
        this.tj = false;
        if ("draw_ad".equals(str)) {
            this.tj = true;
        }
        this.f = z;
        setOnClickListener(this);
        setNeedNativeVideoPlayBtnVisible(false);
    }

    private void tj() {
        qv();
        RelativeLayout relativeLayout = this.oq;
        if (relativeLayout != null) {
            if (relativeLayout.getVisibility() == 0) {
                return;
            }
            com.bytedance.sdk.openadsdk.g.xt.j(ln.xt(this.r)).j(this.qv);
            j(this.qv, ln.xt(this.r));
        }
        tl();
    }

    private void tl() {
        ed.j((View) this.oq, 0);
        ed.j((View) this.qv, 0);
        ed.j((View) this.jy, 8);
    }

    public boolean A_() {
        com.bykv.vk.openvk.component.video.api.r.cw cwVar = this.up;
        return (cwVar == null || cwVar.i() == null || !this.up.i().jy()) ? false : true;
    }

    public void cw() {
        ImageView imageView = this.jy;
        if (imageView != null) {
            ed.j((View) imageView, 8);
        }
    }

    public com.bykv.vk.openvk.component.video.api.r.cw getVideoController() {
        return this.up;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView
    protected com.bykv.vk.openvk.component.video.api.r.cw j(Context context, ViewGroup viewGroup, n nVar, String str, boolean z, boolean z2, boolean z3) {
        return this.f ? new com.bytedance.sdk.openadsdk.core.video.nativevideo.cw(context, viewGroup, nVar, str, z, z2, z3) : super.j(context, viewGroup, nVar, str, z, z2, z3);
    }

    public void m() {
        ImageView imageView = this.vl;
        if (imageView != null) {
            ed.j((View) imageView, 8);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ImageView imageView = this.vl;
        if (imageView != null && imageView.getVisibility() == 0) {
            ed.up(this.oq);
        }
        xt(this.j);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView, android.view.View
    public void onWindowFocusChanged(boolean z) {
        ImageView imageView = this.vl;
        if (imageView == null || imageView.getVisibility() != 0) {
            super.onWindowFocusChanged(z);
        } else {
            tj();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView, android.view.View
    protected void onWindowVisibilityChanged(int i) {
        ImageView imageView = this.vl;
        if (imageView == null || imageView.getVisibility() != 0) {
            super.onWindowVisibilityChanged(i);
        } else {
            tj();
        }
    }

    public void setCanInterruptVideoPlay(boolean z) {
        this.tj = z;
    }

    protected void setPauseIcon(boolean z) {
        if (this.xt == null) {
            this.xt = new ImageView(getContext());
            if (com.bytedance.sdk.openadsdk.core.oq.i().rh() != null) {
                this.xt.setImageBitmap(com.bytedance.sdk.openadsdk.core.oq.i().rh());
            } else {
                com.bytedance.sdk.component.utils.kt.j(com.bytedance.sdk.openadsdk.core.v.getContext(), "tt_new_play_video", this.xt);
            }
            this.xt.setScaleType(ImageView.ScaleType.FIT_XY);
            int iCw = ed.cw(getContext(), this.av);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iCw, iCw);
            layoutParams.gravity = 17;
            this.m.addView(this.xt, layoutParams);
        }
        if (z) {
            this.xt.setVisibility(0);
        } else {
            this.xt.setVisibility(8);
        }
    }

    public void setShouldCheckNetChange(boolean z) {
        com.bykv.vk.openvk.component.video.api.r.cw cwVar = this.up;
        if (cwVar != null) {
            cwVar.up(z);
        }
    }

    public void setShowAdInteractionView(boolean z) {
        com.bykv.vk.openvk.component.video.api.r.xt xtVarW;
        com.bykv.vk.openvk.component.video.api.r.cw cwVar = this.up;
        if (cwVar == null || (xtVarW = cwVar.w()) == null) {
            return;
        }
        xtVarW.j(z);
    }

    public void setVideoPlayStatus(int i) {
        this.j = i;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView
    protected void xt() {
        if (this.tj) {
            super.xt(this.j);
        }
    }

    public void y_() {
        ImageView imageView = this.jy;
        if (imageView != null) {
            ed.j((View) imageView, 0);
        }
    }

    protected void z_() {
        qv();
        ed.j((View) this.oq, 0);
    }

    public void xt(boolean z) {
        this.v = z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView
    protected void j(boolean z) {
        if (this.v) {
            super.j(z);
        }
    }
}
