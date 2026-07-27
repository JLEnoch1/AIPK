package com.mob.mcl.c;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.SocketAddress;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Socket f13573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f13574b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public SocketAddress f13575c;
    public final AtomicBoolean d;
    final Map<c, Long> e;

    /* JADX INFO: renamed from: com.mob.mcl.c.a$a, reason: collision with other inner class name */
    class C0507a extends Thread {
        public C0507a(String str) {
            super(str);
            setDaemon(true);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            a.this.a();
        }
    }

    public a(Socket socket, d dVar) {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.d = atomicBoolean;
        this.e = new WeakHashMap();
        this.f13573a = socket;
        this.f13574b = dVar;
        atomicBoolean.getAndSet(true);
        dVar.a(this);
        new C0507a("mlp-worker").start();
    }

    public c a(e eVar) {
        c cVar = new c();
        synchronized (this.e) {
            this.e.put(cVar, Long.valueOf(eVar.f13596c));
        }
        try {
            OutputStream outputStream = this.f13573a.getOutputStream();
            outputStream.write(eVar.a());
            outputStream.flush();
            return cVar;
        } catch (Throwable th) {
            this.f13574b.a(this, th);
            return null;
        }
    }

    void a() {
        try {
            InputStream inputStream = this.f13573a.getInputStream();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[8096];
            while (true) {
                int i = inputStream.read(bArr);
                if (-1 == i) {
                    return;
                }
                int iB = 0;
                byteArrayOutputStream.write(bArr, 0, i);
                if (i < 8096) {
                    byteArrayOutputStream.flush();
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    ByteBuffer byteBufferWrap = ByteBuffer.wrap(byteArray);
                    while (byteBufferWrap.hasRemaining() && byteBufferWrap.get() != 1) {
                        iB++;
                    }
                    List<e> listA = e.a((ByteBuffer) byteBufferWrap.position(iB));
                    Iterator<e> it = listA.iterator();
                    while (it.hasNext()) {
                        iB += it.next().b();
                    }
                    a(listA);
                    byteArrayOutputStream.reset();
                    if (byteArray.length - iB > 0) {
                        byteArrayOutputStream.write(byteArray, iB, byteArray.length - iB);
                    }
                }
            }
        } catch (Throwable th) {
            this.f13574b.a(this, th);
            a(true);
        }
    }

    void a(List<e> list) {
        for (e eVar : list) {
            d dVar = this.f13574b;
            if (dVar != null && eVar.f13595b >= 9001) {
                dVar.a(this, eVar);
            }
            if (eVar.f13595b < 9001) {
                Iterator<Map.Entry<c, Long>> it = this.e.entrySet().iterator();
                while (true) {
                    if (it.hasNext()) {
                        Map.Entry<c, Long> next = it.next();
                        if (next.getValue().equals(Long.valueOf(eVar.f13596c))) {
                            next.getKey().a(eVar);
                            break;
                        }
                    }
                }
            }
        }
    }

    public void a(boolean z) {
        if (this.d.getAndSet(false)) {
            try {
                this.f13573a.close();
                this.f13574b.a(this, z);
            } catch (Throwable unused) {
            }
            this.d.getAndSet(false);
            this.e.clear();
        }
    }
}
