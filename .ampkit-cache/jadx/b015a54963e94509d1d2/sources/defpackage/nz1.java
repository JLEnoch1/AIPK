package defpackage;

import android.annotation.TargetApi;
import android.os.SystemClock;

/* JADX INFO: loaded from: classes2.dex */
public final class nz1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final double f24687a = 1.0d / Math.pow(10.0d, 6.0d);

    public static double a(long j) {
        return (b() - j) * f24687a;
    }

    @TargetApi(17)
    public static long b() {
        return SystemClock.elapsedRealtimeNanos();
    }
}
