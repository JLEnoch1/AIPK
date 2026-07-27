package com.netease.yunxin.artemis.Artemis;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.MessageQueue;
import com.netease.yunxin.artemis.ArtemisTask.YXArtemisPullTask;
import com.netease.yunxin.artemis.a.e;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends HandlerThread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static a f17572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Handler f17573b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Handler f17574c;

    private a(String str, Context context) {
        super(str);
        f17574c = new Handler(context.getMainLooper());
        a(YXArtemisPullTask.mIdlePullTask);
    }

    public static void a(b bVar) {
        Handler handler;
        if (bVar == null || (handler = f17573b) == null) {
            return;
        }
        handler.postDelayed(bVar, bVar.getDelay());
    }

    public static void a() {
        Handler handler = f17573b;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    public static a a(Context context) {
        a aVar = f17572a;
        if (aVar != null && aVar.isAlive()) {
            return f17572a;
        }
        a aVar2 = new a("YXArtemisEngine", context);
        f17572a = aVar2;
        aVar2.setUncaughtExceptionHandler(new e());
        f17572a.start();
        f17573b = new Handler(f17572a.getLooper());
        return f17572a;
    }

    public final void a(final MessageQueue.IdleHandler idleHandler) {
        Handler handler = f17574c;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.netease.yunxin.artemis.Artemis.a.1
                @Override // java.lang.Runnable
                public final void run() {
                    Looper.myQueue().addIdleHandler(idleHandler);
                }
            });
        }
    }

    public static boolean a(Runnable runnable) {
        if (f17573b == null || Build.VERSION.SDK_INT < 29) {
            return false;
        }
        return f17573b.hasCallbacks(runnable);
    }
}
