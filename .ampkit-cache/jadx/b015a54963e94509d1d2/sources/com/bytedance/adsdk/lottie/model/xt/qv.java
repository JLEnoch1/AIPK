package com.bytedance.adsdk.lottie.model.xt;

import android.graphics.PointF;

/* JADX INFO: loaded from: classes2.dex */
public class qv implements cw {
    private final com.bytedance.adsdk.lottie.model.j.jy<PointF, PointF> cw;
    private final String j;
    private final com.bytedance.adsdk.lottie.model.j.xt r;
    private final boolean up;
    private final com.bytedance.adsdk.lottie.model.j.jy<PointF, PointF> xt;

    public qv(String str, com.bytedance.adsdk.lottie.model.j.jy<PointF, PointF> jyVar, com.bytedance.adsdk.lottie.model.j.jy<PointF, PointF> jyVar2, com.bytedance.adsdk.lottie.model.j.xt xtVar, boolean z) {
        this.j = str;
        this.xt = jyVar;
        this.cw = jyVar2;
        this.r = xtVar;
        this.up = z;
    }

    public com.bytedance.adsdk.lottie.model.j.jy<PointF, PointF> cw() {
        return this.cw;
    }

    public String j() {
        return this.j;
    }

    public com.bytedance.adsdk.lottie.model.j.jy<PointF, PointF> r() {
        return this.xt;
    }

    public String toString() {
        return "RectangleShape{position=" + this.xt + ", size=" + this.cw + '}';
    }

    public boolean up() {
        return this.up;
    }

    public com.bytedance.adsdk.lottie.model.j.xt xt() {
        return this.r;
    }

    @Override // com.bytedance.adsdk.lottie.model.xt.cw
    public com.bytedance.adsdk.lottie.j.j.cw j(com.bytedance.adsdk.lottie.tl tlVar, com.bytedance.adsdk.lottie.m mVar, com.bytedance.adsdk.lottie.model.layer.cw cwVar) {
        return new com.bytedance.adsdk.lottie.j.j.az(tlVar, cwVar, this);
    }
}
