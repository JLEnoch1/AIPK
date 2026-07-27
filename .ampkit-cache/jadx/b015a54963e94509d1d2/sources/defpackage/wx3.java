package defpackage;

import androidx.annotation.GuardedBy;
import androidx.core.location.LocationRequestCompat;
import com.bykv.vk.component.ttvideo.player.C;

/* JADX INFO: loaded from: classes3.dex */
public final class wx3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @GuardedBy("this")
    private long f27582a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @GuardedBy("this")
    private long f27583b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @GuardedBy("this")
    private long f27584c;
    private final ThreadLocal<Long> d = new ThreadLocal<>();

    public wx3(long j) {
        g(j);
    }

    public static long f(long j) {
        return (j * C.MICROS_PER_SECOND) / 90000;
    }

    public static long i(long j) {
        return (j * 90000) / C.MICROS_PER_SECOND;
    }

    public static long j(long j) {
        return i(j) % 8589934592L;
    }

    public synchronized long a(long j) {
        if (j == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        if (this.f27583b == -9223372036854775807L) {
            long jLongValue = this.f27582a;
            if (jLongValue == 9223372036854775806L) {
                jLongValue = ((Long) mf.e(this.d.get())).longValue();
            }
            this.f27583b = jLongValue - j;
            notifyAll();
        }
        this.f27584c = j;
        return j + this.f27583b;
    }

    public synchronized long b(long j) {
        if (j == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        long j2 = this.f27584c;
        if (j2 != -9223372036854775807L) {
            long jI = i(j2);
            long j3 = (4294967296L + jI) / 8589934592L;
            long j4 = ((j3 - 1) * 8589934592L) + j;
            j += j3 * 8589934592L;
            if (Math.abs(j4 - jI) < Math.abs(j - jI)) {
                j = j4;
            }
        }
        return a(f(j));
    }

    public synchronized long c() {
        long j;
        j = this.f27582a;
        if (j == LocationRequestCompat.PASSIVE_INTERVAL || j == 9223372036854775806L) {
            j = -9223372036854775807L;
        }
        return j;
    }

    public synchronized long d() {
        long j;
        j = this.f27584c;
        return j != -9223372036854775807L ? j + this.f27583b : c();
    }

    public synchronized long e() {
        return this.f27583b;
    }

    public synchronized void g(long j) {
        this.f27582a = j;
        this.f27583b = j == LocationRequestCompat.PASSIVE_INTERVAL ? 0L : -9223372036854775807L;
        this.f27584c = -9223372036854775807L;
    }

    public synchronized void h(boolean z, long j) throws InterruptedException {
        mf.g(this.f27582a == 9223372036854775806L);
        if (this.f27583b != -9223372036854775807L) {
            return;
        }
        if (z) {
            this.d.set(Long.valueOf(j));
        } else {
            while (this.f27583b == -9223372036854775807L) {
                wait();
            }
        }
    }
}
