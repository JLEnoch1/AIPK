package defpackage;

import android.os.SystemClock;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public class qx3 implements Comparable<qx3> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f25746a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f25747b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f25748c;
    private long d;
    private long e;

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(qx3 qx3Var) {
        return Long.compare(this.f25748c, qx3Var.f25748c);
    }

    public String c() {
        return this.f25746a;
    }

    public long d() {
        if (o()) {
            return this.e - this.d;
        }
        return 0L;
    }

    public gf3 e() {
        if (o()) {
            return new tg3(b90.h(f()));
        }
        return null;
    }

    public long f() {
        if (n()) {
            return this.f25748c + d();
        }
        return 0L;
    }

    public double g() {
        return b90.i(f());
    }

    public gf3 h() {
        if (n()) {
            return new tg3(b90.h(i()));
        }
        return null;
    }

    public long i() {
        return this.f25748c;
    }

    public double j() {
        return b90.i(this.f25748c);
    }

    public long k() {
        return this.d;
    }

    public boolean l() {
        return this.d == 0;
    }

    public boolean m() {
        return this.e == 0;
    }

    public boolean n() {
        return this.d != 0;
    }

    public boolean o() {
        return this.e != 0;
    }

    public void p() {
        this.f25746a = null;
        this.d = 0L;
        this.e = 0L;
        this.f25748c = 0L;
        this.f25747b = 0L;
    }

    public void q(String str) {
        this.f25746a = str;
    }

    public void r(long j) {
        this.f25748c = j;
    }

    public void s(long j) {
        this.d = j;
        long jUptimeMillis = SystemClock.uptimeMillis() - this.d;
        this.f25748c = System.currentTimeMillis() - jUptimeMillis;
        this.f25747b = System.nanoTime() - TimeUnit.MILLISECONDS.toNanos(jUptimeMillis);
    }

    public void t(long j) {
        this.e = j;
    }

    public void u() {
        this.d = SystemClock.uptimeMillis();
        this.f25748c = System.currentTimeMillis();
        this.f25747b = System.nanoTime();
    }

    public void v() {
        this.e = SystemClock.uptimeMillis();
    }
}
