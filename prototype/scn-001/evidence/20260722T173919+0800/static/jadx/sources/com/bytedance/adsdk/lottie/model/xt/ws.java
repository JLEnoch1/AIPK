package com.bytedance.adsdk.lottie.model.xt;

import android.graphics.PointF;
import com.baidu.mapapi.map.WeightedLatLng;
import com.bytedance.component.sdk.annotation.FloatRange;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ws {
    private boolean cw;
    private final List<com.bytedance.adsdk.lottie.model.j> j;
    private PointF xt;

    public ws(PointF pointF, boolean z, List<com.bytedance.adsdk.lottie.model.j> list) {
        this.xt = pointF;
        this.cw = z;
        this.j = new ArrayList(list);
    }

    public List<com.bytedance.adsdk.lottie.model.j> cw() {
        return this.j;
    }

    public void j(float f, float f2) {
        if (this.xt == null) {
            this.xt = new PointF();
        }
        this.xt.set(f, f2);
    }

    public String toString() {
        return "ShapeData{numCurves=" + this.j.size() + "closed=" + this.cw + '}';
    }

    public boolean xt() {
        return this.cw;
    }

    public PointF j() {
        return this.xt;
    }

    public ws() {
        this.j = new ArrayList();
    }

    public void j(boolean z) {
        this.cw = z;
    }

    public void j(ws wsVar, ws wsVar2, @FloatRange(from = 0.0d, to = WeightedLatLng.DEFAULT_INTENSITY) float f) {
        if (this.xt == null) {
            this.xt = new PointF();
        }
        this.cw = wsVar.xt() || wsVar2.xt();
        if (wsVar.cw().size() != wsVar2.cw().size()) {
            com.bytedance.adsdk.lottie.up.up.xt("Curves must have the same number of control points. Shape 1: " + wsVar.cw().size() + "\tShape 2: " + wsVar2.cw().size());
        }
        int iMin = Math.min(wsVar.cw().size(), wsVar2.cw().size());
        if (this.j.size() < iMin) {
            for (int size = this.j.size(); size < iMin; size++) {
                this.j.add(new com.bytedance.adsdk.lottie.model.j());
            }
        } else if (this.j.size() > iMin) {
            for (int size2 = this.j.size() - 1; size2 >= iMin; size2--) {
                List<com.bytedance.adsdk.lottie.model.j> list = this.j;
                list.remove(list.size() - 1);
            }
        }
        PointF pointFJ = wsVar.j();
        PointF pointFJ2 = wsVar2.j();
        j(com.bytedance.adsdk.lottie.up.tl.j(pointFJ.x, pointFJ2.x, f), com.bytedance.adsdk.lottie.up.tl.j(pointFJ.y, pointFJ2.y, f));
        for (int size3 = this.j.size() - 1; size3 >= 0; size3--) {
            com.bytedance.adsdk.lottie.model.j jVar = wsVar.cw().get(size3);
            com.bytedance.adsdk.lottie.model.j jVar2 = wsVar2.cw().get(size3);
            PointF pointFJ3 = jVar.j();
            PointF pointFXt = jVar.xt();
            PointF pointFCw = jVar.cw();
            PointF pointFJ4 = jVar2.j();
            PointF pointFXt2 = jVar2.xt();
            PointF pointFCw2 = jVar2.cw();
            this.j.get(size3).j(com.bytedance.adsdk.lottie.up.tl.j(pointFJ3.x, pointFJ4.x, f), com.bytedance.adsdk.lottie.up.tl.j(pointFJ3.y, pointFJ4.y, f));
            this.j.get(size3).xt(com.bytedance.adsdk.lottie.up.tl.j(pointFXt.x, pointFXt2.x, f), com.bytedance.adsdk.lottie.up.tl.j(pointFXt.y, pointFXt2.y, f));
            this.j.get(size3).cw(com.bytedance.adsdk.lottie.up.tl.j(pointFCw.x, pointFCw2.x, f), com.bytedance.adsdk.lottie.up.tl.j(pointFCw.y, pointFCw2.y, f));
        }
    }
}
