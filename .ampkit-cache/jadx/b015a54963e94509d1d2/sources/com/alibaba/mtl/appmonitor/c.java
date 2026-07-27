package com.alibaba.mtl.appmonitor;

import com.alibaba.mtl.appmonitor.a.e;
import com.alibaba.mtl.appmonitor.a.f;
import com.alibaba.mtl.log.d.i;
import com.alibaba.mtl.log.d.s;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
class c implements Runnable {
    private static Map<Integer, c> f = null;
    private static boolean j = false;
    private int d;
    private int e;
    private long startTime = System.currentTimeMillis();

    private c(int i, int i2) {
        this.e = i;
        this.d = i2;
    }

    private static int a(int i) {
        if (i == 65133) {
            return 11;
        }
        switch (i) {
            case 65501:
                return 6;
            case 65502:
                return 9;
            case 65503:
                return 10;
            default:
                return 0;
        }
    }

    static void a(int i, int i2) {
        i.a("CommitTask", "[setStatisticsInterval] eventId" + i + " statisticsInterval:" + i2);
        synchronized (f) {
            c cVar = f.get(Integer.valueOf(i));
            if (cVar == null) {
                if (i2 > 0) {
                    c cVar2 = new c(i, i2 * 1000);
                    f.put(Integer.valueOf(i), cVar2);
                    i.a("CommitTask", "post next eventId" + i + ": uploadTask.interval " + cVar2.d);
                    s.a().a(a(i), cVar2, (long) cVar2.d);
                }
            } else if (i2 > 0) {
                int i3 = i2 * 1000;
                if (cVar.d != i3) {
                    s.a().f(a(i));
                    cVar.d = i3;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    long j2 = ((long) cVar.d) - (jCurrentTimeMillis - cVar.startTime);
                    if (j2 < 0) {
                        j2 = 0;
                    }
                    i.a("CommitTask", cVar + "post next eventId" + i + " next:" + j2 + "  uploadTask.interval: " + cVar.d);
                    s.a().a(a(i), cVar, j2);
                    cVar.startTime = jCurrentTimeMillis;
                }
            } else {
                i.a("CommitTask", "uploadTasks.size:" + f.size());
                f.remove(Integer.valueOf(i));
                i.a("CommitTask", "uploadTasks.size:" + f.size());
            }
        }
    }

    static void d() {
        for (f fVar : f.values()) {
            e.a().m25a(fVar.a());
        }
    }

    static void destroy() {
        for (f fVar : f.values()) {
            s.a().f(a(fVar.a()));
        }
        j = false;
        f = null;
    }

    static void init() {
        if (j) {
            return;
        }
        i.a("CommitTask", "init StatisticsAlarmEvent");
        f = new ConcurrentHashMap();
        for (f fVar : f.values()) {
            if (fVar.isOpen()) {
                int iA = fVar.a();
                c cVar = new c(iA, fVar.c() * 1000);
                f.put(Integer.valueOf(iA), cVar);
                s.a().a(a(iA), cVar, cVar.d);
            }
        }
        j = true;
    }

    @Override // java.lang.Runnable
    public void run() {
        i.a("CommitTask", "check&commit event:", Integer.valueOf(this.e));
        e.a().m25a(this.e);
        if (f.containsValue(this)) {
            this.startTime = System.currentTimeMillis();
            i.a("CommitTask", "next:" + this.e);
            s.a().a(a(this.e), this, (long) this.d);
        }
    }
}
