package defpackage;

import org.dmfs.rfc5545.Weekday;
import org.dmfs.rfc5545.calendarmetrics.a;

/* JADX INFO: loaded from: classes.dex */
public abstract class pe2 extends a {
    public pe2(Weekday weekday, int i) {
        super(weekday, i);
    }

    @Override // org.dmfs.rfc5545.calendarmetrics.a
    public long j(long j) {
        int i = 1;
        int iA = sl1.a(j) + 1;
        int iP = sl1.p(j);
        int iE = sl1.e(j);
        if (iA > e(iP, iE)) {
            int i2 = iE + 1;
            if (i2 == t()) {
                j = sl1.m(j, iP + 1);
                i2 = 0;
            }
            j = sl1.j(j, i2);
        } else {
            i = iA;
        }
        return sl1.g(j, i);
    }

    @Override // org.dmfs.rfc5545.calendarmetrics.a
    public long k(long j, int i) {
        if (i < 0) {
            throw new IllegalArgumentException("n must be >=0");
        }
        if (i == 0) {
            return j;
        }
        int iP = sl1.p(j);
        int iE = sl1.e(j);
        int iD = d(iP, iE, Math.min(sl1.a(j), e(iP, iE))) + i;
        while (true) {
            int iF = f(iP);
            if (iD <= iF) {
                int iG = g(iP, iD);
                return sl1.m(sl1.k(j, a.n(iG), a.a(iG)), iP);
            }
            iD -= iF;
            iP++;
        }
    }

    @Override // org.dmfs.rfc5545.calendarmetrics.a
    public long l(long j) {
        int iE = sl1.e(j) + 1;
        return iE < t() ? sl1.j(j, iE) : sl1.m(sl1.j(j, 0), sl1.p(j) + 1);
    }

    @Override // org.dmfs.rfc5545.calendarmetrics.a
    public long m(long j, int i) {
        if (i < 0) {
            throw new IllegalArgumentException("n must be >=0");
        }
        if (i == 0) {
            return j;
        }
        int iE = sl1.e(j) + i;
        int iT = t();
        return iE < iT ? sl1.j(j, iE) : sl1.m(sl1.j(j, iE % iT), sl1.p(j) + (iE / iT));
    }

    @Override // org.dmfs.rfc5545.calendarmetrics.a
    public int o(String str) {
        try {
            int i = Integer.parseInt(str) - 1;
            if (i >= 0 && i < t()) {
                return i;
            }
            throw new IllegalArgumentException("month " + str + " is out of range 1.." + t());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("illegal month string " + str, e);
        }
    }

    @Override // org.dmfs.rfc5545.calendarmetrics.a
    public String p(int i) {
        return String.valueOf(i + 1);
    }

    public abstract int t();

    public int u(int i) {
        return t();
    }
}
