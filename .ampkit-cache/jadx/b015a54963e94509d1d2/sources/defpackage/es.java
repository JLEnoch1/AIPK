package defpackage;

import com.google.common.base.d;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public final class es {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f20575a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f20576b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f20577c;
    private final long d;
    private final long e;
    private final long f;

    public es(long j, long j2, long j3, long j4, long j5, long j6) {
        nz2.d(j >= 0);
        nz2.d(j2 >= 0);
        nz2.d(j3 >= 0);
        nz2.d(j4 >= 0);
        nz2.d(j5 >= 0);
        nz2.d(j6 >= 0);
        this.f20575a = j;
        this.f20576b = j2;
        this.f20577c = j3;
        this.d = j4;
        this.e = j5;
        this.f = j6;
    }

    public long a() {
        return this.f;
    }

    public long b() {
        return this.f20575a;
    }

    public long c() {
        return this.d;
    }

    public long d() {
        return this.f20577c;
    }

    public long e() {
        return this.f20576b;
    }

    public boolean equals(@CheckForNull Object obj) {
        if (!(obj instanceof es)) {
            return false;
        }
        es esVar = (es) obj;
        return this.f20575a == esVar.f20575a && this.f20576b == esVar.f20576b && this.f20577c == esVar.f20577c && this.d == esVar.d && this.e == esVar.e && this.f == esVar.f;
    }

    public long f() {
        return this.e;
    }

    public int hashCode() {
        return sl2.b(Long.valueOf(this.f20575a), Long.valueOf(this.f20576b), Long.valueOf(this.f20577c), Long.valueOf(this.d), Long.valueOf(this.e), Long.valueOf(this.f));
    }

    public String toString() {
        return d.b(this).c("hitCount", this.f20575a).c("missCount", this.f20576b).c("loadSuccessCount", this.f20577c).c("loadExceptionCount", this.d).c("totalLoadTime", this.e).c("evictionCount", this.f).toString();
    }
}
