package com.bytedance.adsdk.ugeno.widget.image;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import com.bytedance.sdk.component.utils.vl;
import java.util.HashSet;

/* JADX INFO: loaded from: classes2.dex */
public class j extends Drawable {
    private final int ae;
    private final boolean[] av;
    private float az;
    private final RectF cw;
    private final Paint g;
    private boolean i;
    private Shader.TileMode jy;
    private ImageView.ScaleType kt;
    private final int m;
    private ColorStateList mi;
    private final Matrix oq;
    private final RectF qv;
    private final Bitmap r;
    private final RectF tl;
    private final Paint up;
    private Shader.TileMode vl;
    private float w;
    private boolean ws;
    private final RectF j = new RectF();
    private final RectF xt = new RectF();

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.widget.image.j$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] j;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            j = iArr;
            try {
                iArr[ImageView.ScaleType.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                j[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                j[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                j[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                j[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                j[ImageView.ScaleType.FIT_START.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                j[ImageView.ScaleType.FIT_XY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public j(Bitmap bitmap) {
        RectF rectF = new RectF();
        this.cw = rectF;
        this.tl = new RectF();
        this.oq = new Matrix();
        this.qv = new RectF();
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.vl = tileMode;
        this.jy = tileMode;
        this.ws = true;
        this.az = 0.0f;
        this.av = new boolean[]{true, true, true, true};
        this.i = false;
        this.w = 0.0f;
        this.mi = ColorStateList.valueOf(ViewCompat.MEASURED_STATE_MASK);
        this.kt = ImageView.ScaleType.FIT_CENTER;
        this.r = bitmap;
        int width = bitmap.getWidth();
        this.m = width;
        int height = bitmap.getHeight();
        this.ae = height;
        rectF.set(0.0f, 0.0f, width, height);
        Paint paint = new Paint();
        this.up = paint;
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.g = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setAntiAlias(true);
        paint2.setColor(this.mi.getColorForState(getState(), ViewCompat.MEASURED_STATE_MASK));
        paint2.setStrokeWidth(this.w);
    }

    public static j j(Bitmap bitmap) {
        if (bitmap != null) {
            return new j(bitmap);
        }
        return null;
    }

    public static Bitmap xt(Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(Math.max(drawable.getIntrinsicWidth(), 2), Math.max(drawable.getIntrinsicHeight(), 2), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            drawable.draw(canvas);
            return bitmapCreateBitmap;
        } catch (Throwable th) {
            vl.j(th);
            vl.xt("RoundedDrawable", "Failed to create bitmap from drawable!");
            return null;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.ws) {
            BitmapShader bitmapShader = new BitmapShader(this.r, this.vl, this.jy);
            Shader.TileMode tileMode = this.vl;
            Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
            if (tileMode == tileMode2 && this.jy == tileMode2) {
                bitmapShader.setLocalMatrix(this.oq);
            }
            this.up.setShader(bitmapShader);
            this.ws = false;
        }
        if (this.i) {
            if (this.w <= 0.0f) {
                canvas.drawOval(this.xt, this.up);
                return;
            } else {
                canvas.drawOval(this.xt, this.up);
                canvas.drawOval(this.tl, this.g);
                return;
            }
        }
        if (!j(this.av)) {
            canvas.drawRect(this.xt, this.up);
            if (this.w > 0.0f) {
                canvas.drawRect(this.tl, this.g);
                return;
            }
            return;
        }
        float f = this.az;
        if (this.w <= 0.0f) {
            canvas.drawRoundRect(this.xt, f, f, this.up);
            j(canvas);
        } else {
            canvas.drawRoundRect(this.xt, f, f, this.up);
            canvas.drawRoundRect(this.tl, f, f, this.g);
            j(canvas);
            xt(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.up.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.up.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.ae;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.m;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return this.mi.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.j.set(rect);
        j();
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        int colorForState = this.mi.getColorForState(iArr, 0);
        if (this.g.getColor() == colorForState) {
            return super.onStateChange(iArr);
        }
        this.g.setColor(colorForState);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.up.setAlpha(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.up.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z) {
        this.up.setDither(z);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z) {
        this.up.setFilterBitmap(z);
        invalidateSelf();
    }

    public static Drawable j(Drawable drawable) {
        if (drawable != null) {
            if (drawable instanceof j) {
                return drawable;
            }
            if (Build.VERSION.SDK_INT >= 28 && (drawable instanceof AnimatedImageDrawable)) {
                return drawable;
            }
            if (drawable instanceof LayerDrawable) {
                Drawable.ConstantState constantState = drawable.mutate().getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                int numberOfLayers = layerDrawable.getNumberOfLayers();
                for (int i = 0; i < numberOfLayers; i++) {
                    layerDrawable.setDrawableByLayerId(layerDrawable.getId(i), j(layerDrawable.getDrawable(i)));
                }
                return layerDrawable;
            }
        }
        Bitmap bitmapXt = xt(drawable);
        return bitmapXt != null ? new j(bitmapXt) : drawable;
    }

    private void xt(Canvas canvas) {
        float f;
        if (xt(this.av) || this.az == 0.0f) {
            return;
        }
        RectF rectF = this.xt;
        float f2 = rectF.left;
        float f3 = rectF.top;
        float fWidth = rectF.width() + f2;
        float fHeight = f3 + this.xt.height();
        float f4 = this.az;
        float f5 = this.w / 2.0f;
        if (!this.av[0]) {
            canvas.drawLine(f2 - f5, f3, f2 + f4, f3, this.g);
            canvas.drawLine(f2, f3 - f5, f2, f3 + f4, this.g);
        }
        if (!this.av[1]) {
            canvas.drawLine((fWidth - f4) - f5, f3, fWidth, f3, this.g);
            canvas.drawLine(fWidth, f3 - f5, fWidth, f3 + f4, this.g);
        }
        if (this.av[2]) {
            f = f4;
        } else {
            f = f4;
            canvas.drawLine((fWidth - f4) - f5, fHeight, fWidth + f5, fHeight, this.g);
            canvas.drawLine(fWidth, fHeight - f, fWidth, fHeight, this.g);
        }
        if (this.av[3]) {
            return;
        }
        canvas.drawLine(f2 - f5, fHeight, f2 + f, fHeight, this.g);
        canvas.drawLine(f2, fHeight - f, f2, fHeight, this.g);
    }

    private void j() {
        float fWidth;
        float fHeight;
        int i = AnonymousClass1.j[this.kt.ordinal()];
        if (i == 1) {
            this.tl.set(this.j);
            RectF rectF = this.tl;
            float f = this.w;
            rectF.inset(f / 2.0f, f / 2.0f);
            this.oq.reset();
            this.oq.setTranslate((int) (((this.tl.width() - this.m) * 0.5f) + 0.5f), (int) (((this.tl.height() - this.ae) * 0.5f) + 0.5f));
        } else if (i == 2) {
            this.tl.set(this.j);
            RectF rectF2 = this.tl;
            float f2 = this.w;
            rectF2.inset(f2 / 2.0f, f2 / 2.0f);
            this.oq.reset();
            float fWidth2 = 0.0f;
            if (this.m * this.tl.height() > this.tl.width() * this.ae) {
                fWidth = this.tl.height() / this.ae;
                fWidth2 = (this.tl.width() - (this.m * fWidth)) * 0.5f;
                fHeight = 0.0f;
            } else {
                fWidth = this.tl.width() / this.m;
                fHeight = (this.tl.height() - (this.ae * fWidth)) * 0.5f;
            }
            this.oq.setScale(fWidth, fWidth);
            Matrix matrix = this.oq;
            float f3 = this.w;
            matrix.postTranslate(((int) (fWidth2 + 0.5f)) + (f3 / 2.0f), ((int) (fHeight + 0.5f)) + (f3 / 2.0f));
        } else if (i == 3) {
            this.oq.reset();
            float fMin = (((float) this.m) > this.j.width() || ((float) this.ae) > this.j.height()) ? Math.min(this.j.width() / this.m, this.j.height() / this.ae) : 1.0f;
            float fWidth3 = (int) (((this.j.width() - (this.m * fMin)) * 0.5f) + 0.5f);
            float fHeight2 = (int) (((this.j.height() - (this.ae * fMin)) * 0.5f) + 0.5f);
            this.oq.setScale(fMin, fMin);
            this.oq.postTranslate(fWidth3, fHeight2);
            this.tl.set(this.cw);
            this.oq.mapRect(this.tl);
            RectF rectF3 = this.tl;
            float f4 = this.w;
            rectF3.inset(f4 / 2.0f, f4 / 2.0f);
            this.oq.setRectToRect(this.cw, this.tl, Matrix.ScaleToFit.FILL);
        } else if (i == 5) {
            this.tl.set(this.cw);
            this.oq.setRectToRect(this.cw, this.j, Matrix.ScaleToFit.END);
            this.oq.mapRect(this.tl);
            RectF rectF4 = this.tl;
            float f5 = this.w;
            rectF4.inset(f5 / 2.0f, f5 / 2.0f);
            this.oq.setRectToRect(this.cw, this.tl, Matrix.ScaleToFit.FILL);
        } else if (i == 6) {
            this.tl.set(this.cw);
            this.oq.setRectToRect(this.cw, this.j, Matrix.ScaleToFit.START);
            this.oq.mapRect(this.tl);
            RectF rectF5 = this.tl;
            float f6 = this.w;
            rectF5.inset(f6 / 2.0f, f6 / 2.0f);
            this.oq.setRectToRect(this.cw, this.tl, Matrix.ScaleToFit.FILL);
        } else if (i != 7) {
            this.tl.set(this.cw);
            this.oq.setRectToRect(this.cw, this.j, Matrix.ScaleToFit.CENTER);
            this.oq.mapRect(this.tl);
            RectF rectF6 = this.tl;
            float f7 = this.w;
            rectF6.inset(f7 / 2.0f, f7 / 2.0f);
            this.oq.setRectToRect(this.cw, this.tl, Matrix.ScaleToFit.FILL);
        } else {
            this.tl.set(this.j);
            RectF rectF7 = this.tl;
            float f8 = this.w;
            rectF7.inset(f8 / 2.0f, f8 / 2.0f);
            this.oq.reset();
            this.oq.setRectToRect(this.cw, this.tl, Matrix.ScaleToFit.FILL);
        }
        this.xt.set(this.tl);
        this.ws = true;
    }

    public j xt(Shader.TileMode tileMode) {
        if (this.jy != tileMode) {
            this.jy = tileMode;
            this.ws = true;
            invalidateSelf();
        }
        return this;
    }

    private static boolean xt(boolean[] zArr) {
        for (boolean z : zArr) {
            if (z) {
                return false;
            }
        }
        return true;
    }

    private void j(Canvas canvas) {
        if (xt(this.av) || this.az == 0.0f) {
            return;
        }
        RectF rectF = this.xt;
        float f = rectF.left;
        float f2 = rectF.top;
        float fWidth = rectF.width() + f;
        float fHeight = this.xt.height() + f2;
        float f3 = this.az;
        if (!this.av[0]) {
            this.qv.set(f, f2, f + f3, f2 + f3);
            canvas.drawRect(this.qv, this.up);
        }
        if (!this.av[1]) {
            this.qv.set(fWidth - f3, f2, fWidth, f3);
            canvas.drawRect(this.qv, this.up);
        }
        if (!this.av[2]) {
            this.qv.set(fWidth - f3, fHeight - f3, fWidth, fHeight);
            canvas.drawRect(this.qv, this.up);
        }
        if (this.av[3]) {
            return;
        }
        this.qv.set(f, fHeight - f3, f3 + f, fHeight);
        canvas.drawRect(this.qv, this.up);
    }

    public j j(float f, float f2, float f3, float f4) {
        HashSet hashSet = new HashSet(4);
        hashSet.add(Float.valueOf(f));
        hashSet.add(Float.valueOf(f2));
        hashSet.add(Float.valueOf(f3));
        hashSet.add(Float.valueOf(f4));
        hashSet.remove(Float.valueOf(0.0f));
        if (hashSet.size() <= 1) {
            if (!hashSet.isEmpty()) {
                float fFloatValue = ((Float) hashSet.iterator().next()).floatValue();
                if (!Float.isInfinite(fFloatValue) && !Float.isNaN(fFloatValue) && fFloatValue >= 0.0f) {
                    this.az = fFloatValue;
                } else {
                    throw new IllegalArgumentException("Invalid radius value: ".concat(String.valueOf(fFloatValue)));
                }
            } else {
                this.az = 0.0f;
            }
            boolean[] zArr = this.av;
            zArr[0] = f > 0.0f;
            zArr[1] = f2 > 0.0f;
            zArr[2] = f3 > 0.0f;
            zArr[3] = f4 > 0.0f;
            return this;
        }
        throw new IllegalArgumentException("Multiple nonzero corner radii not yet supported.");
    }

    public j j(float f) {
        this.w = f;
        this.g.setStrokeWidth(f);
        return this;
    }

    public j j(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.mi = colorStateList;
        this.g.setColor(colorStateList.getColorForState(getState(), ViewCompat.MEASURED_STATE_MASK));
        return this;
    }

    public j j(boolean z) {
        this.i = z;
        return this;
    }

    public j j(ImageView.ScaleType scaleType) {
        if (scaleType == null) {
            scaleType = ImageView.ScaleType.FIT_CENTER;
        }
        if (this.kt != scaleType) {
            this.kt = scaleType;
            j();
        }
        return this;
    }

    public j j(Shader.TileMode tileMode) {
        if (this.vl != tileMode) {
            this.vl = tileMode;
            this.ws = true;
            invalidateSelf();
        }
        return this;
    }

    private static boolean j(boolean[] zArr) {
        for (boolean z : zArr) {
            if (z) {
                return true;
            }
        }
        return false;
    }
}
