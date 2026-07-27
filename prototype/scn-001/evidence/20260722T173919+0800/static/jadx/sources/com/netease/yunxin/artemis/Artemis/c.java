package com.netease.yunxin.artemis.Artemis;

import android.app.ActivityManager;
import android.content.Context;
import android.os.MessageQueue;
import com.netease.yunxin.artemis.ArtemisTask.YXArtemisDig;
import com.netease.yunxin.artemis.ArtemisTask.YXArtemisFile;
import com.netease.yunxin.artemis.ArtemisTask.YXArtemisHttp;
import com.netease.yunxin.artemis.ArtemisTask.YXArtemisIcmp;
import com.netease.yunxin.artemis.ArtemisTask.YXArtemisPullTask;
import com.netease.yunxin.artemis.ArtemisTask.YXArtemisTcp;
import com.netease.yunxin.artemis.ArtemisTask.YXArtemisTelnet;
import com.netease.yunxin.artemis.ArtemisTask.YXArtemisTraceRouter;
import com.netease.yunxin.artemis.ArtemisTask.YXArtemisUdp;
import com.netease.yunxin.artemis.a.g;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static HashMap<Integer, String> f17577b = new HashMap<>();
    private static c j;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Context f17579c;
    public a d;
    private ActivityManager k;
    private ActivityManager.MemoryInfo l;
    private final long g = 30;
    private final long h = 30;
    private final long i = 86400000;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList<b> f17578a = new ArrayList<>();
    double e = 200.0d;
    public final MessageQueue.IdleHandler f = new MessageQueue.IdleHandler() { // from class: com.netease.yunxin.artemis.Artemis.c.1
        @Override // android.os.MessageQueue.IdleHandler
        public final boolean queueIdle() {
            if (c.this.f17578a.size() == 0) {
                return false;
            }
            if (c.this.c() < c.this.e) {
                return true;
            }
            for (int i = 0; i < c.this.f17578a.size(); i++) {
                c cVar = c.this;
                cVar.a(cVar.f17578a.get(i));
            }
            return false;
        }
    };

    private c() {
        f17577b.put(1, YXArtemisTcp.class.getName());
        f17577b.put(2, YXArtemisUdp.class.getName());
        f17577b.put(3, YXArtemisIcmp.class.getName());
        f17577b.put(4, YXArtemisTelnet.class.getName());
        f17577b.put(5, YXArtemisTraceRouter.class.getName());
        f17577b.put(6, YXArtemisHttp.class.getName());
        f17577b.put(7, YXArtemisDig.class.getName());
        f17577b.put(8, YXArtemisFile.class.getName());
    }

    public static void b() {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis() + 86400000;
            YXArtemisPullTask.getInstance().setNextFetchTime(new Date(jCurrentTimeMillis));
            g.a().a(String.valueOf(jCurrentTimeMillis));
        } catch (Exception unused) {
        }
    }

    public final double c() {
        Context context = this.f17579c;
        if (context == null) {
            return 0.0d;
        }
        if (this.k == null) {
            this.k = (ActivityManager) context.getSystemService("activity");
            this.l = new ActivityManager.MemoryInfo();
        }
        this.k.getMemoryInfo(this.l);
        return ((this.l.availMem * 1.0d) / 1024.0d) / 1024.0d;
    }

    public static c a() {
        if (j == null) {
            j = new c();
        }
        return j;
    }

    public final void a(b bVar) {
        if (this.d != null) {
            a.a(bVar);
        }
    }

    public final void a(MessageQueue.IdleHandler idleHandler) {
        a aVar = this.d;
        if (aVar != null) {
            aVar.a(idleHandler);
        }
    }
}
