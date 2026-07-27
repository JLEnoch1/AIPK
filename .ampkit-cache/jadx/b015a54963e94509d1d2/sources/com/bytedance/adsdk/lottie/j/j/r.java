package com.bytedance.adsdk.lottie.j.j;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.bytedance.adsdk.lottie.j.xt.j;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class r implements jy, up, j.InterfaceC0194j {
    private final boolean ae;
    private final Matrix cw;
    private final com.bytedance.adsdk.lottie.tl g;
    private final Paint j;
    private final String m;
    private List<jy> oq;
    private com.bytedance.adsdk.lottie.j.xt.av qv;
    private final Path r;
    private final List<cw> tl;
    private final RectF up;
    private final RectF xt;

    public r(com.bytedance.adsdk.lottie.tl tlVar, com.bytedance.adsdk.lottie.model.layer.cw cwVar, com.bytedance.adsdk.lottie.model.xt.av avVar, com.bytedance.adsdk.lottie.m mVar) {
        this(tlVar, cwVar, avVar.j(), avVar.cw(), j(tlVar, mVar, cwVar, avVar.xt()), j(avVar.xt()));
    }

    private static List<cw> j(com.bytedance.adsdk.lottie.tl tlVar, com.bytedance.adsdk.lottie.m mVar, com.bytedance.adsdk.lottie.model.layer.cw cwVar, List<com.bytedance.adsdk.lottie.model.xt.cw> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            cw cwVarJ = list.get(i).j(tlVar, mVar, cwVar);
            if (cwVarJ != null) {
                arrayList.add(cwVarJ);
            }
        }
        return arrayList;
    }

    private boolean up() {
        int i = 0;
        for (int i2 = 0; i2 < this.tl.size(); i2++) {
            if ((this.tl.get(i2) instanceof up) && (i = i + 1) >= 2) {
                return true;
            }
        }
        return false;
    }

    Matrix cw() {
        com.bytedance.adsdk.lottie.j.xt.av avVar = this.qv;
        if (avVar != null) {
            return avVar.r();
        }
        this.cw.reset();
        return this.cw;
    }

    @Override // com.bytedance.adsdk.lottie.j.j.jy
    public Path r() {
        this.cw.reset();
        com.bytedance.adsdk.lottie.j.xt.av avVar = this.qv;
        if (avVar != null) {
            this.cw.set(avVar.r());
        }
        this.r.reset();
        if (this.ae) {
            return this.r;
        }
        for (int size = this.tl.size() - 1; size >= 0; size--) {
            cw cwVar = this.tl.get(size);
            if (cwVar instanceof jy) {
                this.r.addPath(((jy) cwVar).r(), this.cw);
            }
        }
        return this.r;
    }

    List<jy> xt() {
        if (this.oq == null) {
            this.oq = new ArrayList();
            for (int i = 0; i < this.tl.size(); i++) {
                cw cwVar = this.tl.get(i);
                if (cwVar instanceof jy) {
                    this.oq.add((jy) cwVar);
                }
            }
        }
        return this.oq;
    }

    r(com.bytedance.adsdk.lottie.tl tlVar, com.bytedance.adsdk.lottie.model.layer.cw cwVar, String str, boolean z, List<cw> list, com.bytedance.adsdk.lottie.model.j.vl vlVar) {
        this.j = new com.bytedance.adsdk.lottie.j.j();
        this.xt = new RectF();
        this.cw = new Matrix();
        this.r = new Path();
        this.up = new RectF();
        this.m = str;
        this.g = tlVar;
        this.ae = z;
        this.tl = list;
        if (vlVar != null) {
            com.bytedance.adsdk.lottie.j.xt.av avVarOq = vlVar.oq();
            this.qv = avVarOq;
            avVarOq.j(cwVar);
            this.qv.j(this);
        }
        ArrayList arrayList = new ArrayList();
        for (int size = list.size() - 1; size >= 0; size--) {
            cw cwVar2 = list.get(size);
            if (cwVar2 instanceof oq) {
                arrayList.add((oq) cwVar2);
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            ((oq) arrayList.get(size2)).j(list.listIterator(list.size()));
        }
    }

    static com.bytedance.adsdk.lottie.model.j.vl j(List<com.bytedance.adsdk.lottie.model.xt.cw> list) {
        for (int i = 0; i < list.size(); i++) {
            com.bytedance.adsdk.lottie.model.xt.cw cwVar = list.get(i);
            if (cwVar instanceof com.bytedance.adsdk.lottie.model.j.vl) {
                return (com.bytedance.adsdk.lottie.model.j.vl) cwVar;
            }
        }
        return null;
    }

    @Override // com.bytedance.adsdk.lottie.j.xt.j.InterfaceC0194j
    public void j() {
        this.g.invalidateSelf();
    }

    @Override // com.bytedance.adsdk.lottie.j.j.cw
    public void j(List<cw> list, List<cw> list2) {
        ArrayList arrayList = new ArrayList(list.size() + this.tl.size());
        arrayList.addAll(list);
        for (int size = this.tl.size() - 1; size >= 0; size--) {
            cw cwVar = this.tl.get(size);
            cwVar.j(arrayList, this.tl.subList(0, size));
            arrayList.add(cwVar);
        }
    }

    @Override // com.bytedance.adsdk.lottie.j.j.up
    public void j(Canvas canvas, Matrix matrix, int i) {
        if (this.ae) {
            return;
        }
        this.cw.set(matrix);
        com.bytedance.adsdk.lottie.j.xt.av avVar = this.qv;
        if (avVar != null) {
            this.cw.preConcat(avVar.r());
            i = (int) (((((this.qv.j() == null ? 100 : this.qv.j().ae().intValue()) / 100.0f) * i) / 255.0f) * 255.0f);
        }
        boolean z = this.g.oq() && up() && i != 255;
        if (z) {
            this.xt.set(0.0f, 0.0f, 0.0f, 0.0f);
            j(this.xt, this.cw, true);
            this.j.setAlpha(i);
            com.bytedance.adsdk.lottie.up.g.j(canvas, this.xt, this.j);
        }
        if (z) {
            i = 255;
        }
        for (int size = this.tl.size() - 1; size >= 0; size--) {
            cw cwVar = this.tl.get(size);
            if (cwVar instanceof up) {
                ((up) cwVar).j(canvas, this.cw, i);
            }
        }
        if (z) {
            canvas.restore();
        }
    }

    @Override // com.bytedance.adsdk.lottie.j.j.up
    public void j(RectF rectF, Matrix matrix, boolean z) {
        this.cw.set(matrix);
        com.bytedance.adsdk.lottie.j.xt.av avVar = this.qv;
        if (avVar != null) {
            this.cw.preConcat(avVar.r());
        }
        this.up.set(0.0f, 0.0f, 0.0f, 0.0f);
        for (int size = this.tl.size() - 1; size >= 0; size--) {
            cw cwVar = this.tl.get(size);
            if (cwVar instanceof up) {
                ((up) cwVar).j(this.up, this.cw, z);
                rectF.union(this.up);
            }
        }
    }
}
