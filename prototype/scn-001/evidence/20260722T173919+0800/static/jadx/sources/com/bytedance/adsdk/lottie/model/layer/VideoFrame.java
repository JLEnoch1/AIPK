package com.bytedance.adsdk.lottie.model.layer;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.os.SystemClock;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.view.TextureView;
import android.view.View;
import com.bytedance.adsdk.lottie.g;

/* JADX INFO: loaded from: classes2.dex */
public class VideoFrame extends View {
    private Bitmap ae;
    private final g.j.C0192j cw;
    private final TextureView j;
    private long m;
    private RenderScript r;
    private int tl;
    private ScriptIntrinsicBlur up;
    private final Matrix xt;

    public VideoFrame(Context context, TextureView textureView, g.j.C0192j c0192j) {
        super(context);
        this.m = -1L;
        this.ae = null;
        this.tl = 0;
        this.j = textureView;
        this.xt = new Matrix();
        this.cw = c0192j;
    }

    public Bitmap j(Bitmap bitmap, float f) {
        Bitmap bitmapCreateBitmap;
        try {
            RenderScript renderScript = this.r;
            if (renderScript != null && this.up != null) {
                Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(renderScript, bitmap, Allocation.MipmapControl.MIPMAP_NONE, 1);
                Allocation allocationCreateTyped = Allocation.createTyped(this.r, allocationCreateFromBitmap.getType());
                this.up.setRadius(f);
                this.up.setInput(allocationCreateFromBitmap);
                this.up.forEach(allocationCreateTyped);
                bitmapCreateBitmap = Bitmap.createBitmap(bitmap);
                try {
                    allocationCreateTyped.copyTo(bitmapCreateBitmap);
                    allocationCreateTyped.destroy();
                    allocationCreateFromBitmap.destroy();
                    return bitmapCreateBitmap;
                } catch (Throwable th) {
                    th = th;
                    com.bytedance.sdk.component.utils.vl.j(th);
                    if (bitmapCreateBitmap != null) {
                        bitmapCreateBitmap.recycle();
                    }
                    return null;
                }
            }
            return null;
        } catch (Throwable th2) {
            th = th2;
            bitmapCreateBitmap = null;
        }
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        RenderScript renderScript = this.r;
        if (renderScript != null) {
            renderScript.destroy();
        }
        ScriptIntrinsicBlur scriptIntrinsicBlur = this.up;
        if (scriptIntrinsicBlur != null) {
            scriptIntrinsicBlur.destroy();
        }
        RenderScript renderScriptCreate = RenderScript.create(getContext());
        this.r = renderScriptCreate;
        this.up = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Bitmap bitmap = this.ae;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.ae.recycle();
        }
        ScriptIntrinsicBlur scriptIntrinsicBlur = this.up;
        if (scriptIntrinsicBlur != null) {
            scriptIntrinsicBlur.destroy();
            this.up = null;
        }
        RenderScript renderScript = this.r;
        if (renderScript != null) {
            renderScript.destroy();
            this.r = null;
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Bitmap bitmap;
        Bitmap bitmap2;
        super.onDraw(canvas);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - this.m >= 40) {
            this.m = jElapsedRealtime;
            TextureView textureView = this.j;
            if (textureView != null && textureView.isAvailable()) {
                float width = this.j.getWidth() / 160.0f;
                if (width > 0.0f) {
                    this.tl = (int) (this.j.getHeight() / width);
                }
                int i = this.tl;
                if (i > 0 && (bitmap2 = this.j.getBitmap(160, i)) != null) {
                    Bitmap bitmap3 = this.ae;
                    if (bitmap3 != null && !bitmap3.isRecycled()) {
                        this.ae.recycle();
                    }
                    this.ae = j(bitmap2, this.cw.j);
                    bitmap2.recycle();
                }
            }
        }
        if (this.tl <= 0 || (bitmap = this.ae) == null || bitmap.isRecycled()) {
            return;
        }
        canvas.save();
        this.xt.reset();
        this.xt.setScale(getWidth() / 160.0f, getHeight() / this.tl);
        canvas.concat(this.xt);
        canvas.drawBitmap(this.ae, 0.0f, 0.0f, (Paint) null);
        canvas.restore();
    }
}
