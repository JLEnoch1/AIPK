package n0;

import android.graphics.Matrix;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
class g0 extends d0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static boolean f12312f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static boolean f12313g = true;

    g0() {
    }

    @Override // n0.m0
    public void h(View view, Matrix matrix) {
        if (f12312f) {
            try {
                view.transformMatrixToGlobal(matrix);
            } catch (NoSuchMethodError unused) {
                f12312f = false;
            }
        }
    }

    @Override // n0.m0
    public void i(View view, Matrix matrix) {
        if (f12313g) {
            try {
                view.transformMatrixToLocal(matrix);
            } catch (NoSuchMethodError unused) {
                f12313g = false;
            }
        }
    }
}
