package com.beizi.ad.internal.i;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.io.File;
import java.io.IOException;
import java.net.Socket;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicInteger f6697a = new AtomicInteger(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6698b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile e f6699c;
    private final List<b> d;
    private final b e;
    private final c f;

    private static final class a extends Handler implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f6700a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<b> f6701b;

        public a(String str, List<b> list) {
            super(Looper.getMainLooper());
            this.f6700a = str;
            this.f6701b = list;
        }

        @Override // com.beizi.ad.internal.i.b
        public void a(File file, String str, int i) {
            Message messageObtainMessage = obtainMessage();
            messageObtainMessage.arg1 = i;
            messageObtainMessage.obj = file;
            sendMessage(messageObtainMessage);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Iterator<b> it = this.f6701b.iterator();
            while (it.hasNext()) {
                it.next().a((File) message.obj, this.f6700a, message.arg1);
            }
        }
    }

    public g(String str, c cVar) {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.d = copyOnWriteArrayList;
        this.f6698b = (String) k.a(str);
        this.f = (c) k.a(cVar);
        this.e = new a(str, copyOnWriteArrayList);
    }

    private synchronized void b() {
        if (this.f6697a.decrementAndGet() <= 0) {
            this.f6699c.a();
            this.f6699c = null;
        }
    }

    private e c() throws m {
        e eVar = new e(new h(this.f6698b, this.f.d), new com.beizi.ad.internal.i.a.b(this.f.a(this.f6698b), this.f.f6680c));
        eVar.a(this.e);
        return eVar;
    }

    public void a(d dVar, Socket socket) throws m, IOException {
        a();
        try {
            this.f6697a.incrementAndGet();
            this.f6699c.a(dVar, socket);
        } finally {
            b();
        }
    }

    private synchronized void a() throws m {
        this.f6699c = this.f6699c == null ? c() : this.f6699c;
    }
}
