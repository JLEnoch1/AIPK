package com.bytedance.adsdk.xt.xt.xt.j;

/* JADX INFO: loaded from: classes2.dex */
public abstract class i implements com.bytedance.adsdk.xt.xt.xt.j {
    protected com.bytedance.adsdk.xt.xt.r.cw cw;
    protected com.bytedance.adsdk.xt.xt.xt.j j;
    protected com.bytedance.adsdk.xt.xt.xt.j xt;

    protected i(com.bytedance.adsdk.xt.xt.r.cw cwVar) {
        this.cw = cwVar;
    }

    public void j(com.bytedance.adsdk.xt.xt.xt.j jVar) {
        this.j = jVar;
    }

    public String toString() {
        return xt();
    }

    public void xt(com.bytedance.adsdk.xt.xt.xt.j jVar) {
        this.xt = jVar;
    }

    @Override // com.bytedance.adsdk.xt.xt.xt.j
    public com.bytedance.adsdk.xt.xt.r.up j() {
        return com.bytedance.adsdk.xt.xt.r.m.OPERATOR_RESULT;
    }

    @Override // com.bytedance.adsdk.xt.xt.xt.j
    public String xt() {
        return this.j.xt() + this.cw.j() + this.xt.xt();
    }
}
