package d;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class j$q implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f9310a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f9311b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f9312c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f9313d;

    private j$q(long j6, long j7, long j8, long j9) {
        this.f9310a = j6;
        this.f9311b = j7;
        this.f9312c = j8;
        this.f9313d = j9;
    }

    private String c(long j6, j$l j_l) {
        if (j_l == null) {
            return "Invalid value (valid values " + this + "): " + j6;
        }
        return "Invalid value for " + j_l + " (valid values " + this + "): " + j6;
    }

    public static j$q i(long j6, long j7) {
        if (j6 <= j7) {
            return new j$q(j6, j6, j7, j7);
        }
        throw new IllegalArgumentException("Minimum value must be less than maximum value");
    }

    public static j$q j(long j6, long j7) {
        if (j6 > j7) {
            throw new IllegalArgumentException("Smallest maximum value must be less than largest maximum value");
        }
        if (1 <= j7) {
            return new j$q(1L, 1L, j6, j7);
        }
        throw new IllegalArgumentException("Minimum value must be less than maximum value");
    }

    public final int a(long j6, j$l j_l) {
        if (g() && h(j6)) {
            return (int) j6;
        }
        throw new a.j$b(c(j6, j_l));
    }

    public final void b(long j6, j$l j_l) {
        if (!h(j6)) {
            throw new a.j$b(c(j6, j_l));
        }
    }

    public final long d() {
        return this.f9313d;
    }

    public final long e() {
        return this.f9310a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof j$q)) {
            return false;
        }
        j$q j_q = (j$q) obj;
        return this.f9310a == j_q.f9310a && this.f9311b == j_q.f9311b && this.f9312c == j_q.f9312c && this.f9313d == j_q.f9313d;
    }

    public final boolean f() {
        return this.f9310a == this.f9311b && this.f9312c == this.f9313d;
    }

    public final boolean g() {
        return this.f9310a >= -2147483648L && this.f9313d <= 2147483647L;
    }

    public final boolean h(long j6) {
        return j6 >= this.f9310a && j6 <= this.f9313d;
    }

    public final int hashCode() {
        long j6 = this.f9310a;
        long j7 = this.f9311b;
        long j8 = j6 + (j7 << 16) + (j7 >> 48);
        long j9 = this.f9312c;
        long j10 = j8 + (j9 << 32) + (j9 >> 32);
        long j11 = this.f9313d;
        long j12 = j10 + (j11 << 48) + (j11 >> 16);
        return (int) (j12 ^ (j12 >>> 32));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f9310a);
        if (this.f9310a != this.f9311b) {
            sb.append('/');
            sb.append(this.f9311b);
        }
        sb.append(" - ");
        sb.append(this.f9312c);
        if (this.f9312c != this.f9313d) {
            sb.append('/');
            sb.append(this.f9313d);
        }
        return sb.toString();
    }
}
