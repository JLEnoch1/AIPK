package defpackage;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes3.dex */
public class p23 extends bx {
    public p23() {
        C(0.0f);
    }

    @Override // defpackage.vn3
    public ValueAnimator r() {
        float[] fArr = {0.0f, 1.0f};
        return new wn3(this).l(fArr, Float.valueOf(0.0f), Float.valueOf(1.0f)).a(fArr, 255, 0).c(1000L).d(fArr).b();
    }
}
