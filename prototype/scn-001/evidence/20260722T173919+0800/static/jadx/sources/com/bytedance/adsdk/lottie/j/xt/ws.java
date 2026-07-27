package com.bytedance.adsdk.lottie.j.xt;

import android.graphics.PointF;
import java.util.Collections;

/* JADX INFO: loaded from: classes2.dex */
public class ws extends j<PointF, PointF> {
    private final PointF ae;
    private final j<Float, Float> g;
    private final PointF m;
    protected com.bytedance.adsdk.lottie.m.cw<Float> r;
    private final j<Float, Float> tl;
    protected com.bytedance.adsdk.lottie.m.cw<Float> up;

    public ws(j<Float, Float> jVar, j<Float, Float> jVar2) {
        super(Collections.emptyList());
        this.m = new PointF();
        this.ae = new PointF();
        this.tl = jVar;
        this.g = jVar2;
        j(tl());
    }

    @Override // com.bytedance.adsdk.lottie.j.xt.j
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public PointF ae() {
        return j(null, 0.0f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.bytedance.adsdk.lottie.j.xt.j
    /* JADX INFO: renamed from: xt, reason: merged with bridge method [inline-methods] */
    public PointF j(com.bytedance.adsdk.lottie.m.j<PointF> jVar, float f) {
        Float fJ;
        com.bytedance.adsdk.lottie.m.j<Float> jVarCw;
        com.bytedance.adsdk.lottie.m.j<Float> jVarCw2;
        Float fJ2 = null;
        if (this.r == null || (jVarCw2 = this.tl.cw()) == null) {
            fJ = null;
        } else {
            float fUp = this.tl.up();
            Float f2 = jVarCw2.ae;
            com.bytedance.adsdk.lottie.m.cw<Float> cwVar = this.r;
            float f3 = jVarCw2.m;
            fJ = cwVar.j(f3, f2 == null ? f3 : f2.floatValue(), jVarCw2.j, jVarCw2.xt, f, f, fUp);
        }
        if (this.up != null && (jVarCw = this.g.cw()) != null) {
            float fUp2 = this.g.up();
            Float f4 = jVarCw.ae;
            com.bytedance.adsdk.lottie.m.cw<Float> cwVar2 = this.up;
            float f5 = jVarCw.m;
            fJ2 = cwVar2.j(f5, f4 == null ? f5 : f4.floatValue(), jVarCw.j, jVarCw.xt, f, f, fUp2);
        }
        if (fJ == null) {
            this.ae.set(this.m.x, 0.0f);
        } else {
            this.ae.set(fJ.floatValue(), 0.0f);
        }
        if (fJ2 == null) {
            PointF pointF = this.ae;
            pointF.set(pointF.x, this.m.y);
        } else {
            PointF pointF2 = this.ae;
            pointF2.set(pointF2.x, fJ2.floatValue());
        }
        return this.ae;
    }

    @Override // com.bytedance.adsdk.lottie.j.xt.j
    public void j(float f) {
        this.tl.j(f);
        this.g.j(f);
        this.m.set(this.tl.ae().floatValue(), this.g.ae().floatValue());
        for (int i = 0; i < this.j.size(); i++) {
            this.j.get(i).j();
        }
    }
}
