package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class ai {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile ai f19267a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private SharedPreferences f249a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ScheduledThreadPoolExecutor f252a = new ScheduledThreadPoolExecutor(1);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Map<String, ScheduledFuture> f251a = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Object f250a = new Object();

    public static abstract class a implements Runnable {
        /* JADX INFO: renamed from: a */
        public abstract String mo263a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        a f19268a;

        public b(a aVar) {
            this.f19268a = aVar;
        }

        void a() {
        }

        void b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a();
            this.f19268a.run();
            b();
        }
    }

    private ai(Context context) {
        this.f249a = context.getSharedPreferences("mipush_extra", 0);
    }

    public static ai a(Context context) {
        if (f19267a == null) {
            synchronized (ai.class) {
                if (f19267a == null) {
                    f19267a = new ai(context);
                }
            }
        }
        return f19267a;
    }

    private static String a(String str) {
        return "last_job_time" + str;
    }

    private ScheduledFuture a(a aVar) {
        ScheduledFuture scheduledFuture;
        synchronized (this.f250a) {
            scheduledFuture = this.f251a.get(aVar.mo263a());
        }
        return scheduledFuture;
    }

    public void a(Runnable runnable) {
        a(runnable, 0);
    }

    public void a(Runnable runnable, int i) {
        this.f252a.schedule(runnable, i, TimeUnit.SECONDS);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m220a(a aVar) {
        return b(aVar, 0);
    }

    public boolean a(a aVar, int i) {
        return a(aVar, i, 0);
    }

    public boolean a(a aVar, int i, int i2) {
        return a(aVar, i, i2, false);
    }

    public boolean a(a aVar, int i, int i2, boolean z) {
        if (aVar == null || a(aVar) != null) {
            return false;
        }
        String strA = a(aVar.mo263a());
        aj ajVar = new aj(this, aVar, z, strA);
        if (!z) {
            long jAbs = Math.abs(System.currentTimeMillis() - this.f249a.getLong(strA, 0L)) / 1000;
            if (jAbs < i - i2) {
                i2 = (int) (((long) i) - jAbs);
            }
        }
        try {
            ScheduledFuture<?> scheduledFutureScheduleAtFixedRate = this.f252a.scheduleAtFixedRate(ajVar, i2, i, TimeUnit.SECONDS);
            synchronized (this.f250a) {
                this.f251a.put(aVar.mo263a(), scheduledFutureScheduleAtFixedRate);
            }
            return true;
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            return true;
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m221a(String str) {
        synchronized (this.f250a) {
            ScheduledFuture scheduledFuture = this.f251a.get(str);
            if (scheduledFuture == null) {
                return false;
            }
            this.f251a.remove(str);
            return scheduledFuture.cancel(false);
        }
    }

    public boolean b(a aVar, int i) {
        if (aVar == null || a(aVar) != null) {
            return false;
        }
        ScheduledFuture<?> scheduledFutureSchedule = this.f252a.schedule(new ak(this, aVar), i, TimeUnit.SECONDS);
        synchronized (this.f250a) {
            this.f251a.put(aVar.mo263a(), scheduledFutureSchedule);
        }
        return true;
    }
}
