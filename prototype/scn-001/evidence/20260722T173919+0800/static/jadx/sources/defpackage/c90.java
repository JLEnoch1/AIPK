package defpackage;

import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class c90 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static SimpleDateFormat f2436a = new SimpleDateFormat("yyyyMMdd_HHmmssSS");

    public static int a(long j) {
        try {
            return (int) Math.abs(h64.c(String.valueOf(System.currentTimeMillis()).substring(0, 10)) - j);
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    public static String b(long j) {
        Locale locale = Locale.getDefault();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        return String.format(locale, "%02d:%02d", Long.valueOf(timeUnit.toMinutes(j)), Long.valueOf(timeUnit.toSeconds(j) - TimeUnit.MINUTES.toSeconds(timeUnit.toMinutes(j))));
    }

    public static String c() {
        return f2436a.format(Long.valueOf(System.currentTimeMillis()));
    }

    public static String d(String str) {
        return str + f2436a.format(Long.valueOf(System.currentTimeMillis()));
    }
}
