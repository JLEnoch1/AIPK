package com.secret.prettyhezi.controls;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Movie;
import android.os.SystemClock;
import android.view.View;
import java.io.FileInputStream;

/* JADX INFO: loaded from: classes.dex */
public class k extends View {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Movie f8483b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f8484c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f8485d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f8486e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f8487f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f8488g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile boolean f8489h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    b f8490i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    b f8491j;

    class a implements b {
        a() {
        }

        @Override // com.secret.prettyhezi.controls.k.b
        public void a() {
            k.this.a();
        }
    }

    public interface b {
        void a();
    }

    public k(Context context) {
        this(context, null);
        this.f8490i = this.f8491j;
    }

    private void c(Canvas canvas) {
        this.f8483b.setTime(this.f8485d);
        canvas.save();
        canvas.scale(this.f8486e, this.f8487f);
        this.f8483b.draw(canvas, 0.0f, 0.0f);
        canvas.restore();
    }

    private void d() {
        if (this.f8488g) {
            postInvalidateOnAnimation();
        }
    }

    private boolean e() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (this.f8484c == 0) {
            this.f8484c = jUptimeMillis;
        }
        int iDuration = this.f8483b.duration();
        if (iDuration == 0) {
            iDuration = 1000;
        }
        long j6 = this.f8484c;
        long j7 = jUptimeMillis - j6;
        long j8 = iDuration;
        if (j7 < j8) {
            this.f8485d = (int) j7;
            return false;
        }
        this.f8484c = j6 + j8;
        this.f8485d = iDuration - 1;
        return true;
    }

    public void a() {
        this.f8485d = 0;
        b();
    }

    public void b() {
        this.f8489h = false;
        this.f8484c = SystemClock.uptimeMillis() - ((long) this.f8485d);
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.f8483b != null) {
            try {
                if (this.f8489h) {
                    c(canvas);
                } else if (e()) {
                    c(canvas);
                    this.f8490i.a();
                } else {
                    c(canvas);
                    d();
                }
            } catch (Exception e6) {
                e6.printStackTrace();
            }
        }
    }

    @Override // android.view.View
    protected void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        super.onLayout(z5, i6, i7, i8, i9);
        this.f8488g = getVisibility() == 0;
    }

    @Override // android.view.View
    protected void onMeasure(int i6, int i7) {
        int size;
        Movie movie = this.f8483b;
        if (movie == null) {
            setMeasuredDimension(getSuggestedMinimumWidth(), getSuggestedMinimumHeight());
            return;
        }
        int iWidth = movie.width();
        int iHeight = this.f8483b.height();
        this.f8486e = 1.0f;
        int size2 = 0;
        if (View.MeasureSpec.getMode(i6) != 0) {
            size = View.MeasureSpec.getSize(i6);
            this.f8486e = size / iWidth;
        } else {
            size = 0;
        }
        this.f8487f = 1.0f;
        if (View.MeasureSpec.getMode(i7) != 0) {
            size2 = View.MeasureSpec.getSize(i7);
            this.f8487f = size2 / iHeight;
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    public void onScreenStateChanged(int i6) {
        super.onScreenStateChanged(i6);
        this.f8488g = i6 == 1;
        d();
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i6) {
        super.onVisibilityChanged(view, i6);
        this.f8488g = i6 == 0;
        d();
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i6) {
        super.onWindowVisibilityChanged(i6);
        this.f8488g = i6 == 0;
        d();
    }

    public void setGifPath(String str) {
        try {
            this.f8483b = Movie.decodeStream(new FileInputStream(str));
        } catch (Exception unused) {
        }
        requestLayout();
    }

    public void setGifResource(int i6) {
        this.f8483b = Movie.decodeStream(getResources().openRawResource(i6));
        requestLayout();
    }

    public k(Context context, b bVar) {
        super(context);
        this.f8485d = 0;
        this.f8488g = true;
        this.f8489h = false;
        this.f8491j = new a();
        setLayerType(1, null);
        this.f8490i = bVar;
    }

    public void setGifResource(String str) {
        try {
            this.f8483b = Movie.decodeStream(getResources().getAssets().open(str));
        } catch (Exception unused) {
        }
        requestLayout();
    }
}
