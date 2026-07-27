package defpackage;

import android.os.SystemClock;
import com.bykv.vk.component.ttvideo.player.C;
import java.io.Closeable;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class bh6 implements Closeable {
    private static final Map h = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2118b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private double f2119c;
    private long d;
    private long e;
    private long f;
    private long g;

    private bh6(String str) {
        this.f = 2147483647L;
        this.g = -2147483648L;
        this.f2117a = str;
    }

    public static bh6 A(String str) {
        fj6.a();
        if (!fj6.b()) {
            return xg6.i;
        }
        Map map = h;
        if (map.get("detectorTaskWithResource#run") == null) {
            map.put("detectorTaskWithResource#run", new bh6("detectorTaskWithResource#run"));
        }
        return (bh6) map.get("detectorTaskWithResource#run");
    }

    private final void h() {
        this.f2118b = 0;
        this.f2119c = 0.0d;
        this.d = 0L;
        this.f = 2147483647L;
        this.g = -2147483648L;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        long j = this.d;
        if (j == 0) {
            throw new IllegalStateException("Did you forget to call start()?");
        }
        w(j);
    }

    public bh6 q() {
        this.d = SystemClock.elapsedRealtimeNanos() / 1000;
        return this;
    }

    public void r(long j) {
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos() / 1000;
        long j2 = this.e;
        if (j2 != 0 && jElapsedRealtimeNanos - j2 >= C.MICROS_PER_SECOND) {
            h();
        }
        this.e = jElapsedRealtimeNanos;
        this.f2118b++;
        this.f2119c += j;
        this.f = Math.min(this.f, j);
        this.g = Math.max(this.g, j);
        if (this.f2118b % 50 == 0) {
            String.format(Locale.US, "[%s] cur=%dus, counts=%d, min=%dus, max=%dus, avg=%dus", this.f2117a, Long.valueOf(j), Integer.valueOf(this.f2118b), Long.valueOf(this.f), Long.valueOf(this.g), Integer.valueOf((int) (this.f2119c / ((double) this.f2118b))));
            fj6.a();
        }
        if (this.f2118b % 500 == 0) {
            h();
        }
    }

    public void w(long j) {
        r((SystemClock.elapsedRealtimeNanos() / 1000) - j);
    }
}
