package com.baidu.mshield.x6.f;

import android.os.Handler;
import android.os.HandlerThread;

/* JADX INFO: loaded from: classes2.dex */
public class c extends HandlerThread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile c f5692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Handler f5693b;

    public c() {
        super("BackgroundThread", 10);
    }

    public static void a() {
        if (f5692a == null) {
            f5692a = new c();
            f5692a.start();
            f5693b = new Handler(f5692a.getLooper());
        }
    }

    public static Handler b() {
        Handler handler;
        try {
            synchronized (c.class) {
                a();
                handler = f5693b;
            }
            return handler;
        } catch (Throwable th) {
            f.b(th);
            return f5693b;
        }
    }
}
