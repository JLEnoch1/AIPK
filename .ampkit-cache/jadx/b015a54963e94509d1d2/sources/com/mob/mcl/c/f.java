package com.mob.mcl.c;

import java.net.Socket;
import java.net.SocketAddress;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes4.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    a f13597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final d f13598b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final AtomicLong f13599c = new AtomicLong();

    public f(d dVar) {
        this.f13598b = dVar;
    }

    public void a() {
        a aVar = this.f13597a;
        if (aVar != null) {
            aVar.a(false);
        }
    }

    public boolean b() {
        a aVar = this.f13597a;
        return aVar != null && aVar.d.get();
    }

    public void a(SocketAddress socketAddress, boolean z, boolean z2, int i) throws Throwable {
        a aVar = this.f13597a;
        if (aVar != null) {
            if (!socketAddress.equals(aVar.f13575c)) {
                this.f13597a.a(false);
            } else if (b()) {
                return;
            }
        }
        Socket socket = new Socket();
        socket.setKeepAlive(z);
        socket.setTcpNoDelay(z2);
        socket.connect(socketAddress, i);
        a aVar2 = new a(socket, this.f13598b);
        this.f13597a = aVar2;
        aVar2.f13575c = socketAddress;
    }

    public c a(e eVar) {
        if (eVar.f13596c == 0) {
            eVar.f13596c = this.f13599c.incrementAndGet();
        }
        return this.f13597a.a(eVar);
    }
}
