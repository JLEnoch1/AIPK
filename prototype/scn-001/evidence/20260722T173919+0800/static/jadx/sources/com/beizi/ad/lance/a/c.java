package com.beizi.ad.lance.a;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AtomicBoolean f6945a = new AtomicBoolean();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile c f6946b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile ThreadPoolExecutor f6947c;
    private static volatile ThreadPoolExecutor d;
    private static volatile ThreadPoolExecutor e;
    private static volatile ThreadPoolExecutor f;
    private static volatile ScheduledThreadPoolExecutor g;

    private c() {
        if (f6945a.get()) {
            return;
        }
        a();
    }

    public static void a() {
        AtomicBoolean atomicBoolean = f6945a;
        if (atomicBoolean.get()) {
            return;
        }
        f6947c = e.a();
        e = e.c();
        f = e.d();
        atomicBoolean.set(true);
    }

    public static c b() {
        if (f6946b == null) {
            synchronized (c.class) {
                if (f6946b == null) {
                    f6946b = new c();
                }
            }
        }
        return f6946b;
    }

    public ExecutorService c() {
        if (f6947c == null) {
            f6947c = e.a();
        }
        return f6947c;
    }

    public ExecutorService d() {
        if (d == null) {
            d = e.b();
        }
        return d;
    }

    public ExecutorService e() {
        if (e == null) {
            e = e.c();
        }
        return e;
    }

    public ExecutorService f() {
        if (f == null) {
            f = e.d();
        }
        return f;
    }

    public ScheduledThreadPoolExecutor g() {
        if (g == null) {
            g = e.e();
        }
        return g;
    }
}
