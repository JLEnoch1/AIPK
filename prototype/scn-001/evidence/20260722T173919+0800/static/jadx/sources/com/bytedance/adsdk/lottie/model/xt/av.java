package com.bytedance.adsdk.lottie.model.xt;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class av implements cw {
    private final boolean cw;
    private final String j;
    private final List<cw> xt;

    public av(String str, List<cw> list, boolean z) {
        this.j = str;
        this.xt = list;
        this.cw = z;
    }

    public boolean cw() {
        return this.cw;
    }

    public String j() {
        return this.j;
    }

    public String toString() {
        return "ShapeGroup{name='" + this.j + "' Shapes: " + Arrays.toString(this.xt.toArray()) + '}';
    }

    public List<cw> xt() {
        return this.xt;
    }

    @Override // com.bytedance.adsdk.lottie.model.xt.cw
    public com.bytedance.adsdk.lottie.j.j.cw j(com.bytedance.adsdk.lottie.tl tlVar, com.bytedance.adsdk.lottie.m mVar, com.bytedance.adsdk.lottie.model.layer.cw cwVar) {
        return new com.bytedance.adsdk.lottie.j.j.r(tlVar, cwVar, this, mVar);
    }
}
