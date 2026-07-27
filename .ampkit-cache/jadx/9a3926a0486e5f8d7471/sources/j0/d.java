package j0;

import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes.dex */
abstract class d implements Interpolator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float[] f11354a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f11355b;

    protected d(float[] fArr) {
        this.f11354a = fArr;
        this.f11355b = 1.0f / (fArr.length - 1);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f6) {
        if (f6 >= 1.0f) {
            return 1.0f;
        }
        if (f6 <= 0.0f) {
            return 0.0f;
        }
        float[] fArr = this.f11354a;
        int iMin = Math.min((int) ((fArr.length - 1) * f6), fArr.length - 2);
        float f7 = this.f11355b;
        float f8 = (f6 - (iMin * f7)) / f7;
        float[] fArr2 = this.f11354a;
        float f9 = fArr2[iMin];
        return f9 + (f8 * (fArr2[iMin + 1] - f9));
    }
}
