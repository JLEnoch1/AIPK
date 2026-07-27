package com.bytedance.adsdk.lottie.j.j;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.LongSparseArray;
import com.bytedance.adsdk.lottie.j.xt.j;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class tl implements qv, up, j.InterfaceC0194j {
    private final Path ae;
    private com.bytedance.adsdk.lottie.j.xt.j<ColorFilter, ColorFilter> av;
    private final com.bytedance.adsdk.lottie.j.xt.j<PointF, PointF> az;
    private final boolean cw;
    private final RectF g;
    private com.bytedance.adsdk.lottie.j.xt.i i;
    float j;
    private final com.bytedance.adsdk.lottie.j.xt.j<Integer, Integer> jy;
    private com.bytedance.adsdk.lottie.j.xt.j<Float, Float> kt;
    private final int mi;
    private final List<jy> oq;
    private final com.bytedance.adsdk.lottie.model.xt.ae qv;
    private final com.bytedance.adsdk.lottie.model.layer.cw r;
    private com.bytedance.adsdk.lottie.j.xt.cw tj;
    private final Paint tl;
    private final com.bytedance.adsdk.lottie.j.xt.j<com.bytedance.adsdk.lottie.model.xt.r, com.bytedance.adsdk.lottie.model.xt.r> vl;
    private final com.bytedance.adsdk.lottie.tl w;
    private final com.bytedance.adsdk.lottie.j.xt.j<PointF, PointF> ws;
    private final String xt;
    private final LongSparseArray<LinearGradient> up = new LongSparseArray<>();
    private final LongSparseArray<RadialGradient> m = new LongSparseArray<>();

    public tl(com.bytedance.adsdk.lottie.tl tlVar, com.bytedance.adsdk.lottie.m mVar, com.bytedance.adsdk.lottie.model.layer.cw cwVar, com.bytedance.adsdk.lottie.model.xt.up upVar) {
        Path path = new Path();
        this.ae = path;
        this.tl = new com.bytedance.adsdk.lottie.j.j(1);
        this.g = new RectF();
        this.oq = new ArrayList();
        this.j = 0.0f;
        this.r = cwVar;
        this.xt = upVar.j();
        this.cw = upVar.tl();
        this.w = tlVar;
        this.qv = upVar.xt();
        path.setFillType(upVar.cw());
        this.mi = (int) (mVar.up() / 32.0f);
        com.bytedance.adsdk.lottie.j.xt.j<com.bytedance.adsdk.lottie.model.xt.r, com.bytedance.adsdk.lottie.model.xt.r> jVarJ = upVar.r().j();
        this.vl = jVarJ;
        jVarJ.j(this);
        cwVar.j(jVarJ);
        com.bytedance.adsdk.lottie.j.xt.j<Integer, Integer> jVarJ2 = upVar.up().j();
        this.jy = jVarJ2;
        jVarJ2.j(this);
        cwVar.j(jVarJ2);
        com.bytedance.adsdk.lottie.j.xt.j<PointF, PointF> jVarJ3 = upVar.m().j();
        this.ws = jVarJ3;
        jVarJ3.j(this);
        cwVar.j(jVarJ3);
        com.bytedance.adsdk.lottie.j.xt.j<PointF, PointF> jVarJ4 = upVar.ae().j();
        this.az = jVarJ4;
        jVarJ4.j(this);
        cwVar.j(jVarJ4);
        if (cwVar.vl() != null) {
            com.bytedance.adsdk.lottie.j.xt.j<Float, Float> jVarJ5 = cwVar.vl().j().j();
            this.kt = jVarJ5;
            jVarJ5.j(this);
            cwVar.j(this.kt);
        }
        if (cwVar.jy() != null) {
            this.tj = new com.bytedance.adsdk.lottie.j.xt.cw(this, cwVar, cwVar.jy());
        }
    }

    private RadialGradient cw() {
        long jR = r();
        RadialGradient radialGradient = this.m.get(jR);
        if (radialGradient != null) {
            return radialGradient;
        }
        PointF pointFAe = this.ws.ae();
        PointF pointFAe2 = this.az.ae();
        com.bytedance.adsdk.lottie.model.xt.r rVarAe = this.vl.ae();
        int[] iArrJ = j(rVarAe.xt());
        float[] fArrJ = rVarAe.j();
        float f = pointFAe.x;
        float f2 = pointFAe.y;
        float fHypot = (float) Math.hypot(pointFAe2.x - f, pointFAe2.y - f2);
        RadialGradient radialGradient2 = new RadialGradient(f, f2, fHypot <= 0.0f ? 0.001f : fHypot, iArrJ, fArrJ, Shader.TileMode.CLAMP);
        this.m.put(jR, radialGradient2);
        return radialGradient2;
    }

    private int r() {
        int iRound = Math.round(this.ws.tl() * this.mi);
        int iRound2 = Math.round(this.az.tl() * this.mi);
        int iRound3 = Math.round(this.vl.tl() * this.mi);
        int i = iRound != 0 ? iRound * 527 : 17;
        if (iRound2 != 0) {
            i = i * 31 * iRound2;
        }
        return iRound3 != 0 ? i * 31 * iRound3 : i;
    }

    private LinearGradient xt() {
        long jR = r();
        LinearGradient linearGradient = this.up.get(jR);
        if (linearGradient != null) {
            return linearGradient;
        }
        PointF pointFAe = this.ws.ae();
        PointF pointFAe2 = this.az.ae();
        com.bytedance.adsdk.lottie.model.xt.r rVarAe = this.vl.ae();
        LinearGradient linearGradient2 = new LinearGradient(pointFAe.x, pointFAe.y, pointFAe2.x, pointFAe2.y, j(rVarAe.xt()), rVarAe.j(), Shader.TileMode.CLAMP);
        this.up.put(jR, linearGradient2);
        return linearGradient2;
    }

    @Override // com.bytedance.adsdk.lottie.j.xt.j.InterfaceC0194j
    public void j() {
        this.w.invalidateSelf();
    }

    @Override // com.bytedance.adsdk.lottie.j.j.cw
    public void j(List<cw> list, List<cw> list2) {
        for (int i = 0; i < list2.size(); i++) {
            cw cwVar = list2.get(i);
            if (cwVar instanceof jy) {
                this.oq.add((jy) cwVar);
            }
        }
    }

    @Override // com.bytedance.adsdk.lottie.j.j.up
    public void j(Canvas canvas, Matrix matrix, int i) {
        Shader shaderCw;
        if (this.cw) {
            return;
        }
        com.bytedance.adsdk.lottie.up.j("GradientFillContent#draw");
        this.ae.reset();
        for (int i2 = 0; i2 < this.oq.size(); i2++) {
            this.ae.addPath(this.oq.get(i2).r(), matrix);
        }
        this.ae.computeBounds(this.g, false);
        if (this.qv == com.bytedance.adsdk.lottie.model.xt.ae.LINEAR) {
            shaderCw = xt();
        } else {
            shaderCw = cw();
        }
        shaderCw.setLocalMatrix(matrix);
        this.tl.setShader(shaderCw);
        com.bytedance.adsdk.lottie.j.xt.j<ColorFilter, ColorFilter> jVar = this.av;
        if (jVar != null) {
            this.tl.setColorFilter(jVar.ae());
        }
        com.bytedance.adsdk.lottie.j.xt.j<Float, Float> jVar2 = this.kt;
        if (jVar2 != null) {
            float fFloatValue = jVar2.ae().floatValue();
            if (fFloatValue == 0.0f) {
                this.tl.setMaskFilter(null);
            } else if (fFloatValue != this.j) {
                this.tl.setMaskFilter(new BlurMaskFilter(fFloatValue, BlurMaskFilter.Blur.NORMAL));
            }
            this.j = fFloatValue;
        }
        com.bytedance.adsdk.lottie.j.xt.cw cwVar = this.tj;
        if (cwVar != null) {
            cwVar.j(this.tl);
        }
        this.tl.setAlpha(com.bytedance.adsdk.lottie.up.tl.j((int) ((((i / 255.0f) * this.jy.ae().intValue()) / 100.0f) * 255.0f), 0, 255));
        canvas.drawPath(this.ae, this.tl);
        com.bytedance.adsdk.lottie.up.xt("GradientFillContent#draw");
    }

    @Override // com.bytedance.adsdk.lottie.j.j.up
    public void j(RectF rectF, Matrix matrix, boolean z) {
        this.ae.reset();
        for (int i = 0; i < this.oq.size(); i++) {
            this.ae.addPath(this.oq.get(i).r(), matrix);
        }
        this.ae.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    private int[] j(int[] iArr) {
        com.bytedance.adsdk.lottie.j.xt.i iVar = this.i;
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
