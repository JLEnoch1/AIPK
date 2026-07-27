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
        To view partially-correct add '--show-bad-code' argument
    */
    public void j(java.util.List<com.bytedance.adsdk.lottie.j.j.cw> r8, java.util.List<com.bytedance.adsdk.lottie.j.j.cw> r9) {
        /*
            r7 = this;
            int r0 = r8.size()
            int r0 = r0 + (-1)
            r1 = 0
            r2 = r1
        L8:
            if (r0 < 0) goto L22
            java.lang.Object r3 = r8.get(r0)
            com.bytedance.adsdk.lottie.j.j.cw r3 = (com.bytedance.adsdk.lottie.j.j.cw) r3
            boolean r4 = r3 instanceof com.bytedance.adsdk.lottie.j.j.tj
            if (r4 == 0) goto L1f
            com.bytedance.adsdk.lottie.j.j.tj r3 = (com.bytedance.adsdk.lottie.j.j.tj) r3
            com.bytedance.adsdk.lottie.model.xt.mi$j r4 = r3.getType()
            com.bytedance.adsdk.lottie.model.xt.mi$j r5 = com.bytedance.adsdk.lottie.model.xt.mi.j.INDIVIDUALLY
            if (r4 != r5) goto L1f
            r2 = r3
        L1f:
            int r0 = r0 + (-1)
            goto L8
        L22:
            if (r2 == 0) goto L27
            r2.j(r7)
        L27:
            int r8 = r9.size()
            int r8 = r8 + (-1)
            r0 = r1
        L2e:
            if (r8 < 0) goto L6c
            java.lang.Object r3 = r9.get(r8)
            com.bytedance.adsdk.lottie.j.j.cw r3 = (com.bytedance.adsdk.lottie.j.j.cw) r3
            boolean r4 = r3 instanceof com.bytedance.adsdk.lottie.j.j.tj
            if (r4 == 0) goto L55
            r4 = r3
            com.bytedance.adsdk.lottie.j.j.tj r4 = (com.bytedance.adsdk.lottie.j.j.tj) r4
            com.bytedance.adsdk.lottie.model.xt.mi$j r5 = r4.getType()
            com.bytedance.adsdk.lottie.model.xt.mi$j r6 = com.bytedance.adsdk.lottie.model.xt.mi.j.INDIVIDUALLY
            if (r5 != r6) goto L55
            if (r0 == 0) goto L4c
            java.util.List<com.bytedance.adsdk.lottie.j.j.j$j> r3 = r7.g
            r3.add(r0)
        L4c:
            com.bytedance.adsdk.lottie.j.j.j$j r0 = new com.bytedance.adsdk.lottie.j.j.j$j
            r0.<init>(r4)
            r4.j(r7)
            goto L69
        L55:
            boolean r4 = r3 instanceof com.bytedance.adsdk.lottie.j.j.jy
            if (r4 == 0) goto L69
            if (r0 != 0) goto L60
            com.bytedance.adsdk.lottie.j.j.j$j r0 = new com.bytedance.adsdk.lottie.j.j.j$j
            r0.<init>(r2)
        L60:
            java.util.List r4 = com.bytedance.adsdk.lottie.j.j.j.C0193j.j(r0)
            com.bytedance.adsdk.lottie.j.j.jy r3 = (com.bytedance.adsdk.lottie.j.j.jy) r3
            r4.add(r3)
        L69:
            int r8 = r8 + (-1)
            goto L2e
        L6c:
            if (r0 == 0) goto L73
            java.util.List<com.bytedance.adsdk.lottie.j.j.j$j> r8 = r7.g
            r8.add(r0)
        L73:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.lottie.j.j.j.j(java.util.List, java.util.List):void");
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
        To view partially-correct add '--show-bad-code' argument
    */
    private void j(android.graphics.Canvas r17, com.bytedance.adsdk.lottie.j.j.j.C0193j r18, android.graphics.Matrix r19) {
        /*
            Method dump skipped, instruction units count: 341
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.lottie.j.j.j.j(android.graphics.Canvas, com.bytedance.adsdk.lottie.j.j.j$j, android.graphics.Matrix):void");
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
