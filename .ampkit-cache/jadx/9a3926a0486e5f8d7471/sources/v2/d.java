package v2;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f14093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f14094b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TimeInterpolator f14095c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f14096d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f14097e;

    public d(long j6, long j7) {
        this.f14095c = null;
        this.f14096d = 0;
        this.f14097e = 1;
        this.f14093a = j6;
        this.f14094b = j7;
    }

    static d a(ValueAnimator valueAnimator) {
        d dVar = new d(valueAnimator.getStartDelay(), valueAnimator.getDuration(), e(valueAnimator));
        dVar.f14096d = valueAnimator.getRepeatCount();
        dVar.f14097e = valueAnimator.getRepeatMode();
        return dVar;
    }

    private static TimeInterpolator e(ValueAnimator valueAnimator) {
        TimeInterpolator interpolator = valueAnimator.getInterpolator();
        return ((interpolator instanceof AccelerateDecelerateInterpolator) || interpolator == null) ? a.f14087b : interpolator instanceof AccelerateInterpolator ? a.f14088c : interpolator instanceof DecelerateInterpolator ? a.f14089d : interpolator;
    }

    public long b() {
        return this.f14093a;
    }

    public long c() {
        return this.f14094b;
    }

    public TimeInterpolator d() {
        TimeInterpolator timeInterpolator = this.f14095c;
        return timeInterpolator != null ? timeInterpolator : a.f14087b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (b() == dVar.b() && c() == dVar.c() && f() == dVar.f() && g() == dVar.g()) {
            return d().getClass().equals(dVar.d().getClass());
        }
        return false;
    }

    public int f() {
        return this.f14096d;
    }

    public int g() {
        return this.f14097e;
    }

    public int hashCode() {
        return (((((((((int) (b() ^ (b() >>> 32))) * 31) + ((int) (c() ^ (c() >>> 32)))) * 31) + d().getClass().hashCode()) * 31) + f()) * 31) + g();
    }

    public String toString() {
        return '\n' + getClass().getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " delay: " + b() + " duration: " + c() + " interpolator: " + d().getClass() + " repeatCount: " + f() + " repeatMode: " + g() + "}\n";
    }

    public d(long j6, long j7, TimeInterpolator timeInterpolator) {
        this.f14096d = 0;
        this.f14097e = 1;
        this.f14093a = j6;
        this.f14094b = j7;
        this.f14095c = timeInterpolator;
    }
}
