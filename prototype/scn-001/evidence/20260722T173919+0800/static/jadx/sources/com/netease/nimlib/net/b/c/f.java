package com.netease.nimlib.net.b.c;

import android.os.SystemClock;
import com.netease.nimlib.net.b.a.k;
import java.io.IOException;
import java.nio.channels.CancelledKeyException;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.spi.SelectorProvider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f15799a = "f";
    private boolean e;
    private boolean f;
    private final AtomicBoolean d = new AtomicBoolean();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SelectorProvider f15801c = SelectorProvider.provider();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Selector f15800b = o();

    private Selector o() {
        try {
            return this.f15801c.openSelector();
        } catch (IOException e) {
            throw new com.netease.nimlib.net.b.a.b("failed to open a new selector", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:41:?, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void p() {
        /*
            r7 = this;
            boolean r0 = r7.h()
            if (r0 != 0) goto Lf
            com.netease.nimlib.net.b.c.f$1 r0 = new com.netease.nimlib.net.b.c.f$1
            r0.<init>()
            r7.execute(r0)
            return
        Lf:
            java.nio.channels.Selector r0 = r7.f15800b
            if (r0 != 0) goto L14
            return
        L14:
            java.nio.channels.Selector r1 = r7.o()     // Catch: java.lang.Exception -> L7c
        L18:
            java.util.Set r2 = r0.keys()     // Catch: java.util.ConcurrentModificationException -> L18
            java.util.Iterator r2 = r2.iterator()     // Catch: java.util.ConcurrentModificationException -> L18
        L20:
            boolean r3 = r2.hasNext()     // Catch: java.util.ConcurrentModificationException -> L18
            if (r3 == 0) goto L6d
            java.lang.Object r3 = r2.next()     // Catch: java.util.ConcurrentModificationException -> L18
            java.nio.channels.SelectionKey r3 = (java.nio.channels.SelectionKey) r3     // Catch: java.util.ConcurrentModificationException -> L18
            java.lang.Object r4 = r3.attachment()     // Catch: java.util.ConcurrentModificationException -> L18
            boolean r5 = r3.isValid()     // Catch: java.lang.Exception -> L5b
            if (r5 == 0) goto L20
            java.nio.channels.SelectableChannel r5 = r3.channel()     // Catch: java.lang.Exception -> L5b
            java.nio.channels.SelectionKey r5 = r5.keyFor(r1)     // Catch: java.lang.Exception -> L5b
            if (r5 == 0) goto L41
            goto L20
        L41:
            int r5 = r3.interestOps()     // Catch: java.lang.Exception -> L5b
            r3.cancel()     // Catch: java.lang.Exception -> L5b
            java.nio.channels.SelectableChannel r3 = r3.channel()     // Catch: java.lang.Exception -> L5b
            java.nio.channels.SelectionKey r3 = r3.register(r1, r5, r4)     // Catch: java.lang.Exception -> L5b
            boolean r5 = r4 instanceof com.netease.nimlib.net.b.a.k     // Catch: java.lang.Exception -> L5b
            if (r5 == 0) goto L20
            r5 = r4
            com.netease.nimlib.net.b.a.k r5 = (com.netease.nimlib.net.b.a.k) r5     // Catch: java.lang.Exception -> L5b
            r5.a(r3)     // Catch: java.lang.Exception -> L5b
            goto L20
        L5b:
            r3 = move-exception
            java.lang.String r5 = com.netease.nimlib.net.b.c.f.f15799a     // Catch: java.util.ConcurrentModificationException -> L18
            java.lang.String r6 = "Failed to re-register a Channel to the new Selector."
            com.netease.nimlib.log.c.b.a.c(r5, r6, r3)     // Catch: java.util.ConcurrentModificationException -> L18
            boolean r3 = r4 instanceof com.netease.nimlib.net.b.a.k     // Catch: java.util.ConcurrentModificationException -> L18
            if (r3 == 0) goto L20
            com.netease.nimlib.net.b.a.k r4 = (com.netease.nimlib.net.b.a.k) r4     // Catch: java.util.ConcurrentModificationException -> L18
            r4.e()     // Catch: java.util.ConcurrentModificationException -> L18
            goto L20
        L6d:
            r7.f15800b = r1
            r0.close()     // Catch: java.lang.Throwable -> L73
            goto L7b
        L73:
            r0 = move-exception
            java.lang.String r1 = com.netease.nimlib.net.b.c.f.f15799a
            java.lang.String r2 = "Failed to close the old Selector."
            com.netease.nimlib.log.c.b.a.c(r1, r2, r0)
        L7b:
            return
        L7c:
            r0 = move-exception
            java.lang.String r1 = com.netease.nimlib.net.b.c.f.f15799a
            java.lang.String r2 = "Failed to create a new Selector."
            com.netease.nimlib.log.c.b.a.c(r1, r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.netease.nimlib.net.b.c.f.p():void");
    }

    private void q() {
        a(this.f15800b.selectedKeys());
    }

    private void r() {
        Set<SelectionKey> setKeys = this.f15800b.keys();
        ArrayList arrayList = new ArrayList(setKeys.size());
        Iterator<SelectionKey> it = setKeys.iterator();
        while (it.hasNext()) {
            Object objAttachment = it.next().attachment();
            if (objAttachment instanceof k) {
                arrayList.add((k) objAttachment);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((k) it2.next()).e();
        }
    }

    private void s() throws IOException {
        Selector selector = this.f15800b;
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long jG = g() + jElapsedRealtime;
            int i = 0;
            while (true) {
                long j = jG - jElapsedRealtime;
                if (j > 0) {
                    i++;
                    if (selector.select(j) != 0 || this.e || this.d.get() || e()) {
                        break;
                    }
                    if (Thread.interrupted()) {
                        com.netease.nimlib.log.c.b.a.c(f15799a, "Selector.select() returned prematurely because Thread.currentThread().interrupt() was called. Use NioEventLoop.shutdownGracefully() to shutdown the NioEventLoop.");
                        break;
                    }
                    if (i >= 512) {
                        com.netease.nimlib.log.c.b.a.c(f15799a, "Selector.select() returned prematurely " + i + " times in a row; rebuilding selector.");
                        p();
                        this.f15800b.selectNow();
                        break;
                    }
                    jElapsedRealtime = SystemClock.elapsedRealtime();
                } else if (i == 0) {
                    selector.selectNow();
                }
            }
            i = 1;
            if (i > 3) {
                com.netease.nimlib.log.c.b.a.c(f15799a, "Selector.select() returned prematurely " + (i - 1) + " times in a row.");
            }
        } catch (CancelledKeyException e) {
            com.netease.nimlib.log.c.b.a.a(f15799a, CancelledKeyException.class.getSimpleName() + " raised by a Selector - JDK bug?", e);
        }
    }

    @Override // com.netease.nimlib.net.b.c.h
    protected void b() {
        while (true) {
            this.e = this.d.getAndSet(false);
            try {
                if (e()) {
                    d();
                } else {
                    s();
                    if (this.d.get()) {
                        this.f15800b.wakeup();
                    }
                }
                this.f = false;
                q();
                f();
                if (j()) {
                    r();
                    if (l()) {
                        return;
                    }
                } else {
                    continue;
                }
            } catch (Throwable th) {
                com.netease.nimlib.log.c.b.a.c(f15799a, "Unexpected exception in the selector loop.", th);
                try {
                    Thread.sleep(1000L);
                } catch (InterruptedException unused) {
                }
            }
        }
    }

    @Override // com.netease.nimlib.net.b.c.h
    protected void c() {
        try {
            this.f15800b.close();
        } catch (IOException e) {
            com.netease.nimlib.log.c.b.a.c(f15799a, "Failed to close a selector.", e);
        }
    }

    public void d() throws IOException {
        try {
            this.f15800b.selectNow();
        } finally {
            if (this.d.get()) {
                this.f15800b.wakeup();
            }
        }
    }

    public Selector a() {
        return this.f15800b;
    }

    private void a(Set<SelectionKey> set) {
        if (set.isEmpty()) {
            return;
        }
        Iterator<SelectionKey> it = set.iterator();
        while (true) {
            SelectionKey next = it.next();
            Object objAttachment = next.attachment();
            it.remove();
            if (objAttachment instanceof k) {
                a(next, (k) objAttachment);
            }
            if (!it.hasNext()) {
                return;
            }
            if (this.f) {
                Set<SelectionKey> setSelectedKeys = this.f15800b.selectedKeys();
                if (setSelectedKeys.isEmpty()) {
                    return;
                } else {
                    it = setSelectedKeys.iterator();
                }
            }
        }
    }

    private static void a(SelectionKey selectionKey, k kVar) {
        if (!selectionKey.isValid()) {
            kVar.e();
            return;
        }
        try {
            int i = selectionKey.readyOps();
            if ((i & 1) != 0 || i == 0) {
                kVar.g();
                if (!kVar.d()) {
                    return;
                }
            }
            if ((i & 4) != 0) {
                kVar.b().d();
            }
            if ((i & 8) != 0) {
                selectionKey.interestOps(selectionKey.interestOps() & (-9));
                kVar.a().b();
            }
        } catch (CancelledKeyException unused) {
            kVar.e();
        }
    }

    @Override // com.netease.nimlib.net.b.c.h
    protected void a(boolean z) {
        if (z || !this.d.compareAndSet(false, true)) {
            return;
        }
        this.f15800b.wakeup();
    }
}
