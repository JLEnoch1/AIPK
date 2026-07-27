package com.bytedance.adsdk.lottie.model.xt;

import com.bytedance.adsdk.lottie.j.j.tj;

/* JADX INFO: loaded from: classes2.dex */
public class mi implements cw {
    private final com.bytedance.adsdk.lottie.model.j.xt cw;
    private final String j;
    private final boolean m;
    private final com.bytedance.adsdk.lottie.model.j.xt r;
    private final com.bytedance.adsdk.lottie.model.j.xt up;
    private final j xt;

    public enum j {
        SIMULTANEOUSLY,
        INDIVIDUALLY;

        public static j j(int i) {
            if (i == 1) {
                return SIMULTANEOUSLY;
            }
            if (i == 2) {
                return INDIVIDUALLY;
            }
            throw new IllegalArgumentException("Unknown trim path type ".concat(String.valueOf(i)));
        }
    }

    public mi(String str, j jVar, com.bytedance.adsdk.lottie.model.j.xt xtVar, com.bytedance.adsdk.lottie.model.j.xt xtVar2, com.bytedance.adsdk.lottie.model.j.xt xtVar3, boolean z) {
        this.j = str;
        this.xt = jVar;
        this.cw = xtVar;
        this.r = xtVar2;
        this.up = xtVar3;
        this.m = z;
    }

    public com.bytedance.adsdk.lottie.model.j.xt cw() {
        return this.cw;
    }

    public j getType() {
        return this.xt;
    }

    public String j() {
        return this.j;
    }

    public com.bytedance.adsdk.lottie.model.j.xt r() {
        return this.up;
    }

    public String toString() {
        return "Trim Path: {start: " + this.cw + ", end: " + this.r + ", offset: " + this.up + "}";
    }

    public boolean up() {
        return this.m;
    }

    public com.bytedance.adsdk.lottie.model.j.xt xt() {
        return this.r;
    }

    @Override // com.bytedance.adsdk.lottie.model.xt.cw
    public com.bytedance.adsdk.lottie.j.j.cw j(com.bytedance.adsdk.lottie.tl tlVar, com.bytedance.adsdk.lottie.m mVar, com.bytedance.adsdk.lottie.model.layer.cw cwVar) {
        return new tj(cwVar, this);
    }
}
