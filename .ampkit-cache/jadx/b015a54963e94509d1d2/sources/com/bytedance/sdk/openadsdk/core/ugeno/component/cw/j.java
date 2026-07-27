package com.bytedance.sdk.openadsdk.core.ugeno.component.cw;

import android.content.Context;
import android.text.TextUtils;
import android.widget.ImageView;
import com.bytedance.adsdk.ugeno.xt.cw;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.upie.image.lottie.UpieImageView;

/* JADX INFO: loaded from: classes3.dex */
public class j extends cw<UpieImageView> {
    protected ImageView.ScaleType j;
    protected boolean ll;

    public j(Context context) {
        super(context);
        this.j = ImageView.ScaleType.FIT_XY;
    }

    private ImageView.ScaleType qv(String str) {
        ImageView.ScaleType scaleType;
        scaleType = ImageView.ScaleType.FIT_XY;
        str.hashCode();
        switch (str) {
            case "center":
                return ImageView.ScaleType.CENTER;
            case "fitEnd":
                return ImageView.ScaleType.FIT_END;
            case "fitStart":
                return ImageView.ScaleType.FIT_START;
            case "centerInside":
                return ImageView.ScaleType.CENTER_INSIDE;
            case "fit":
            case "fitCenter":
                return ImageView.ScaleType.FIT_CENTER;
            case "crop":
            case "centerCrop":
                return ImageView.ScaleType.CENTER_CROP;
            case "fill":
            case "fitXY":
                return ImageView.ScaleType.FIT_XY;
            default:
                return scaleType;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.xt.cw
    /* JADX INFO: renamed from: ae, reason: merged with bridge method [inline-methods] */
    public UpieImageView j() {
        return new UpieImageView(this.xt, null, null);
    }

    @Override // com.bytedance.adsdk.ugeno.xt.cw
    public void xt() {
        super.xt();
        n nVarJ = com.bytedance.sdk.openadsdk.core.j.j(this.r);
        if (nVarJ != null) {
            ((UpieImageView) this.up).j(com.bytedance.sdk.openadsdk.up.j.j(nVarJ, this.r), com.bytedance.sdk.openadsdk.up.j.oq(nVarJ));
            ((UpieImageView) this.up).setScaleType(this.j);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.xt.cw
    public void j(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        super.j(str, str2);
        str.hashCode();
        switch (str) {
            case "scaleMode":
            case "scaleType":
                this.j = qv(str2);
                break;
            case "isBgGaussianBlur":
                this.ll = com.bytedance.adsdk.ugeno.m.cw.j(str2, false);
                break;
        }
    }
}
