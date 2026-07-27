package com.bytedance.adsdk.lottie.model.xt;

import android.graphics.PointF;

/* JADX INFO: loaded from: classes2.dex */
public class oq implements cw {
    private final com.bytedance.adsdk.lottie.model.j.xt ae;
    private final com.bytedance.adsdk.lottie.model.j.xt cw;
    private final com.bytedance.adsdk.lottie.model.j.xt g;
    private final String j;
    private final com.bytedance.adsdk.lottie.model.j.xt m;
    private final boolean oq;
    private final boolean qv;
    private final com.bytedance.adsdk.lottie.model.j.jy<PointF, PointF> r;
    private final com.bytedance.adsdk.lottie.model.j.xt tl;
    private final com.bytedance.adsdk.lottie.model.j.xt up;
    private final j xt;

    public enum j {
        STAR(1),
        POLYGON(2);

        private final int cw;

        j(int i) {
            this.cw = i;
        }

        public static j j(int i) {
            for (j jVar : values()) {
                if (jVar.cw == i) {
                    return jVar;
                }
            }
            return null;
        }
    }

    public oq(String str, j jVar, com.bytedance.adsdk.lottie.model.j.xt xtVar, com.bytedance.adsdk.lottie.model.j.jy<PointF, PointF> jyVar, com.bytedance.adsdk.lottie.model.j.xt xtVar2, com.bytedance.adsdk.lottie.model.j.xt xtVar3, com.bytedance.adsdk.lottie.model.j.xt xtVar4, com.bytedance.adsdk.lottie.model.j.xt xtVar5, com.bytedance.adsdk.lottie.model.j.xt xtVar6, boolean z, boolean z2) {
        this.j = str;
        this.xt = jVar;
        this.cw = xtVar;
        this.r = jyVar;
        this.up = xtVar2;
        this.m = xtVar3;
        this.ae = xtVar4;
        this.tl = xtVar5;
        this.g = xtVar6;
        this.oq = z;
        this.qv = z2;
    }

    public com.bytedance.adsdk.lottie.model.j.xt ae() {
        return this.tl;
    }

    public com.bytedance.adsdk.lottie.model.j.jy<PointF, PointF> cw() {
        return this.r;
    }

    public boolean g() {
        return this.oq;
    }

    public j getType() {
        return this.xt;
    }

    public String j() {
        return this.j;
    }

    public com.bytedance.adsdk.lottie.model.j.xt m() {
        return this.ae;
    }

    public boolean oq() {
        return this.qv;
    }

    public com.bytedance.adsdk.lottie.model.j.xt r() {
        return this.up;
    }

    public com.bytedance.adsdk.lottie.model.j.xt tl() {
        return this.g;
    }

    public com.bytedance.adsdk.lottie.model.j.xt up() {
        return this.m;
    }

    public com.bytedance.adsdk.lottie.model.j.xt xt() {
        return this.cw;
    }

    @Override // com.bytedance.adsdk.lottie.model.xt.cw
    public com.bytedance.adsdk.lottie.j.j.cw j(com.bytedance.adsdk.lottie.tl tlVar, com.bytedance.adsdk.lottie.m mVar, com.bytedance.adsdk.lottie.model.layer.cw cwVar) {
        return new com.bytedance.adsdk.lottie.j.j.ws(tlVar, cwVar, this);
    }
}
