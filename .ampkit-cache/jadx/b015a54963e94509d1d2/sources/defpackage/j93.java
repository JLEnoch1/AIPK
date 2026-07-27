package defpackage;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes3.dex */
public class j93 extends bx {
    @Override // defpackage.vn3
    public ValueAnimator r() {
        float[] fArr = {0.0f, 0.5f, 1.0f};
        return new wn3(this).j(fArr, 0, -180, -180).k(fArr, 0, 0, -180).c(1200L).d(fArr).b();
    }
}
