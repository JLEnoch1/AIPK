package com.bytedance.adsdk.ugeno.widget.image;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import com.bytedance.adsdk.ugeno.cw;
import com.bytedance.adsdk.ugeno.cw.up;
import com.bytedance.adsdk.ugeno.j.ae;
import com.bytedance.adsdk.ugeno.j.tl;
import com.bytedance.sdk.component.utils.vl;

/* JADX INFO: loaded from: classes2.dex */
public class RoundImageView extends ImageView implements up, ae {
    public static final Shader.TileMode j = Shader.TileMode.CLAMP;
    private static final ImageView.ScaleType[] r = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};
    static final /* synthetic */ boolean xt = true;
    private ColorStateList ae;
    private int av;
    private int az;
    private float cw;
    private ColorFilter g;
    private ImageView.ScaleType i;
    private boolean jy;
    private cw kt;
    private Drawable m;
    private Shader.TileMode mi;
    private boolean oq;
    private Drawable qv;
    private tl tj;
    private float tl;
    private final float[] up;
    private boolean vl;
    private Shader.TileMode w;
    private boolean ws;

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.widget.image.RoundImageView$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] j;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            j = iArr;
            try {
                iArr[ImageView.ScaleType.FIT_CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                j[ImageView.ScaleType.FIT_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                j[ImageView.ScaleType.FIT_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                j[ImageView.ScaleType.FIT_XY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                j[ImageView.ScaleType.CENTER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                j[ImageView.ScaleType.CENTER_CROP.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                j[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public RoundImageView(Context context) {
        super(context);
        this.up = new float[]{0.0f, 0.0f, 0.0f, 0.0f};
        this.ae = ColorStateList.valueOf(ViewCompat.MEASURED_STATE_MASK);
        this.tl = 0.0f;
        this.g = null;
        this.oq = false;
        this.vl = false;
        this.jy = false;
        this.ws = false;
        Shader.TileMode tileMode = j;
        this.w = tileMode;
        this.mi = tileMode;
        this.tj = new tl(this);
    }

    private void cw() {
        j(this.qv, this.i);
    }

    private Drawable j() {
        Resources resources = getResources();
        Drawable drawable = null;
        if (resources == null) {
            return null;
        }
        int i = this.az;
        if (i != 0) {
            try {
                drawable = resources.getDrawable(i);
            } catch (Exception e) {
                vl.xt("RoundedImageView", "Unable to find resource: " + this.az, e);
                this.az = 0;
            }
        }
        return j.j(drawable);
    }

    private void r() {
        Drawable drawable = this.qv;
        if (drawable == null || !this.oq) {
            return;
        }
        Drawable drawableMutate = drawable.mutate();
        this.qv = drawableMutate;
        if (this.vl) {
            drawableMutate.setColorFilter(this.g);
        }
    }

    private Drawable xt() {
        Resources resources = getResources();
        Drawable drawable = null;
        if (resources == null) {
            return null;
        }
        int i = this.av;
        if (i != 0) {
            try {
                drawable = resources.getDrawable(i);
            } catch (Exception e) {
                vl.xt("RoundedImageView", "Unable to find resource: " + this.av, e);
                this.av = 0;
            }
        }
        return j.j(drawable);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        invalidate();
    }

    public int getBorderColor() {
        return this.ae.getDefaultColor();
    }

    public ColorStateList getBorderColors() {
        return this.ae;
    }

    public float getBorderRadius() {
        return this.tj.j();
    }

    public float getBorderWidth() {
        return this.tl;
    }

    public float getCornerRadius() {
        return getMaxCornerRadius();
    }

    public float getMaxCornerRadius() {
        float fMax = 0.0f;
        for (float f : this.up) {
            fMax = Math.max(f, fMax);
        }
        return fMax;
    }

    @Override // com.bytedance.adsdk.ugeno.cw.up, com.bytedance.adsdk.ugeno.j.ae
    public float getRipple() {
        return this.cw;
    }

    @Override // com.bytedance.adsdk.ugeno.j.ae
    public float getRubIn() {
        return this.tj.getRubIn();
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return this.i;
    }

    @Override // com.bytedance.adsdk.ugeno.j.ae
    public float getShine() {
        return this.tj.getShine();
    }

    @Override // com.bytedance.adsdk.ugeno.j.ae
    public float getStretch() {
        return this.tj.getStretch();
    }

    public Shader.TileMode getTileModeX() {
        return this.w;
    }

    public Shader.TileMode getTileModeY() {
        return this.mi;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        cw cwVar = this.kt;
        if (cwVar != null) {
            cwVar.up();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        cw cwVar = this.kt;
        if (cwVar != null) {
            cwVar.m();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        cw cwVar = this.kt;
        if (cwVar != null) {
            cwVar.j(canvas, this);
        }
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        cw cwVar = this.kt;
        if (cwVar != null) {
            cwVar.j(i, i2, i3, i4);
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i, int i2) {
        cw cwVar = this.kt;
        if (cwVar == null) {
            super.onMeasure(i, i2);
        } else {
            int[] iArrJ = cwVar.j(i, i2);
            super.onMeasure(iArrJ[0], iArrJ[1]);
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        cw cwVar = this.kt;
        if (cwVar != null) {
            cwVar.xt(i, i2, i3, i3);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        cw cwVar = this.kt;
        if (cwVar != null) {
            cwVar.j(z);
        }
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        ColorDrawable colorDrawable = new ColorDrawable(i);
        this.m = colorDrawable;
        setBackgroundDrawable(colorDrawable);
    }

    @Override // android.view.View
    @Deprecated
    public void setBackgroundDrawable(Drawable drawable) {
        this.m = drawable;
        j(true);
        super.setBackgroundDrawable(this.m);
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        if (this.av != i) {
            this.av = i;
            Drawable drawableXt = xt();
            this.m = drawableXt;
            setBackgroundDrawable(drawableXt);
        }
    }

    public void setBorderColor(int i) {
        setBorderColor(ColorStateList.valueOf(i));
    }

    public void setBorderRadius(float f) {
        tl tlVar = this.tj;
        if (tlVar != null) {
            tlVar.j(f);
        }
    }

    public void setBorderWidth(int i) {
        setBorderWidth(getResources().getDimension(i));
    }

    @Override // android.widget.ImageView
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.g != colorFilter) {
            this.g = colorFilter;
            this.vl = true;
            this.oq = true;
            r();
            invalidate();
        }
    }

    public void setCornerRadius(float f) {
        j(f, f, f, f);
    }

    public void setCornerRadiusDimen(int i) {
        float dimension = getResources().getDimension(i);
        j(dimension, dimension, dimension, dimension);
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        this.az = 0;
        this.qv = j.j(bitmap);
        cw();
        super.setImageDrawable(this.qv);
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        this.az = 0;
        this.qv = j.j(drawable);
        cw();
        super.setImageDrawable(drawable);
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        if (this.az != i) {
            this.az = i;
            this.qv = j();
            cw();
            super.setImageDrawable(this.qv);
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        setImageDrawable(getDrawable());
    }

    public void setOval(boolean z) {
        this.jy = z;
        cw();
        j(false);
        invalidate();
    }

    public void setRipple(float f) {
        this.cw = f;
        tl tlVar = this.tj;
        if (tlVar != null) {
            tlVar.xt(f);
        }
        postInvalidate();
    }

    public void setRubIn(float f) {
        tl tlVar = this.tj;
        if (tlVar != null) {
            tlVar.up(f);
        }
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (!xt && scaleType == null) {
            throw new AssertionError();
        }
        if (this.i != scaleType) {
            this.i = scaleType;
            int i = AnonymousClass1.j[scaleType.ordinal()];
            if (i == 1 || i == 2 || i == 3 || i == 4) {
                super.setScaleType(scaleType);
            } else {
                super.setScaleType(ImageView.ScaleType.FIT_XY);
            }
            cw();
            j(false);
            invalidate();
        }
    }

    public void setShine(float f) {
        tl tlVar = this.tj;
        if (tlVar != null) {
            tlVar.cw(f);
        }
    }

    public void setStretch(float f) {
        tl tlVar = this.tj;
        if (tlVar != null) {
            tlVar.r(f);
        }
    }

    public void setTileModeX(Shader.TileMode tileMode) {
        if (this.w == tileMode) {
            return;
        }
        this.w = tileMode;
        cw();
        j(false);
        invalidate();
    }

    public void setTileModeY(Shader.TileMode tileMode) {
        if (this.mi == tileMode) {
            return;
        }
        this.mi = tileMode;
        cw();
        j(false);
        invalidate();
    }

    public void setBorderColor(ColorStateList colorStateList) {
        if (this.ae.equals(colorStateList)) {
            return;
        }
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(ViewCompat.MEASURED_STATE_MASK);
        }
        this.ae = colorStateList;
        cw();
        j(false);
        if (this.tl > 0.0f) {
            invalidate();
        }
    }

    public void setBorderWidth(float f) {
        if (this.tl == f) {
            return;
        }
        this.tl = f;
        cw();
        j(false);
        invalidate();
    }

    private void j(boolean z) {
        if (this.ws) {
            if (z) {
                this.m = j.j(this.m);
            }
            j(this.m, ImageView.ScaleType.FIT_XY);
        }
    }

    private void j(Drawable drawable, ImageView.ScaleType scaleType) {
        if (drawable == null) {
            return;
        }
        if (drawable instanceof j) {
            j jVar = (j) drawable;
            jVar.j(scaleType).j(this.tl).j(this.ae).j(this.jy).j(this.w).xt(this.mi);
            float[] fArr = this.up;
            if (fArr != null) {
                jVar.j(fArr[0], fArr[1], fArr[2], fArr[3]);
            }
            r();
            return;
        }
        if (drawable instanceof LayerDrawable) {
            LayerDrawable layerDrawable = (LayerDrawable) drawable;
            int numberOfLayers = layerDrawable.getNumberOfLayers();
            for (int i = 0; i < numberOfLayers; i++) {
                j(layerDrawable.getDrawable(i), scaleType);
            }
        }
    }

    public void j(float f, float f2, float f3, float f4) {
        float[] fArr = this.up;
        if (fArr[0] == f && fArr[1] == f2 && fArr[2] == f4 && fArr[3] == f3) {
            return;
        }
        fArr[0] = f;
        fArr[1] = f2;
        fArr[3] = f3;
        fArr[2] = f4;
        cw();
        j(false);
        invalidate();
    }

    public void j(cw cwVar) {
        this.kt = cwVar;
    }
}
