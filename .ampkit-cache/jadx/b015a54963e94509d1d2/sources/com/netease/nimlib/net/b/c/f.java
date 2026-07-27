package com.netease.nimlib.net.b.c;

import android.os.SystemClock;
import com.netease.nimlib.net.b.a.k;
import java.io.IOException;
import java.nio.channels.CancelledKeyException;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.spi.SelectorProvider;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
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
    */
    public void p() {
        if (!h()) {
            execute(new Runnable() { // from class: com.netease.nimlib.net.b.c.f.1
                @Override // java.lang.Runnable
                public void run() {
                    f.this.p();
                }
            });
            return;
        }
        Selector selector = this.f15800b;
        if (selector == null) {
            return;
        }
        try {
            Selector selectorO = o();
            while (true) {
                try {
                    for (SelectionKey selectionKey : selector.keys()) {
                        Object objAttachment = selectionKey.attachment();
                        try {
                            if (selectionKey.isValid() && selectionKey.channel().keyFor(selectorO) == null) {
                                int iInterestOps = selectionKey.interestOps();
                                selectionKey.cancel();
                                SelectionKey selectionKeyRegister = selectionKey.channel().register(selectorO, iInterestOps, objAttachment);
                                if (objAttachment instanceof k) {
                                    ((k) objAttachment).a(selectionKeyRegister);
                                }
                            }
                        } catch (Exception e) {
                            com.netease.nimlib.log.c.b.a.c(f15799a, "Failed to re-register a Channel to the new Selector.", e);
                            if (objAttachment instanceof k) {
                                ((k) objAttachment).e();
                            }
                        }
                    }
                    this.f15800b = selectorO;
                    try {
                        selector.close();
                        return;
                    } catch (Throwable th) {
                        com.netease.nimlib.log.c.b.a.c(f15799a, "Failed to close the old Selector.", th);
                        return;
                    }
                } catch (ConcurrentModificationException unused) {
                }
            }
        } catch (Exception e2) {
            com.netease.nimlib.log.c.b.a.c(f15799a, "Failed to create a new Selector.", e2);
        }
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
