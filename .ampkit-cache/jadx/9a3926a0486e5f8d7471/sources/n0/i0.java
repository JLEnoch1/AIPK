package n0;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
class i0 extends g0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static boolean f12316h = true;

    i0() {
    }

    @Override // n0.m0
    public void e(View view, int i6, int i7, int i8, int i9) {
        if (f12316h) {
            try {
                view.setLeftTopRightBottom(i6, i7, i8, i9);
            } catch (NoSuchMethodError unused) {
                f12316h = false;
            }
        }
    }
}
