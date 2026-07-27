package com.bytedance.adsdk.lottie.j.j;

import com.bytedance.adsdk.lottie.j.xt.j;
import com.bytedance.adsdk.lottie.model.xt.mi;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class tj implements cw, j.InterfaceC0194j {
    private final com.bytedance.adsdk.lottie.j.xt.j<?, Float> ae;
    private final List<j.InterfaceC0194j> cw = new ArrayList();
    private final String j;
    private final com.bytedance.adsdk.lottie.j.xt.j<?, Float> m;
    private final mi.j r;
    private final com.bytedance.adsdk.lottie.j.xt.j<?, Float> up;
    private final boolean xt;

    public tj(com.bytedance.adsdk.lottie.model.layer.cw cwVar, com.bytedance.adsdk.lottie.model.xt.mi miVar) {
        this.j = miVar.j();
        this.xt = miVar.up();
        this.r = miVar.getType();
        com.bytedance.adsdk.lottie.j.xt.j<Float, Float> jVarJ = miVar.cw().j();
        this.up = jVarJ;
        com.bytedance.adsdk.lottie.j.xt.j<Float, Float> jVarJ2 = miVar.xt().j();
        this.m = jVarJ2;
        com.bytedance.adsdk.lottie.j.xt.j<Float, Float> jVarJ3 = miVar.r().j();
        this.ae = jVarJ3;
        cwVar.j(jVarJ);
        cwVar.j(jVarJ2);
        cwVar.j(jVarJ3);
        jVarJ.j(this);
        jVarJ2.j(this);
        jVarJ3.j(this);
    }

    public com.bytedance.adsdk.lottie.j.xt.j<?, Float> cw() {
        return this.m;
    }

    mi.j getType() {
        return this.r;
    }

    @Override // com.bytedance.adsdk.lottie.j.xt.j.InterfaceC0194j
    public void j() {
        for (int i = 0; i < this.cw.size(); i++) {
            this.cw.get(i).j();
        }
    }

    @Override // com.bytedance.adsdk.lottie.j.j.cw
    public void j(List<cw> list, List<cw> list2) {
    }

    public com.bytedance.adsdk.lottie.j.xt.j<?, Float> r() {
        return this.ae;
    }

    public boolean up() {
        return this.xt;
    }

    public com.bytedance.adsdk.lottie.j.xt.j<?, Float> xt() {
        return this.up;
    }

    void j(j.InterfaceC0194j interfaceC0194j) {
        this.cw.add(interfaceC0194j);
    }
}
