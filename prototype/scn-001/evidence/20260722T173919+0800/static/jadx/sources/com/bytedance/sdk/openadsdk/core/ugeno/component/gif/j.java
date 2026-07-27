package com.bytedance.sdk.openadsdk.core.ugeno.component.gif;

import android.content.Context;
import android.text.TextUtils;
import android.widget.ImageView;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.bytedance.adsdk.ugeno.r;
import com.bytedance.adsdk.ugeno.xt.cw;

/* JADX INFO: loaded from: classes3.dex */
public class j extends cw<UgenGif> {
    protected String j;
    protected ImageView.ScaleType ll;

    public j(Context context) {
        super(context);
        this.ll = ImageView.ScaleType.FIT_CENTER;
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
            case "fitXY":
                return ImageView.ScaleType.FIT_XY;
            case "fitCenter":
                return ImageView.ScaleType.FIT_CENTER;
            case "centerCrop":
                return ImageView.ScaleType.CENTER_CROP;
            default:
                return scaleType;
        }
    }

    private void tl() {
        if (TextUtils.isEmpty(this.j)) {
            return;
        }
        if (!this.j.startsWith("local://")) {
            r.j().xt().j(this.g, this.j, (ImageView) this.up, null);
        } else {
            ((UgenGif) this.up).j(com.bytedance.adsdk.ugeno.m.r.xt(this.xt, this.j.replace("local://", "")), false);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.xt.cw
    /* JADX INFO: renamed from: ae, reason: merged with bridge method [inline-methods] */
    public UgenGif j() {
        UgenGif ugenGif = new UgenGif(this.xt);
        this.up = ugenGif;
        ugenGif.j(this);
        return (UgenGif) this.up;
    }

    @Override // com.bytedance.adsdk.ugeno.xt.cw, com.bytedance.adsdk.ugeno.cw
    public void up() {
        super.up();
    }

    @Override // com.bytedance.adsdk.ugeno.xt.cw
    public void xt() {
        super.xt();
        tl();
        ((UgenGif) this.up).setScaleType(this.ll);
    }

    @Override // com.bytedance.adsdk.ugeno.xt.cw
    public void j(String str, String str2) {
        super.j(str, str2);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        str.hashCode();
        if (str.equals("scaleType")) {
            this.ll = qv(str2);
        } else if (str.equals(MapBundleKey.MapObjKey.OBJ_SRC)) {
            this.j = str2;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.xt.cw, com.bytedance.adsdk.ugeno.cw
    public void j(boolean z) {
        super.j(z);
        if (z) {
            xt();
        }
    }
}
