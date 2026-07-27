package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.os.Build;
import android.view.animation.LinearInterpolator;

/* JADX INFO: loaded from: classes3.dex */
public class jw extends xn3 {

    private class a extends bx {
        a() {
            C(0.0f);
        }

        @Override // defpackage.vn3
        public ValueAnimator r() {
            float[] fArr = {0.0f, 0.5f, 1.0f};
            wn3 wn3Var = new wn3(this);
            Float fValueOf = Float.valueOf(0.0f);
            return wn3Var.l(fArr, fValueOf, Float.valueOf(1.0f), fValueOf).c(2000L).d(fArr).b();
        }
    }

    @Override // defpackage.xn3
    public void N(vn3... vn3VarArr) {
        super.N(vn3VarArr);
        if (Build.VERSION.SDK_INT >= 24) {
            vn3VarArr[1].t(1000);
        } else {
            vn3VarArr[1].t(-1000);
        }
    }

    @Override // defpackage.xn3
    public vn3[] O() {
        return new vn3[]{new a(), new a()};
    }

    @Override // defpackage.xn3, defpackage.vn3, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        Rect rectA = a(rect);
        int iWidth = (int) (rectA.width() * 0.6f);
        vn3 vn3VarK = K(0);
        int i = rectA.right;
        int i2 = rectA.top;
        vn3VarK.v(i - iWidth, i2, i, i2 + iWidth);
        vn3 vn3VarK2 = K(1);
        int i3 = rectA.right;
        int i4 = rectA.bottom;
        vn3VarK2.v(i3 - iWidth, i4 - iWidth, i3, i4);
    }

    @Override // defpackage.xn3, defpackage.vn3
    public ValueAnimator r() {
        return new wn3(this).i(new float[]{0.0f, 1.0f}, 0, 360).c(2000L).h(new LinearInterpolator()).b();
    }
}
