package com.bytedance.adsdk.lottie.model.layer;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.LongSparseArray;
import com.baidu.mapapi.map.WeightedLatLng;
import com.bytedance.adsdk.lottie.model.layer.tl;
import com.bytedance.component.sdk.annotation.FloatRange;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class r extends cw {
    private com.bytedance.adsdk.lottie.j.xt.j<Float, Float> ae;
    private final RectF g;
    private final RectF oq;
    private final Paint qv;
    private final List<cw> tl;
    private boolean vl;

    /* JADX INFO: renamed from: com.bytedance.adsdk.lottie.model.layer.r$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] j;

        static {
            int[] iArr = new int[tl.xt.values().length];
            j = iArr;
            try {
                iArr[tl.xt.ADD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                j[tl.xt.INVERT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public r(com.bytedance.adsdk.lottie.tl tlVar, tl tlVar2, List<tl> list, com.bytedance.adsdk.lottie.m mVar, Context context) {
        int i;
        cw cwVar;
        tl.xt xtVarVl;
        int i2;
        super(tlVar, tlVar2);
        this.tl = new ArrayList();
        this.g = new RectF();
        this.oq = new RectF();
        this.qv = new Paint();
        this.vl = true;
        com.bytedance.adsdk.lottie.model.j.xt xtVarTj = tlVar2.tj();
        if (xtVarTj != null) {
            com.bytedance.adsdk.lottie.j.xt.j<Float, Float> jVarJ = xtVarTj.j();
            this.ae = jVarJ;
            j(jVarJ);
            this.ae.j(this);
        } else {
            this.ae = null;
        }
        LongSparseArray longSparseArray = new LongSparseArray(mVar.ws().size());
        int size = list.size() - 1;
        cw cwVar2 = null;
        while (true) {
            if (size < 0) {
                break;
            }
            tl tlVar3 = list.get(size);
            cw cwVarJ = cw.j(this, tlVar3, tlVar, mVar, context);
            if (cwVarJ != null) {
                longSparseArray.put(cwVarJ.r().up(), cwVarJ);
                if (cwVar2 != null) {
                    cwVar2.j(cwVarJ);
                    cwVar2 = null;
                } else {
                    this.tl.add(0, cwVarJ);
                    if (tlVar3 != null && (xtVarVl = tlVar3.vl()) != null && ((i2 = AnonymousClass1.j[xtVarVl.ordinal()]) == 1 || i2 == 2)) {
                        cwVar2 = cwVarJ;
                    }
                }
            }
            size--;
        }
        for (i = 0; i < longSparseArray.size(); i++) {
            cw cwVar3 = (cw) longSparseArray.get(longSparseArray.keyAt(i));
            if (cwVar3 != null && (cwVar = (cw) longSparseArray.get(cwVar3.r().jy())) != null) {
                cwVar3.xt(cwVar);
            }
        }
    }

    @Override // com.bytedance.adsdk.lottie.model.layer.cw
    public void j(boolean z) {
        super.j(z);
        Iterator<cw> it = this.tl.iterator();
        while (it.hasNext()) {
            it.next().j(z);
        }
    }

    public List<cw> ws() {
        return this.tl;
    }

    public void xt(boolean z) {
        this.vl = z;
    }

    @Override // com.bytedance.adsdk.lottie.model.layer.cw
    public void xt(Canvas canvas, Matrix matrix, int i) {
        super.xt(canvas, matrix, i);
        com.bytedance.adsdk.lottie.up.j("CompositionLayer#draw");
        this.oq.set(0.0f, 0.0f, this.cw.tl(), this.cw.g());
        matrix.mapRect(this.oq);
        boolean z = this.xt.oq() && this.tl.size() > 1 && i != 255;
        if (z) {
            this.qv.setAlpha(i);
            com.bytedance.adsdk.lottie.up.g.j(canvas, this.oq, this.qv);
        } else {
            canvas.save();
        }
        if (z) {
            i = 255;
        }
        for (int size = this.tl.size() - 1; size >= 0; size--) {
            if (((!this.vl && "__container".equals(this.cw.m())) || this.oq.isEmpty()) ? true : canvas.clipRect(this.oq)) {
                this.tl.get(size).j(canvas, matrix, i);
            }
        }
        canvas.restore();
        com.bytedance.adsdk.lottie.up.xt("CompositionLayer#draw");
    }

    @Override // com.bytedance.adsdk.lottie.model.layer.cw, com.bytedance.adsdk.lottie.j.j.up
    public void j(RectF rectF, Matrix matrix, boolean z) {
        super.j(rectF, matrix, z);
        for (int size = this.tl.size() - 1; size >= 0; size--) {
            this.g.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.tl.get(size).j(this.g, this.j, true);
            rectF.union(this.g);
        }
    }

    @Override // com.bytedance.adsdk.lottie.model.layer.cw
    public void j(@FloatRange(from = 0.0d, to = WeightedLatLng.DEFAULT_INTENSITY) float f) {
        super.j(f);
        if (this.ae != null) {
            f = ((this.ae.ae().floatValue() * this.cw.j().jy()) - this.cw.j().m()) / (this.xt.a().w() + 0.01f);
        }
        if (this.ae == null) {
            f -= this.cw.cw();
        }
        if (this.cw.xt() != 0.0f && !"__container".equals(this.cw.m())) {
            f /= this.cw.xt();
        }
        for (int size = this.tl.size() - 1; size >= 0; size--) {
            this.tl.get(size).j(f);
        }
    }
}
