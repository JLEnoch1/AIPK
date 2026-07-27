package com.baidu.xclient.gdid.j;

import android.os.Handler;
import android.os.HandlerThread;

/* JADX INFO: loaded from: classes2.dex */
public class b extends HandlerThread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static b f6202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Handler f6203b;

    public b() {
        super("BackgroundThread", 10);
    }

    public static b a() {
        b bVar;
        synchronized (b.class) {
            c();
            bVar = f6202a;
        }
        return bVar;
    }

    public static Handler b() {
        Handler handler;
        synchronized (b.class) {
            c();
            handler = f6203b;
        }
        return handler;
    }

    public static void c() {
        if (f6202a == null) {
            b bVar = new b();
            f6202a = bVar;
            bVar.start();
            f6203b = new Handler(f6202a.getLooper());
        }
    }

    public void a(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        try {
            b().post(runnable);
        } catch (Throwable th) {
            d.a(th);
        }
    }
}
