package com.bytedance.adsdk.lottie.j.j;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import com.bytedance.adsdk.lottie.j.xt.j;
import com.bytedance.adsdk.lottie.model.xt.mi;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class j implements qv, up, j.InterfaceC0194j {
    private com.bytedance.adsdk.lottie.j.xt.j<Float, Float> av;
    private com.bytedance.adsdk.lottie.j.xt.j<ColorFilter, ColorFilter> az;
    float cw;
    private com.bytedance.adsdk.lottie.j.xt.cw i;
    protected final com.bytedance.adsdk.lottie.model.layer.cw j;
    private final List<com.bytedance.adsdk.lottie.j.xt.j<?, Float>> jy;
    private final float[] oq;
    private final com.bytedance.adsdk.lottie.j.xt.j<?, Float> qv;
    private final com.bytedance.adsdk.lottie.tl tl;
    private final com.bytedance.adsdk.lottie.j.xt.j<?, Integer> vl;
    private final com.bytedance.adsdk.lottie.j.xt.j<?, Float> ws;
    final Paint xt;
    private final PathMeasure r = new PathMeasure();
    private final Path up = new Path();
    private final Path m = new Path();
    private final RectF ae = new RectF();
    private final List<C0193j> g = new ArrayList();

    /* JADX INFO: renamed from: com.bytedance.adsdk.lottie.j.j.j$j, reason: collision with other inner class name */
    private static final class C0193j {
        private final List<jy> j;
        private final tj xt;

        private C0193j(tj tjVar) {
            this.j = new ArrayList();
            this.xt = tjVar;
        }
    }

    j(com.bytedance.adsdk.lottie.tl tlVar, com.bytedance.adsdk.lottie.model.layer.cw cwVar, Paint.Cap cap, Paint.Join join, float f, com.bytedance.adsdk.lottie.model.j.r rVar, com.bytedance.adsdk.lottie.model.j.xt xtVar, List<com.bytedance.adsdk.lottie.model.j.xt> list, com.bytedance.adsdk.lottie.model.j.xt xtVar2) {
        com.bytedance.adsdk.lottie.j.j jVar = new com.bytedance.adsdk.lottie.j.j(1);
        this.xt = jVar;
        this.cw = 0.0f;
        this.tl = tlVar;
        this.j = cwVar;
        jVar.setStyle(Paint.Style.STROKE);
        jVar.setStrokeCap(cap);
        jVar.setStrokeJoin(join);
        jVar.setStrokeMiter(f);
        this.vl = rVar.j();
        this.qv = xtVar.j();
        if (xtVar2 == null) {
            this.ws = null;
        } else {
            this.ws = xtVar2.j();
        }
        this.jy = new ArrayList(list.size());
        this.oq = new float[list.size()];
        for (int i = 0; i < list.size(); i++) {
            this.jy.add(list.get(i).j());
        }
        cwVar.j(this.vl);
        cwVar.j(this.qv);
        for (int i2 = 0; i2 < this.jy.size(); i2++) {
            cwVar.j(this.jy.get(i2));
        }
        com.bytedance.adsdk.lottie.j.xt.j<?, Float> jVar2 = this.ws;
        if (jVar2 != null) {
            cwVar.j(jVar2);
        }
        this.vl.j(this);
        this.qv.j(this);
        for (int i3 = 0; i3 < list.size(); i3++) {
            this.jy.get(i3).j(this);
        }
        com.bytedance.adsdk.lottie.j.xt.j<?, Float> jVar3 = this.ws;
        if (jVar3 != null) {
            jVar3.j(this);
        }
        if (cwVar.vl() != null) {
            com.bytedance.adsdk.lottie.j.xt.j<Float, Float> jVarJ = cwVar.vl().j().j();
            this.av = jVarJ;
            jVarJ.j(this);
            cwVar.j(this.av);
        }
        if (cwVar.jy() != null) {
            this.i = new com.bytedance.adsdk.lottie.j.xt.cw(this, cwVar, cwVar.jy());
        }
    }

    @Override // com.bytedance.adsdk.lottie.j.xt.j.InterfaceC0194j
    public void j() {
        this.tl.invalidateSelf();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0055  */
    @Override // com.bytedance.adsdk.lottie.j.j.cw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void j(List<cw> list, List<cw> list2) {
        tj tjVar = null;
        for (int size = list.size() - 1; size >= 0; size--) {
            cw cwVar = list.get(size);
            if (cwVar instanceof tj) {
                tj tjVar2 = (tj) cwVar;
                if (tjVar2.getType() == mi.j.INDIVIDUALLY) {
                    tjVar = tjVar2;
                }
            }
        }
        if (tjVar != null) {
            tjVar.j(this);
        }
        C0193j c0193j = null;
        for (int size2 = list2.size() - 1; size2 >= 0; size2--) {
            cw cwVar2 = list2.get(size2);
            if (cwVar2 instanceof tj) {
                tj tjVar3 = (tj) cwVar2;
                if (tjVar3.getType() == mi.j.INDIVIDUALLY) {
                    if (c0193j != null) {
                        this.g.add(c0193j);
                    }
                    c0193j = new C0193j(tjVar3);
                    tjVar3.j(this);
                } else if (cwVar2 instanceof jy) {
                    if (c0193j == null) {
                        c0193j = new C0193j(tjVar);
                    }
                    c0193j.j.add((jy) cwVar2);
                }
            }
        }
        if (c0193j != null) {
            this.g.add(c0193j);
        }
    }

    public void j(Canvas canvas, Matrix matrix, int i) {
        com.bytedance.adsdk.lottie.up.j("StrokeContent#draw");
        if (com.bytedance.adsdk.lottie.up.g.xt(matrix)) {
            com.bytedance.adsdk.lottie.up.xt("StrokeContent#draw");
            return;
        }
        this.xt.setAlpha(com.bytedance.adsdk.lottie.up.tl.j((int) ((((i / 255.0f) * ((com.bytedance.adsdk.lottie.j.xt.m) this.vl).g()) / 100.0f) * 255.0f), 0, 255));
        this.xt.setStrokeWidth(((com.bytedance.adsdk.lottie.j.xt.r) this.qv).g() * com.bytedance.adsdk.lottie.up.g.j(matrix));
        if (this.xt.getStrokeWidth() <= 0.0f) {
            com.bytedance.adsdk.lottie.up.xt("StrokeContent#draw");
            return;
        }
        j(matrix);
        com.bytedance.adsdk.lottie.j.xt.j<ColorFilter, ColorFilter> jVar = this.az;
        if (jVar != null) {
            this.xt.setColorFilter(jVar.ae());
        }
        com.bytedance.adsdk.lottie.j.xt.j<Float, Float> jVar2 = this.av;
        if (jVar2 != null) {
            float fFloatValue = jVar2.ae().floatValue();
            if (fFloatValue == 0.0f) {
                this.xt.setMaskFilter(null);
            } else if (fFloatValue != this.cw) {
                this.xt.setMaskFilter(this.j.xt(fFloatValue));
            }
            this.cw = fFloatValue;
        }
        com.bytedance.adsdk.lottie.j.xt.cw cwVar = this.i;
        if (cwVar != null) {
            cwVar.j(this.xt);
        }
        for (int i2 = 0; i2 < this.g.size(); i2++) {
            C0193j c0193j = this.g.get(i2);
            if (c0193j.xt != null) {
                j(canvas, c0193j, matrix);
            } else {
                com.bytedance.adsdk.lottie.up.j("StrokeContent#buildPath");
                this.up.reset();
                for (int size = c0193j.j.size() - 1; size >= 0; size--) {
                    this.up.addPath(((jy) c0193j.j.get(size)).r(), matrix);
                }
                com.bytedance.adsdk.lottie.up.xt("StrokeContent#buildPath");
                com.bytedance.adsdk.lottie.up.j("StrokeContent#drawPath");
                canvas.drawPath(this.up, this.xt);
                com.bytedance.adsdk.lottie.up.xt("StrokeContent#drawPath");
            }
        }
        com.bytedance.adsdk.lottie.up.xt("StrokeContent#draw");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0113  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void j(Canvas canvas, C0193j c0193j, Matrix matrix) {
        float f;
        float fMin;
        com.bytedance.adsdk.lottie.up.j("StrokeContent#applyTrimPath");
        if (c0193j.xt == null) {
            com.bytedance.adsdk.lottie.up.xt("StrokeContent#applyTrimPath");
            return;
        }
        this.up.reset();
        for (int size = c0193j.j.size() - 1; size >= 0; size--) {
            this.up.addPath(((jy) c0193j.j.get(size)).r(), matrix);
        }
        float fFloatValue = c0193j.xt.xt().ae().floatValue() / 100.0f;
        float fFloatValue2 = c0193j.xt.cw().ae().floatValue() / 100.0f;
        float fFloatValue3 = c0193j.xt.r().ae().floatValue() / 360.0f;
        if (fFloatValue < 0.01f && fFloatValue2 > 0.99f) {
            canvas.drawPath(this.up, this.xt);
            com.bytedance.adsdk.lottie.up.xt("StrokeContent#applyTrimPath");
            return;
        }
        this.r.setPath(this.up, false);
        float length = this.r.getLength();
        while (this.r.nextContour()) {
            length += this.r.getLength();
        }
        float f2 = fFloatValue3 * length;
        float f3 = (fFloatValue * length) + f2;
        float fMin2 = Math.min((fFloatValue2 * length) + f2, (f3 + length) - 1.0f);
        float f4 = 0.0f;
        for (int size2 = c0193j.j.size() - 1; size2 >= 0; size2--) {
            this.m.set(((jy) c0193j.j.get(size2)).r());
            this.m.transform(matrix);
            this.r.setPath(this.m, false);
            float length2 = this.r.getLength();
            if (fMin2 > length) {
                float f5 = fMin2 - length;
                if (f5 >= f4 + length2 || f4 >= f5) {
                    float f6 = f4 + length2;
                    if (f6 >= f3 && f4 <= fMin2) {
                        if (f6 > fMin2 || f3 >= f4) {
                            f = f3 < f4 ? 0.0f : (f3 - f4) / length2;
                            fMin = fMin2 > f6 ? 1.0f : (fMin2 - f4) / length2;
                        } else {
                            canvas.drawPath(this.m, this.xt);
                        }
                    }
                } else {
                    f = f3 > length ? (f3 - length) / length2 : 0.0f;
                    fMin = Math.min(f5 / length2, 1.0f);
                }
                com.bytedance.adsdk.lottie.up.g.j(this.m, f, fMin, 0.0f);
                canvas.drawPath(this.m, this.xt);
            }
            f4 += length2;
        }
        com.bytedance.adsdk.lottie.up.xt("StrokeContent#applyTrimPath");
    }

    @Override // com.bytedance.adsdk.lottie.j.j.up
    public void j(RectF rectF, Matrix matrix, boolean z) {
        com.bytedance.adsdk.lottie.up.j("StrokeContent#getBounds");
        this.up.reset();
        for (int i = 0; i < this.g.size(); i++) {
            C0193j c0193j = this.g.get(i);
            for (int i2 = 0; i2 < c0193j.j.size(); i2++) {
                this.up.addPath(((jy) c0193j.j.get(i2)).r(), matrix);
            }
        }
        this.up.computeBounds(this.ae, false);
        float fG = ((com.bytedance.adsdk.lottie.j.xt.r) this.qv).g();
        RectF rectF2 = this.ae;
        float f = fG / 2.0f;
        rectF2.set(rectF2.left - f, rectF2.top - f, rectF2.right + f, rectF2.bottom + f);
        rectF.set(this.ae);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
        com.bytedance.adsdk.lottie.up.xt("StrokeContent#getBounds");
    }

    private void j(Matrix matrix) {
        com.bytedance.adsdk.lottie.up.j("StrokeContent#applyDashPattern");
        if (this.jy.isEmpty()) {
            com.bytedance.adsdk.lottie.up.xt("StrokeContent#applyDashPattern");
            return;
        }
        float fJ = com.bytedance.adsdk.lottie.up.g.j(matrix);
        for (int i = 0; i < this.jy.size(); i++) {
            this.oq[i] = this.jy.get(i).ae().floatValue();
            if (i % 2 == 0) {
                float[] fArr = this.oq;
                if (fArr[i] < 1.0f) {
                    fArr[i] = 1.0f;
                }
            } else {
                float[] fArr2 = this.oq;
                if (fArr2[i] < 0.1f) {
                    fArr2[i] = 0.1f;
                }
            }
            float[] fArr3 = this.oq;
            fArr3[i] = fArr3[i] * fJ;
        }
        com.bytedance.adsdk.lottie.j.xt.j<?, Float> jVar = this.ws;
        this.xt.setPathEffect(new DashPathEffect(this.oq, jVar == null ? 0.0f : fJ * jVar.ae().floatValue()));
        com.bytedance.adsdk.lottie.up.xt("StrokeContent#applyDashPattern");
    }
}
