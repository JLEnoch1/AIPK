package com.netease.nimlib.net.b.d;

import android.util.SparseArray;
import com.netease.nimlib.net.b.a.b;
import com.netease.nimlib.net.b.a.c;
import java.io.IOException;
import java.net.SocketAddress;
import java.net.SocketException;
import java.nio.ByteBuffer;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.SocketChannel;
import java.nio.channels.spi.SelectorProvider;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.netease.nimlib.net.b.a.a f15807a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SocketChannel f15808b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SelectionKey f15809c;
    private boolean d = false;
    private final List<C0566a> e = new LinkedList();

    /* JADX INFO: renamed from: com.netease.nimlib.net.b.d.a$a, reason: collision with other inner class name */
    private static class C0566a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ByteBuffer f15811a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        c f15812b;

        C0566a(ByteBuffer byteBuffer, c cVar) {
            this.f15811a = byteBuffer;
            this.f15812b = cVar;
        }
    }

    public a(com.netease.nimlib.net.b.a.a aVar) {
        this.f15807a = aVar;
    }

    public <T> void a(SparseArray<Object> sparseArray) throws Exception {
        SocketChannel socketChannelOpenSocketChannel = SelectorProvider.provider().openSocketChannel();
        this.f15808b = socketChannelOpenSocketChannel;
        socketChannelOpenSocketChannel.configureBlocking(false);
        b(sparseArray);
    }

    public boolean b() {
        SocketChannel socketChannel = this.f15808b;
        return socketChannel != null && socketChannel.isOpen() && this.f15808b.isConnected();
    }

    public void c() throws IOException {
        this.f15808b.close();
        Iterator<C0566a> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().f15812b.a((Throwable) new b("Throwable in JavaSocket close", com.netease.nimlib.net.b.e.a.a(this.f15807a)));
        }
        this.e.clear();
    }

    public void d() {
        if (this.d) {
            return;
        }
        this.d = true;
        Iterator<C0566a> it = this.e.iterator();
        while (it.hasNext()) {
            C0566a next = it.next();
            if (!b(next.f15811a, next.f15812b)) {
                break;
            } else {
                it.remove();
            }
        }
        this.d = false;
    }

    public boolean e() {
        return this.d;
    }

    public void f() throws Exception {
        if (!this.f15808b.finishConnect()) {
            throw new Error();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x002a, code lost:
    
        a(r2);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean b(java.nio.ByteBuffer r6, com.netease.nimlib.net.b.a.c r7) {
        /*
            r5 = this;
            int r0 = r6.remaining()
            r1 = 0
            r2 = 1
            if (r0 != 0) goto Lc
            r7.a(r1)
            return r2
        Lc:
            r0 = 9
        Le:
            r3 = 16
            r4 = 0
            if (r0 >= r3) goto L29
            java.nio.channels.SocketChannel r3 = r5.f15808b     // Catch: java.lang.Throwable -> L2e
            int r3 = r3.write(r6)     // Catch: java.lang.Throwable -> L2e
            if (r3 != 0) goto L1c
            goto L2a
        L1c:
            int r3 = r6.remaining()     // Catch: java.lang.Throwable -> L2e
            if (r3 > 0) goto L26
            r7.a(r1)     // Catch: java.lang.Throwable -> L2e
            return r2
        L26:
            int r0 = r0 + 1
            goto Le
        L29:
            r2 = 0
        L2a:
            r5.a(r2)     // Catch: java.lang.Throwable -> L2e
            goto L38
        L2e:
            r6 = move-exception
            com.netease.nimlib.net.b.a.a r7 = r5.f15807a
            com.netease.nimlib.net.b.a.g r7 = r7.a()
            r7.a(r6)
        L38:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.netease.nimlib.net.b.d.a.b(java.nio.ByteBuffer, com.netease.nimlib.net.b.a.c):boolean");
    }

    public SelectionKey a(Selector selector, com.netease.nimlib.net.b.a.a aVar) throws ClosedChannelException {
        SelectionKey selectionKeyRegister = this.f15808b.register(selector, 0, aVar);
        this.f15809c = selectionKeyRegister;
        return selectionKeyRegister;
    }

    public boolean a(SocketAddress socketAddress) throws Exception {
        return b(socketAddress);
    }

    public boolean a() {
        SocketChannel socketChannel = this.f15808b;
        return socketChannel != null && socketChannel.isOpen();
    }

    public int a(ByteBuffer byteBuffer) throws IOException {
        return this.f15808b.read(byteBuffer);
    }

    public void a(ByteBuffer byteBuffer, c cVar) {
        this.e.add(new C0566a(byteBuffer, cVar));
        d();
    }

    private void b(SparseArray<Object> sparseArray) throws SocketException {
        for (int i = 0; i < sparseArray.size(); i++) {
            a(sparseArray.keyAt(i), sparseArray.valueAt(i));
        }
    }

    private <T> boolean a(int i, Object obj) throws SocketException {
        if (i == 4098) {
            this.f15808b.socket().setReceiveBufferSize(((Integer) obj).intValue());
        } else if (i == 4097) {
            this.f15808b.socket().setSendBufferSize(((Integer) obj).intValue());
        } else if (i == 1) {
            this.f15808b.socket().setTcpNoDelay(((Boolean) obj).booleanValue());
        } else if (i == 8) {
            this.f15808b.socket().setKeepAlive(((Boolean) obj).booleanValue());
        } else if (i == 4) {
            this.f15808b.socket().setReuseAddress(((Boolean) obj).booleanValue());
        } else if (i == 128) {
            int iIntValue = ((Integer) obj).intValue();
            this.f15808b.socket().setSoLinger(iIntValue > 0, iIntValue);
        } else if (i == 3) {
            this.f15808b.socket().setTrafficClass(((Integer) obj).intValue());
        }
        return true;
    }

    protected boolean b(SocketAddress socketAddress) throws Exception {
        try {
            boolean zConnect = this.f15808b.connect(socketAddress);
            if (!zConnect) {
                this.f15809c.interestOps(8);
            }
            return zConnect;
        } catch (Throwable th) {
            try {
                this.f15808b.close();
            } catch (IOException unused) {
            }
            throw th;
        }
    }

    private void a(boolean z) {
        if (z) {
            this.f15809c.interestOps(4);
        } else {
            this.f15807a.c().execute(new Runnable() { // from class: com.netease.nimlib.net.b.d.a.1
                @Override // java.lang.Runnable
                public void run() {
                    a.this.d();
                }
            });
        }
    }
}
