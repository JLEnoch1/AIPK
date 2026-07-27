package com.netease.nimlib.ipc.a;

import com.netease.nimlib.biz.a.a;
import com.netease.nimlib.push.a.b.g;
import com.netease.nimlib.push.h;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f15207a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AtomicInteger f15208b = new AtomicInteger(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<Integer> f15209c = new LinkedList();
    private boolean d = false;
    private int e;
    private long f;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final b f15210a = new b();
    }

    public static boolean a(com.netease.nimlib.push.packet.a aVar, com.netease.nimlib.push.packet.c.f fVar) {
        if (com.netease.nimlib.d.c.f().a() && aVar.j() == 4) {
            if (aVar.k() == 4) {
                return true;
            }
            if (aVar.k() == 1 && fVar != null) {
                try {
                    com.netease.nimlib.push.packet.c.f fVar2 = new com.netease.nimlib.push.packet.c.f(fVar.b().duplicate());
                    fVar2.h();
                    com.netease.nimlib.push.packet.a aVar2 = new com.netease.nimlib.push.packet.a();
                    aVar2.a(fVar2);
                    if (aVar2.j() == 8) {
                        if (aVar2.k() != 3) {
                            if (aVar2.k() == 4) {
                            }
                        }
                        return true;
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                    com.netease.nimlib.log.b.x("IPCAckIdManager should ipc ack check throw exception, header=" + aVar + ", e=" + th.getMessage());
                }
            }
        }
        return false;
    }

    private boolean b(int i) {
        if (!this.d || i != this.e) {
            return false;
        }
        com.netease.nimlib.log.b.x("handle sync ack id=" + i + ", waiting ack id list length=" + this.f15209c.size());
        Iterator<Integer> it = this.f15209c.iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            if (iIntValue <= i) {
                it.remove();
                com.netease.nimlib.log.b.x("remove invalid ack id=" + iIntValue);
            }
        }
        this.d = false;
        this.e = 0;
        com.netease.nimlib.log.b.x("IPC error handle done, now waiting ack id list length=" + this.f15209c.size());
        return true;
    }

    public static b c() {
        return a.f15210a;
    }

    public void b() {
        if (com.netease.nimlib.c.n()) {
            return;
        }
        synchronized (this.f15207a) {
            com.netease.nimlib.log.b.x("begin handle ipc error...");
            this.d = true;
            this.f = System.currentTimeMillis();
            com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
            cVar.a(a.EnumC0540a.UNREAD_MESSAGE.a(), 0);
            g gVar = new g();
            gVar.a(cVar);
            h.k().a(gVar);
            com.netease.nimlib.log.b.x("send sync unread request when ipc error");
        }
    }

    public int a(com.netease.nimlib.push.packet.a aVar) {
        int iIncrementAndGet;
        synchronized (this.f15207a) {
            iIncrementAndGet = this.f15208b.incrementAndGet();
            this.f15209c.add(Integer.valueOf(iIncrementAndGet));
            if (this.d && aVar.j() == 4 && aVar.k() == 4) {
                this.e = iIncrementAndGet;
                com.netease.nimlib.log.b.x("received sync unread response, record ack id=" + iIncrementAndGet);
            }
            com.netease.nimlib.log.b.x("Push wait ack id=" + iIncrementAndGet);
        }
        return iIncrementAndGet;
    }

    public boolean a(int i) {
        if (i <= 0) {
            return true;
        }
        synchronized (this.f15207a) {
            if (b(i)) {
                return true;
            }
            Integer num = null;
            for (Integer num2 : this.f15209c) {
                if (i > num2.intValue()) {
                    com.netease.nimlib.log.b.x("IPC ack handleIPCError!!! current ack id=" + i + ", remain waiting ack id=" + num2);
                    return false;
                }
                if (i == num2.intValue()) {
                    num = num2;
                }
            }
            if (num != null) {
                this.f15209c.remove(num);
                com.netease.nimlib.log.b.x("UI ack id=" + num);
            }
            return true;
        }
    }

    public boolean a() {
        boolean z;
        synchronized (this.f15207a) {
            z = this.d && System.currentTimeMillis() - this.f <= 30000;
        }
        return z;
    }
}
