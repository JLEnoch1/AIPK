package com.efs.sdk.memleaksdk.monitor.internal;

import com.efs.sdk.memleaksdk.monitor.internal.e;
import java.io.File;
import java.util.Locale;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public class ah {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static Pattern f8368a = Pattern.compile("Threads:\\s*(\\d+)\\s*");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static Pattern f8369b = Pattern.compile("MemTotal:\\s*(\\d+)\\s*kB");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static Pattern f8370c = Pattern.compile("MemFree:\\s*(\\d+)\\s*kB");
    static Pattern d = Pattern.compile("MemAvailable:\\s*(\\d+)\\s*kB");
    public static c e = new c();
    public static c f = new c();
    public static b g = new b();
    public static b h = new b();
    public static a i = new a();
    public static a j = new a();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f8371a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f8372b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f8373c;
        public long d;
        public float e;
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f8374a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f8375b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f8376c;
        public float d;
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f8377a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int b(String str, Pattern pattern) {
        Matcher matcher = pattern.matcher(str);
        if (!matcher.matches()) {
            return 0;
        }
        MatchResult matchResult = matcher.toMatchResult();
        if (matchResult.groupCount() > 0) {
            try {
                return Integer.parseInt(matchResult.group(1));
            } catch (NumberFormatException e2) {
                g.b("UMonitor.Java", "match value parse failed", e2);
            }
        }
        return 0;
    }

    public static void a() throws Throwable {
        j = i;
        h = g;
        f = e;
        i = new a();
        e = new c();
        g = new b();
        i.f8371a = Runtime.getRuntime().maxMemory();
        i.f8372b = Runtime.getRuntime().totalMemory();
        i.f8373c = Runtime.getRuntime().freeMemory();
        a aVar = i;
        long j2 = aVar.f8372b - aVar.f8373c;
        aVar.d = j2;
        aVar.e = (j2 * 1.0f) / aVar.f8371a;
        e.a(new File("/proc/meminfo"), new e.a() { // from class: com.efs.sdk.memleaksdk.monitor.internal.ah.1
            @Override // com.efs.sdk.memleaksdk.monitor.internal.e.a
            public boolean a(String str) {
                if (str.startsWith("MemTotal")) {
                    ah.g.f8374a = ah.b(str, ah.f8369b);
                    return true;
                }
                if (str.startsWith("MemFree")) {
                    ah.g.f8375b = ah.b(str, ah.f8370c);
                    return true;
                }
                if (!str.startsWith("MemAvailable")) {
                    return true;
                }
                ah.g.f8376c = ah.b(str, ah.d);
                return true;
            }
        });
        e.a(new File("/proc/self/status"), new e.a() { // from class: com.efs.sdk.memleaksdk.monitor.internal.ah.2
            @Override // com.efs.sdk.memleaksdk.monitor.internal.e.a
            public boolean a(String str) {
                if (ah.e.f8377a != 0) {
                    return false;
                }
                if (!str.startsWith("Threads")) {
                    return true;
                }
                ah.e.f8377a = ah.b(str, ah.f8368a);
                return true;
            }
        });
        g.d = (r0.f8376c * 1.0f) / r0.f8374a;
        g.b("UMonitor.Java", "---- Monitor Memory ----");
        Locale locale = Locale.US;
        g.b("UMonitor.Java", String.format(locale, "java heap max:%d used ratio:%f%%", Long.valueOf(i.f8371a), Float.valueOf(i.e * 100.0f)));
        g.b("UMonitor.Java", String.format(locale, "process threads:%d", Integer.valueOf(e.f8377a)));
        g.b("UMonitor.Java", String.format(locale, "mem info total:%dkB free:%dkB available:%dkB, ratio: %.1f%%", Integer.valueOf(g.f8374a), Integer.valueOf(g.f8375b), Integer.valueOf(g.f8376c), Float.valueOf(g.d * 100.0f)));
    }
}
