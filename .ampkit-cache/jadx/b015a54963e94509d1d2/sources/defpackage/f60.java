package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Rect;

/* JADX INFO: loaded from: classes3.dex */
public class f60 extends xn3 {

    private class b extends r43 {
        private b() {
        }

        @Override // defpackage.vn3
        public ValueAnimator r() {
            float[] fArr = {0.0f, 0.35f, 0.7f, 1.0f};
            wn3 wn3Var = new wn3(this);
            Float fValueOf = Float.valueOf(1.0f);
            return wn3Var.l(fArr, fValueOf, Float.valueOf(0.0f), fValueOf, fValueOf).c(1300L).d(fArr).b();
        }
    }

    @Override // defpackage.xn3
    public vn3[] O() {
        int[] iArr = {200, 300, 400, 100, 200, 300, 0, 100, 200};
        b[] bVarArr = new b[9];
        for (int i = 0; i < 9; i++) {
            b bVar = new b();
            bVarArr[i] = bVar;
            bVar.t(iArr[i]);
        }
        return bVarArr;
    }

    @Override // defpackage.xn3, defpackage.vn3, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        Rect rectA = a(rect);
        int iWidth = (int) (rectA.width() * 0.33f);
        int iHeight = (int) (rectA.height() * 0.33f);
        for (int i = 0; i < L(); i++) {
            int i2 = rectA.left + ((i % 3) * iWidth);
            int i3 = rectA.top + ((i / 3) * iHeight);
            K(i).v(i2, i3, i2 + iWidth, i3 + iHeight);
        }
    }
}
