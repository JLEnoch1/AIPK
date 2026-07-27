package com.hisign.ivs.easy.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.AttributeSet;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import defpackage.dp4;
import sign.b;

/* JADX INFO: loaded from: classes4.dex */
public class SurfaceDraw extends SurfaceView {
    private static String TAG = "SurfaceDraw";
    private float dim;
    public SurfaceHolder holder;
    private Paint pointPaint;
    private Paint rectPaint;

    public SurfaceDraw(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(context);
    }

    private void init(Context context) {
        SurfaceHolder holder = getHolder();
        this.holder = holder;
        holder.setFormat(-2);
        setZOrderOnTop(true);
        Paint paint = new Paint(1);
        this.rectPaint = paint;
        paint.setColor(-16711936);
        Paint paint2 = new Paint();
        this.pointPaint = paint2;
        paint2.setStyle(Paint.Style.FILL);
        this.pointPaint.setColor(-16711936);
        this.dim = context.getResources().getDisplayMetrics().density;
    }

    public void drawFace(dp4 dp4Var, boolean z) {
        Canvas canvasLockCanvas;
        try {
            canvasLockCanvas = this.holder.lockCanvas();
            if (canvasLockCanvas != null) {
                try {
                    canvasLockCanvas.drawColor(0);
                    this.rectPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                    canvasLockCanvas.drawPaint(this.rectPaint);
                    this.rectPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
                    this.rectPaint.setStrokeWidth(this.dim * 2.0f);
                    this.rectPaint.setStyle(Paint.Style.STROKE);
                    this.rectPaint.setAntiAlias(true);
                    if (dp4Var.f20234b != b.HS_FACE_TYPE_NULL) {
                        float width = canvasLockCanvas.getWidth() / 480.0f;
                        float height = canvasLockCanvas.getHeight() / 640.0f;
                        if (canvasLockCanvas.getWidth() > canvasLockCanvas.getHeight()) {
                            width = canvasLockCanvas.getWidth() / 640.0f;
                            height = canvasLockCanvas.getHeight() / 480.0f;
                        }
                        float f = dp4Var.f20235c * width;
                        float f2 = dp4Var.d * height;
                        float width2 = (dp4Var.e * width) + f;
                        float f3 = (dp4Var.f * height) + f2;
                        if (z) {
                            float width3 = canvasLockCanvas.getWidth() - ((dp4Var.e + dp4Var.f20235c) * width);
                            width2 = canvasLockCanvas.getWidth() - (dp4Var.f20235c * width);
                            f = width3;
                        }
                        canvasLockCanvas.drawRect(f, f2, width2, f3, this.rectPaint);
                    }
                } catch (Exception unused) {
                    if (canvasLockCanvas != null) {
                        this.holder.unlockCanvasAndPost(canvasLockCanvas);
                        return;
                    }
                    return;
                }
            }
            this.holder.unlockCanvasAndPost(canvasLockCanvas);
        } catch (Exception unused2) {
            canvasLockCanvas = null;
        }
    }

    public SurfaceDraw(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context);
    }

    public SurfaceDraw(Context context) {
        super(context);
        init(context);
    }
}
