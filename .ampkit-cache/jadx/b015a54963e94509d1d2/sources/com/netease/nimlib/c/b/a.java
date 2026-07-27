package com.netease.nimlib.c.b;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.TextUtils;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static a f14869b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Handler f14870c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap<String, HandlerThread> f14871a = new HashMap<>();

    private a() {
    }

    public static Handler a(Context context) {
        Handler handler = f14870c;
        return handler == null ? context != null ? new Handler(context.getMainLooper()) : new Handler(Looper.getMainLooper()) : handler;
    }

    private HandlerThread c(String str) {
        HandlerThread handlerThread;
        synchronized (this.f14871a) {
            handlerThread = this.f14871a.get(str);
            if (handlerThread != null && handlerThread.getLooper() == null) {
                this.f14871a.remove(str);
                handlerThread = null;
            }
            if (handlerThread == null) {
                handlerThread = new HandlerThread(d(str));
                handlerThread.start();
                this.f14871a.put(str, handlerThread);
            }
        }
        return handlerThread;
    }

    private static String d(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("NIM-HT-");
        if (TextUtils.isEmpty(str)) {
            str = "DEFAULT";
        }
        sb.append(str);
        return sb.toString();
    }

    public final Handler b() {
        return a("MISC");
    }

    public static Handler b(Context context) {
        return context != null ? new Handler(context.getMainLooper()) : new Handler(Looper.getMainLooper());
    }

    public final Handler a() {
        return a("DEFAULT");
    }

    public final void b(String str) {
        synchronized (this.f14871a) {
            HandlerThread handlerThreadRemove = this.f14871a.remove(str);
            if (handlerThreadRemove == null) {
                return;
            }
            Looper looper = handlerThreadRemove.getLooper();
            if (looper == null) {
                return;
            }
            try {
                looper.quit();
            } catch (Exception unused) {
            }
        }
    }

    public final Handler a(String str) {
        return new Handler(c(str).getLooper());
    }

    public static synchronized a c() {
        if (f14869b == null) {
            f14869b = new a();
        }
        return f14869b;
    }
}
