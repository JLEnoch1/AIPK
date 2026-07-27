package com.zcy.android.lib.filepicker.preview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import com.zcy.android.lib.filepicker.R;

/* JADX INFO: loaded from: classes5.dex */
public class CircleProgressView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f19857a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Paint f19858b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f19859c;
    private int d;
    private float e;
    private float f;
    private RectF g;
    private float h;
    private String i;
    private Path j;
    private int k;
    private int l;
    private int m;
    private int n;
    private int o;
    private int p;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            CircleProgressView.a(CircleProgressView.this);
        }
    }

    public interface b {
    }

    public CircleProgressView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f19857a = 3;
        b();
    }

    static /* synthetic */ b a(CircleProgressView circleProgressView) {
        circleProgressView.getClass();
        return null;
    }

    private void b() {
        this.f19859c = -854795;
        this.d = -13026822;
        Paint paint = new Paint();
        this.f19858b = paint;
        paint.setAntiAlias(true);
        this.f19858b.setDither(true);
    }

    public float getProgress() {
        return this.h / 360.0f;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f19858b.setStyle(Paint.Style.STROKE);
        this.f19858b.setColor(this.f19859c);
        this.f19858b.setStrokeWidth(this.e);
        canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, this.f, this.f19858b);
        this.f19858b.setColor(this.d);
        canvas.drawArc(this.g, -90.0f, this.h, false, this.f19858b);
        if (this.h < 360.0f) {
            if (TextUtils.isEmpty(this.i)) {
                return;
            }
            canvas.translate(getWidth() / 2, getHeight() / 2);
            this.f19858b.setTextSize(R.dimen.dp14);
            float fMeasureText = this.f19858b.measureText(this.i);
            float fAbs = Math.abs(this.f19858b.ascent() + this.f19858b.descent()) / 2.0f;
            this.f19858b.setStyle(Paint.Style.FILL);
            canvas.drawText(this.i, (-fMeasureText) / 2.0f, fAbs, this.f19858b);
            return;
        }
        int i = this.o;
        if (i < this.n) {
            int i2 = this.f19857a;
            int i3 = i + i2;
            this.o = i3;
            if (i3 < this.m) {
                this.p += i2;
            } else {
                this.p -= i2;
            }
            invalidate();
        } else {
            postDelayed(new a(), 1500L);
        }
        this.j.lineTo(this.o, this.p);
        canvas.drawPath(this.j, this.f19858b);
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.f == 0.0f || this.j == null) {
            float width = getWidth();
            float f = 0.061f * width;
            this.e = f;
            this.f = (width - f) / 2.0f;
            float f2 = this.e;
            this.g = new RectF((f2 / 2.0f) + 0.0f, (f2 / 2.0f) + 0.0f, width - (f2 / 2.0f), width - (f2 / 2.0f));
            int width2 = (int) (((double) (getWidth() - this.e)) * 0.45d);
            int height = (int) (((double) (getHeight() - this.e)) * 0.32d);
            int width3 = (getWidth() - width2) / 2;
            this.k = width3;
            this.o = width3;
            int height2 = getHeight() / 2;
            this.l = height2;
            this.p = height2;
            this.m = (int) (((double) this.k) + (((double) width2) * 0.39d));
            this.n = getWidth() - ((getWidth() - width2) / 2);
            int height3 = (getHeight() - height) / 2;
            Path path = new Path();
            this.j = path;
            path.moveTo(this.k, this.l);
        }
    }

    public void setOnProgressListener(b bVar) {
    }

    public void setProgress(float f) {
        float f2 = f * 360.0f;
        this.h = f2;
        if (f2 >= 360.0f) {
            this.h = 360.0f;
        }
        this.i = ((int) (f * 100.0f)) + "%";
        invalidate();
    }
}
