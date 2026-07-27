package com.bytedance.sdk.component.adexpress.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.view.View;
import com.bytedance.sdk.component.adexpress.r.xt;
import com.bytedance.sdk.component.m.av;
import com.bytedance.sdk.component.m.oq;
import com.bytedance.sdk.component.m.qv;
import com.bytedance.sdk.component.m.tl;
import com.bytedance.sdk.openadsdk.ats.ATSMethod;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ImageFlipSlide extends View {
    private final Rect ae;
    private Bitmap cw;
    Paint j;
    private final Rect m;
    private List<String> r;
    private final boolean tl;
    private Path up;
    private float xt;

    public ImageFlipSlide(Context context, boolean z) {
        super(context);
        this.xt = 0.1f;
        this.m = new Rect();
        this.ae = new Rect();
        this.tl = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getBlurPx() {
        if (this.r == null) {
            return 0;
        }
        for (int i = 0; i < this.r.size(); i++) {
            if (this.r.get(i).contains("blur")) {
                return Integer.parseInt(this.r.get(i).split("\\(")[1].split("px")[0]);
            }
        }
        return 0;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.cw == null) {
            return;
        }
        if (!this.tl) {
            canvas.clipPath(this.up);
            canvas.drawBitmap(this.cw, 0.0f, 0.0f, this.j);
            return;
        }
        this.m.left = (int) (r0.getWidth() * (1.0f - this.xt));
        this.m.right = this.cw.getWidth();
        Rect rect = this.m;
        rect.top = 0;
        rect.bottom = this.cw.getHeight();
        this.ae.left = (int) (getWidth() * (1.0f - this.xt));
        this.ae.right = getWidth();
        Rect rect2 = this.ae;
        rect2.top = 0;
        rect2.bottom = getHeight();
        canvas.drawBitmap(this.cw, this.m, this.ae, this.j);
    }

    public void j(String str, String str2, List<String> list) {
        final oq oqVarXt = com.bytedance.sdk.component.adexpress.j.j.j.j().up().j(str).xt(str2);
        this.r = list;
        oqVarXt.j(Bitmap.Config.ARGB_4444).cw(2);
        if (getBlurPx() != 0) {
            oqVarXt.j(new tl() { // from class: com.bytedance.sdk.component.adexpress.widget.ImageFlipSlide.1
                @Override // com.bytedance.sdk.component.m.tl
                @ATSMethod(1)
                public Bitmap j(Bitmap bitmap) {
                    try {
                        return xt.j(ImageFlipSlide.this.getContext(), bitmap, ImageFlipSlide.this.getBlurPx());
                    } catch (Exception unused) {
                        return bitmap;
                    }
                }
            });
        }
        post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.widget.ImageFlipSlide.2
            @Override // java.lang.Runnable
            public void run() {
                oqVarXt.j(new av<Bitmap>() { // from class: com.bytedance.sdk.component.adexpress.widget.ImageFlipSlide.2.1
                    @Override // com.bytedance.sdk.component.m.av
                    @ATSMethod(2)
                    public void j(int i, String str3, Throwable th) {
                    }

                    @Override // com.bytedance.sdk.component.m.av
                    @ATSMethod(1)
                    public void j(qv<Bitmap> qvVar) {
                        try {
                            ImageFlipSlide imageFlipSlide = ImageFlipSlide.this;
                            imageFlipSlide.cw = imageFlipSlide.j(qvVar.cw(), ImageFlipSlide.this.getWidth(), ImageFlipSlide.this.getHeight());
                        } catch (Exception unused) {
                        }
                        ImageFlipSlide.this.invalidate();
                    }
                });
            }
        });
        Paint paint = new Paint();
        this.j = paint;
        paint.setAntiAlias(true);
        this.j.setDither(true);
        if (this.tl) {
            this.j.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        }
        List<String> list2 = this.r;
        if (list2 == null || list2.size() <= 0) {
            return;
        }
        ColorMatrix colorMatrix = new ColorMatrix();
        for (int i = 0; i < this.r.size(); i++) {
            j(colorMatrix, this.r.get(i));
        }
        this.j.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
    }

    private void j(ColorMatrix colorMatrix, String str) {
        try {
            ColorMatrix colorMatrix2 = new ColorMatrix();
            if (str.startsWith("hue-rotate")) {
                colorMatrix2.setRotate(0, Integer.parseInt(str.split("\\(")[1].split("deg")[0]));
            } else if (!str.startsWith("grayscale") && !str.startsWith("contrast")) {
                if (str.startsWith("invert")) {
                    float f = (Integer.parseInt(str.split("\\(")[1].split("%")[0]) / 100.0f) * 255.0f;
                    colorMatrix2.set(new float[]{-1.0f, 0.0f, 0.0f, 0.0f, f, 0.0f, -1.0f, 0.0f, 0.0f, f, 0.0f, 0.0f, -1.0f, 0.0f, f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
                } else if (str.startsWith("sepia")) {
                    float f2 = Integer.parseInt(str.split("\\(")[1].split("%")[0]) / 100.0f;
                    colorMatrix2.setScale(f2, f2, 1.0f, 1.0f);
                } else if (str.startsWith("brightness")) {
                    float f3 = Integer.parseInt(str.split("\\(")[1].split("%")[0]) / 100.0f;
                    colorMatrix2.setScale(f3, f3, f3, 1.0f);
                }
            } else {
                colorMatrix2.setSaturation(Integer.parseInt(str.split("\\(")[1].split("%")[0]) / 100.0f);
            }
            colorMatrix.postConcat(colorMatrix2);
        } catch (Exception unused) {
        }
    }

    public void j(float f) {
        this.xt = f;
        invalidate();
    }

    public void j(Path path) {
        this.up = path;
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Bitmap j(Bitmap bitmap, int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        if (bitmap == null) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float f = i;
        float f2 = (width * 1.0f) / f;
        float f3 = i2;
        float f4 = (height * 1.0f) / f3;
        Matrix matrix = new Matrix();
        if (f4 > f2) {
            int i7 = (int) (f3 * f2);
            float f5 = 1.0f / f2;
            matrix.setScale(f5, f5);
            i5 = i7;
            i3 = width;
            i6 = (height / 2) - (i7 / 2);
            i4 = 0;
        } else {
            int i8 = (int) (f * f4);
            float f6 = 1.0f / f4;
            matrix.setScale(f6, f6);
            i3 = i8;
            i4 = (width / 2) - (i8 / 2);
            i5 = height;
            i6 = 0;
        }
        return Bitmap.createBitmap(bitmap, i4, i6, i3, i5, matrix, false);
    }
}
