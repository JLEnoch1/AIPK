package com.bytedance.adsdk.lottie.model.xt;

/* JADX INFO: loaded from: classes2.dex */
public class i implements cw {
    private final com.bytedance.adsdk.lottie.model.j.tl cw;
    private final String j;
    private final boolean r;
    private final int xt;

    public i(String str, int i, com.bytedance.adsdk.lottie.model.j.tl tlVar, boolean z) {
        this.j = str;
        this.xt = i;
        this.cw = tlVar;
        this.r = z;
    }

    public boolean cw() {
        return this.r;
    }

    public String j() {
        return this.j;
    }

    public String toString() {
        return "ShapePath{name=" + this.j + ", index=" + this.xt + '}';
    }

    public com.bytedance.adsdk.lottie.model.j.tl xt() {
        return this.cw;
    }

    @Override // com.bytedance.adsdk.lottie.model.xt.cw
    public com.bytedance.adsdk.lottie.j.j.cw j(com.bytedance.adsdk.lottie.tl tlVar, com.bytedance.adsdk.lottie.m mVar, com.bytedance.adsdk.lottie.model.layer.cw cwVar) {
        return new com.bytedance.adsdk.lottie.j.j.w(tlVar, cwVar, this);
    }
}
