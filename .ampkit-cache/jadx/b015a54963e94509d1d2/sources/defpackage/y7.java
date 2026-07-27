package defpackage;

import android.annotation.SuppressLint;
import android.os.SystemClock;
import android.system.Os;
import android.system.OsConstants;
import com.bykv.vk.component.ttvideo.player.C;
import io.sentry.SentryLevel;
import java.io.File;
import java.io.IOException;
import java.util.regex.Pattern;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class y7 implements ag1 {
    private final mf1 h;
    private final iq i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f28313a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f28314b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f28315c = 1;
    private long d = 1;
    private final long e = C.NANOS_PER_SECOND;
    private double f = 1.0E9d / 1;
    private final File g = new File("/proc/self/stat");
    private boolean j = false;
    private final Pattern k = Pattern.compile("[\n\t\r ]");

    public y7(mf1 mf1Var, iq iqVar) {
        this.h = (mf1) tl2.c(mf1Var, "Logger is required.");
        this.i = (iq) tl2.c(iqVar, "BuildInfoProvider is required.");
    }

    private long e() {
        String strC;
        try {
            strC = mw0.c(this.g);
        } catch (IOException e) {
            this.j = false;
            this.h.b(SentryLevel.WARNING, "Unable to read /proc/self/stat file. Disabling cpu collection.", e);
            strC = null;
        }
        if (strC != null) {
            String[] strArrSplit = this.k.split(strC.trim());
            try {
                long j = Long.parseLong(strArrSplit[13]);
                long j2 = Long.parseLong(strArrSplit[14]);
                return (long) ((j + j2 + Long.parseLong(strArrSplit[15]) + Long.parseLong(strArrSplit[16])) * this.f);
            } catch (ArrayIndexOutOfBoundsException | NumberFormatException e2) {
                this.h.b(SentryLevel.ERROR, "Error parsing /proc/self/stat file.", e2);
            }
        }
        return 0L;
    }

    @Override // defpackage.ag1
    @SuppressLint({"NewApi"})
    public void c() {
        if (this.i.d() < 21) {
            this.j = false;
            return;
        }
        this.j = true;
        this.f28315c = Os.sysconf(OsConstants._SC_CLK_TCK);
        this.d = Os.sysconf(OsConstants._SC_NPROCESSORS_CONF);
        this.f = 1.0E9d / this.f28315c;
        this.f28314b = e();
    }

    @Override // defpackage.ag1
    @SuppressLint({"NewApi"})
    public void d(tr2 tr2Var) {
        if (this.i.d() < 21 || !this.j) {
            return;
        }
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        long j = jElapsedRealtimeNanos - this.f28313a;
        this.f28313a = jElapsedRealtimeNanos;
        long jE = e();
        long j2 = jE - this.f28314b;
        this.f28314b = jE;
        tr2Var.a(new l50(System.currentTimeMillis(), ((j2 / j) / this.d) * 100.0d));
    }
}
