package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;

/* JADX INFO: loaded from: classes3.dex */
public abstract class mi3 extends vn3 {
    private Paint E;
    private int F;
    private int G;

    public mi3() {
        u(-1);
        Paint paint = new Paint();
        this.E = paint;
        paint.setAntiAlias(true);
        this.E.setColor(this.F);
    }

    private void K() {
        int alpha = getAlpha();
        int i = this.G;
        this.F = ((((i >>> 24) * (alpha + (alpha >> 7))) >> 8) << 24) | ((i << 8) >>> 8);
    }

    public abstract void J(Canvas canvas, Paint paint);

    @Override // defpackage.vn3
    protected final void b(Canvas canvas) {
        this.E.setColor(this.F);
        J(canvas, this.E);
    }

    @Override // defpackage.vn3
    public int c() {
        return this.G;
    }

    @Override // defpackage.vn3, android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        super.setAlpha(i);
        K();
    }

    @Override // defpackage.vn3, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.E.setColorFilter(colorFilter);
    }

    @Override // defpackage.vn3
    public void u(int i) {
        this.G = i;
        K();
    }
}
