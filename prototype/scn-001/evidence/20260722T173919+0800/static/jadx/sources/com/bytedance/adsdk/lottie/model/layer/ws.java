package com.bytedance.adsdk.lottie.model.layer;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import com.bytedance.adsdk.lottie.tj;

/* JADX INFO: loaded from: classes2.dex */
public class ws extends ae {
    private int g;
    private int oq;
    private Path tl;

    public ws(com.bytedance.adsdk.lottie.tl tlVar, tl tlVar2, Context context) {
        super(tlVar, tlVar2);
        this.tl = null;
        this.g = -1;
        this.oq = -1;
        if (((ae) this).ae != null) {
            float fJ = com.bytedance.adsdk.lottie.up.g.j();
            this.g = (int) (((ae) this).ae.j() * fJ);
            this.oq = (int) (((ae) this).ae.xt() * fJ);
            RectF rectF = new RectF();
            rectF.set(0.0f, 0.0f, this.g, this.oq);
            Path path = new Path();
            this.tl = path;
            float f = fJ * 40.0f;
            path.addRoundRect(rectF, f, f, Path.Direction.CW);
        }
    }

    private static void j(View view, int i, int i2) {
        view.layout(0, 0, i, i2);
        view.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(i2, 1073741824));
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    @Override // com.bytedance.adsdk.lottie.model.layer.ae, com.bytedance.adsdk.lottie.model.layer.cw
    public void xt(Canvas canvas, Matrix matrix, int i) {
        tj tjVarJ = this.xt.j();
        View viewJ = tjVarJ != null ? tjVarJ.j("videoview:", null) : null;
        if (this.g <= 0 || viewJ == null) {
            return;
        }
        canvas.save();
        canvas.concat(matrix);
        j(i);
        float fTl = tl();
        j(viewJ, this.g, this.oq);
        viewJ.setAlpha(fTl);
        canvas.clipPath(this.tl);
        viewJ.draw(canvas);
        canvas.restore();
    }
}
