package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;

/* JADX INFO: loaded from: classes3.dex */
public class wi extends z11 implements Runnable {
    private int e;
    private boolean f;
    float g;
    private boolean h;

    public wi(Drawable drawable, int i) {
        this(drawable, i, true);
    }

    private int q() {
        return (int) ((20.0f / this.e) * 360.0f);
    }

    private void r() {
        if (this.h) {
            return;
        }
        this.h = true;
        scheduleSelf(this, SystemClock.uptimeMillis() + 20);
    }

    @Override // defpackage.z11, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        int iSave = canvas.save();
        Rect bounds = getBounds();
        int i = bounds.right - bounds.left;
        int i2 = bounds.bottom - bounds.top;
        float f = this.g;
        if (!this.f) {
            f = 360.0f - f;
        }
        canvas.rotate(f, r3 + (i / 2), r1 + (i2 / 2));
        super.draw(canvas);
        canvas.restoreToCount(iSave);
        r();
    }

    @Override // java.lang.Runnable
    public void run() {
        this.h = false;
        this.g += q();
        invalidateSelf();
    }

    public wi(Drawable drawable, int i, boolean z) {
        super((Drawable) kz2.g(drawable));
        this.g = 0.0f;
        this.h = false;
        this.e = i;
        this.f = z;
    }
}
