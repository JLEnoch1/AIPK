package defpackage;

import android.content.Context;
import android.os.SystemClock;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.internal.MethodInvocation;
import com.google.android.gms.common.internal.TelemetryData;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes3.dex */
public final class dw6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final dt3 f20296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicLong f20297b = new AtomicLong(-1);

    @VisibleForTesting
    dw6(Context context, String str) {
        this.f20296a = ct3.b(context, et3.a().b("mlkit:vision").a());
    }

    public static dw6 a(Context context) {
        return new dw6(context, "mlkit:vision");
    }

    final /* synthetic */ void b(long j, Exception exc) {
        this.f20297b.set(j);
    }

    public final synchronized void c(int i, int i2, long j, long j2) {
        AtomicLong atomicLong = this.f20297b;
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (atomicLong.get() != -1 && jElapsedRealtime - this.f20297b.get() <= TimeUnit.MINUTES.toMillis(30L)) {
            return;
        }
        this.f20296a.a(new TelemetryData(0, Arrays.asList(new MethodInvocation(i, i2, 0, j, j2, null, null, 0, -1)))).d(new lm2() { // from class: cw6
            @Override // defpackage.lm2
            public final void onFailure(Exception exc) {
                this.f19957a.b(jElapsedRealtime, exc);
            }
        });
    }
}
