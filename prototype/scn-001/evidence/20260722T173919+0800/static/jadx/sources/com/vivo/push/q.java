package com.vivo.push;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: classes5.dex */
public abstract class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Context f19120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Handler f19121b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f19122c = new Object();

    class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            q.this.b(message);
        }
    }

    public q() {
        HandlerThread handlerThread = new HandlerThread(getClass().getSimpleName(), 1);
        handlerThread.start();
        this.f19121b = new a(handlerThread.getLooper());
    }

    public final void a(Context context) {
        this.f19120a = context;
    }

    public abstract void b(Message message);

    public final void a(Message message) {
        synchronized (this.f19122c) {
            Handler handler = this.f19121b;
            if (handler == null) {
                String str = "Dead worker dropping a message: " + message.what;
                com.vivo.push.util.p.e(getClass().getSimpleName(), str + " (Thread " + Thread.currentThread().getId() + ")");
            } else {
                handler.sendMessage(message);
            }
        }
    }
}
