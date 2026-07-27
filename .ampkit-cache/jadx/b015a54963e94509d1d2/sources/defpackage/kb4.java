package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.os.Build;

/* JADX INFO: loaded from: classes3.dex */
public class kb4 extends xn3 {

    private class a extends r43 {
        a() {
            E(0.4f);
        }

        @Override // defpackage.vn3
        public ValueAnimator r() {
            float[] fArr = {0.0f, 0.2f, 0.4f, 1.0f};
            wn3 wn3Var = new wn3(this);
            Float fValueOf = Float.valueOf(0.4f);
            return wn3Var.m(fArr, fValueOf, Float.valueOf(1.0f), fValueOf, fValueOf).c(1200L).d(fArr).b();
        }
    }

    @Override // defpackage.xn3
    public vn3[] O() {
        a[] aVarArr = new a[5];
        for (int i = 0; i < 5; i++) {
            a aVar = new a();
            aVarArr[i] = aVar;
            if (Build.VERSION.SDK_INT >= 24) {
                aVar.t((i * 100) + 600);
            } else {
                aVar.t((i * 100) - 1200);
            }
        }
        return aVarArr;
    }

    @Override // defpackage.xn3, defpackage.vn3, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        Rect rectA = a(rect);
        int iWidth = rectA.width() / L();
        int iWidth2 = ((rectA.width() / 5) * 3) / 5;
        for (int i = 0; i < L(); i++) {
            vn3 vn3VarK = K(i);
            int i2 = rectA.left + (i * iWidth) + (iWidth / 5);
            vn3VarK.v(i2, rectA.top, i2 + iWidth2, rectA.bottom);
        }
    }
}
