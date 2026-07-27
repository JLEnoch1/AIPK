package defpackage;

import androidx.core.location.LocationRequestCompat;
import kotlin.text.StringsKt__StringsKt;
import kotlin.time.DurationUnit;

/* JADX INFO: loaded from: classes5.dex */
public final class rm0 implements Comparable<rm0> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f25952b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f25953c = f(0);
    private static final long d = tm0.e(4611686018427387903L);
    private static final long e = tm0.e(-4611686018427387903L);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f25954a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }

        public final long a() {
            return rm0.f25953c;
        }
    }

    public static String A(long j) {
        if (j == 0) {
            return "0s";
        }
        if (j == d) {
            return "Infinity";
        }
        if (j == e) {
            return "-Infinity";
        }
        boolean zY = y(j);
        StringBuilder sb = new StringBuilder();
        if (zY) {
            sb.append('-');
        }
        long jH = h(j);
        long j2 = j(jH);
        int i = i(jH);
        int iO = o(jH);
        int iQ = q(jH);
        int iP = p(jH);
        int i2 = 0;
        boolean z = j2 != 0;
        boolean z2 = i != 0;
        boolean z3 = iO != 0;
        boolean z4 = (iQ == 0 && iP == 0) ? false : true;
        if (z) {
            sb.append(j2);
            sb.append('d');
            i2 = 1;
        }
        if (z2 || (z && (z3 || z4))) {
            int i3 = i2 + 1;
            if (i2 > 0) {
                sb.append(' ');
            }
            sb.append(i);
            sb.append('h');
            i2 = i3;
        }
        if (z3 || (z4 && (z2 || z))) {
            int i4 = i2 + 1;
            if (i2 > 0) {
                sb.append(' ');
            }
            sb.append(iO);
            sb.append('m');
            i2 = i4;
        }
        if (z4) {
            int i5 = i2 + 1;
            if (i2 > 0) {
                sb.append(' ');
            }
            if (iQ != 0 || z || z2 || z3) {
                c(j, sb, iQ, iP, 9, "s", false);
            } else if (iP >= 1000000) {
                c(j, sb, iP / 1000000, iP % 1000000, 6, "ms", false);
            } else if (iP >= 1000) {
                c(j, sb, iP / 1000, iP % 1000, 3, "us", false);
            } else {
                sb.append(iP);
                sb.append("ns");
            }
            i2 = i5;
        }
        if (zY && i2 > 1) {
            sb.insert(1, '(').append(')');
        }
        String string = sb.toString();
        pn1.e(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    public static final long B(long j) {
        return tm0.d(-s(j), ((int) j) & 1);
    }

    private static final void c(long j, StringBuilder sb, int i, int i2, int i3, String str, boolean z) {
        sb.append(i);
        if (i2 != 0) {
            sb.append('.');
            String strW = StringsKt__StringsKt.W(String.valueOf(i2), i3, '0');
            int i4 = -1;
            int length = strW.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i5 = length - 1;
                    if (strW.charAt(length) != '0') {
                        i4 = length;
                        break;
                    } else if (i5 < 0) {
                        break;
                    } else {
                        length = i5;
                    }
                }
            }
            int i6 = i4 + 1;
            if (z || i6 >= 3) {
                sb.append((CharSequence) strW, 0, ((i6 + 2) / 3) * 3);
                pn1.e(sb, "this.append(value, startIndex, endIndex)");
            } else {
                sb.append((CharSequence) strW, 0, i6);
                pn1.e(sb, "this.append(value, startIndex, endIndex)");
            }
        }
        sb.append(str);
    }

    public static int e(long j, long j2) {
        long j3 = j ^ j2;
        if (j3 < 0 || (((int) j3) & 1) == 0) {
            return pn1.i(j, j2);
        }
        int i = (((int) j) & 1) - (((int) j2) & 1);
        return y(j) ? -i : i;
    }

    public static long f(long j) {
        if (sm0.a()) {
            if (w(j)) {
                if (!new c02(-4611686018426999999L, 4611686018426999999L).j(s(j))) {
                    throw new AssertionError(s(j) + " ns is out of nanoseconds range");
                }
            } else {
                if (!new c02(-4611686018427387903L, 4611686018427387903L).j(s(j))) {
                    throw new AssertionError(s(j) + " ms is out of milliseconds range");
                }
                if (new c02(-4611686018426L, 4611686018426L).j(s(j))) {
                    throw new AssertionError(s(j) + " ms is denormalized");
                }
            }
        }
        return j;
    }

    public static boolean g(long j, Object obj) {
        return (obj instanceof rm0) && j == ((rm0) obj).C();
    }

    public static final long h(long j) {
        return y(j) ? B(j) : j;
    }

    public static final int i(long j) {
        if (x(j)) {
            return 0;
        }
        return (int) (k(j) % ((long) 24));
    }

    public static final long j(long j) {
        return z(j, DurationUnit.DAYS);
    }

    public static final long k(long j) {
        return z(j, DurationUnit.HOURS);
    }

    public static final long l(long j) {
        return (v(j) && u(j)) ? s(j) : z(j, DurationUnit.MILLISECONDS);
    }

    public static final long m(long j) {
        return z(j, DurationUnit.MINUTES);
    }

    public static final long n(long j) {
        return z(j, DurationUnit.SECONDS);
    }

    public static final int o(long j) {
        if (x(j)) {
            return 0;
        }
        return (int) (m(j) % ((long) 60));
    }

    public static final int p(long j) {
        if (x(j)) {
            return 0;
        }
        return (int) (v(j) ? tm0.f(s(j) % ((long) 1000)) : s(j) % ((long) 1000000000));
    }

    public static final int q(long j) {
        if (x(j)) {
            return 0;
        }
        return (int) (n(j) % ((long) 60));
    }

    private static final DurationUnit r(long j) {
        return w(j) ? DurationUnit.NANOSECONDS : DurationUnit.MILLISECONDS;
    }

    private static final long s(long j) {
        return j >> 1;
    }

    public static int t(long j) {
        return lr4.a(j);
    }

    public static final boolean u(long j) {
        return !x(j);
    }

    private static final boolean v(long j) {
        return (((int) j) & 1) == 1;
    }

    private static final boolean w(long j) {
        return (((int) j) & 1) == 0;
    }

    public static final boolean x(long j) {
        return j == d || j == e;
    }

    public static final boolean y(long j) {
        return j < 0;
    }

    public static final long z(long j, DurationUnit durationUnit) {
        pn1.f(durationUnit, "unit");
        if (j == d) {
            return LocationRequestCompat.PASSIVE_INTERVAL;
        }
        if (j == e) {
            return Long.MIN_VALUE;
        }
        return um0.a(s(j), r(j), durationUnit);
    }

    public final /* synthetic */ long C() {
        return this.f25954a;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(rm0 rm0Var) {
        return d(rm0Var.C());
    }

    public int d(long j) {
        return e(this.f25954a, j);
    }

    public boolean equals(Object obj) {
        return g(this.f25954a, obj);
    }

    public int hashCode() {
        return t(this.f25954a);
    }

    public String toString() {
        return A(this.f25954a);
    }
}
