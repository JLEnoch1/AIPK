package com.bytedance.adsdk.lottie.j.j;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.LongSparseArray;

/* JADX INFO: loaded from: classes2.dex */
public class g extends j {
    private final LongSparseArray<RadialGradient> ae;
    private final com.bytedance.adsdk.lottie.model.xt.ae g;
    private final com.bytedance.adsdk.lottie.j.xt.j<PointF, PointF> jy;
    private final LongSparseArray<LinearGradient> m;
    private final int oq;
    private final com.bytedance.adsdk.lottie.j.xt.j<com.bytedance.adsdk.lottie.model.xt.r, com.bytedance.adsdk.lottie.model.xt.r> qv;
    private final String r;
    private final RectF tl;
    private final boolean up;
    private final com.bytedance.adsdk.lottie.j.xt.j<PointF, PointF> vl;
    private com.bytedance.adsdk.lottie.j.xt.i ws;

    public g(com.bytedance.adsdk.lottie.tl tlVar, com.bytedance.adsdk.lottie.model.layer.cw cwVar, com.bytedance.adsdk.lottie.model.xt.m mVar) {
        super(tlVar, cwVar, mVar.tl().j(), mVar.g().j(), mVar.vl(), mVar.r(), mVar.ae(), mVar.oq(), mVar.qv());
        this.m = new LongSparseArray<>();
        this.ae = new LongSparseArray<>();
        this.tl = new RectF();
        this.r = mVar.j();
        this.g = mVar.xt();
        this.up = mVar.jy();
        this.oq = (int) (tlVar.a().up() / 32.0f);
        com.bytedance.adsdk.lottie.j.xt.j<com.bytedance.adsdk.lottie.model.xt.r, com.bytedance.adsdk.lottie.model.xt.r> jVarJ = mVar.cw().j();
        this.qv = jVarJ;
        jVarJ.j(this);
        cwVar.j(jVarJ);
        com.bytedance.adsdk.lottie.j.xt.j<PointF, PointF> jVarJ2 = mVar.up().j();
        this.vl = jVarJ2;
        jVarJ2.j(this);
        cwVar.j(jVarJ2);
        com.bytedance.adsdk.lottie.j.xt.j<PointF, PointF> jVarJ3 = mVar.m().j();
        this.jy = jVarJ3;
        jVarJ3.j(this);
        cwVar.j(jVarJ3);
    }

    private RadialGradient cw() {
        long jR = r();
        RadialGradient radialGradient = this.ae.get(jR);
        if (radialGradient != null) {
            return radialGradient;
        }
        PointF pointFAe = this.vl.ae();
        PointF pointFAe2 = this.jy.ae();
        com.bytedance.adsdk.lottie.model.xt.r rVarAe = this.qv.ae();
        int[] iArrJ = j(rVarAe.xt());
        float[] fArrJ = rVarAe.j();
        RadialGradient radialGradient2 = new RadialGradient(pointFAe.x, pointFAe.y, (float) Math.hypot(pointFAe2.x - r7, pointFAe2.y - r8), iArrJ, fArrJ, Shader.TileMode.CLAMP);
        this.ae.put(jR, radialGradient2);
        return radialGradient2;
    }

    private int r() {
        int iRound = Math.round(this.vl.tl() * this.oq);
        int iRound2 = Math.round(this.jy.tl() * this.oq);
        int iRound3 = Math.round(this.qv.tl() * this.oq);
        int i = iRound != 0 ? iRound * 527 : 17;
        if (iRound2 != 0) {
            i = i * 31 * iRound2;
        }
        return iRound3 != 0 ? i * 31 * iRound3 : i;
    }

    private LinearGradient xt() {
        long jR = r();
        LinearGradient linearGradient = this.m.get(jR);
        if (linearGradient != null) {
            return linearGradient;
        }
        PointF pointFAe = this.vl.ae();
        PointF pointFAe2 = this.jy.ae();
        com.bytedance.adsdk.lottie.model.xt.r rVarAe = this.qv.ae();
        LinearGradient linearGradient2 = new LinearGradient(pointFAe.x, pointFAe.y, pointFAe2.x, pointFAe2.y, j(rVarAe.xt()), rVarAe.j(), Shader.TileMode.CLAMP);
        this.m.put(jR, linearGradient2);
        return linearGradient2;
    }

    @Override // com.bytedance.adsdk.lottie.j.j.j, com.bytedance.adsdk.lottie.j.j.up
    public void j(Canvas canvas, Matrix matrix, int i) {
        if (this.up) {
            return;
        }
        j(this.tl, matrix, false);
        Shader shaderXt = this.g == com.bytedance.adsdk.lottie.model.xt.ae.LINEAR ? xt() : cw();
        shaderXt.setLocalMatrix(matrix);
        this.xt.setShader(shaderXt);
        super.j(canvas, matrix, i);
    }

    private int[] j(int[] iArr) {
        com.bytedance.adsdk.lottie.j.xt.i iVar = this.ws;
        if (iVar != null) {
            Integer[] numArr = (Integer[]) iVar.ae();
            int i = 0;
            if (iArr.length == numArr.length) {
                while (i < iArr.length) {
                    iArr[i] = numArr[i].intValue();
                    i++;
                }
            } else {
                iArr = new int[numArr.length];
                while (i < numArr.length) {
                    iArr[i] = numArr[i].intValue();
                    i++;
                }
            }
        }
        return iArr;
    }
}
