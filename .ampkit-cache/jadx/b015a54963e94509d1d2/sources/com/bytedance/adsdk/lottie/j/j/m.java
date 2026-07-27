package com.bytedance.adsdk.lottie.j.j;

import android.graphics.Path;
import android.graphics.PointF;
import com.bytedance.adsdk.lottie.j.xt.j;
import com.bytedance.adsdk.lottie.model.xt.mi;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class m implements jy, qv, j.InterfaceC0194j {
    private final com.bytedance.adsdk.lottie.tl cw;
    private final com.bytedance.adsdk.lottie.model.xt.xt m;
    private final com.bytedance.adsdk.lottie.j.xt.j<?, PointF> r;
    private boolean tl;
    private final com.bytedance.adsdk.lottie.j.xt.j<?, PointF> up;
    private final String xt;
    private final Path j = new Path();
    private final xt ae = new xt();

    public m(com.bytedance.adsdk.lottie.tl tlVar, com.bytedance.adsdk.lottie.model.layer.cw cwVar, com.bytedance.adsdk.lottie.model.xt.xt xtVar) {
        this.xt = xtVar.j();
        this.cw = tlVar;
        com.bytedance.adsdk.lottie.j.xt.j<PointF, PointF> jVarJ = xtVar.cw().j();
        this.r = jVarJ;
        com.bytedance.adsdk.lottie.j.xt.j<PointF, PointF> jVarJ2 = xtVar.xt().j();
        this.up = jVarJ2;
        this.m = xtVar;
        cwVar.j(jVarJ);
        cwVar.j(jVarJ2);
        jVarJ.j(this);
        jVarJ2.j(this);
    }

    private void xt() {
        this.tl = false;
        this.cw.invalidateSelf();
    }

    @Override // com.bytedance.adsdk.lottie.j.xt.j.InterfaceC0194j
    public void j() {
        xt();
    }

    @Override // com.bytedance.adsdk.lottie.j.j.jy
    public Path r() {
        if (this.tl) {
            return this.j;
        }
        this.j.reset();
        if (this.m.up()) {
            this.tl = true;
            return this.j;
        }
        PointF pointFAe = this.r.ae();
        float f = pointFAe.x / 2.0f;
        float f2 = pointFAe.y / 2.0f;
        float f3 = f * 0.55228f;
        float f4 = 0.55228f * f2;
        this.j.reset();
        if (this.m.r()) {
            float f5 = -f2;
            this.j.moveTo(0.0f, f5);
            float f6 = 0.0f - f3;
            float f7 = -f;
            float f8 = 0.0f - f4;
            this.j.cubicTo(f6, f5, f7, f8, f7, 0.0f);
            float f9 = f4 + 0.0f;
            this.j.cubicTo(f7, f9, f6, f2, 0.0f, f2);
            float f10 = f3 + 0.0f;
            this.j.cubicTo(f10, f2, f, f9, f, 0.0f);
            this.j.cubicTo(f, f8, f10, f5, 0.0f, f5);
        } else {
            float f11 = -f2;
            this.j.moveTo(0.0f, f11);
            float f12 = f3 + 0.0f;
            float f13 = 0.0f - f4;
            this.j.cubicTo(f12, f11, f, f13, f, 0.0f);
            float f14 = f4 + 0.0f;
            this.j.cubicTo(f, f14, f12, f2, 0.0f, f2);
            float f15 = 0.0f - f3;
            float f16 = -f;
            this.j.cubicTo(f15, f2, f16, f14, f16, 0.0f);
            this.j.cubicTo(f16, f13, f15, f11, 0.0f, f11);
        }
        PointF pointFAe2 = this.up.ae();
        this.j.offset(pointFAe2.x, pointFAe2.y);
        this.j.close();
        this.ae.j(this.j);
        this.tl = true;
        return this.j;
    }

    @Override // com.bytedance.adsdk.lottie.j.j.cw
    public void j(List<cw> list, List<cw> list2) {
        for (int i = 0; i < list.size(); i++) {
            cw cwVar = list.get(i);
            if (cwVar instanceof tj) {
                tj tjVar = (tj) cwVar;
                if (tjVar.getType() == mi.j.SIMULTANEOUSLY) {
                    this.ae.j(tjVar);
                    tjVar.j(this);
                }
            }
        }
    }
}
