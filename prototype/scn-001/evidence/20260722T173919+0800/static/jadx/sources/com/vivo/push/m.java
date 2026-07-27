package com.vivo.push;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: classes5.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Handler f19107a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final HandlerThread f19108b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Handler f19109c;

    static {
        HandlerThread handlerThread = new HandlerThread("push_client_thread");
        f19108b = handlerThread;
        handlerThread.start();
        f19109c = new n(handlerThread.getLooper());
    }

    public static void a(l lVar) {
        if (lVar == null) {
            com.vivo.push.util.p.a("PushClientThread", "client thread error, task is null!");
            return;
        }
        int iA = lVar.a();
        Message message = new Message();
        message.what = iA;
        message.obj = lVar;
        f19109c.sendMessageDelayed(message, 0L);
    }

    public static void b(Runnable runnable) {
        f19107a.post(runnable);
    }

    public static void c(Runnable runnable) {
        Handler handler = f19109c;
        if (handler != null) {
            handler.post(runnable);
        }
    }

    public static void a(Runnable runnable) {
        Handler handler = f19109c;
        handler.removeCallbacks(runnable);
        handler.postDelayed(runnable, 15000L);
    }
}
