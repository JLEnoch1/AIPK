package com.netease.nimlib.chatroom.a;

import android.text.TextUtils;
import com.netease.nimlib.chatroom.e;
import com.netease.nimlib.chatroom.l;
import com.netease.nimlib.push.packet.b.c;
import com.netease.nimlib.sdk.chatroom.model.CdnRequestData;
import com.netease.nimlib.sdk.chatroom.model.ChatRoomCdnInfo;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public class b {
    private static final b f = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConcurrentHashMap<String, a> f14885a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConcurrentHashMap<String, com.netease.nimlib.chatroom.model.a> f14886b = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicInteger f14887c = new AtomicInteger(0);
    private final AtomicInteger d = new AtomicInteger(0);
    private ScheduledExecutorService e;

    private b() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        CdnRequestData cdnRequestData;
        synchronized (this.f14886b) {
            cdnRequestData = new CdnRequestData(this.f14886b, this.d.getAndSet(0));
            this.f14886b.clear();
        }
        l.a(cdnRequestData);
    }

    public static b d() {
        return f;
    }

    public synchronized a a(String str, c cVar) {
        com.netease.nimlib.log.c.b.a.d("CdnHandlerManager", "to create or update, roomId=" + str);
        if (!TextUtils.isEmpty(str) && cVar != null) {
            a aVar = this.f14885a.get(str);
            if (aVar == null) {
                a aVar2 = new a(str, e.c(cVar)) { // from class: com.netease.nimlib.chatroom.a.b.1
                    @Override // com.netease.nimlib.chatroom.a.a
                    synchronized void a(String str2, boolean z, int i) {
                        if (TextUtils.isEmpty(str2)) {
                            return;
                        }
                        com.netease.nimlib.chatroom.model.a aVar3 = (com.netease.nimlib.chatroom.model.a) b.this.f14886b.get(str2);
                        if (aVar3 == null) {
                            aVar3 = new com.netease.nimlib.chatroom.model.a();
                            b.this.f14886b.put(str2, aVar3);
                        }
                        aVar3.a(z, i);
                    }

                    @Override // com.netease.nimlib.chatroom.a.a
                    synchronized void e() {
                        b.this.d.incrementAndGet();
                    }

                    @Override // com.netease.nimlib.chatroom.a.a
                    synchronized void a(boolean z) {
                        int iIncrementAndGet = z ? b.this.f14887c.incrementAndGet() : b.this.f14887c.decrementAndGet();
                        if (iIncrementAndGet == 0) {
                            b.this.c();
                            b.this.f14887c.set(0);
                        } else if (iIncrementAndGet > 0) {
                            b.this.b();
                        } else {
                            com.netease.nimlib.log.c.b.a.e("CdnHandlerManager", "polling amount less than 0, pollingAmount=" + iIncrementAndGet);
                            b.this.c();
                        }
                    }
                };
                this.f14885a.put(str, aVar2);
                return aVar2;
            }
            ChatRoomCdnInfo chatRoomCdnInfoD = aVar.d();
            a(chatRoomCdnInfoD, cVar);
            aVar.a(chatRoomCdnInfoD);
            return aVar;
        }
        com.netease.nimlib.log.c.b.a.d("CdnHandlerManager", "cancel create or update");
        return null;
    }

    public synchronized void b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        a aVar = this.f14885a.get(str);
        if (aVar == null) {
            return;
        }
        aVar.c();
        this.f14885a.remove(str);
        if (this.f14885a.isEmpty()) {
            c();
        }
    }

    public void c() {
        ScheduledExecutorService scheduledExecutorService = this.e;
        if (scheduledExecutorService == null || scheduledExecutorService.isShutdown()) {
            return;
        }
        try {
            this.e.shutdown();
        } catch (Throwable unused) {
        }
    }

    public void b() {
        ScheduledExecutorService scheduledExecutorService = this.e;
        if (scheduledExecutorService == null || scheduledExecutorService.isShutdown()) {
            int i = com.netease.nimlib.c.f().cdnRequestDataInterval;
            ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1);
            this.e = scheduledExecutorServiceNewScheduledThreadPool;
            long j = i;
            scheduledExecutorServiceNewScheduledThreadPool.scheduleAtFixedRate(new Runnable() { // from class: com.netease.nimlib.chatroom.a.b.2
                @Override // java.lang.Runnable
                public void run() {
                    b.this.e();
                }
            }, j, j, TimeUnit.MILLISECONDS);
        }
    }

    private void a(ChatRoomCdnInfo chatRoomCdnInfo, c cVar) {
        if (cVar.g(1)) {
            chatRoomCdnInfo.setEnable(cVar.d(1) > 0);
        }
        if (cVar.g(2)) {
            String strC = cVar.c(2);
            if (!TextUtils.isEmpty(strC)) {
                chatRoomCdnInfo.setCdnUrlArray(strC.split("\\|"));
            }
        }
        if (cVar.g(3)) {
            chatRoomCdnInfo.setTimestamp(cVar.e(3));
        } else {
            chatRoomCdnInfo.setTimestamp(0L);
        }
        if (cVar.g(4)) {
            chatRoomCdnInfo.setPollingInterval(((long) cVar.d(4)) * 1000);
        }
        if (cVar.g(6)) {
            chatRoomCdnInfo.setDecryptKey(cVar.c(6));
        }
        if (cVar.g(7)) {
            chatRoomCdnInfo.setTimeOut(cVar.d(7));
        }
    }

    public synchronized a a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.f14885a.get(str);
    }

    public synchronized void a() {
        for (a aVar : this.f14885a.values()) {
            if (aVar != null) {
                aVar.c();
            }
        }
        this.f14885a.clear();
        c();
    }
}
