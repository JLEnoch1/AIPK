package org.dmfs.rfc5545.calendarmetrics;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import defpackage.pe2;
import defpackage.sl1;
import java.util.TimeZone;
import org.dmfs.rfc5545.Weekday;
import org.dmfs.rfc5545.calendarmetrics.a;

/* JADX INFO: loaded from: classes.dex */
public class b extends pe2 {
    public static final a.AbstractC0711a d = new a();
    private static final int[] e = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
    private static final int[] f = {0, 31, 59, 90, 120, 151, 181, 212, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_RANGE_SIZE, 273, 304, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_CACHE_SEI};
    public static final Weekday[] g = Weekday.values();

    static class a extends a.AbstractC0711a {
        a() {
        }

        @Override // org.dmfs.rfc5545.calendarmetrics.a.AbstractC0711a
        public org.dmfs.rfc5545.calendarmetrics.a a(Weekday weekday) {
            return new b(weekday, 4);
        }

        public String toString() {
            return "GREGORIAN";
        }
    }

    public b(Weekday weekday, int i) {
        super(weekday, i);
    }

    @Override // org.dmfs.rfc5545.calendarmetrics.a
    public int d(int i, int i2, int i3) {
        return w(i, i2) + i3;
    }

    @Override // org.dmfs.rfc5545.calendarmetrics.a
    public int e(int i, int i2) {
        return (i2 == 1 && x(i)) ? e[i2] + 1 : e[i2];
    }

    @Override // org.dmfs.rfc5545.calendarmetrics.a
    public int f(int i) {
        return x(i) ? MediaPlayer.MEDIA_PLAYER_OPTION_LAST_VIDEO_DECODE_TIME : MediaPlayer.MEDIA_PLAYER_OPTION_LAST_AUDIO_DEMUX_TIME;
    }

    @Override // org.dmfs.rfc5545.calendarmetrics.a
    public int g(int i, int i2) {
        while (i2 < 1) {
            i--;
            i2 += f(i);
        }
        while (true) {
            int iF = f(i);
            if (i2 <= iF) {
                break;
            }
            i++;
            i2 -= iF;
        }
        int i3 = (i2 >> 5) + 1;
        if (i3 < 12 && w(i, i3) < i2) {
            i3++;
        }
        int i4 = i3 - 1;
        return org.dmfs.rfc5545.calendarmetrics.a.i(i4, i2 - w(i, i4));
    }

    @Override // org.dmfs.rfc5545.calendarmetrics.a
    public int h(int i) {
        int i2 = i - 1;
        return (((((i2 & 3) * 5) + 1) + ((i2 % 100) * 4)) + ((i2 % 400) * 6)) % 7;
    }

    @Override // org.dmfs.rfc5545.calendarmetrics.a
    public long r(long j, TimeZone timeZone) {
        if (timeZone != null) {
            j += (long) timeZone.getOffset(j);
        }
        int i = (int) (j % 86400000);
        long j2 = j - ((long) i);
        if (i < 0) {
            i += 86400000;
            j2 -= 86400000;
        }
        int i2 = (int) ((j2 / 86400000) + 718685 + 477);
        int i3 = i2 / 146097;
        int i4 = i2 % 146097;
        int iMin = Math.min(i4 / 36524, 3);
        int i5 = i4 - (36524 * iMin);
        int iMin2 = Math.min(i5 / 1461, 24);
        int i6 = i5 - (iMin2 * 1461);
        int iMin3 = Math.min(i6 / MediaPlayer.MEDIA_PLAYER_OPTION_LAST_AUDIO_DEMUX_TIME, 3);
        int i7 = (((i3 << 2) + iMin) * 100) + (iMin2 << 2) + iMin3 + 1;
        int iG = g(i7, (i6 - (iMin3 * MediaPlayer.MEDIA_PLAYER_OPTION_LAST_AUDIO_DEMUX_TIME)) + 1);
        int i8 = i / 60000;
        return sl1.c(i7, org.dmfs.rfc5545.calendarmetrics.a.n(iG), org.dmfs.rfc5545.calendarmetrics.a.a(iG), i8 / 60, i8 % 60, (i / 1000) % 60);
    }

    @Override // org.dmfs.rfc5545.calendarmetrics.a
    public long s(TimeZone timeZone, int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        int iE;
        int i8 = i;
        int i9 = i2;
        int i10 = (((((i4 * 60) + i5) * 60) + i6) * 1000) + i7;
        int iC = c(i8, i9, i3);
        int offset = timeZone == null ? 0 : timeZone.getOffset(1, i, i2, i3, iC + 1, i10) - timeZone.getRawOffset();
        long jV = v(i, d(i8, i9, i3), i4, i5, i6, i7);
        int i11 = i10 - offset;
        if (i11 < 0) {
            i11 += 86400000;
            iE = i3 - 1;
            if (iE == 0) {
                int iU = i9 - 1;
                if (iU < 0) {
                    int i12 = i8 - 1;
                    i8 = i12;
                    iU = u(i12) - 1;
                }
                iC = (iC + 6) % 7;
                i9 = iU;
                iE = e(i8, iU);
            }
        } else if (i11 >= 86400000) {
            i11 -= 86400000;
            iE = i3 + 1;
            if (iE > e(i8, i9)) {
                int i13 = i9 + 1;
                if (i13 >= u(i8)) {
                    i8++;
                    i13 = 0;
                }
                iC = (iC + 1) % 7;
                i9 = i13;
                iE = 1;
            }
        } else {
            iE = i3;
        }
        return jV - ((long) (timeZone != null ? timeZone.getOffset(1, i8, i9, iE, 1 + iC, i11) : 0));
    }

    @Override // defpackage.pe2
    public int t() {
        return 12;
    }

    long v(int i, int i2, int i3, int i4, int i5, int i6) {
        return ((((((((((((long) ((i - 1970) * MediaPlayer.MEDIA_PLAYER_OPTION_LAST_AUDIO_DEMUX_TIME)) + ((long) i2)) - 1) + ((long) y(i))) * 24) + ((long) i3)) * 60) + ((long) i4)) * 60) + ((long) i5)) * 1000) + ((long) i6);
    }

    public int w(int i, int i2) {
        return (i2 <= 1 || !x(i)) ? f[i2] : f[i2] + 1;
    }

    boolean x(int i) {
        return ((i & 3) == 0 && i % 100 != 0) || i % 400 == 0;
    }

    int y(int i) {
        int i2 = i - 1;
        return (((i2 >> 2) - 492) - ((i2 / 100) - 19)) + ((r3 >> 2) - 4);
    }
}
