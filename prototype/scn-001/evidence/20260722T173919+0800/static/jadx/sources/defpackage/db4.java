package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.os.Build;

/* JADX INFO: loaded from: classes3.dex */
public class db4 extends xn3 {

    private class a extends r43 {
        int H;

        public a(int i) {
            this.H = i;
        }

        @Override // defpackage.vn3
        public ValueAnimator r() {
            float[] fArr = {0.0f, 0.25f, 0.5f, 0.51f, 0.75f, 1.0f};
            wn3 wn3VarI = new wn3(this).i(fArr, 0, -90, -179, -180, -270, -360);
            Float fValueOf = Float.valueOf(0.0f);
            Float fValueOf2 = Float.valueOf(0.75f);
            wn3 wn3VarP = wn3VarI.o(fArr, fValueOf, fValueOf2, fValueOf2, fValueOf2, fValueOf, fValueOf).p(fArr, fValueOf, fValueOf, fValueOf2, fValueOf2, fValueOf2, fValueOf);
            Float fValueOf3 = Float.valueOf(1.0f);
            Float fValueOf4 = Float.valueOf(0.5f);
            wn3 wn3VarD = wn3VarP.l(fArr, fValueOf3, fValueOf4, fValueOf3, fValueOf3, fValueOf4, fValueOf3).c(1800L).d(fArr);
            if (Build.VERSION.SDK_INT >= 24) {
                wn3VarD.n(this.H);
            }
            return wn3VarD.b();
        }
    }

    @Override // defpackage.xn3
    public void N(vn3... vn3VarArr) {
        super.N(vn3VarArr);
        if (Build.VERSION.SDK_INT < 24) {
            vn3VarArr[1].t(-900);
        }
    }

    @Override // defpackage.xn3
    public vn3[] O() {
        return new vn3[]{new a(0), new a(3)};
    }

    @Override // defpackage.xn3, defpackage.vn3, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Rect rectA = a(rect);
        super.onBoundsChange(rectA);
        for (int i = 0; i < L(); i++) {
            vn3 vn3VarK = K(i);
            int i2 = rectA.left;
            vn3VarK.v(i2, rectA.top, (rectA.width() / 4) + i2, rectA.top + (rectA.height() / 4));
        }
    }
}
