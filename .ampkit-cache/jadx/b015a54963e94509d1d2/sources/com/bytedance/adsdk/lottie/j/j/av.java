package com.bytedance.adsdk.lottie.j.j;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import com.bytedance.adsdk.lottie.j.xt.j;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes2.dex */
public class av implements jy, oq, qv, up, j.InterfaceC0194j {
    private final com.bytedance.adsdk.lottie.j.xt.j<Float, Float> ae;
    private final com.bytedance.adsdk.lottie.tl cw;
    private final com.bytedance.adsdk.lottie.j.xt.av g;
    private final boolean m;
    private r oq;
    private final com.bytedance.adsdk.lottie.model.layer.cw r;
    private final com.bytedance.adsdk.lottie.j.xt.j<Float, Float> tl;
    private final String up;
    private final Matrix j = new Matrix();
    private final Path xt = new Path();

    public av(com.bytedance.adsdk.lottie.tl tlVar, com.bytedance.adsdk.lottie.model.layer.cw cwVar, com.bytedance.adsdk.lottie.model.xt.vl vlVar) {
        this.cw = tlVar;
        this.r = cwVar;
        this.up = vlVar.j();
        this.m = vlVar.up();
        com.bytedance.adsdk.lottie.j.xt.j<Float, Float> jVarJ = vlVar.xt().j();
        this.ae = jVarJ;
        cwVar.j(jVarJ);
        jVarJ.j(this);
        com.bytedance.adsdk.lottie.j.xt.j<Float, Float> jVarJ2 = vlVar.cw().j();
        this.tl = jVarJ2;
        cwVar.j(jVarJ2);
        jVarJ2.j(this);
        com.bytedance.adsdk.lottie.j.xt.av avVarOq = vlVar.r().oq();
        this.g = avVarOq;
        avVarOq.j(cwVar);
        avVarOq.j(this);
    }

    @Override // com.bytedance.adsdk.lottie.j.j.oq
    public void j(ListIterator<cw> listIterator) {
        if (this.oq != null) {
            return;
        }
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        ArrayList arrayList = new ArrayList();
        while (listIterator.hasPrevious()) {
            arrayList.add(listIterator.previous());
            listIterator.remove();
        }
        Collections.reverse(arrayList);
        this.oq = new r(this.cw, this.r, "Repeater", this.m, arrayList, null);
    }

    @Override // com.bytedance.adsdk.lottie.j.j.jy
    public Path r() {
        Path pathR = this.oq.r();
        this.xt.reset();
        float fFloatValue = this.ae.ae().floatValue();
        float fFloatValue2 = this.tl.ae().floatValue();
        for (int i = ((int) fFloatValue) - 1; i >= 0; i--) {
            this.j.set(this.g.xt(i + fFloatValue2));
            this.xt.addPath(pathR, this.j);
        }
        return this.xt;
    }

    @Override // com.bytedance.adsdk.lottie.j.j.cw
    public void j(List<cw> list, List<cw> list2) {
        this.oq.j(list, list2);
    }

    @Override // com.bytedance.adsdk.lottie.j.j.up
    public void j(Canvas canvas, Matrix matrix, int i) {
        float fFloatValue = this.ae.ae().floatValue();
        float fFloatValue2 = this.tl.ae().floatValue();
        float fFloatValue3 = this.g.xt().ae().floatValue() / 100.0f;
        float fFloatValue4 = this.g.cw().ae().floatValue() / 100.0f;
        for (int i2 = ((int) fFloatValue) - 1; i2 >= 0; i2--) {
            this.j.set(matrix);
            float f = i2;
            this.j.preConcat(this.g.xt(f + fFloatValue2));
            this.oq.j(canvas, this.j, (int) (i * com.bytedance.adsdk.lottie.up.tl.j(fFloatValue3, fFloatValue4, f / fFloatValue)));
        }
    }

    @Override // com.bytedance.adsdk.lottie.j.j.up
    public void j(RectF rectF, Matrix matrix, boolean z) {
        this.oq.j(rectF, matrix, z);
    }

    @Override // com.bytedance.adsdk.lottie.j.xt.j.InterfaceC0194j
    public void j() {
        this.cw.invalidateSelf();
    }
}
