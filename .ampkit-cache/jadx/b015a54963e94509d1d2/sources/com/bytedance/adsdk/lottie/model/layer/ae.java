package com.bytedance.adsdk.lottie.model.layer;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes2.dex */
public class ae extends cw {
    protected final com.bytedance.adsdk.lottie.g ae;
    private final Rect g;
    private final Rect oq;
    private com.bytedance.adsdk.lottie.j.xt.j<ColorFilter, ColorFilter> qv;
    private final Paint tl;
    private com.bytedance.adsdk.lottie.j.xt.j<Bitmap, Bitmap> vl;

    ae(com.bytedance.adsdk.lottie.tl tlVar, tl tlVar2) {
        super(tlVar, tlVar2);
        this.tl = new com.bytedance.adsdk.lottie.j.j(3);
        this.g = new Rect();
        this.oq = new Rect();
        this.ae = tlVar.m(tlVar2.ae());
    }

    private Bitmap ws() {
        Bitmap bitmapAe;
        com.bytedance.adsdk.lottie.j.xt.j<Bitmap, Bitmap> jVar = this.vl;
        if (jVar != null && (bitmapAe = jVar.ae()) != null) {
            return bitmapAe;
        }
        Bitmap bitmapUp = this.xt.up(this.cw.ae());
        if (bitmapUp != null) {
            return bitmapUp;
        }
        com.bytedance.adsdk.lottie.g gVar = this.ae;
        if (gVar != null) {
            return gVar.ws();
        }
        return null;
    }

    @Override // com.bytedance.adsdk.lottie.model.layer.cw, com.bytedance.adsdk.lottie.j.j.up
    public void j(RectF rectF, Matrix matrix, boolean z) {
        super.j(rectF, matrix, z);
        if (this.ae != null) {
            float fJ = com.bytedance.adsdk.lottie.up.g.j();
            rectF.set(0.0f, 0.0f, this.ae.j() * fJ, this.ae.xt() * fJ);
            this.j.mapRect(rectF);
        }
    }

    @Override // com.bytedance.adsdk.lottie.model.layer.cw
    public void xt(Canvas canvas, Matrix matrix, int i) {
        super.xt(canvas, matrix, i);
        Bitmap bitmapWs = ws();
        if (bitmapWs == null || bitmapWs.isRecycled() || this.ae == null) {
            return;
        }
        float fJ = com.bytedance.adsdk.lottie.up.g.j();
        this.tl.setAlpha(i);
        com.bytedance.adsdk.lottie.j.xt.j<ColorFilter, ColorFilter> jVar = this.qv;
        if (jVar != null) {
            this.tl.setColorFilter(jVar.ae());
        }
        canvas.save();
        canvas.concat(matrix);
        this.g.set(0, 0, bitmapWs.getWidth(), bitmapWs.getHeight());
        if (this.xt.m()) {
            this.oq.set(0, 0, (int) (this.ae.j() * fJ), (int) (this.ae.xt() * fJ));
        } else {
            this.oq.set(0, 0, (int) (bitmapWs.getWidth() * fJ), (int) (bitmapWs.getHeight() * fJ));
        }
        canvas.drawBitmap(bitmapWs, this.g, this.oq, this.tl);
        canvas.restore();
    }
}
