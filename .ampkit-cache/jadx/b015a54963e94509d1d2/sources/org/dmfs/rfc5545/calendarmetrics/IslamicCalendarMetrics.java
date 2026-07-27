package org.dmfs.rfc5545.calendarmetrics;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import defpackage.pe2;
import defpackage.sl1;
import java.util.TimeZone;
import org.dmfs.rfc5545.Weekday;
import org.dmfs.rfc5545.calendarmetrics.a;

/* JADX INFO: loaded from: classes.dex */
public class IslamicCalendarMetrics extends pe2 {
    public static final int[] f = {623158436, 623191204, 690562340, 1227434276};
    public static final byte[][] g = {new byte[]{0, 0, 1, 1, 1, 2, 2, 3, 3, 3, 4, 4, 4, 5, 5, 6, 6, 6, 7, 7, 7, 8, 8, 8, 9, 9, 10, 10, 10, 11, 11}, new byte[]{0, 0, 1, 1, 1, 2, 2, 3, 3, 3, 4, 4, 4, 5, 5, 5, 6, 6, 7, 7, 7, 8, 8, 8, 9, 9, 10, 10, 10, 11, 11}, new byte[]{0, 0, 1, 1, 1, 2, 2, 2, 3, 3, 4, 4, 4, 5, 5, 5, 6, 6, 6, 7, 7, 8, 8, 8, 9, 9, 9, 10, 10, 11, 11}, new byte[]{0, 0, 1, 1, 1, 2, 2, 2, 3, 3, 3, 4, 4, 5, 5, 5, 6, 6, 6, 7, 7, 8, 8, 8, 9, 9, 9, 10, 10, 10, 11}};
    public static final Weekday[] h = Weekday.values();
    private static final org.dmfs.rfc5545.calendarmetrics.a i = b.d.a(Weekday.SU);
    private final int d;
    private final boolean e;

    public enum LeapYearPattern {
        I,
        II,
        III,
        IV
    }

    public static final class a extends a.AbstractC0711a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f24969a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final LeapYearPattern f24970b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f24971c;

        public a(String str, LeapYearPattern leapYearPattern, boolean z) {
            this.f24969a = str;
            this.f24970b = leapYearPattern;
            this.f24971c = z;
        }

        @Override // org.dmfs.rfc5545.calendarmetrics.a.AbstractC0711a
        public org.dmfs.rfc5545.calendarmetrics.a a(Weekday weekday) {
            return new IslamicCalendarMetrics(weekday, 4, this.f24970b, this.f24971c);
        }

        public String toString() {
            return this.f24969a;
        }
    }

    public IslamicCalendarMetrics(Weekday weekday, int i2, LeapYearPattern leapYearPattern, boolean z) {
        super(weekday, i2);
        this.d = leapYearPattern.ordinal();
        this.e = z;
    }

    @Override // org.dmfs.rfc5545.calendarmetrics.a
    public int d(int i2, int i3, int i4) {
        return v(i2, i3) + i4;
    }

    @Override // org.dmfs.rfc5545.calendarmetrics.a
    public int e(int i2, int i3) {
        if (i3 == 11 && w(i2)) {
            return 30;
        }
        return 30 - (i3 & 1);
    }

    @Override // org.dmfs.rfc5545.calendarmetrics.a
    public int f(int i2) {
        return w(i2) ? MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_OPEN_RESULT : MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_ENABLE_CERT_VERIFY;
    }

    @Override // org.dmfs.rfc5545.calendarmetrics.a
    public int g(int i2, int i3) {
        while (i3 < 1) {
            i2--;
            i3 += f(i2);
        }
        while (true) {
            int iF = f(i2);
            if (i3 <= iF) {
                break;
            }
            i2++;
            i3 -= iF;
        }
        int i4 = i3 == 355 ? 11 : ((i3 - 1) * 2) / 59;
        return org.dmfs.rfc5545.calendarmetrics.a.i(i4, i3 - v(i2, i4));
    }

    @Override // org.dmfs.rfc5545.calendarmetrics.a
    public int h(int i2) {
        int i3 = i2 - 1;
        int i4 = i3 % 30;
        return (((((i3 / 30) * 5) + 5) + (i4 * 4)) + g[this.d][i4]) % 7;
    }

    @Override // org.dmfs.rfc5545.calendarmetrics.a
    public long r(long j, TimeZone timeZone) {
        if (timeZone != null) {
            j += (long) timeZone.getOffset(j);
        }
        long j2 = j + (this.e ? 42521587200000L : 42521673600000L);
        int i2 = (int) (j2 % 86400000);
        long j3 = j2 / 86400000;
        if (i2 < 0) {
            i2 += 86400000;
            j3--;
        }
        int i3 = (int) (j3 / 10631);
        long j4 = j3 % 10631;
        int i4 = (int) (j4 / 355);
        int iF = ((int) (j4 - ((long) ((i4 * MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_ENABLE_CERT_VERIFY) + g[this.d][i4])))) + 1;
        int i5 = i4 + 1;
        if (iF > 355 || (iF == 355 && !w(i5))) {
            iF -= f(i5);
            i5++;
        }
        int i6 = i2 / 60000;
        int iG = g(i5, iF);
        return sl1.c((i3 * 30) + i5, org.dmfs.rfc5545.calendarmetrics.a.n(iG), org.dmfs.rfc5545.calendarmetrics.a.a(iG), i6 / 60, i6 % 60, (i2 / 1000) % 60);
    }

    @Override // org.dmfs.rfc5545.calendarmetrics.a
    public long s(TimeZone timeZone, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        long jX = x(sl1.c(i2, i3, i4, 0, 0, 0));
        return i.s(timeZone, sl1.p(jX), sl1.e(jX), sl1.a(jX), i5, i6, i7, i8);
    }

    @Override // defpackage.pe2
    public int t() {
        return 12;
    }

    public int v(int i2, int i3) {
        return (i3 * 29) + ((i3 + 1) >>> 1);
    }

    boolean w(int i2) {
        return ((1 << (((i2 - 1) % 30) + 1)) & f[this.d]) != 0;
    }

    public long x(long j) {
        int iP = sl1.p(j);
        int i2 = iP - 1;
        int i3 = i2 % 30;
        long jD = (((((((((long) (i2 / 30)) * 10631) + ((long) ((i3 * MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_ENABLE_CERT_VERIFY) + g[this.d][i3]))) + ((long) d(iP, sl1.e(j), sl1.a(j)))) - 1) * 24) * 3600) * 1000) - 42521587200000L;
        if (!this.e) {
            jD -= 86400000;
        }
        return i.r(jD, null);
    }
}
