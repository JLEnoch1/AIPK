package v2;

import android.animation.TimeInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final TimeInterpolator f14086a = new LinearInterpolator();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final TimeInterpolator f14087b = new j0.b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final TimeInterpolator f14088c = new j0.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final TimeInterpolator f14089d = new j0.c();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final TimeInterpolator f14090e = new DecelerateInterpolator();

    public static float a(float f6, float f7, float f8) {
        return f6 + (f8 * (f7 - f6));
    }

    public static float b(float f6, float f7, float f8, float f9, float f10) {
        return f10 < f8 ? f6 : f10 > f9 ? f7 : a(f6, f7, (f10 - f8) / (f9 - f8));
    }
}
