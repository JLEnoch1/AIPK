package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes3.dex */
public class xo2 extends z11 {
    final Matrix e;
    private int f;
    private int g;
    private final Matrix h;
    private final RectF i;

    public xo2(Drawable drawable, int i, int i2) {
        super(drawable);
        this.h = new Matrix();
        this.i = new RectF();
        kz2.b(i % 90 == 0);
        kz2.b(i2 >= 0 && i2 <= 8);
        this.e = new Matrix();
        this.f = i;
        this.g = i2;
    }

    @Override // defpackage.z11, defpackage.zz3
    public void c(Matrix matrix) {
        m(matrix);
        if (this.e.isIdentity()) {
            return;
        }
        matrix.preConcat(this.e);
    }

    @Override // defpackage.z11, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        int i;
        if (this.f <= 0 && ((i = this.g) == 0 || i == 1)) {
            super.draw(canvas);
            return;
        }
        int iSave = canvas.save();
        canvas.concat(this.e);
        super.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // defpackage.z11, android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        int i = this.g;
        return (i == 5 || i == 7 || this.f % 180 != 0) ? super.getIntrinsicWidth() : super.getIntrinsicHeight();
    }

    @Override // defpackage.z11, android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        int i = this.g;
        return (i == 5 || i == 7 || this.f % 180 != 0) ? super.getIntrinsicHeight() : super.getIntrinsicWidth();
    }

    @Override // defpackage.z11, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        int i;
        Drawable current = getCurrent();
        int i2 = this.f;
        if (i2 <= 0 && ((i = this.g) == 0 || i == 1)) {
            current.setBounds(rect);
            return;
        }
        int i3 = this.g;
        if (i3 == 2) {
            this.e.setScale(-1.0f, 1.0f);
        } else if (i3 == 7) {
            this.e.setRotate(270.0f, rect.centerX(), rect.centerY());
            this.e.postScale(-1.0f, 1.0f);
        } else if (i3 == 4) {
            this.e.setScale(1.0f, -1.0f);
        } else if (i3 != 5) {
            this.e.setRotate(i2, rect.centerX(), rect.centerY());
        } else {
            this.e.setRotate(270.0f, rect.centerX(), rect.centerY());
            this.e.postScale(1.0f, -1.0f);
        }
        this.h.reset();
        this.e.invert(this.h);
        this.i.set(rect);
        this.h.mapRect(this.i);
        RectF rectF = this.i;
        current.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
    }
}
