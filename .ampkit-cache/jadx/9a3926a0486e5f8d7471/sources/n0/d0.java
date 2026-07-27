package n0;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
abstract class d0 extends m0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static boolean f12297e = true;

    d0() {
    }

    @Override // n0.m0
    public void a(View view) {
    }

    @Override // n0.m0
    public float c(View view) {
        if (f12297e) {
            try {
                return view.getTransitionAlpha();
            } catch (NoSuchMethodError unused) {
                f12297e = false;
            }
        }
        return view.getAlpha();
    }

    @Override // n0.m0
    public void d(View view) {
    }

    @Override // n0.m0
    public void f(View view, float f6) {
        if (f12297e) {
            try {
                view.setTransitionAlpha(f6);
                return;
            } catch (NoSuchMethodError unused) {
                f12297e = false;
            }
        }
        view.setAlpha(f6);
    }
}
