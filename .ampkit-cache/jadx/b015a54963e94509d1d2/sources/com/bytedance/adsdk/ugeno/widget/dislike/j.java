package com.bytedance.adsdk.ugeno.widget.dislike;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.m.tl;
import com.bytedance.adsdk.ugeno.xt.cw;

/* JADX INFO: loaded from: classes2.dex */
public class j extends cw<DislikeView> {
    private int j;
    private int ll;
    private int oy;

    public j(Context context) {
        super(context);
        this.j = 0;
        this.oy = 0;
    }

    @Override // com.bytedance.adsdk.ugeno.xt.cw
    /* JADX INFO: renamed from: ae, reason: merged with bridge method [inline-methods] */
    public DislikeView j() {
        DislikeView dislikeView = new DislikeView(this.xt);
        dislikeView.j(this);
        return dislikeView;
    }

    @Override // com.bytedance.adsdk.ugeno.xt.cw
    public void xt() {
        super.xt();
        ((DislikeView) this.up).setRadius(this.ol);
        ((DislikeView) this.up).setStrokeWidth((int) this.sm);
        ((DislikeView) this.up).setDislikeColor(this.j);
        ((DislikeView) this.up).setStrokeColor(this.xq);
        ((DislikeView) this.up).setDislikeWidth(this.ll);
        ((DislikeView) this.up).setBgColor(this.oy);
    }

    @Override // com.bytedance.adsdk.ugeno.xt.cw
    public void j(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
        }
        super.j(str, str2);
        str.hashCode();
        switch (str) {
            case "dislikeColor":
                this.j = com.bytedance.adsdk.ugeno.m.j.j(str2);
                break;
            case "dislikeWidth":
                this.ll = (int) tl.j(this.xt, Integer.parseInt(str2));
                break;
            case "dislikeFillColor":
                this.oy = com.bytedance.adsdk.ugeno.m.j.j(str2);
                break;
        }
    }
}
