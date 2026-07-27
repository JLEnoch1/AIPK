package defpackage;

import android.animation.TimeInterpolator;
import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes3.dex */
public class it1 implements Interpolator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TimeInterpolator f22855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float[] f22856b;

    public it1(TimeInterpolator timeInterpolator, float... fArr) {
        this.f22855a = timeInterpolator;
        this.f22856b = fArr;
    }

    public static it1 a(float... fArr) {
        it1 it1Var = new it1(dn0.a(), new float[0]);
        it1Var.c(fArr);
        return it1Var;
    }

    public static it1 b(float f, float f2, float f3, float f4, float... fArr) {
        it1 it1Var = new it1(jq2.a(f, f2, f3, f4), new float[0]);
        it1Var.c(fArr);
        return it1Var;
    }

    public void c(float... fArr) {
        this.f22856b = fArr;
    }

    @Override // android.animation.TimeInterpolator
    public synchronized float getInterpolation(float f) {
        if (this.f22856b.length > 1) {
            int i = 0;
            while (true) {
                float[] fArr = this.f22856b;
                if (i >= fArr.length - 1) {
                    break;
                }
                float f2 = fArr[i];
                i++;
                float f3 = fArr[i];
                float f4 = f3 - f2;
                if (f >= f2 && f <= f3) {
                    return f2 + (this.f22855a.getInterpolation((f - f2) / f4) * f4);
                }
            }
        }
        return this.f22855a.getInterpolation(f);
    }
}
