package com.bytedance.adsdk.lottie.j.j;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;

/* JADX INFO: loaded from: classes2.dex */
public class kt extends j {
    private final com.bytedance.adsdk.lottie.j.xt.j<Integer, Integer> ae;
    private final boolean m;
    private final com.bytedance.adsdk.lottie.model.layer.cw r;
    private com.bytedance.adsdk.lottie.j.xt.j<ColorFilter, ColorFilter> tl;
    private final String up;

    public kt(com.bytedance.adsdk.lottie.tl tlVar, com.bytedance.adsdk.lottie.model.layer.cw cwVar, com.bytedance.adsdk.lottie.model.xt.w wVar) {
        super(tlVar, cwVar, wVar.ae().j(), wVar.tl().j(), wVar.g(), wVar.cw(), wVar.r(), wVar.up(), wVar.m());
        this.r = cwVar;
        this.up = wVar.j();
        this.m = wVar.oq();
        com.bytedance.adsdk.lottie.j.xt.j<Integer, Integer> jVarJ = wVar.xt().j();
        this.ae = jVarJ;
        jVarJ.j(this);
        cwVar.j(jVarJ);
    }

    @Override // com.bytedance.adsdk.lottie.j.j.j, com.bytedance.adsdk.lottie.j.j.up
    public void j(Canvas canvas, Matrix matrix, int i) {
        if (this.m) {
            return;
        }
        this.xt.setColor(((com.bytedance.adsdk.lottie.j.xt.xt) this.ae).g());
        com.bytedance.adsdk.lottie.j.xt.j<ColorFilter, ColorFilter> jVar = this.tl;
        if (jVar != null) {
            this.xt.setColorFilter(jVar.ae());
        }
        super.j(canvas, matrix, i);
    }
}
