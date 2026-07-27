package defpackage;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import java.lang.ref.WeakReference;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class p93 extends r93 {
    private final Paint C;
    private final Paint D;

    @Nullable
    private final Bitmap E;
    private WeakReference<Bitmap> F;

    public p93(Resources resources, @Nullable Bitmap bitmap, @Nullable Paint paint) {
        super(new BitmapDrawable(resources, bitmap));
        Paint paint2 = new Paint();
        this.C = paint2;
        Paint paint3 = new Paint(1);
        this.D = paint3;
        this.E = bitmap;
        if (paint != null) {
            paint2.set(paint);
        }
        paint2.setFlags(1);
        paint3.setStyle(Paint.Style.STROKE);
    }

    private void j() {
        WeakReference<Bitmap> weakReference = this.F;
        if (weakReference == null || weakReference.get() != this.E) {
            this.F = new WeakReference<>(this.E);
            Paint paint = this.C;
            Bitmap bitmap = this.E;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            paint.setShader(new BitmapShader(bitmap, tileMode, tileMode));
            this.f = true;
        }
        if (this.f) {
            this.C.getShader().setLocalMatrix(this.x);
            this.f = false;
        }
    }

    @Override // defpackage.r93
    boolean c() {
        return super.c() && this.E != null;
    }

    @Override // defpackage.r93, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (z21.d()) {
            z21.a("RoundedBitmapDrawable#draw");
        }
        if (!c()) {
            super.draw(canvas);
            if (z21.d()) {
                z21.b();
                return;
            }
            return;
        }
        i();
        d();
        j();
        int iSave = canvas.save();
        canvas.concat(this.u);
        canvas.drawPath(this.e, this.C);
        float f = this.d;
        if (f > 0.0f) {
            this.D.setStrokeWidth(f);
            this.D.setColor(tl0.c(this.g, this.C.getAlpha()));
            canvas.drawPath(this.h, this.D);
        }
        canvas.restoreToCount(iSave);
        if (z21.d()) {
            z21.b();
        }
    }

    @Override // defpackage.r93, android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        super.setAlpha(i);
        if (i != this.C.getAlpha()) {
            this.C.setAlpha(i);
            super.setAlpha(i);
            invalidateSelf();
        }
    }

    @Override // defpackage.r93, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        super.setColorFilter(colorFilter);
        this.C.setColorFilter(colorFilter);
    }
}
