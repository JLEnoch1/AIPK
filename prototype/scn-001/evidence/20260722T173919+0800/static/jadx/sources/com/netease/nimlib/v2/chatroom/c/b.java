package com.netease.nimlib.v2.chatroom.c;

import android.text.TextUtils;
import com.netease.nimlib.chatroom.l;
import com.netease.nimlib.push.packet.b.c;
import com.netease.nimlib.sdk.chatroom.model.CdnRequestData;
import com.netease.nimlib.v2.chatroom.c.b;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public class b {
    private static final b f = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConcurrentHashMap<Integer, a> f16983a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConcurrentHashMap<String, com.netease.nimlib.chatroom.model.a> f16984b = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicInteger f16985c = new AtomicInteger(0);
    private final AtomicInteger d = new AtomicInteger(0);
    private ScheduledExecutorService e;

    private b() {
    }

    public static b c() {
        return f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        CdnRequestData cdnRequestData;
        synchronized (this.f16984b) {
            cdnRequestData = new CdnRequestData(this.f16984b, this.d.getAndSet(0));
            this.f16984b.clear();
        }
        l.a(cdnRequestData);
    }

    public synchronized a a(com.netease.nimlib.v2.chatroom.a aVar, c cVar) {
        if (aVar == null || cVar == null) {
            com.netease.nimlib.log.c.b.a.d("V2CdnHandlerManager", "cancel create or update");
            return null;
        }
        com.netease.nimlib.log.c.b.a.d("V2CdnHandlerManager", "to create or update, chatroomLoginInfo =" + aVar.d() + ", infoProperty=" + cVar);
        a aVar2 = this.f16983a.get(Integer.valueOf(aVar.a()));
        com.netease.nimlib.v2.chatroom.i.a aVarA = com.netease.nimlib.v2.chatroom.i.a.a(cVar);
        if (aVar2 != null) {
            aVar2.a(aVarA);
            return aVar2;
        }
        a aVar3 = new a(aVar, aVarA) { // from class: com.netease.nimlib.v2.chatroom.c.b.1
            @Override // com.netease.nimlib.v2.chatroom.c.a
            synchronized void a(String str, boolean z, int i) {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                com.netease.nimlib.chatroom.model.a aVar4 = (com.netease.nimlib.chatroom.model.a) b.this.f16984b.get(str);
                if (aVar4 == null) {
                    aVar4 = new com.netease.nimlib.chatroom.model.a();
                    b.this.f16984b.put(str, aVar4);
                }
                aVar4.a(z, i);
            }

            @Override // com.netease.nimlib.v2.chatroom.c.a
            synchronized void d() {
                b.this.d.incrementAndGet();
            }

            @Override // com.netease.nimlib.v2.chatroom.c.a
            synchronized void a(boolean z) {
                int iIncrementAndGet = z ? b.this.f16985c.incrementAndGet() : b.this.f16985c.decrementAndGet();
                if (iIncrementAndGet == 0) {
                    b.this.b();
                    b.this.f16985c.set(0);
                } else if (iIncrementAndGet > 0) {
                    b.this.a();
                } else {
                    com.netease.nimlib.log.c.b.a.e("V2CdnHandlerManager", "polling amount less than 0, pollingAmount=" + iIncrementAndGet);
                    b.this.b();
                }
            }
        };
        this.f16983a.put(Integer.valueOf(aVar.a()), aVar3);
        return aVar3;
    }

    public synchronized void b(int i) {
        if (i == 0) {
            return;
        }
        a aVarRemove = this.f16983a.remove(Integer.valueOf(i));
        if (aVarRemove != null) {
            aVarRemove.c();
        }
        if (this.f16983a.isEmpty()) {
            b();
        }
    }

    public void b() {
        ScheduledExecutorService scheduledExecutorService = this.e;
        if (scheduledExecutorService == null || scheduledExecutorService.isShutdown()) {
            return;
        }
        try {
            this.e.shutdown();
        } catch (Throwable unused) {
        }
    }

    public synchronized a a(int i) {
        if (i == 0) {
            return null;
        }
        return this.f16983a.get(Integer.valueOf(i));
    }

    public void a() {
        ScheduledExecutorService scheduledExecutorService = this.e;
        if (scheduledExecutorService == null || scheduledExecutorService.isShutdown()) {
            int i = com.netease.nimlib.c.f().cdnRequestDataInterval;
            ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, new ThreadFactory() { // from class: ms4
                @Override // java.util.concurrent.ThreadFactory
                public final Thread newThread(Runnable runnable) {
                    return b.a(runnable);
                }
            });
            this.e = scheduledExecutorServiceNewScheduledThreadPool;
            long j = i;
            scheduledExecutorServiceNewScheduledThreadPool.scheduleAtFixedRate(new Runnable() { // from class: com.netease.nimlib.v2.chatroom.c.b.2
                @Override // java.lang.Runnable
                public void run() {
                    b.this.d();
                }
            }, j, j, TimeUnit.MILLISECONDS);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Thread a(Runnable runnable) {
        Thread thread = new Thread(runnable);
        thread.setName("V2CdnHandlerManager_ScheduledThreadPool");
        return thread;
    }
}
