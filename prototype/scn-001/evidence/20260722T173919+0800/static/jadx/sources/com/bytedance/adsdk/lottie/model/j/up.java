package com.bytedance.adsdk.lottie.model.j;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class up implements jy<PointF, PointF> {
    private final List<com.bytedance.adsdk.lottie.m.j<PointF>> j;

    public up(List<com.bytedance.adsdk.lottie.m.j<PointF>> list) {
        this.j = list;
    }

    @Override // com.bytedance.adsdk.lottie.model.j.jy
    public List<com.bytedance.adsdk.lottie.m.j<PointF>> cw() {
        return this.j;
    }

    @Override // com.bytedance.adsdk.lottie.model.j.jy
    public com.bytedance.adsdk.lottie.j.xt.j<PointF, PointF> j() {
        return this.j.get(0).up() ? new com.bytedance.adsdk.lottie.j.xt.qv(this.j) : new com.bytedance.adsdk.lottie.j.xt.oq(this.j);
    }

    @Override // com.bytedance.adsdk.lottie.model.j.jy
    public boolean xt() {
        return this.j.size() == 1 && this.j.get(0).up();
    }
}
