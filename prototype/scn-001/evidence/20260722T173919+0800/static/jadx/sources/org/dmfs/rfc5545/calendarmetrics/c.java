package org.dmfs.rfc5545.calendarmetrics;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import defpackage.sl1;
import java.util.TimeZone;
import org.dmfs.rfc5545.Weekday;
import org.dmfs.rfc5545.calendarmetrics.a;

/* JADX INFO: loaded from: classes.dex */
public class c extends b {
    public static final a.AbstractC0711a i = new a();
    private b h;

    static class a extends a.AbstractC0711a {
        a() {
        }

        @Override // org.dmfs.rfc5545.calendarmetrics.a.AbstractC0711a
        public org.dmfs.rfc5545.calendarmetrics.a a(Weekday weekday) {
            return new c(weekday, 4);
        }

        public String toString() {
            return "JULIAN";
        }
    }

    public c(Weekday weekday, int i2) {
        super(weekday, i2);
    }

    @Override // org.dmfs.rfc5545.calendarmetrics.a
    public int b(int i2, int i3) {
        int i4 = i2 - 1;
        return (((i3 + 5) + i4) + (i4 >> 2)) % 7;
    }

    @Override // org.dmfs.rfc5545.calendarmetrics.b, org.dmfs.rfc5545.calendarmetrics.a
    public int h(int i2) {
        int i3 = i2 - 1;
        return ((i3 + 6) + (i3 >> 2)) % 7;
    }

    @Override // org.dmfs.rfc5545.calendarmetrics.b, org.dmfs.rfc5545.calendarmetrics.a
    public long r(long j, TimeZone timeZone) {
        if (timeZone != null) {
            j += (long) timeZone.getOffset(j);
        }
        int i2 = (int) (j % 86400000);
        long j2 = j - ((long) i2);
        if (i2 < 0) {
            i2 += 86400000;
            j2 -= 86400000;
        }
        int i3 = (int) ((((j2 / 86400000) + 718685) + 492) - 13);
        int i4 = i3 / 1461;
        int i5 = i3 - (i4 * 1461);
        int iMin = Math.min(i5 / MediaPlayer.MEDIA_PLAYER_OPTION_LAST_AUDIO_DEMUX_TIME, 3);
        int i6 = (i5 - (iMin * MediaPlayer.MEDIA_PLAYER_OPTION_LAST_AUDIO_DEMUX_TIME)) + 1;
        int i7 = (i4 << 2) + iMin + 1;
        int iG = g(i7, i6);
        int i8 = i2 / 60000;
        return sl1.c(i7, org.dmfs.rfc5545.calendarmetrics.a.n(iG), org.dmfs.rfc5545.calendarmetrics.a.a(iG), i8 / 60, i8 % 60, (i2 / 1000) % 60);
    }

    @Override // org.dmfs.rfc5545.calendarmetrics.b, org.dmfs.rfc5545.calendarmetrics.a
    public long s(TimeZone timeZone, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int iE;
        int i9;
        int i10;
        int i11;
        int i12 = i2;
        int i13 = i3;
        if (i13 > 1) {
            int i14 = i12 / 100;
            iE = i4 + ((i14 - (i14 >> 2)) - 2);
        } else {
            int i15 = (i12 - 1) / 100;
            iE = i4 + ((i15 - (i15 >> 2)) - 2);
            if (i13 == 1 && iE > 28 && i12 % 100 == 0 && i12 % 400 != 0) {
                iE++;
            }
        }
        b bVar = this.h;
        if (bVar == null) {
            bVar = new b(this.f24972a, this.f24974c);
            this.h = bVar;
        }
        b bVar2 = bVar;
        int iE2 = e(i12, i13);
        if (iE > iE2) {
            iE -= iE2;
            i13++;
            if (i13 > 11) {
                i9 = i12 + 1;
                i11 = iE;
                i10 = 0;
            }
            return bVar2.s(timeZone, i9, i10, i11, i5, i6, i7, i8);
        }
        if (iE < 1) {
            i13--;
            if (i13 < 0) {
                i12--;
                i13 = 11;
            }
            iE += bVar2.e(i12, i13);
        }
        i9 = i12;
        i10 = i13;
        i11 = iE;
        return bVar2.s(timeZone, i9, i10, i11, i5, i6, i7, i8);
    }

    @Override // org.dmfs.rfc5545.calendarmetrics.b
    long v(int i2, int i3, int i4, int i5, int i6, int i7) {
        return ((((((((((((long) ((i2 - 1970) * MediaPlayer.MEDIA_PLAYER_OPTION_LAST_AUDIO_DEMUX_TIME)) + ((long) i3)) - 1) + ((long) y(i2)) + 13) * 24) + ((long) i4)) * 60) + ((long) i5)) * 60) + ((long) i6)) * 1000) + ((long) i7);
    }

    @Override // org.dmfs.rfc5545.calendarmetrics.b
    boolean x(int i2) {
        return (i2 & 3) == 0;
    }

    @Override // org.dmfs.rfc5545.calendarmetrics.b
    int y(int i2) {
        return ((i2 - 1) >> 2) - 492;
    }
}
