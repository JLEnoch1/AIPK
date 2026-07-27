package com.google.android.exoplayer2.util;

/* JADX INFO: loaded from: classes.dex */
public final class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f4764a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f4765b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile long f4766c = -9223372036854775807L;

    public k0(long j6) {
        h(j6);
    }

    public static long f(long j6) {
        return (j6 * 1000000) / 90000;
    }

    public static long i(long j6) {
        return (j6 * 90000) / 1000000;
    }

    public static long j(long j6) {
        return i(j6) % 8589934592L;
    }

    public long a(long j6) {
        if (j6 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        if (this.f4766c != -9223372036854775807L) {
            this.f4766c = j6;
        } else {
            long j7 = this.f4764a;
            if (j7 != Long.MAX_VALUE) {
                this.f4765b = j7 - j6;
            }
            synchronized (this) {
                this.f4766c = j6;
                notifyAll();
            }
        }
        return j6 + this.f4765b;
    }

    public long b(long j6) {
        if (j6 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        if (this.f4766c != -9223372036854775807L) {
            long jI = i(this.f4766c);
            long j7 = (4294967296L + jI) / 8589934592L;
            long j8 = ((j7 - 1) * 8589934592L) + j6;
            j6 += j7 * 8589934592L;
            if (Math.abs(j8 - jI) < Math.abs(j6 - jI)) {
                j6 = j8;
            }
        }
        return a(f(j6));
    }

    public long c() {
        return this.f4764a;
    }

    public long d() {
        if (this.f4766c != -9223372036854775807L) {
            return this.f4765b + this.f4766c;
        }
        long j6 = this.f4764a;
        if (j6 != Long.MAX_VALUE) {
            return j6;
        }
        return -9223372036854775807L;
    }

    public long e() {
        if (this.f4764a == Long.MAX_VALUE) {
            return 0L;
        }
        if (this.f4766c == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return this.f4765b;
    }

    public void g() {
        this.f4766c = -9223372036854775807L;
    }

    public synchronized void h(long j6) {
        a.g(this.f4766c == -9223372036854775807L);
        this.f4764a = j6;
    }

    public synchronized void k() {
        while (this.f4766c == -9223372036854775807L) {
            wait();
        }
    }
}
