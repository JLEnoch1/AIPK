package com.bytedance.adsdk.lottie.model.xt;

/* JADX INFO: loaded from: classes2.dex */
public class jy implements cw {
    private final String j;
    private final com.bytedance.adsdk.lottie.model.j.jy<Float, Float> xt;

    public jy(String str, com.bytedance.adsdk.lottie.model.j.jy<Float, Float> jyVar) {
        this.j = str;
        this.xt = jyVar;
    }

    public String j() {
        return this.j;
    }

    public com.bytedance.adsdk.lottie.model.j.jy<Float, Float> xt() {
        return this.xt;
    }

    @Override // com.bytedance.adsdk.lottie.model.xt.cw
    public com.bytedance.adsdk.lottie.j.j.cw j(com.bytedance.adsdk.lottie.tl tlVar, com.bytedance.adsdk.lottie.m mVar, com.bytedance.adsdk.lottie.model.layer.cw cwVar) {
        return new com.bytedance.adsdk.lottie.j.j.i(tlVar, cwVar, this);
    }
}
