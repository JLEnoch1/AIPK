package com.bytedance.adsdk.lottie.j.j;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.core.view.ViewCompat;
import com.bytedance.adsdk.lottie.j.xt.j;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ae implements qv, up, j.InterfaceC0194j {
    private final List<jy> ae;
    private final Paint cw;
    private final com.bytedance.adsdk.lottie.j.xt.j<Integer, Integer> g;
    float j;
    private com.bytedance.adsdk.lottie.j.xt.cw jy;
    private final boolean m;
    private com.bytedance.adsdk.lottie.j.xt.j<ColorFilter, ColorFilter> oq;
    private final com.bytedance.adsdk.lottie.tl qv;
    private final com.bytedance.adsdk.lottie.model.layer.cw r;
    private final com.bytedance.adsdk.lottie.j.xt.j<Integer, Integer> tl;
    private final String up;
    private com.bytedance.adsdk.lottie.j.xt.j<Float, Float> vl;
    private final Path xt;

    public ae(com.bytedance.adsdk.lottie.tl tlVar, com.bytedance.adsdk.lottie.model.layer.cw cwVar, com.bytedance.adsdk.lottie.model.xt.az azVar) {
        Path path = new Path();
        this.xt = path;
        this.cw = new com.bytedance.adsdk.lottie.j.j(1);
        this.ae = new ArrayList();
        this.r = cwVar;
        this.up = azVar.j();
        this.m = azVar.up();
        this.qv = tlVar;
        if (cwVar.vl() != null) {
            com.bytedance.adsdk.lottie.j.xt.j<Float, Float> jVarJ = cwVar.vl().j().j();
            this.vl = jVarJ;
            jVarJ.j(this);
            cwVar.j(this.vl);
        }
        if (cwVar.jy() != null) {
            this.jy = new com.bytedance.adsdk.lottie.j.xt.cw(this, cwVar, cwVar.jy());
        }
        if (azVar.xt() == null || azVar.cw() == null) {
            this.tl = null;
            this.g = null;
            return;
        }
        path.setFillType(azVar.r());
        com.bytedance.adsdk.lottie.j.xt.j<Integer, Integer> jVarJ2 = azVar.xt().j();
        this.tl = jVarJ2;
        jVarJ2.j(this);
        cwVar.j(jVarJ2);
        com.bytedance.adsdk.lottie.j.xt.j<Integer, Integer> jVarJ3 = azVar.cw().j();
        this.g = jVarJ3;
        jVarJ3.j(this);
        cwVar.j(jVarJ3);
    }

    @Override // com.bytedance.adsdk.lottie.j.xt.j.InterfaceC0194j
    public void j() {
        this.qv.invalidateSelf();
    }

    @Override // com.bytedance.adsdk.lottie.j.j.cw
    public void j(List<cw> list, List<cw> list2) {
        for (int i = 0; i < list2.size(); i++) {
            cw cwVar = list2.get(i);
            if (cwVar instanceof jy) {
                this.ae.add((jy) cwVar);
            }
        }
    }

    @Override // com.bytedance.adsdk.lottie.j.j.up
    public void j(Canvas canvas, Matrix matrix, int i) {
        if (this.m) {
            return;
        }
        com.bytedance.adsdk.lottie.up.j("FillContent#draw");
        this.cw.setColor((com.bytedance.adsdk.lottie.up.tl.j((int) ((((i / 255.0f) * this.g.ae().intValue()) / 100.0f) * 255.0f), 0, 255) << 24) | (((com.bytedance.adsdk.lottie.j.xt.xt) this.tl).g() & ViewCompat.MEASURED_SIZE_MASK));
        com.bytedance.adsdk.lottie.j.xt.j<ColorFilter, ColorFilter> jVar = this.oq;
        if (jVar != null) {
            this.cw.setColorFilter(jVar.ae());
        }
        com.bytedance.adsdk.lottie.j.xt.j<Float, Float> jVar2 = this.vl;
        if (jVar2 != null) {
            float fFloatValue = jVar2.ae().floatValue();
            if (fFloatValue == 0.0f) {
                this.cw.setMaskFilter(null);
            } else if (fFloatValue != this.j) {
                this.cw.setMaskFilter(this.r.xt(fFloatValue));
            }
            this.j = fFloatValue;
        }
        com.bytedance.adsdk.lottie.j.xt.cw cwVar = this.jy;
        if (cwVar != null) {
            cwVar.j(this.cw);
        }
        this.xt.reset();
        for (int i2 = 0; i2 < this.ae.size(); i2++) {
            this.xt.addPath(this.ae.get(i2).r(), matrix);
        }
        canvas.drawPath(this.xt, this.cw);
        com.bytedance.adsdk.lottie.up.xt("FillContent#draw");
    }

    @Override // com.bytedance.adsdk.lottie.j.j.up
    public void j(RectF rectF, Matrix matrix, boolean z) {
        this.xt.reset();
        for (int i = 0; i < this.ae.size(); i++) {
            this.xt.addPath(this.ae.get(i).r(), matrix);
        }
        this.xt.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }
}
