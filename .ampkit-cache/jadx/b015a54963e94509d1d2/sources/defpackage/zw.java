package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;

/* JADX INFO: loaded from: classes3.dex */
public class zw extends ax {

    private class a extends bx {
        a() {
            C(0.0f);
        }

        @Override // defpackage.vn3
        public ValueAnimator r() {
            float[] fArr = {0.0f, 0.5f, 1.0f};
            wn3 wn3Var = new wn3(this);
            Float fValueOf = Float.valueOf(0.0f);
            return wn3Var.l(fArr, fValueOf, Float.valueOf(1.0f), fValueOf).c(1200L).d(fArr).b();
        }
    }

    @Override // defpackage.xn3
    public vn3[] O() {
        a[] aVarArr = new a[12];
        for (int i = 0; i < 12; i++) {
            a aVar = new a();
            aVarArr[i] = aVar;
            if (Build.VERSION.SDK_INT >= 24) {
                aVar.t(i * 100);
            } else {
                aVar.t((i * 100) - 1200);
            }
        }
        return aVarArr;
    }
}
