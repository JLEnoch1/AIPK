package com.bytedance.adsdk.lottie.j.xt;

import android.graphics.Path;
import android.graphics.PointF;

/* JADX INFO: loaded from: classes2.dex */
public class g extends com.bytedance.adsdk.lottie.m.j<PointF> {
    private Path oq;
    private final com.bytedance.adsdk.lottie.m.j<PointF> qv;

    public g(com.bytedance.adsdk.lottie.m mVar, com.bytedance.adsdk.lottie.m.j<PointF> jVar) {
        super(mVar, jVar.j, jVar.xt, jVar.cw, jVar.r, jVar.up, jVar.m, jVar.ae);
        this.qv = jVar;
        j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void j() {
        T t;
        T t2;
        T t3 = this.xt;
        boolean z = (t3 == 0 || (t2 = this.j) == 0 || !((PointF) t2).equals(((PointF) t3).x, ((PointF) t3).y)) ? false : true;
        T t4 = this.j;
        if (t4 == 0 || (t = this.xt) == 0 || z) {
            return;
        }
        com.bytedance.adsdk.lottie.m.j<PointF> jVar = this.qv;
        this.oq = com.bytedance.adsdk.lottie.up.g.j((PointF) t4, (PointF) t, jVar.tl, jVar.g);
    }

    Path xt() {
        return this.oq;
    }
}
