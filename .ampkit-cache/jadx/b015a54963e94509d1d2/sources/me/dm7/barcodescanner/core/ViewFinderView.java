package me.dm7.barcodescanner.core;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import defpackage.rg1;
import defpackage.xj0;

/* JADX INFO: loaded from: classes5.dex */
public class ViewFinderView extends View implements rg1 {
    private static final int[] p = {0, 64, 128, 192, 255, 192, 128, 64};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Rect f24186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f24187b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f24188c;
    private final int d;
    private final int e;
    private final int f;
    private final int g;
    protected Paint h;
    protected Paint i;
    protected Paint j;
    protected int k;
    protected boolean l;
    private boolean m;
    private float n;
    private int o;

    public ViewFinderView(Context context) {
        super(context);
        this.f24188c = getResources().getColor(R.color.viewfinder_laser);
        this.d = getResources().getColor(R.color.viewfinder_mask);
        this.e = getResources().getColor(R.color.viewfinder_border);
        this.f = getResources().getInteger(R.integer.viewfinder_border_width);
        this.g = getResources().getInteger(R.integer.viewfinder_border_length);
        this.o = 0;
        e();
    }

    private void e() {
        Paint paint = new Paint();
        this.h = paint;
        paint.setColor(this.f24188c);
        this.h.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint();
        this.i = paint2;
        paint2.setColor(this.d);
        Paint paint3 = new Paint();
        this.j = paint3;
        paint3.setColor(this.e);
        this.j.setStyle(Paint.Style.STROKE);
        this.j.setStrokeWidth(this.f);
        this.j.setAntiAlias(true);
        this.k = this.g;
    }

    @Override // defpackage.rg1
    public void a() {
        f();
        invalidate();
    }

    public void b(Canvas canvas) {
        Rect framingRect = getFramingRect();
        Paint paint = this.h;
        int[] iArr = p;
        paint.setAlpha(iArr[this.f24187b]);
        this.f24187b = (this.f24187b + 1) % iArr.length;
        int iHeight = (framingRect.height() / 2) + framingRect.top;
        canvas.drawRect(framingRect.left + 2, iHeight - 1, framingRect.right - 1, iHeight + 2, this.h);
        postInvalidateDelayed(80L, framingRect.left - 10, framingRect.top - 10, framingRect.right + 10, framingRect.bottom + 10);
    }

    public void c(Canvas canvas) {
        Rect framingRect = getFramingRect();
        Path path = new Path();
        path.moveTo(framingRect.left, framingRect.top + this.k);
        path.lineTo(framingRect.left, framingRect.top);
        path.lineTo(framingRect.left + this.k, framingRect.top);
        canvas.drawPath(path, this.j);
        path.moveTo(framingRect.right, framingRect.top + this.k);
        path.lineTo(framingRect.right, framingRect.top);
        path.lineTo(framingRect.right - this.k, framingRect.top);
        canvas.drawPath(path, this.j);
        path.moveTo(framingRect.right, framingRect.bottom - this.k);
        path.lineTo(framingRect.right, framingRect.bottom);
        path.lineTo(framingRect.right - this.k, framingRect.bottom);
        canvas.drawPath(path, this.j);
        path.moveTo(framingRect.left, framingRect.bottom - this.k);
        path.lineTo(framingRect.left, framingRect.bottom);
        path.lineTo(framingRect.left + this.k, framingRect.bottom);
        canvas.drawPath(path, this.j);
    }

    public void d(Canvas canvas) {
        int width = canvas.getWidth();
        int height = canvas.getHeight();
        Rect framingRect = getFramingRect();
        float f = width;
        canvas.drawRect(0.0f, 0.0f, f, framingRect.top, this.i);
        canvas.drawRect(0.0f, framingRect.top, framingRect.left, framingRect.bottom + 1, this.i);
        canvas.drawRect(framingRect.right + 1, framingRect.top, f, framingRect.bottom + 1, this.i);
        canvas.drawRect(0.0f, framingRect.bottom + 1, f, height, this.i);
    }

    public synchronized void f() {
        int width;
        int height;
        Point point = new Point(getWidth(), getHeight());
        int iA = xj0.a(getContext());
        if (this.l) {
            width = (int) ((iA != 1 ? getHeight() : getWidth()) * 0.625f);
            height = width;
        } else if (iA != 1) {
            int height2 = (int) (getHeight() * 0.625f);
            height = height2;
            width = (int) (height2 * 1.4f);
        } else {
            width = (int) (getWidth() * 0.75f);
            height = (int) (width * 0.75f);
        }
        if (width > getWidth()) {
            width = getWidth() - 50;
        }
        if (height > getHeight()) {
            height = getHeight() - 50;
        }
        int i = (point.x - width) / 2;
        int i2 = (point.y - height) / 2;
        int i3 = this.o;
        this.f24186a = new Rect(i + i3, i2 + i3, (i + width) - i3, (i2 + height) - i3);
    }

    @Override // defpackage.rg1
    public Rect getFramingRect() {
        return this.f24186a;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (getFramingRect() == null) {
            return;
        }
        d(canvas);
        c(canvas);
        if (this.m) {
            b(canvas);
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        f();
    }

    @Override // defpackage.rg1
    public void setBorderAlpha(float f) {
        this.n = f;
        this.j.setAlpha((int) (255.0f * f));
    }

    @Override // defpackage.rg1
    public void setBorderColor(int i) {
        this.j.setColor(i);
    }

    @Override // defpackage.rg1
    public void setBorderCornerRadius(int i) {
        this.j.setPathEffect(new CornerPathEffect(i));
    }

    @Override // defpackage.rg1
    public void setBorderCornerRounded(boolean z) {
        if (z) {
            this.j.setStrokeJoin(Paint.Join.ROUND);
        } else {
            this.j.setStrokeJoin(Paint.Join.BEVEL);
        }
    }

    @Override // defpackage.rg1
    public void setBorderLineLength(int i) {
        this.k = i;
    }

    @Override // defpackage.rg1
    public void setBorderStrokeWidth(int i) {
        this.j.setStrokeWidth(i);
    }

    @Override // defpackage.rg1
    public void setLaserColor(int i) {
        this.h.setColor(i);
    }

    @Override // defpackage.rg1
    public void setLaserEnabled(boolean z) {
        this.m = z;
    }

    @Override // defpackage.rg1
    public void setMaskColor(int i) {
        this.i.setColor(i);
    }

    @Override // defpackage.rg1
    public void setSquareViewFinder(boolean z) {
        this.l = z;
    }

    public void setViewFinderOffset(int i) {
        this.o = i;
    }
}
