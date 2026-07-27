package com.taobao.accs.net;

import com.taobao.accs.data.Message;

/* JADX INFO: loaded from: classes5.dex */
class x implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Message f18024a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ boolean f18025b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ w f18026c;

    x(w wVar, Message message, boolean z) {
        this.f18026c = wVar;
        this.f18024a = message;
        this.f18025b = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f18026c.t) {
            this.f18026c.a(this.f18024a);
            if (this.f18026c.t.size() == 0) {
                this.f18026c.t.add(this.f18024a);
            } else {
                Message message = (Message) this.f18026c.t.getFirst();
                if (this.f18024a.a() == 1 || this.f18024a.a() == 0) {
                    this.f18026c.t.addLast(this.f18024a);
                    if (message.a() == 2) {
                        this.f18026c.t.removeFirst();
                    }
                } else if (this.f18024a.a() != 2 || message.a() != 2) {
                    this.f18026c.t.addLast(this.f18024a);
                } else if (!message.d && this.f18024a.d) {
                    this.f18026c.t.removeFirst();
                    this.f18026c.t.addFirst(this.f18024a);
                }
            }
            if (this.f18025b || this.f18026c.s == 3) {
                try {
                    this.f18026c.t.notifyAll();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
