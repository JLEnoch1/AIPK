package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import defpackage.vb3;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class g90 extends Drawable implements aj1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f21490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f21491b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f21492c;
    private int d;
    private int e;
    private String f;
    private vb3.b g;
    private int h;
    private int i;
    private int j = 80;
    private final Paint k = new Paint(1);
    private final Matrix l = new Matrix();
    private final Rect m = new Rect();
    private final RectF n = new RectF();
    private int o;
    private int p;
    private int q;
    private int r;
    private int s;
    private long t;
    private String u;

    public g90() {
        e();
    }

    private void b(Canvas canvas, String str, @Nullable Object... objArr) {
        if (objArr == null) {
            canvas.drawText(str, this.r, this.s, this.k);
        } else {
            canvas.drawText(String.format(str, objArr), this.r, this.s, this.k);
        }
        this.s += this.q;
    }

    private void d(Rect rect, int i, int i2) {
        int iMin = Math.min(40, Math.max(10, Math.min(rect.width() / i2, rect.height() / i)));
        this.k.setTextSize(iMin);
        int i3 = iMin + 8;
        this.q = i3;
        int i4 = this.j;
        if (i4 == 80) {
            this.q = i3 * (-1);
        }
        this.o = rect.left + 10;
        this.p = i4 == 80 ? rect.bottom - 10 : rect.top + 10 + 10;
    }

    @Override // defpackage.aj1
    public void a(long j) {
        this.t = j;
        invalidateSelf();
    }

    int c(int i, int i2, @Nullable vb3.b bVar) {
        int iWidth = getBounds().width();
        int iHeight = getBounds().height();
        if (iWidth > 0 && iHeight > 0 && i > 0 && i2 > 0) {
            if (bVar != null) {
                Rect rect = this.m;
                rect.top = 0;
                rect.left = 0;
                rect.right = iWidth;
                rect.bottom = iHeight;
                this.l.reset();
                bVar.a(this.l, this.m, i, i2, 0.0f, 0.0f);
                RectF rectF = this.n;
                rectF.top = 0.0f;
                rectF.left = 0.0f;
                rectF.right = i;
                rectF.bottom = i2;
                this.l.mapRect(rectF);
                int iWidth2 = (int) this.n.width();
                int iHeight2 = (int) this.n.height();
                iWidth = Math.min(iWidth, iWidth2);
                iHeight = Math.min(iHeight, iHeight2);
            }
            float f = iWidth;
            float f2 = f * 0.1f;
            float f3 = f * 0.5f;
            float f4 = iHeight;
            float f5 = 0.1f * f4;
            float f6 = f4 * 0.5f;
            int iAbs = Math.abs(i - iWidth);
            int iAbs2 = Math.abs(i2 - iHeight);
            float f7 = iAbs;
            if (f7 < f2 && iAbs2 < f5) {
                return 1716301648;
            }
            if (f7 < f3 && iAbs2 < f6) {
                return 1728026624;
            }
        }
        return 1727284022;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        this.k.setStyle(Paint.Style.STROKE);
        this.k.setStrokeWidth(2.0f);
        this.k.setColor(-26624);
        canvas.drawRect(bounds.left, bounds.top, bounds.right, bounds.bottom, this.k);
        this.k.setStyle(Paint.Style.FILL);
        this.k.setColor(c(this.f21492c, this.d, this.g));
        canvas.drawRect(bounds.left, bounds.top, bounds.right, bounds.bottom, this.k);
        this.k.setStyle(Paint.Style.FILL);
        this.k.setStrokeWidth(0.0f);
        this.k.setColor(-1);
        this.r = this.o;
        this.s = this.p;
        String str = this.f21491b;
        if (str != null) {
            b(canvas, "IDs: %s, %s", this.f21490a, str);
        } else {
            b(canvas, "ID: %s", this.f21490a);
        }
        b(canvas, "D: %dx%d", Integer.valueOf(bounds.width()), Integer.valueOf(bounds.height()));
        b(canvas, "I: %dx%d", Integer.valueOf(this.f21492c), Integer.valueOf(this.d));
        b(canvas, "I: %d KiB", Integer.valueOf(this.e / 1024));
        String str2 = this.f;
        if (str2 != null) {
            b(canvas, "i format: %s", str2);
        }
        int i = this.h;
        if (i > 0) {
            b(canvas, "anim: f %d, l %d", Integer.valueOf(i), Integer.valueOf(this.i));
        }
        vb3.b bVar = this.g;
        if (bVar != null) {
            b(canvas, "scale: %s", bVar);
        }
        long j = this.t;
        if (j >= 0) {
            b(canvas, "t: %d ms", Long.valueOf(j));
        }
        String str3 = this.u;
        if (str3 != null) {
            b(canvas, "origin: %s", str3);
        }
    }

    public void e() {
        this.f21492c = -1;
        this.d = -1;
        this.e = -1;
        this.h = -1;
        this.i = -1;
        this.f = null;
        f(null);
        this.t = -1L;
        this.u = null;
        invalidateSelf();
    }

    public void f(@Nullable String str) {
        if (str == null) {
            str = "none";
        }
        this.f21490a = str;
        invalidateSelf();
    }

    public void g(int i, int i2) {
        this.f21492c = i;
        this.d = i2;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public void h(int i) {
        this.e = i;
    }

    public void i(String str) {
        this.u = str;
        invalidateSelf();
    }

    public void j(vb3.b bVar) {
        this.g = bVar;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        d(rect, 9, 8);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
