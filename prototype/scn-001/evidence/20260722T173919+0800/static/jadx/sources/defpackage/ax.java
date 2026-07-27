package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ax extends xn3 {
    @Override // defpackage.xn3
    public void J(Canvas canvas) {
        for (int i = 0; i < L(); i++) {
            vn3 vn3VarK = K(i);
            int iSave = canvas.save();
            canvas.rotate((i * 360) / L(), getBounds().centerX(), getBounds().centerY());
            vn3VarK.draw(canvas);
            canvas.restoreToCount(iSave);
        }
    }

    @Override // defpackage.xn3, defpackage.vn3, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        Rect rectA = a(rect);
        int iWidth = (int) (((((double) rectA.width()) * 3.141592653589793d) / 3.5999999046325684d) / ((double) L()));
        int iCenterX = rectA.centerX() - iWidth;
        int iCenterX2 = rectA.centerX() + iWidth;
        for (int i = 0; i < L(); i++) {
            vn3 vn3VarK = K(i);
            int i2 = rectA.top;
            vn3VarK.v(iCenterX, i2, iCenterX2, (iWidth * 2) + i2);
        }
    }
}
