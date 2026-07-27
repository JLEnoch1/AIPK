package com.bytedance.adsdk.lottie.j.j;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import com.bytedance.adsdk.lottie.j.xt.j;

/* JADX INFO: loaded from: classes2.dex */
public class az implements jy, qv, j.InterfaceC0194j {
    private final com.bytedance.adsdk.lottie.j.xt.j<?, PointF> ae;
    private final String cw;
    private final com.bytedance.adsdk.lottie.j.xt.j<?, PointF> m;
    private boolean qv;
    private final boolean r;
    private final com.bytedance.adsdk.lottie.j.xt.j<?, Float> tl;
    private final com.bytedance.adsdk.lottie.tl up;
    private final Path j = new Path();
    private final RectF xt = new RectF();
    private final xt g = new xt();
    private com.bytedance.adsdk.lottie.j.xt.j<Float, Float> oq = null;

    public az(com.bytedance.adsdk.lottie.tl tlVar, com.bytedance.adsdk.lottie.model.layer.cw cwVar, com.bytedance.adsdk.lottie.model.xt.qv qvVar) {
        this.cw = qvVar.j();
        this.r = qvVar.up();
        this.up = tlVar;
        com.bytedance.adsdk.lottie.j.xt.j<PointF, PointF> jVarJ = qvVar.r().j();
        this.m = jVarJ;
        com.bytedance.adsdk.lottie.j.xt.j<PointF, PointF> jVarJ2 = qvVar.cw().j();
        this.ae = jVarJ2;
        com.bytedance.adsdk.lottie.j.xt.j<Float, Float> jVarJ3 = qvVar.xt().j();
        this.tl = jVarJ3;
        cwVar.j(jVarJ);
        cwVar.j(jVarJ2);
        cwVar.j(jVarJ3);
        jVarJ.j(this);
        jVarJ2.j(this);
        jVarJ3.j(this);
    }

    private void xt() {
        this.qv = false;
        this.up.invalidateSelf();
    }

    @Override // com.bytedance.adsdk.lottie.j.xt.j.InterfaceC0194j
    public void j() {
        xt();
    }

    @Override // com.bytedance.adsdk.lottie.j.j.jy
    public Path r() {
        com.bytedance.adsdk.lottie.j.xt.j<Float, Float> jVar;
        if (this.qv) {
            return this.j;
        }
        this.j.reset();
        if (this.r) {
            this.qv = true;
            return this.j;
        }
        PointF pointFAe = this.ae.ae();
        float f = pointFAe.x / 2.0f;
        float f2 = pointFAe.y / 2.0f;
        com.bytedance.adsdk.lottie.j.xt.j<?, Float> jVar2 = this.tl;
        float fG = jVar2 == null ? 0.0f : ((com.bytedance.adsdk.lottie.j.xt.r) jVar2).g();
        if (fG == 0.0f && (jVar = this.oq) != null) {
            fG = Math.min(jVar.ae().floatValue(), Math.min(f, f2));
        }
        float fMin = Math.min(f, f2);
        if (fG > fMin) {
            fG = fMin;
        }
        PointF pointFAe2 = this.m.ae();
        this.j.moveTo(pointFAe2.x + f, (pointFAe2.y - f2) + fG);
        this.j.lineTo(pointFAe2.x + f, (pointFAe2.y + f2) - fG);
        if (fG > 0.0f) {
            RectF rectF = this.xt;
            float f3 = pointFAe2.x;
            float f4 = fG * 2.0f;
            float f5 = pointFAe2.y;
            rectF.set((f3 + f) - f4, (f5 + f2) - f4, f3 + f, f5 + f2);
            this.j.arcTo(this.xt, 0.0f, 90.0f, false);
        }
        this.j.lineTo((pointFAe2.x - f) + fG, pointFAe2.y + f2);
        if (fG > 0.0f) {
            RectF rectF2 = this.xt;
            float f6 = pointFAe2.x;
            float f7 = pointFAe2.y;
            float f8 = fG * 2.0f;
            rectF2.set(f6 - f, (f7 + f2) - f8, (f6 - f) + f8, f7 + f2);
            this.j.arcTo(this.xt, 90.0f, 90.0f, false);
        }
        this.j.lineTo(pointFAe2.x - f, (pointFAe2.y - f2) + fG);
        if (fG > 0.0f) {
            RectF rectF3 = this.xt;
            float f9 = pointFAe2.x;
            float f10 = pointFAe2.y;
            float f11 = fG * 2.0f;
            rectF3.set(f9 - f, f10 - f2, (f9 - f) + f11, (f10 - f2) + f11);
            this.j.arcTo(this.xt, 180.0f, 90.0f, false);
        }
        this.j.lineTo((pointFAe2.x + f) - fG, pointFAe2.y - f2);
        if (fG > 0.0f) {
            RectF rectF4 = this.xt;
            float f12 = pointFAe2.x;
            float f13 = fG * 2.0f;
            float f14 = pointFAe2.y;
            rectF4.set((f12 + f) - f13, f14 - f2, f12 + f, (f14 - f2) + f13);
            this.j.arcTo(this.xt, 270.0f, 90.0f, false);
        }
        this.j.close();
        this.g.j(this.j);
        this.qv = true;
        return this.j;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    @Override // com.bytedance.adsdk.lottie.j.j.cw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void j(java.util.List<com.bytedance.adsdk.lottie.j.j.cw> r5, java.util.List<com.bytedance.adsdk.lottie.j.j.cw> r6) {
        /*
            r4 = this;
            r6 = 0
        L1:
            int r0 = r5.size()
            if (r6 >= r0) goto L34
            java.lang.Object r0 = r5.get(r6)
            com.bytedance.adsdk.lottie.j.j.cw r0 = (com.bytedance.adsdk.lottie.j.j.cw) r0
            boolean r1 = r0 instanceof com.bytedance.adsdk.lottie.j.j.tj
            if (r1 == 0) goto L25
            r1 = r0
            com.bytedance.adsdk.lottie.j.j.tj r1 = (com.bytedance.adsdk.lottie.j.j.tj) r1
            com.bytedance.adsdk.lottie.model.xt.mi$j r2 = r1.getType()
            com.bytedance.adsdk.lottie.model.xt.mi$j r3 = com.bytedance.adsdk.lottie.model.xt.mi.j.SIMULTANEOUSLY
            if (r2 != r3) goto L25
            com.bytedance.adsdk.lottie.j.j.xt r0 = r4.g
            r0.j(r1)
            r1.j(r4)
            goto L31
        L25:
            boolean r1 = r0 instanceof com.bytedance.adsdk.lottie.j.j.i
            if (r1 == 0) goto L31
            com.bytedance.adsdk.lottie.j.j.i r0 = (com.bytedance.adsdk.lottie.j.j.i) r0
            com.bytedance.adsdk.lottie.j.xt.j r0 = r0.xt()
            r4.oq = r0
        L31:
            int r6 = r6 + 1
            goto L1
        L34:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.lottie.j.j.az.j(java.util.List, java.util.List):void");
    }
}
