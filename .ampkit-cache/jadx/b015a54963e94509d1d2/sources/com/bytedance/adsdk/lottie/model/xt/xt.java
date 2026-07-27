package com.bytedance.adsdk.lottie.model.xt;

import android.graphics.PointF;

/* JADX INFO: loaded from: classes2.dex */
public class xt implements cw {
    private final com.bytedance.adsdk.lottie.model.j.m cw;
    private final String j;
    private final boolean r;
    private final boolean up;
    private final com.bytedance.adsdk.lottie.model.j.jy<PointF, PointF> xt;

    public xt(String str, com.bytedance.adsdk.lottie.model.j.jy<PointF, PointF> jyVar, com.bytedance.adsdk.lottie.model.j.m mVar, boolean z, boolean z2) {
        this.j = str;
        this.xt = jyVar;
        this.cw = mVar;
        this.r = z;
        this.up = z2;
    }

    public com.bytedance.adsdk.lottie.model.j.m cw() {
        return this.cw;
    }

    @Override // com.bytedance.adsdk.lottie.model.xt.cw
    public com.bytedance.adsdk.lottie.j.j.cw j(com.bytedance.adsdk.lottie.tl tlVar, com.bytedance.adsdk.lottie.m mVar, com.bytedance.adsdk.lottie.model.layer.cw cwVar) {
        return new com.bytedance.adsdk.lottie.j.j.m(tlVar, cwVar, this);
    }

    public boolean r() {
        return this.r;
    }

    public boolean up() {
        return this.up;
    }

    public com.bytedance.adsdk.lottie.model.j.jy<PointF, PointF> xt() {
        return this.xt;
    }

    public String j() {
        return this.j;
    }
}
