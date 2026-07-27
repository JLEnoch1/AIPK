package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Rect;

/* JADX INFO: loaded from: classes3.dex */
public class k93 extends r43 {
    @Override // defpackage.vn3, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        w(a(rect));
    }

    @Override // defpackage.vn3
    public ValueAnimator r() {
        float[] fArr = {0.0f, 0.5f, 1.0f};
        return new wn3(this).j(fArr, 0, -180, -180).k(fArr, 0, 0, -180).c(1200L).d(fArr).b();
    }
}
