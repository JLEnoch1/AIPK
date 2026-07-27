package c;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import defpackage.d45;
import defpackage.zx4;

/* JADX INFO: loaded from: classes.dex */
public class a extends View implements zx4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Paint f2336a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Paint f2337b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public RectF f2338c;
    public int d;

    public a(Context context) {
        super(context);
        this.d = 100;
        a();
    }

    public final void a() {
        Paint paint = new Paint(1);
        this.f2336a = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        this.f2336a.setStrokeWidth(d45.a(0.1f, getContext()));
        this.f2336a.setColor(-1);
        Paint paint2 = new Paint(1);
        this.f2337b = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        this.f2337b.setStrokeWidth(d45.a(2.0f, getContext()));
        this.f2337b.setColor(-1);
        this.f2338c = new RectF();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawArc(this.f2338c, 270.0f, (0 * 360.0f) / this.d, true, this.f2336a);
        canvas.drawCircle(getWidth() / 2, getHeight() / 2, (getWidth() / 2) - d45.a(4.0f, getContext()), this.f2337b);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int iA = d45.a(40.0f, getContext());
        setMeasuredDimension(iA, iA);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float fA = d45.a(4.0f, getContext());
        this.f2338c.set(fA, fA, i - r4, i2 - r4);
    }

    @Override // defpackage.zx4
    public void a(int i) {
        this.d = i;
    }
}
