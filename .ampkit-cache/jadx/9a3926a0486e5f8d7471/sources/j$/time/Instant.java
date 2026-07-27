package j$.time;

import a.j$a;
import a.j$b;
import d.j$j;
import d.j$k;
import d.j$l;
import d.j$n;
import d.j$p;
import d.j$q;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class Instant implements j$k, Comparable, Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Instant f11253c = new Instant(0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f11254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f11255b;

    static {
        i(-31557014167219200L, 0L);
        i(31556889864403199L, 999999999L);
    }

    private Instant(long j6, int i6) {
        this.f11254a = j6;
        this.f11255b = i6;
    }

    private static Instant g(long j6, int i6) {
        if ((((long) i6) | j6) == 0) {
            return f11253c;
        }
        if (j6 < -31557014167219200L || j6 > 31556889864403199L) {
            throw new j$b("Instant exceeds minimum or maximum instant");
        }
        return new Instant(j6, i6);
    }

    public static Instant h(long j6) {
        return g(j$a.e(j6, 1000L), ((int) j$a.c(j6, 1000L)) * 1000000);
    }

    public static Instant i(long j6, long j7) {
        return g(j$a.a(j6, j$a.e(j7, 1000000000L)), (int) j$a.c(j7, 1000000000L));
    }

    @Override // d.j$k
    public final long a(j$l j_l) {
        int i6;
        if (!(j_l instanceof d.j$a)) {
            return j_l.a(this);
        }
        int iOrdinal = ((d.j$a) j_l).ordinal();
        if (iOrdinal == 0) {
            i6 = this.f11255b;
        } else if (iOrdinal == 2) {
            i6 = this.f11255b / 1000;
        } else {
            if (iOrdinal != 4) {
                if (iOrdinal == 28) {
                    return this.f11254a;
                }
                throw new j$p("Unsupported field: " + j_l);
            }
            i6 = this.f11255b / 1000000;
        }
        return i6;
    }

    @Override // d.j$k
    public final j$q b(j$l j_l) {
        return j$j.c(this, j_l);
    }

    @Override // d.j$k
    public final Object c(j$n j_n) {
        if (j_n == j$j.h()) {
            return d.j$b.NANOS;
        }
        if (j_n == j$j.d() || j_n == j$j.j() || j_n == j$j.i() || j_n == j$j.g() || j_n == j$j.e() || j_n == j$j.f()) {
            return null;
        }
        return j_n.a(this);
    }

    @Override // d.j$k
    public final boolean d(j$l j_l) {
        return j_l instanceof d.j$a ? j_l == d.j$a.INSTANT_SECONDS || j_l == d.j$a.NANO_OF_SECOND || j_l == d.j$a.MICRO_OF_SECOND || j_l == d.j$a.MILLI_OF_SECOND : j_l != null && j_l.c(this);
    }

    @Override // d.j$k
    public final int e(d.j$a j_a) {
        if (!(j_a instanceof d.j$a)) {
            return j$j.c(this, j_a).a(a(j_a), j_a);
        }
        int iOrdinal = j_a.ordinal();
        if (iOrdinal == 0) {
            return this.f11255b;
        }
        if (iOrdinal == 2) {
            return this.f11255b / 1000;
        }
        if (iOrdinal == 4) {
            return this.f11255b / 1000000;
        }
        if (iOrdinal == 28) {
            d.j$a.INSTANT_SECONDS.g(this.f11254a);
        }
        throw new j$p("Unsupported field: " + j_a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Instant)) {
            return false;
        }
        Instant instant = (Instant) obj;
        return this.f11254a == instant.f11254a && this.f11255b == instant.f11255b;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final int compareTo(Instant instant) {
        int iCompare = Long.compare(this.f11254a, instant.f11254a);
        return iCompare != 0 ? iCompare : this.f11255b - instant.f11255b;
    }

    public final int hashCode() {
        long j6 = this.f11254a;
        return (this.f11255b * 51) + ((int) (j6 ^ (j6 >>> 32)));
    }

    public long toEpochMilli() {
        long jD;
        int i6;
        long j6 = this.f11254a;
        if (j6 >= 0 || this.f11255b <= 0) {
            jD = j$a.d(j6);
            i6 = this.f11255b / 1000000;
        } else {
            jD = j$a.d(j6 + 1);
            i6 = (this.f11255b / 1000000) - 1000;
        }
        return j$a.a(jD, i6);
    }

    public final String toString() {
        return c.j$b.f3171d.a(this);
    }
}
