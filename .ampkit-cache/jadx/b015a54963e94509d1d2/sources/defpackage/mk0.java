package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;

/* JADX INFO: loaded from: classes3.dex */
public class mk0 extends xn3 {

    private class a extends bx {
        a() {
            setAlpha(153);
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
}
