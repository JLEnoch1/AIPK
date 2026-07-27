package com.netease.nimlib.n.f;

import android.os.SystemClock;
import com.netease.nimlib.biz.i;
import com.netease.nimlib.j;
import com.netease.nimlib.log.b;
import com.netease.nimlib.m.c;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    public static boolean a() {
        return j.b() ? i.a().b().a() : c.d().a();
    }

    public static long b() {
        long jC = j.b() ? i.a().b().c() : c.d().c();
        if (jC < 0) {
            com.netease.nimlib.log.c.b.a.d("NtpTimeUtil", "getServerNow no NTP");
            return System.currentTimeMillis();
        }
        b.a("NtpTimeUtil", String.format(Locale.ENGLISH, "getServerNow currentTime = %d, time = %d", Long.valueOf(System.currentTimeMillis()), Long.valueOf(jC)));
        return jC;
    }

    public static long c() {
        return j.b() ? i.a().b().b().a().b() : c.d().b().a().b();
    }

    private static long a(long j) {
        long jA;
        if (j == 0) {
            return 0L;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (j.b()) {
            jA = i.a().b().a((j - jCurrentTimeMillis) + jElapsedRealtime);
        } else {
            jA = c.d().a((j - jCurrentTimeMillis) + jElapsedRealtime);
        }
        if (jA < 0) {
            com.netease.nimlib.log.c.b.a.d("NtpTimeUtil", "getServerTimestamp no NTP");
            return j;
        }
        b.a("NtpTimeUtil", String.format(Locale.ENGLISH, "getServerTimestamp localTimestamp = %d, time = %d", Long.valueOf(j), Long.valueOf(jA)));
        return jA;
    }

    private static long b(long j) {
        long jA;
        if (j.b()) {
            jA = i.a().b().a(j);
        } else {
            jA = c.d().a(j);
        }
        if (jA < 0) {
            com.netease.nimlib.log.c.b.a.d("NtpTimeUtil", "getServerTimestampByElapsedRealtime no NTP");
            return (System.currentTimeMillis() + j) - SystemClock.elapsedRealtime();
        }
        b.a("NtpTimeUtil", String.format(Locale.ENGLISH, "getServerTimestampByElapsedRealtime elapsedRealtime = %d, time = %d", Long.valueOf(j), Long.valueOf(jA)));
        return jA;
    }

    public static long a(boolean z) {
        if (!z) {
            return System.currentTimeMillis();
        }
        return b();
    }

    public static long a(boolean z, long j) {
        return !z ? j : a(j);
    }

    public static long b(boolean z, long j) {
        if (!z) {
            return (System.currentTimeMillis() + j) - SystemClock.elapsedRealtime();
        }
        return b(j);
    }
}
