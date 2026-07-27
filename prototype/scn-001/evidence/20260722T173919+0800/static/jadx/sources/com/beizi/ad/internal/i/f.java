package com.beizi.ad.internal.i;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import java.io.File;
import java.io.IOException;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes2.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f6687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ExecutorService f6688b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, g> f6689c;
    private final ServerSocket d;
    private final int e;
    private final Thread f;
    private final com.beizi.ad.internal.i.c g;
    private final j h;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private File f6690a;
        private com.beizi.ad.internal.i.b.c d;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private com.beizi.ad.internal.i.a.a f6692c = new com.beizi.ad.internal.i.a.g(536870912);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private com.beizi.ad.internal.i.a.c f6691b = new com.beizi.ad.internal.i.a.f();

        public a(Context context) {
            this.d = com.beizi.ad.internal.i.b.d.a(context);
            this.f6690a = q.a(context);
        }

        private com.beizi.ad.internal.i.c b() {
            return new com.beizi.ad.internal.i.c(this.f6690a, this.f6691b, this.f6692c, this.d);
        }

        public a a(long j) {
            this.f6692c = new com.beizi.ad.internal.i.a.g(j);
            return this;
        }

        public f a() {
            return new f(b());
        }
    }

    private final class b implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Socket f6694b;

        public b(Socket socket) {
            this.f6694b = socket;
        }

        @Override // java.lang.Runnable
        public void run() {
            f.this.a(this.f6694b);
        }
    }

    private final class c implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final CountDownLatch f6696b;

        public c(CountDownLatch countDownLatch) {
            this.f6696b = countDownLatch;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f6696b.countDown();
            f.this.b();
        }
    }

    private void a(Throwable th) {
    }

    private String c(String str) {
        String strB = com.beizi.ad.lance.a.b.b("aHR0cDovLyVzOiVkLyVz");
        if (TextUtils.isEmpty(strB)) {
            return null;
        }
        return String.format(Locale.US, strB, com.beizi.ad.lance.a.b.b("MTI3LjAuMC4x"), Integer.valueOf(this.e), n.b(str));
    }

    private File d(String str) {
        com.beizi.ad.internal.i.c cVar = this.g;
        return new File(cVar.f6678a, cVar.f6679b.a(str));
    }

    private g e(String str) throws m {
        g gVar;
        synchronized (this.f6687a) {
            gVar = this.f6689c.get(str);
            if (gVar == null) {
                gVar = new g(str, this.g);
                this.f6689c.put(str, gVar);
            }
        }
        return gVar;
    }

    public boolean b(String str) {
        k.a(str, "Url can't be null!");
        return d(str).exists();
    }

    private f(com.beizi.ad.internal.i.c cVar) {
        this.f6687a = new Object();
        this.f6688b = Executors.newFixedThreadPool(8);
        this.f6689c = new ConcurrentHashMap();
        this.g = (com.beizi.ad.internal.i.c) k.a(cVar);
        try {
            ServerSocket serverSocket = new ServerSocket(0, 8, InetAddress.getByName(com.beizi.ad.lance.a.b.b("MTI3LjAuMC4x")));
            this.d = serverSocket;
            int localPort = serverSocket.getLocalPort();
            this.e = localPort;
            CountDownLatch countDownLatch = new CountDownLatch(1);
            Thread thread = new Thread(new c(countDownLatch));
            this.f = thread;
            thread.start();
            countDownLatch.await();
            this.h = new j(com.beizi.ad.lance.a.b.b("MTI3LjAuMC4x"), localPort);
        } catch (IOException | InterruptedException e) {
            this.f6688b.shutdown();
            throw new IllegalStateException("Error starting local proxy server", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        while (!Thread.currentThread().isInterrupted()) {
            try {
                this.f6688b.submit(new b(this.d.accept()));
            } catch (IOException e) {
                a(new m("Error during waiting connection", e));
                return;
            }
        }
    }

    public String a(String str) {
        return a(str, true);
    }

    private void c(Socket socket) {
        try {
            if (socket.isInputShutdown()) {
                return;
            }
            socket.shutdownInput();
        } catch (SocketException unused) {
        } catch (IOException e) {
            a(new m("Error closing socket input stream", e));
        }
    }

    private void d(Socket socket) {
        try {
            if (socket.isOutputShutdown()) {
                return;
            }
            socket.shutdownOutput();
        } catch (IOException unused) {
        }
    }

    public String a(String str, boolean z) {
        if (!z || !b(str)) {
            return a() ? c(str) : str;
        }
        File fileD = d(str);
        a(fileD);
        return Uri.fromFile(fileD).toString();
    }

    private void b(Socket socket) {
        c(socket);
        d(socket);
        e(socket);
    }

    private void e(Socket socket) {
        try {
            if (socket.isClosed()) {
                return;
            }
            socket.close();
        } catch (IOException e) {
            a(new m("Error closing socket", e));
        }
    }

    private boolean a() {
        return this.h.a(3, 70);
    }

    private void a(File file) {
        try {
            this.g.f6680c.a(file);
        } catch (IOException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Socket socket) {
        try {
            try {
                d dVarA = d.a(socket.getInputStream());
                String strC = n.c(dVarA.f6681a);
                if (this.h.a(strC)) {
                    this.h.a(socket);
                } else {
                    e(strC).a(dVarA, socket);
                }
            } finally {
                b(socket);
            }
        } catch (m e) {
            a(new m("Error processing request", e));
        } catch (SocketException unused) {
        } catch (IOException e2) {
            a(new m("Error processing request", e2));
        }
    }
}
