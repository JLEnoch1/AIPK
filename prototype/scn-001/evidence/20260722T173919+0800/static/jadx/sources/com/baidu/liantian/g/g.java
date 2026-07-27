package com.baidu.liantian.g;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Message;
import com.baidu.liantian.rp.receiver.Receiver;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Lock f3949b = new ReentrantLock();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static g f3950c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.baidu.liantian.f.a f3951a;

    private g(Context context) {
        this.f3951a = new com.baidu.liantian.f.a(context);
    }

    public static g a(Context context) {
        g gVar = f3950c;
        if (gVar != null) {
            return gVar;
        }
        try {
            f3949b.lock();
            if (f3950c == null) {
                f3950c = new g(context);
            }
            return f3950c;
        } finally {
            f3949b.unlock();
        }
    }

    public final void b() {
        com.baidu.liantian.f.a aVar = this.f3951a;
        Message message = new Message();
        message.what = 7;
        aVar.a(message);
    }

    public final void c() {
        Message message = new Message();
        message.what = 2;
        this.f3951a.a(message);
    }

    public final void a() {
        com.baidu.liantian.f.a aVar = this.f3951a;
        if (aVar.f3940b == null) {
            aVar.f3940b = new Receiver();
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.b.r.p");
        aVar.f3939a.getApplicationContext().registerReceiver(aVar.f3940b, intentFilter, aVar.f3939a.getPackageName() + ".permission.liantian.RECEIVE", null);
        Message message = new Message();
        message.what = 5;
        aVar.a(message);
    }
}
