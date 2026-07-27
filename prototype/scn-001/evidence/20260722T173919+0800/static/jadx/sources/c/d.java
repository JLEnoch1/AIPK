package c;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import defpackage.d45;
import defpackage.zx4;

/* JADX INFO: loaded from: classes.dex */
public class d extends View implements zx4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Paint f2343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Paint f2344b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public RectF f2345c;
    public int d;

    public d(Context context) {
        super(context);
        this.d = 100;
        a();
    }

    public final void a() {
        Paint paint = new Paint(1);
        this.f2343a = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.f2343a.setStrokeWidth(d45.a(3.0f, getContext()));
        this.f2343a.setColor(-1);
        Paint paint2 = new Paint(1);
        this.f2344b = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        this.f2344b.setStrokeWidth(d45.a(3.0f, getContext()));
        this.f2344b.setColor(1151245982);
        this.f2345c = new RectF();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float f = (0 * 360.0f) / this.d;
        canvas.drawArc(this.f2345c, 270.0f, f, false, this.f2343a);
        canvas.drawArc(this.f2345c, f + 270.0f, 360.0f - f, false, this.f2344b);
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
        this.f2345c.set(fA, fA, i - r4, i2 - r4);
    }

    @Override // defpackage.zx4
    public void a(int i) {
        this.d = i;
    }
}
