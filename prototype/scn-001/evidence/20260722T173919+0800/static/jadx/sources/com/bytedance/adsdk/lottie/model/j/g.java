package com.bytedance.adsdk.lottie.model.j;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class g implements jy<PointF, PointF> {
    private final xt j;
    private final xt xt;

    public g(xt xtVar, xt xtVar2) {
        this.j = xtVar;
        this.xt = xtVar2;
    }

    @Override // com.bytedance.adsdk.lottie.model.j.jy
    public List<com.bytedance.adsdk.lottie.m.j<PointF>> cw() {
        throw new UnsupportedOperationException("Cannot call getKeyframes on AnimatableSplitDimensionPathValue.");
    }

    @Override // com.bytedance.adsdk.lottie.model.j.jy
    public com.bytedance.adsdk.lottie.j.xt.j<PointF, PointF> j() {
        return new com.bytedance.adsdk.lottie.j.xt.ws(this.j.j(), this.xt.j());
    }

    @Override // com.bytedance.adsdk.lottie.model.j.jy
    public boolean xt() {
        return this.j.xt() && this.xt.xt();
    }
}
