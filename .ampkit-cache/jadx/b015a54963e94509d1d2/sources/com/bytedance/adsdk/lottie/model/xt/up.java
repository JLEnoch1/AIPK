package com.bytedance.adsdk.lottie.model.xt;

import android.graphics.Path;

/* JADX INFO: loaded from: classes2.dex */
public class up implements cw {
    private final String ae;
    private final com.bytedance.adsdk.lottie.model.j.cw cw;
    private final com.bytedance.adsdk.lottie.model.j.xt g;
    private final ae j;
    private final com.bytedance.adsdk.lottie.model.j.m m;
    private final boolean oq;
    private final com.bytedance.adsdk.lottie.model.j.r r;
    private final com.bytedance.adsdk.lottie.model.j.xt tl;
    private final com.bytedance.adsdk.lottie.model.j.m up;
    private final Path.FillType xt;

    public up(String str, ae aeVar, Path.FillType fillType, com.bytedance.adsdk.lottie.model.j.cw cwVar, com.bytedance.adsdk.lottie.model.j.r rVar, com.bytedance.adsdk.lottie.model.j.m mVar, com.bytedance.adsdk.lottie.model.j.m mVar2, com.bytedance.adsdk.lottie.model.j.xt xtVar, com.bytedance.adsdk.lottie.model.j.xt xtVar2, boolean z) {
        this.j = aeVar;
        this.xt = fillType;
        this.cw = cwVar;
        this.r = rVar;
        this.up = mVar;
        this.m = mVar2;
        this.ae = str;
        this.tl = xtVar;
        this.g = xtVar2;
        this.oq = z;
    }

    public com.bytedance.adsdk.lottie.model.j.m ae() {
        return this.m;
    }

    public Path.FillType cw() {
        return this.xt;
    }

    public String j() {
        return this.ae;
    }

    public com.bytedance.adsdk.lottie.model.j.m m() {
        return this.up;
    }

    public com.bytedance.adsdk.lottie.model.j.cw r() {
        return this.cw;
    }

    public boolean tl() {
        return this.oq;
    }

    public com.bytedance.adsdk.lottie.model.j.r up() {
        return this.r;
    }

    public ae xt() {
        return this.j;
    }

    @Override // com.bytedance.adsdk.lottie.model.xt.cw
    public com.bytedance.adsdk.lottie.j.j.cw j(com.bytedance.adsdk.lottie.tl tlVar, com.bytedance.adsdk.lottie.m mVar, com.bytedance.adsdk.lottie.model.layer.cw cwVar) {
        return new com.bytedance.adsdk.lottie.j.j.tl(tlVar, mVar, cwVar, this);
    }
}
