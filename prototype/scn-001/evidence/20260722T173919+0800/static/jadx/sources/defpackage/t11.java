package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.view.animation.LinearInterpolator;

/* JADX INFO: loaded from: classes3.dex */
public class t11 extends xn3 {
    private boolean G = false;

    private class a extends r43 {
        a() {
            setAlpha(0);
            A(-180);
        }

        @Override // defpackage.vn3
        public ValueAnimator r() {
            float[] fArr = {0.0f, 0.1f, 0.25f, 0.75f, 0.9f, 1.0f};
            return new wn3(this).a(fArr, 0, 0, 255, 255, 0, 0).j(fArr, -180, -180, 0, 0, 0, 0).k(fArr, 0, 0, 0, 0, 180, 180).c(2400L).h(new LinearInterpolator()).b();
        }
    }

    @Override // defpackage.xn3
    public void J(Canvas canvas) {
        Rect rectA = a(getBounds());
        for (int i = 0; i < L(); i++) {
            int iSave = canvas.save();
            canvas.rotate((i * 90) + 45, rectA.centerX(), rectA.centerY());
            K(i).draw(canvas);
            canvas.restoreToCount(iSave);
        }
    }

    @Override // defpackage.xn3
    public vn3[] O() {
        a[] aVarArr = new a[4];
        for (int i = 0; i < 4; i++) {
            a aVar = new a();
            aVarArr[i] = aVar;
            if (Build.VERSION.SDK_INT >= 24) {
                aVar.t(i * 300);
            } else {
                aVar.t((i * 300) - 1200);
            }
        }
        return aVarArr;
    }

    @Override // defpackage.xn3, defpackage.vn3, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        Rect rectA = a(rect);
        int iMin = Math.min(rectA.width(), rectA.height());
        if (this.G) {
            iMin = (int) Math.sqrt((iMin * iMin) / 2);
            int iWidth = (rectA.width() - iMin) / 2;
            int iHeight = (rectA.height() - iMin) / 2;
            rectA = new Rect(rectA.left + iWidth, rectA.top + iHeight, rectA.right - iWidth, rectA.bottom - iHeight);
        }
        int i = iMin / 2;
        int i2 = rectA.left + i + 1;
        int i3 = rectA.top + i + 1;
        for (int i4 = 0; i4 < L(); i4++) {
            vn3 vn3VarK = K(i4);
            vn3VarK.v(rectA.left, rectA.top, i2, i3);
            vn3VarK.x(vn3VarK.d().right);
            vn3VarK.y(vn3VarK.d().bottom);
        }
    }
}
