package defpackage;

import android.annotation.TargetApi;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import java.util.Arrays;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class q93 extends Drawable implements o93 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    float[] f25491c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float[] f25489a = new float[8];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final float[] f25490b = new float[8];
    final Paint d = new Paint(1);
    private boolean e = false;
    private float f = 0.0f;
    private float g = 0.0f;
    private int h = 0;
    private boolean i = false;
    final Path j = new Path();
    final Path k = new Path();
    private int l = 0;
    private final RectF m = new RectF();
    private int n = 255;

    public q93(int i) {
        d(i);
    }

    @TargetApi(11)
    public static q93 c(ColorDrawable colorDrawable) {
        return new q93(colorDrawable.getColor());
    }

    private void g() {
        float[] fArr;
        float[] fArr2;
        this.j.reset();
        this.k.reset();
        this.m.set(getBounds());
        RectF rectF = this.m;
        float f = this.f;
        rectF.inset(f / 2.0f, f / 2.0f);
        int i = 0;
        if (this.e) {
            this.k.addCircle(this.m.centerX(), this.m.centerY(), Math.min(this.m.width(), this.m.height()) / 2.0f, Path.Direction.CW);
        } else {
            int i2 = 0;
            while (true) {
                fArr = this.f25490b;
                if (i2 >= fArr.length) {
                    break;
                }
                fArr[i2] = (this.f25489a[i2] + this.g) - (this.f / 2.0f);
                i2++;
            }
            this.k.addRoundRect(this.m, fArr, Path.Direction.CW);
        }
        RectF rectF2 = this.m;
        float f2 = this.f;
        rectF2.inset((-f2) / 2.0f, (-f2) / 2.0f);
        float f3 = this.g + (this.i ? this.f : 0.0f);
        this.m.inset(f3, f3);
        if (this.e) {
            this.j.addCircle(this.m.centerX(), this.m.centerY(), Math.min(this.m.width(), this.m.height()) / 2.0f, Path.Direction.CW);
        } else if (this.i) {
            if (this.f25491c == null) {
                this.f25491c = new float[8];
            }
            while (true) {
                fArr2 = this.f25491c;
                if (i >= fArr2.length) {
                    break;
                }
                fArr2[i] = this.f25489a[i] - this.f;
                i++;
            }
            this.j.addRoundRect(this.m, fArr2, Path.Direction.CW);
        } else {
            this.j.addRoundRect(this.m, this.f25489a, Path.Direction.CW);
        }
        float f4 = -f3;
        this.m.inset(f4, f4);
    }

    @Override // defpackage.o93
    public void a(int i, float f) {
        if (this.h != i) {
            this.h = i;
            invalidateSelf();
        }
        if (this.f != f) {
            this.f = f;
            g();
            invalidateSelf();
        }
    }

    @Override // defpackage.o93
    public void b(boolean z) {
        this.e = z;
        g();
        invalidateSelf();
    }

    public void d(int i) {
        if (this.l != i) {
            this.l = i;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.d.setColor(tl0.c(this.l, this.n));
        this.d.setStyle(Paint.Style.FILL);
        canvas.drawPath(this.j, this.d);
        if (this.f != 0.0f) {
            this.d.setColor(tl0.c(this.h, this.n));
            this.d.setStyle(Paint.Style.STROKE);
            this.d.setStrokeWidth(this.f);
            canvas.drawPath(this.k, this.d);
        }
    }

    @Override // defpackage.o93
    public void e(float f) {
        if (this.g != f) {
            this.g = f;
            g();
            invalidateSelf();
        }
    }

    @Override // defpackage.o93
    public void f(float f) {
        kz2.c(f >= 0.0f, "radius should be non negative");
        Arrays.fill(this.f25489a, f);
        g();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.n;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return tl0.b(tl0.c(this.l, this.n));
    }

    @Override // defpackage.o93
    public void h(boolean z) {
        if (this.i != z) {
            this.i = z;
            g();
            invalidateSelf();
        }
    }

    @Override // defpackage.o93
    public void l(float[] fArr) {
        if (fArr == null) {
            Arrays.fill(this.f25489a, 0.0f);
        } else {
            kz2.c(fArr.length == 8, "radii should have exactly 8 values");
            System.arraycopy(fArr, 0, this.f25489a, 0, 8);
        }
        g();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        g();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (i != this.n) {
            this.n = i;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
