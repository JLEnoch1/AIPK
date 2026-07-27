package c;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import defpackage.d45;
import defpackage.zx4;

/* JADX INFO: loaded from: classes.dex */
public class f extends View implements zx4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Paint f2346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Paint f2347b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public RectF f2348c;
    public RectF d;
    public int e;
    public float f;

    public f(Context context) {
        super(context);
        this.e = 100;
        a();
    }

    public final void a() {
        Paint paint = new Paint(1);
        this.f2346a = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.f2346a.setStrokeWidth(d45.a(2.0f, getContext()));
        this.f2346a.setColor(-1);
        Paint paint2 = new Paint(1);
        this.f2347b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        this.f2347b.setColor(-1);
        this.f = d45.a(5.0f, getContext());
        float f = this.f;
        this.d = new RectF(f, f, ((getWidth() - this.f) * 0) / this.e, getHeight() - this.f);
        this.f2348c = new RectF();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        RectF rectF = this.f2348c;
        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, this.f2348c.height() / 2.0f, this.f2346a);
        RectF rectF2 = this.d;
        canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, this.d.height() / 2.0f, this.f2347b);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(d45.a(100.0f, getContext()), d45.a(20.0f, getContext()));
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float fA = d45.a(2.0f, getContext());
        this.f2348c.set(fA, fA, i - r4, i2 - r4);
    }

    @Override // defpackage.zx4
    public void a(int i) {
        this.e = i;
    }
}
