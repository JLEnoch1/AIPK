package com.bytedance.adsdk.lottie.j.xt;

/* JADX INFO: loaded from: classes2.dex */
public class i<K, A> extends j<K, A> {
    private final A r;

    @Override // com.bytedance.adsdk.lottie.j.xt.j
    public A ae() {
        com.bytedance.adsdk.lottie.m.cw<A> cwVar = this.cw;
        A a2 = this.r;
        return cwVar.j(0.0f, 0.0f, a2, a2, tl(), tl(), tl());
    }

    @Override // com.bytedance.adsdk.lottie.j.xt.j
    public void j(float f) {
        this.xt = f;
    }

    @Override // com.bytedance.adsdk.lottie.j.xt.j
    float m() {
        return 1.0f;
    }

    @Override // com.bytedance.adsdk.lottie.j.xt.j
    public void xt() {
        if (this.cw != null) {
            super.xt();
        }
    }

    @Override // com.bytedance.adsdk.lottie.j.xt.j
    A j(com.bytedance.adsdk.lottie.m.j<K> jVar, float f) {
        return ae();
    }
}
