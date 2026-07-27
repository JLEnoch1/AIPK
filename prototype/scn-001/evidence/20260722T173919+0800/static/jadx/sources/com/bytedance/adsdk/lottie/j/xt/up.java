package com.bytedance.adsdk.lottie.j.xt;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class up extends ae<com.bytedance.adsdk.lottie.model.xt.r> {
    private final com.bytedance.adsdk.lottie.model.xt.r r;

    public up(List<com.bytedance.adsdk.lottie.m.j<com.bytedance.adsdk.lottie.model.xt.r>> list) {
        super(list);
        com.bytedance.adsdk.lottie.model.xt.r rVar = list.get(0).j;
        int iCw = rVar != null ? rVar.cw() : 0;
        this.r = new com.bytedance.adsdk.lottie.model.xt.r(new float[iCw], new int[iCw]);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.bytedance.adsdk.lottie.j.xt.j
    /* JADX INFO: renamed from: xt, reason: merged with bridge method [inline-methods] */
    public com.bytedance.adsdk.lottie.model.xt.r j(com.bytedance.adsdk.lottie.m.j<com.bytedance.adsdk.lottie.model.xt.r> jVar, float f) {
        this.r.j(jVar.j, jVar.xt, f);
        return this.r;
    }
}
