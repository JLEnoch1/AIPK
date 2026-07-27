package defpackage;

import androidx.core.location.LocationRequestCompat;
import java.util.TimeZone;
import org.dmfs.rfc5545.Weekday;
import org.dmfs.rfc5545.calendarmetrics.a;
import org.dmfs.rfc5545.calendarmetrics.b;

/* JADX INFO: loaded from: classes.dex */
public final class z80 {
    public static final a h = new b(Weekday.MO, 4);
    public static final TimeZone i = TimeZone.getTimeZone("UTC");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f28645a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TimeZone f28646b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f28647c;
    private long d;
    private int e;
    private int f;
    private final boolean g;

    public z80(long j) {
        this(h, i, j);
    }

    public z80(TimeZone timeZone, long j) {
        this(h, timeZone, j);
    }

    public z80(a aVar, int i2, int i3, int i4) {
        this.f28647c = LocationRequestCompat.PASSIVE_INTERVAL;
        this.d = LocationRequestCompat.PASSIVE_INTERVAL;
        this.e = -1;
        this.f = -1;
        this.f28645a = aVar;
        this.d = sl1.c(i2, i3, i4, 0, 0, 0);
        this.f28646b = null;
        this.g = true;
    }

    public z80(a aVar, TimeZone timeZone, int i2, int i3, int i4, int i5, int i6, int i7) {
        this.f28647c = LocationRequestCompat.PASSIVE_INTERVAL;
        this.d = LocationRequestCompat.PASSIVE_INTERVAL;
        this.e = -1;
        this.f = -1;
        this.f28645a = aVar;
        this.d = sl1.c(i2, i3, i4, i5, i6, i7);
        this.f28646b = timeZone;
        this.g = false;
    }

    public z80(a aVar, TimeZone timeZone, long j) {
        this.d = LocationRequestCompat.PASSIVE_INTERVAL;
        this.e = -1;
        this.f = -1;
        this.f28645a = aVar;
        this.f28647c = j;
        this.f28646b = timeZone;
        this.g = false;
    }

    private z80(a aVar, TimeZone timeZone, long j, boolean z, long j2) {
        this.e = -1;
        this.f = -1;
        this.f28645a = aVar;
        this.d = j;
        this.f28646b = timeZone;
        this.g = z;
        this.f28647c = j2;
    }

    public z80(a aVar, z80 z80Var) {
        this.f28647c = LocationRequestCompat.PASSIVE_INTERVAL;
        this.d = LocationRequestCompat.PASSIVE_INTERVAL;
        this.e = -1;
        this.f = -1;
        this.f28645a = aVar;
        this.f28647c = z80Var.d();
        this.f28646b = z80Var.f28646b;
        this.g = z80Var.g;
    }

    public static z80 f(a aVar, TimeZone timeZone, String str) {
        if (str == null) {
            throw new NullPointerException("a date-time string must not be null");
        }
        try {
            if (str.length() == 8) {
                return new z80(aVar, g(str, 0), h(str, 4) - 1, h(str, 6));
            }
            if (str.length() == 15 && str.charAt(8) == 'T') {
                return new z80(aVar, timeZone, g(str, 0), h(str, 4) - 1, h(str, 6), h(str, 9), h(str, 11), h(str, 13));
            }
            if (str.length() == 16 && str.charAt(8) == 'T' && str.charAt(15) == 'Z') {
                return new z80(aVar, i, g(str, 0), h(str, 4) - 1, h(str, 6), h(str, 9), h(str, 11), h(str, 13));
            }
            throw new IllegalArgumentException("illegal date-time string: '" + str + "'");
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("illegal characters in date-time string: '" + str + "'", e);
        }
    }

    private static int g(String str, int i2) {
        return (h(str, i2) * 100) + h(str, i2 + 2);
    }

    private static int h(String str, int i2) {
        int iCharAt = str.charAt(i2) - '0';
        int iCharAt2 = str.charAt(i2 + 1) - '0';
        if (iCharAt >= 0 && iCharAt2 >= 0 && iCharAt <= 9 && iCharAt2 <= 9) {
            return (iCharAt * 10) + iCharAt2;
        }
        throw new NumberFormatException("illegal digit in number " + str.substring(i2, 2));
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0023, code lost:
    
        if (r4.hasSameRules(r6) == false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0040, code lost:
    
        if (r3.hasSameRules(r7) == false) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean i(java.util.TimeZone r6, java.util.TimeZone r7) {
        /*
            r0 = 1
            if (r6 != r7) goto L4
            return r0
        L4:
            r1 = 0
            if (r6 == 0) goto Lc
            java.lang.String r2 = r6.getID()
            goto Ld
        Lc:
            r2 = r1
        Ld:
            java.lang.String r3 = "UTC"
            if (r7 != 0) goto L26
            boolean r4 = r3.equals(r2)
            if (r4 != 0) goto L25
            java.util.TimeZone r4 = defpackage.z80.i
            boolean r5 = r4.equals(r6)
            if (r5 != 0) goto L25
            boolean r4 = r4.hasSameRules(r6)
            if (r4 == 0) goto L26
        L25:
            return r0
        L26:
            if (r7 == 0) goto L2c
            java.lang.String r1 = r7.getID()
        L2c:
            if (r6 != 0) goto L43
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L42
            java.util.TimeZone r3 = defpackage.z80.i
            boolean r4 = r3.equals(r7)
            if (r4 != 0) goto L42
            boolean r3 = r3.hasSameRules(r7)
            if (r3 == 0) goto L43
        L42:
            return r0
        L43:
            if (r6 == 0) goto L5a
            if (r7 == 0) goto L5a
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L5b
            boolean r1 = r6.equals(r7)
            if (r1 != 0) goto L5b
            boolean r6 = r6.hasSameRules(r7)
            if (r6 == 0) goto L5a
            goto L5b
        L5a:
            r0 = 0
        L5b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z80.i(java.util.TimeZone, java.util.TimeZone):boolean");
    }

    public a a() {
        return this.f28645a;
    }

    public long b() {
        long j = this.d;
        if (j != LocationRequestCompat.PASSIVE_INTERVAL) {
            return j;
        }
        long jR = this.f28645a.r(this.f28647c, this.f28646b);
        this.d = jR;
        return jR;
    }

    public TimeZone c() {
        return this.f28646b;
    }

    public long d() {
        long j = this.f28647c;
        if (j != LocationRequestCompat.PASSIVE_INTERVAL) {
            return j;
        }
        long jB = b();
        long jS = this.f28645a.s(this.f28646b, sl1.p(jB), sl1.e(jB), sl1.a(jB), sl1.b(jB), sl1.d(jB), sl1.f(jB), 0);
        this.f28647c = jS;
        return jS;
    }

    public boolean e() {
        return this.f28646b == null;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof z80)) {
            return false;
        }
        z80 z80Var = (z80) obj;
        long j = this.d;
        if (j != LocationRequestCompat.PASSIVE_INTERVAL) {
            long j2 = z80Var.d;
            if (j2 != LocationRequestCompat.PASSIVE_INTERVAL) {
                if (j != j2 || this.g != z80Var.g || !this.f28645a.q(z80Var.f28645a)) {
                    return false;
                }
                TimeZone timeZone = this.f28646b;
                TimeZone timeZone2 = z80Var.f28646b;
                return timeZone == timeZone2 || !(timeZone == null || timeZone2 == null || !i(timeZone, timeZone2));
            }
        }
        if (this.g != z80Var.g || !this.f28645a.q(z80Var.f28645a) || d() != z80Var.d()) {
            return false;
        }
        TimeZone timeZone3 = this.f28646b;
        TimeZone timeZone4 = z80Var.f28646b;
        return timeZone3 == timeZone4 || !(timeZone3 == null || timeZone4 == null || !i(timeZone3, timeZone4));
    }

    public int hashCode() {
        return (int) d();
    }

    public z80 j(TimeZone timeZone) {
        if (this.g) {
            throw new IllegalStateException("can not shift the time zone of an all-day date");
        }
        TimeZone timeZone2 = this.f28646b;
        if ((timeZone2 == null && timeZone == null) || (timeZone2 != null && timeZone2.equals(timeZone))) {
            return this;
        }
        long j = this.d;
        return (j == LocationRequestCompat.PASSIVE_INTERVAL || (timeZone2 != null && timeZone2.hasSameRules(timeZone)) || i(timeZone2, timeZone)) ? new z80(this.f28645a, timeZone, j, false, d()) : new z80(timeZone, d());
    }

    public String toString() {
        long jB = b();
        StringBuilder sb = new StringBuilder(16);
        sl1.o(sb, jB, this.g);
        TimeZone timeZone = this.f28646b;
        if (!this.g && timeZone != null && "UTC".equals(timeZone.getID())) {
            sb.append('Z');
        }
        return sb.toString();
    }
}
