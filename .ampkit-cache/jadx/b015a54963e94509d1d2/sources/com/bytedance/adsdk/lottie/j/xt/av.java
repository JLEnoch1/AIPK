package com.bytedance.adsdk.lottie.j.xt;

import android.graphics.Matrix;
import android.graphics.PointF;
import com.bytedance.adsdk.lottie.j.xt.j;

/* JADX INFO: loaded from: classes2.dex */
public class av {
    private j<?, PointF> ae;
    private final Matrix cw;
    private j<Float, Float> g;
    private final Matrix j = new Matrix();
    private j<?, Float> jy;
    private j<PointF, PointF> m;
    private j<Integer, Integer> oq;
    private r qv;
    private final Matrix r;
    private j<com.bytedance.adsdk.lottie.m.r, com.bytedance.adsdk.lottie.m.r> tl;
    private final float[] up;
    private r vl;
    private j<?, Float> ws;
    private final Matrix xt;

    public av(com.bytedance.adsdk.lottie.model.j.vl vlVar) {
        this.m = vlVar.j() == null ? null : vlVar.j().j();
        this.ae = vlVar.xt() == null ? null : vlVar.xt().j();
        this.tl = vlVar.cw() == null ? null : vlVar.cw().j();
        this.g = vlVar.r() == null ? null : vlVar.r().j();
        r rVar = vlVar.tl() == null ? null : (r) vlVar.tl().j();
        this.qv = rVar;
        if (rVar != null) {
            this.xt = new Matrix();
            this.cw = new Matrix();
            this.r = new Matrix();
            this.up = new float[9];
        } else {
            this.xt = null;
            this.cw = null;
            this.r = null;
            this.up = null;
        }
        this.vl = vlVar.g() == null ? null : (r) vlVar.g().j();
        if (vlVar.up() != null) {
            this.oq = vlVar.up().j();
        }
        if (vlVar.m() != null) {
            this.jy = vlVar.m().j();
        } else {
            this.jy = null;
        }
        if (vlVar.ae() != null) {
            this.ws = vlVar.ae().j();
        } else {
            this.ws = null;
        }
    }

    private void up() {
        for (int i = 0; i < 9; i++) {
            this.up[i] = 0.0f;
        }
    }

    public j<?, Float> cw() {
        return this.ws;
    }

    public void j(com.bytedance.adsdk.lottie.model.layer.cw cwVar) {
        cwVar.j(this.oq);
        cwVar.j(this.jy);
        cwVar.j(this.ws);
        cwVar.j(this.m);
        cwVar.j(this.ae);
        cwVar.j(this.tl);
        cwVar.j(this.g);
        cwVar.j(this.qv);
        cwVar.j(this.vl);
    }

    public Matrix r() {
        PointF pointFAe;
        PointF pointFAe2;
        this.j.reset();
        j<?, PointF> jVar = this.ae;
        if (jVar != null && (pointFAe2 = jVar.ae()) != null) {
            float f = pointFAe2.x;
            if (f != 0.0f || pointFAe2.y != 0.0f) {
                this.j.preTranslate(f, pointFAe2.y);
            }
        }
        j<Float, Float> jVar2 = this.g;
        if (jVar2 != null) {
            float fFloatValue = jVar2 instanceof i ? jVar2.ae().floatValue() : ((r) jVar2).g();
            if (fFloatValue != 0.0f) {
                this.j.preRotate(fFloatValue);
            }
        }
        if (this.qv != null) {
            float fCos = this.vl == null ? 0.0f : (float) Math.cos(Math.toRadians((-r3.g()) + 90.0f));
            float fSin = this.vl == null ? 1.0f : (float) Math.sin(Math.toRadians((-r5.g()) + 90.0f));
            float fTan = (float) Math.tan(Math.toRadians(r0.g()));
            up();
            float[] fArr = this.up;
            fArr[0] = fCos;
            fArr[1] = fSin;
            float f2 = -fSin;
            fArr[3] = f2;
            fArr[4] = fCos;
            fArr[8] = 1.0f;
            this.xt.setValues(fArr);
            up();
            float[] fArr2 = this.up;
            fArr2[0] = 1.0f;
            fArr2[3] = fTan;
            fArr2[4] = 1.0f;
            fArr2[8] = 1.0f;
            this.cw.setValues(fArr2);
            up();
            float[] fArr3 = this.up;
            fArr3[0] = fCos;
            fArr3[1] = f2;
            fArr3[3] = fSin;
            fArr3[4] = fCos;
            fArr3[8] = 1.0f;
            this.r.setValues(fArr3);
            this.cw.preConcat(this.xt);
            this.r.preConcat(this.cw);
            this.j.preConcat(this.r);
        }
        j<com.bytedance.adsdk.lottie.m.r, com.bytedance.adsdk.lottie.m.r> jVar3 = this.tl;
        if (jVar3 != null) {
            com.bytedance.adsdk.lottie.m.r rVarAe = jVar3.ae();
            if (rVarAe.j() != 1.0f || rVarAe.xt() != 1.0f) {
                this.j.preScale(rVarAe.j(), rVarAe.xt());
            }
        }
        j<PointF, PointF> jVar4 = this.m;
        if (jVar4 != null && (((pointFAe = jVar4.ae()) != null && pointFAe.x != 0.0f) || pointFAe.y != 0.0f)) {
            this.j.preTranslate(-pointFAe.x, -pointFAe.y);
        }
        return this.j;
    }

    public j<?, Float> xt() {
        return this.jy;
    }

    public Matrix xt(float f) {
        j<?, PointF> jVar = this.ae;
        PointF pointFAe = jVar == null ? null : jVar.ae();
        j<com.bytedance.adsdk.lottie.m.r, com.bytedance.adsdk.lottie.m.r> jVar2 = this.tl;
        com.bytedance.adsdk.lottie.m.r rVarAe = jVar2 == null ? null : jVar2.ae();
        this.j.reset();
        if (pointFAe != null) {
            this.j.preTranslate(pointFAe.x * f, pointFAe.y * f);
        }
        if (rVarAe != null) {
            double d = f;
            this.j.preScale((float) Math.pow(rVarAe.j(), d), (float) Math.pow(rVarAe.xt(), d));
        }
        j<Float, Float> jVar3 = this.g;
        if (jVar3 != null) {
            float fFloatValue = jVar3.ae().floatValue();
            j<PointF, PointF> jVar4 = this.m;
            PointF pointFAe2 = jVar4 != null ? jVar4.ae() : null;
            this.j.preRotate(fFloatValue * f, pointFAe2 == null ? 0.0f : pointFAe2.x, pointFAe2 != null ? pointFAe2.y : 0.0f);
        }
        return this.j;
    }

    public void j(j.InterfaceC0194j interfaceC0194j) {
        j<Integer, Integer> jVar = this.oq;
        if (jVar != null) {
            jVar.j(interfaceC0194j);
        }
        j<?, Float> jVar2 = this.jy;
        if (jVar2 != null) {
            jVar2.j(interfaceC0194j);
        }
        j<?, Float> jVar3 = this.ws;
        if (jVar3 != null) {
            jVar3.j(interfaceC0194j);
        }
        j<PointF, PointF> jVar4 = this.m;
        if (jVar4 != null) {
            jVar4.j(interfaceC0194j);
        }
        j<?, PointF> jVar5 = this.ae;
        if (jVar5 != null) {
            jVar5.j(interfaceC0194j);
        }
        j<com.bytedance.adsdk.lottie.m.r, com.bytedance.adsdk.lottie.m.r> jVar6 = this.tl;
        if (jVar6 != null) {
            jVar6.j(interfaceC0194j);
        }
        j<Float, Float> jVar7 = this.g;
        if (jVar7 != null) {
            jVar7.j(interfaceC0194j);
        }
        r rVar = this.qv;
        if (rVar != null) {
            rVar.j(interfaceC0194j);
        }
        r rVar2 = this.vl;
        if (rVar2 != null) {
            rVar2.j(interfaceC0194j);
        }
    }

    public void j(float f) {
        j<Integer, Integer> jVar = this.oq;
        if (jVar != null) {
            jVar.j(f);
        }
        j<?, Float> jVar2 = this.jy;
        if (jVar2 != null) {
            jVar2.j(f);
        }
        j<?, Float> jVar3 = this.ws;
        if (jVar3 != null) {
            jVar3.j(f);
        }
        j<PointF, PointF> jVar4 = this.m;
        if (jVar4 != null) {
            jVar4.j(f);
        }
        j<?, PointF> jVar5 = this.ae;
        if (jVar5 != null) {
            jVar5.j(f);
        }
        j<com.bytedance.adsdk.lottie.m.r, com.bytedance.adsdk.lottie.m.r> jVar6 = this.tl;
        if (jVar6 != null) {
            jVar6.j(f);
        }
        j<Float, Float> jVar7 = this.g;
        if (jVar7 != null) {
            jVar7.j(f);
        }
        r rVar = this.qv;
        if (rVar != null) {
            rVar.j(f);
        }
        r rVar2 = this.vl;
        if (rVar2 != null) {
            rVar2.j(f);
        }
    }

    public j<?, Integer> j() {
        return this.oq;
    }
}
