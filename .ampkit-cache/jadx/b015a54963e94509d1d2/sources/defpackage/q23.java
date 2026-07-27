package defpackage;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes3.dex */
public class q23 extends z83 {
    public q23() {
        C(0.0f);
    }

    @Override // defpackage.vn3
    public ValueAnimator r() {
        float[] fArr = {0.0f, 0.7f, 1.0f};
        wn3 wn3Var = new wn3(this);
        Float fValueOf = Float.valueOf(1.0f);
        return wn3Var.l(fArr, Float.valueOf(0.0f), fValueOf, fValueOf).a(fArr, 255, 178, 0).c(1000L).h(it1.b(0.21f, 0.53f, 0.56f, 0.8f, fArr)).b();
    }
}
