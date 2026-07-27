package com.xiaomi.channel.commonutils.logger;

import android.content.Context;
import android.os.Process;
import android.util.Log;
import com.xiaomi.push.l;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f19180a = 2;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static Context f166a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static boolean f172a = false;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static String f169a = "XMPush-" + Process.myPid();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static LoggerInterface f167a = new a();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final HashMap<Integer, Long> f170a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final HashMap<Integer, String> f19181b = new HashMap<>();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final Integer f168a = -1;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static AtomicInteger f171a = new AtomicInteger(1);

    static class a implements LoggerInterface {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f19182a = b.f169a;

        a() {
        }

        @Override // com.xiaomi.channel.commonutils.logger.LoggerInterface
        public void log(String str) {
            Log.v(this.f19182a, str);
        }

        @Override // com.xiaomi.channel.commonutils.logger.LoggerInterface
        public void log(String str, Throwable th) {
            Log.v(this.f19182a, str, th);
        }

        @Override // com.xiaomi.channel.commonutils.logger.LoggerInterface
        public void setTag(String str) {
            this.f19182a = str;
        }
    }

    public static int a() {
        return f19180a;
    }

    public static Integer a(String str) {
        if (f19180a > 1) {
            return f168a;
        }
        Integer numValueOf = Integer.valueOf(f171a.incrementAndGet());
        f170a.put(numValueOf, Long.valueOf(System.currentTimeMillis()));
        f19181b.put(numValueOf, str);
        f167a.log(str + " starts");
        return numValueOf;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private static String m147a(String str) {
        return b() + str;
    }

    public static String a(String str, String str2) {
        return "[" + str + "] " + str2;
    }

    public static void a(int i) {
        if (i < 0 || i > 5) {
            a(2, "set log level as " + i);
        }
        f19180a = i;
    }

    public static void a(int i, String str) {
        if (i >= f19180a) {
            f167a.log(str);
        }
    }

    public static void a(int i, String str, Throwable th) {
        if (i >= f19180a) {
            f167a.log(str, th);
        }
    }

    public static void a(int i, Throwable th) {
        if (i >= f19180a) {
            f167a.log("", th);
        }
    }

    public static void a(Context context) {
        f166a = context;
        if (l.m675a(context)) {
            f172a = true;
        }
    }

    public static void a(LoggerInterface loggerInterface) {
        f167a = loggerInterface;
    }

    public static void a(Integer num) {
        if (f19180a <= 1) {
            HashMap<Integer, Long> map = f170a;
            if (map.containsKey(num)) {
                long jLongValue = map.remove(num).longValue();
                String strRemove = f19181b.remove(num);
                long jCurrentTimeMillis = System.currentTimeMillis() - jLongValue;
                f167a.log(strRemove + " ends in " + jCurrentTimeMillis + " ms");
            }
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static void m148a(String str) {
        a(2, m147a(str));
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static void m149a(String str, String str2) {
        a(2, b(str, str2));
    }

    public static void a(String str, Throwable th) {
        a(4, m147a(str), th);
    }

    public static void a(Throwable th) {
        a(4, th);
    }

    private static String b() {
        return "[Tid:" + Thread.currentThread().getId() + "] ";
    }

    private static String b(String str, String str2) {
        return b() + a(str, str2);
    }

    public static void b(String str) {
        a(0, m147a(str));
    }

    public static void c(String str) {
        a(1, m147a(str));
    }

    public static void d(String str) {
        a(4, m147a(str));
    }

    public static void e(String str) {
        if (f172a) {
            m148a(str);
        } else {
            Log.i(f169a, m147a(str));
        }
    }
}
