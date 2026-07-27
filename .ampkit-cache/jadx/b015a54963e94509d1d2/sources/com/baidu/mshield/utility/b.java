package com.baidu.mshield.utility;

import android.content.Context;
import android.os.Message;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Lock f5578a = new ReentrantLock();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static b f5579b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.baidu.mshield.rp.f.a f5580c;

    public b(Context context) {
        this.f5580c = new com.baidu.mshield.rp.f.a(context);
    }

    public static b a(Context context) {
        b bVar = f5579b;
        if (bVar != null) {
            return bVar;
        }
        try {
            f5578a.lock();
            if (f5579b == null) {
                f5579b = new b(context);
            }
            return f5579b;
        } finally {
            f5578a.unlock();
        }
    }

    public void b() {
        this.f5580c.e();
    }

    public void c() {
        Message message = new Message();
        message.what = 6;
        this.f5580c.a(message);
    }

    public void d() {
        Message message = new Message();
        message.what = 2;
        this.f5580c.a(message);
    }

    public void e() {
        Message message = new Message();
        message.what = 8;
        this.f5580c.a(message);
    }

    public void a(boolean z) {
        this.f5580c.a(z);
    }

    public void a(com.baidu.mshield.rp.d.a aVar) {
        Message message = new Message();
        message.what = 1;
        message.obj = aVar;
        this.f5580c.a(message);
    }

    public void a(com.baidu.mshield.rp.b.a aVar) {
        Message message = new Message();
        message.what = 3;
        message.obj = aVar;
        this.f5580c.a(message);
    }

    public void a(String str) {
        Message message = new Message();
        message.what = 11;
        message.obj = str;
        this.f5580c.a(message);
    }

    public void a() {
        Message message = new Message();
        message.what = 9;
        this.f5580c.a(message);
    }
}
