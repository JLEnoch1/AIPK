package c;

import okhttp3.internal.connection.RealConnection;

/* JADX INFO: loaded from: classes2.dex */
final class j$j implements j$g {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final long[] f3185f = {0, 10, 100, 1000, 10000, 100000, 1000000, 10000000, 100000000, 1000000000, RealConnection.IDLE_CONNECTION_HEALTHY_NS};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final d.j$l f3186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f3187b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f3188c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f3189d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final int f3190e;

    j$j(d.j$l j_l, int i6, int i7, int i8) {
        this.f3186a = j_l;
        this.f3187b = i6;
        this.f3188c = i7;
        this.f3189d = i8;
        this.f3190e = 0;
    }

    protected j$j(d.j$l j_l, int i6, int i7, int i8, int i9) {
        this.f3186a = j_l;
        this.f3187b = i6;
        this.f3188c = i7;
        this.f3189d = i8;
        this.f3190e = i9;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0084  */
    @Override // c.j$g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(j$r j_r, StringBuilder sb) {
        d.j$l j_l = this.f3186a;
        Long lE = j_r.e(j_l);
        if (lE == null) {
            return false;
        }
        long jLongValue = lE.longValue();
        j$t j_tB = j_r.b();
        String string = jLongValue == Long.MIN_VALUE ? "9223372036854775808" : Long.toString(Math.abs(jLongValue));
        int length = string.length();
        int i6 = this.f3188c;
        if (length > i6) {
            throw new a.j$b("Field " + j_l + " cannot be printed as the value " + jLongValue + " exceeds the maximum print width of " + i6);
        }
        j_tB.getClass();
        int i7 = this.f3187b;
        int i8 = this.f3189d;
        if (jLongValue >= 0) {
            int iA = j$u.a(i8);
            if (iA == 1 || (iA == 4 && i7 < 19 && jLongValue >= f3185f[i7])) {
                sb.append('+');
            }
        } else {
            int iA2 = j$u.a(i8);
            if (iA2 == 0 || iA2 == 1) {
                sb.append('-');
            } else {
                if (iA2 == 3) {
                    throw new a.j$b("Field " + j_l + " cannot be printed as the value " + jLongValue + " cannot be negative according to the SignStyle");
                }
                if (iA2 == 4) {
                }
            }
        }
        for (int i9 = 0; i9 < i7 - string.length(); i9++) {
            sb.append('0');
        }
        sb.append(string);
        return true;
    }

    final j$j c() {
        return this.f3190e == -1 ? this : new j$j(this.f3186a, this.f3187b, this.f3188c, this.f3189d, -1);
    }

    final j$j d(int i6) {
        return new j$j(this.f3186a, this.f3187b, this.f3188c, this.f3189d, this.f3190e + i6);
    }

    public final String toString() {
        int i6 = this.f3189d;
        d.j$l j_l = this.f3186a;
        int i7 = this.f3188c;
        int i8 = this.f3187b;
        if (i8 == 1 && i7 == 19 && i6 == 1) {
            return "Value(" + j_l + ")";
        }
        if (i8 == i7 && i6 == 4) {
            return "Value(" + j_l + "," + i8 + ")";
        }
        return "Value(" + j_l + "," + i8 + "," + i7 + "," + j$u.b(i6) + ")";
    }
}
