package com.bytedance.adsdk.lottie.model.xt;

/* JADX INFO: loaded from: classes2.dex */
public class tl {
    private final com.bytedance.adsdk.lottie.model.j.r cw;
    private final j j;
    private final boolean r;
    private final com.bytedance.adsdk.lottie.model.j.tl xt;

    public enum j {
        MASK_MODE_ADD,
        MASK_MODE_SUBTRACT,
        MASK_MODE_INTERSECT,
        MASK_MODE_NONE
    }

    public tl(j jVar, com.bytedance.adsdk.lottie.model.j.tl tlVar, com.bytedance.adsdk.lottie.model.j.r rVar, boolean z) {
        this.j = jVar;
        this.xt = tlVar;
        this.cw = rVar;
        this.r = z;
    }

    public com.bytedance.adsdk.lottie.model.j.r cw() {
        return this.cw;
    }

    public j j() {
        return this.j;
    }

    public boolean r() {
        return this.r;
    }

    public com.bytedance.adsdk.lottie.model.j.tl xt() {
        return this.xt;
    }
}
