package com.netease.nimlib.ipc;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import com.umeng.analytics.pro.by;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
class d extends Handler implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f15251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Intent f15252b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicBoolean f15253c;
    private final String d;
    private int e;

    d(Context context, Intent intent, String str) {
        super(Looper.getMainLooper());
        this.f15253c = new AtomicBoolean();
        this.e = by.f18323b;
        this.f15251a = context.getApplicationContext();
        this.f15252b = intent;
        this.d = str;
        if (com.netease.nimlib.c.f().coreProcessStartTimeout > 0) {
            this.e = com.netease.nimlib.c.f().coreProcessStartTimeout;
        }
    }

    protected void a(IBinder iBinder) {
        com.netease.nimlib.log.c.b.a.d(this.d, "onConnected");
    }

    public final void b() {
        if (this.f15253c.compareAndSet(false, true)) {
            b(0);
        } else {
            com.netease.nimlib.log.c.b.a.c(this.d, "connect: connecting...");
        }
    }

    public final void c() {
        try {
            this.f15251a.unbindService(this);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public boolean d() {
        return this.f15253c.get();
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        if (message.what == 1) {
            a(message.arg1);
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        com.netease.nimlib.log.c.b.a.d(this.d, "onServiceConnected: binder#" + iBinder);
        if (iBinder == null) {
            return;
        }
        removeMessages(1);
        this.f15253c.set(false);
        a(iBinder);
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        com.netease.nimlib.log.c.b.a.d(this.d, "onServiceDisconnected#" + componentName.getClassName());
        a();
    }

    protected void a() {
        com.netease.nimlib.log.c.b.a.d(this.d, "onDisconnected");
    }

    private void c(int i) {
        com.netease.nimlib.log.c.b.a.d(this.d, "doConnect: tag#" + this.d + " count#" + i);
        if (i > 0) {
            com.netease.nimlib.log.c.b.a.e(this.d, "doConnect: unbind & stop service#" + this.f15252b);
            try {
                this.f15251a.unbindService(this);
                this.f15251a.stopService(this.f15252b);
            } catch (Throwable th) {
                com.netease.nimlib.log.c.b.a.d(this.d, "unbindService or stopService error: " + th);
            }
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 1;
        messageObtain.arg1 = i;
        com.netease.nimlib.log.c.b.a.d(this.d, "doConnect: start & bind service#" + this.f15252b);
        sendMessageDelayed(messageObtain, (long) this.e);
        this.f15251a.startService(this.f15252b);
        if (this.f15251a.bindService(this.f15252b, this, 1)) {
            return;
        }
        com.netease.nimlib.log.c.b.a.e(this.d, "doConnect: stop & bind service#" + this.f15252b);
        this.f15251a.stopService(this.f15252b);
        this.f15251a.bindService(this.f15252b, this, 1);
    }

    void a(int i) {
        com.netease.nimlib.log.c.b.a.d(this.d, "doTimeout: count#" + i);
        if (i >= 1) {
            this.f15253c.set(false);
        } else {
            b(i + 1);
        }
    }

    private void b(int i) {
        try {
            c(i);
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d(this.d, "connect core error: " + th);
        }
    }
}
