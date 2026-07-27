package s0;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;

/* JADX INFO: loaded from: classes.dex */
public class b extends ColorDrawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f13351a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Paint f13352b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Paint f13353c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Paint f13354d;

    public b(int i6) {
        super(i6);
        this.f13352b = t0.d.c().e(Paint.Style.STROKE).d(this.f13351a).b(-6381922).a();
        this.f13353c = t0.d.c().e(Paint.Style.FILL).b(0).a();
        this.f13354d = t0.d.c().c(t0.d.b(26)).a();
    }

    @Override // android.graphics.drawable.ColorDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        canvas.drawColor(0);
        float width = canvas.getWidth() / 2.0f;
        float f6 = width / 8.0f;
        this.f13351a = f6;
        this.f13352b.setStrokeWidth(f6);
        this.f13353c.setColor(getColor());
        canvas.drawCircle(width, width, width - this.f13351a, this.f13354d);
        canvas.drawCircle(width, width, width - this.f13351a, this.f13353c);
        canvas.drawCircle(width, width, width - this.f13351a, this.f13352b);
    }

    @Override // android.graphics.drawable.ColorDrawable
    public void setColor(int i6) {
        super.setColor(i6);
        invalidateSelf();
    }
}
