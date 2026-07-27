package com.bytedance.adsdk.lottie.model.xt;

import android.graphics.Path;

/* JADX INFO: loaded from: classes2.dex */
public class az implements cw {
    private final String cw;
    private final boolean j;
    private final boolean m;
    private final com.bytedance.adsdk.lottie.model.j.j r;
    private final com.bytedance.adsdk.lottie.model.j.r up;
    private final Path.FillType xt;

    public az(String str, boolean z, Path.FillType fillType, com.bytedance.adsdk.lottie.model.j.j jVar, com.bytedance.adsdk.lottie.model.j.r rVar, boolean z2) {
        this.cw = str;
        this.j = z;
        this.xt = fillType;
        this.r = jVar;
        this.up = rVar;
        this.m = z2;
    }

    public com.bytedance.adsdk.lottie.model.j.r cw() {
        return this.up;
    }

    public String j() {
        return this.cw;
    }

    public Path.FillType r() {
        return this.xt;
    }

    public String toString() {
        return "ShapeFill{color=, fillEnabled=" + this.j + '}';
    }

    public boolean up() {
        return this.m;
    }

    public com.bytedance.adsdk.lottie.model.j.j xt() {
        return this.r;
    }

    @Override // com.bytedance.adsdk.lottie.model.xt.cw
    public com.bytedance.adsdk.lottie.j.j.cw j(com.bytedance.adsdk.lottie.tl tlVar, com.bytedance.adsdk.lottie.m mVar, com.bytedance.adsdk.lottie.model.layer.cw cwVar) {
        return new com.bytedance.adsdk.lottie.j.j.ae(tlVar, cwVar, this);
    }
}
