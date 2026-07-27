package com.beizi.fusion.tool;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AtomicBoolean f7384a = new AtomicBoolean();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile e f7385b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile ThreadPoolExecutor f7386c;
    private static volatile ThreadPoolExecutor d;
    private static volatile ThreadPoolExecutor e;
    private static volatile ThreadPoolExecutor f;

    private e() {
        if (f7384a.get()) {
            return;
        }
        a();
    }

    public static void a() {
        AtomicBoolean atomicBoolean = f7384a;
        if (atomicBoolean.get()) {
            return;
        }
        f7386c = i.a();
        d = i.b();
        e = i.c();
        f = i.d();
        atomicBoolean.set(true);
    }

    public static e b() {
        if (f7385b == null) {
            synchronized (e.class) {
                if (f7385b == null) {
                    f7385b = new e();
                }
            }
        }
        return f7385b;
    }

    public ExecutorService c() {
        if (f7386c == null) {
            f7386c = i.a();
        }
        return f7386c;
    }

    public ExecutorService d() {
        if (d == null) {
            d = i.b();
        }
        return d;
    }

    public ExecutorService e() {
        if (e == null) {
            e = i.c();
        }
        return e;
    }

    public ExecutorService f() {
        if (f == null) {
            f = i.d();
        }
        return f;
    }
}
