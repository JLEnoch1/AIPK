package com.ss.android.socialbase.downloader.qv;

import android.os.SystemClock;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
class ae {
    private final cw ae;
    private final boolean av;
    private final long az;
    private final com.ss.android.socialbase.downloader.ae.cw cw;
    private long i;
    private final boolean jy;
    private final com.ss.android.socialbase.downloader.ws.m m;
    private com.ss.android.socialbase.downloader.up.j tl;
    private final com.ss.android.socialbase.downloader.jy.j up;
    private final long ws;
    private final List<vl> j = new LinkedList();
    private final List<vl> xt = new ArrayList();
    private volatile boolean g = false;
    private volatile boolean oq = false;
    private volatile boolean qv = false;
    private volatile long w = 0;
    private volatile long mi = 0;
    private final com.ss.android.socialbase.downloader.downloader.vl r = com.ss.android.socialbase.downloader.downloader.cw.x();
    private final com.ss.android.socialbase.downloader.j.j vl = com.ss.android.socialbase.downloader.j.j.j();

    ae(com.ss.android.socialbase.downloader.ae.cw cwVar, com.ss.android.socialbase.downloader.ws.m mVar, cw cwVar2) {
        this.cw = cwVar;
        this.m = mVar;
        this.ae = cwVar2;
        com.ss.android.socialbase.downloader.jy.j jVarJ = com.ss.android.socialbase.downloader.jy.j.j(cwVar.ae());
        this.up = jVarJ;
        boolean z = jVarJ.j("sync_strategy", 0) == 1;
        this.jy = z;
        if (z) {
            long j = jVarJ.j("sync_interval_ms_fg", 5000);
            long j2 = jVarJ.j("sync_interval_ms_bg", 1000);
            this.ws = Math.max(j, 500L);
            this.az = Math.max(j2, 500L);
        } else {
            this.ws = 0L;
            this.az = 0L;
        }
        this.av = jVarJ.xt("monitor_rw") == 1;
    }

    private void cw() throws IOException {
        boolean z;
        boolean z2 = this.av;
        long jNanoTime = z2 ? System.nanoTime() : 0L;
        com.ss.android.socialbase.downloader.ae.cw cwVar = this.cw;
        com.ss.android.socialbase.downloader.downloader.vl vlVar = this.r;
        List<vl> list = this.j;
        List<vl> list2 = this.xt;
        Map<Long, g> mapVl = vlVar.vl(cwVar.ae());
        if (mapVl == null) {
            mapVl = new HashMap<>(4);
        }
        synchronized (this) {
            j(list);
            try {
                xt(list);
                z = true;
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.vl.j(th);
                z = false;
            }
            j(list, mapVl);
            if (list2.size() > 0) {
                cw(list2);
                list.removeAll(list2);
                list2.clear();
            }
        }
        if (z) {
            cwVar.ae(true);
            vlVar.j(cwVar.ae(), mapVl);
            vlVar.j(cwVar);
            this.w = cwVar.uq();
        }
        if (z2) {
            this.i += System.nanoTime() - jNanoTime;
        }
    }

    private boolean j(long j, long j2) {
        return j > 65536 && j2 > 500;
    }

    private void xt(List<vl> list) throws IOException {
        Iterator<vl> it = list.iterator();
        while (it.hasNext()) {
            it.next().cw();
        }
    }

    void j(vl vlVar) {
        synchronized (this) {
            this.j.add(vlVar);
        }
    }

    public void xt() {
        this.oq = true;
        this.g = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x00b8, code lost:
    
        if (r13 <= 0) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00bb, code lost:
    
        r3.xt(r13);
     */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01ec A[Catch: all -> 0x03ad, TryCatch #8 {all -> 0x03ad, blocks: (B:158:0x01e8, B:160:0x01ec, B:163:0x01f2, B:165:0x01f8, B:166:0x01fb, B:167:0x020a, B:204:0x0287, B:205:0x0289, B:244:0x0309, B:246:0x0313, B:248:0x0317, B:285:0x0392, B:287:0x0398, B:288:0x039b, B:289:0x03ac), top: B:343:0x0027, inners: #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01f8 A[Catch: all -> 0x03ad, TryCatch #8 {all -> 0x03ad, blocks: (B:158:0x01e8, B:160:0x01ec, B:163:0x01f2, B:165:0x01f8, B:166:0x01fb, B:167:0x020a, B:204:0x0287, B:205:0x0289, B:244:0x0309, B:246:0x0313, B:248:0x0317, B:285:0x0392, B:287:0x0398, B:288:0x039b, B:289:0x03ac), top: B:343:0x0027, inners: #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0313 A[Catch: all -> 0x03ad, TryCatch #8 {all -> 0x03ad, blocks: (B:158:0x01e8, B:160:0x01ec, B:163:0x01f2, B:165:0x01f8, B:166:0x01fb, B:167:0x020a, B:204:0x0287, B:205:0x0289, B:244:0x0309, B:246:0x0313, B:248:0x0317, B:285:0x0392, B:287:0x0398, B:288:0x039b, B:289:0x03ac), top: B:343:0x0027, inners: #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0398 A[Catch: all -> 0x03ad, TryCatch #8 {all -> 0x03ad, blocks: (B:158:0x01e8, B:160:0x01ec, B:163:0x01f2, B:165:0x01f8, B:166:0x01fb, B:167:0x020a, B:204:0x0287, B:205:0x0289, B:244:0x0309, B:246:0x0313, B:248:0x0317, B:285:0x0392, B:287:0x0398, B:288:0x039b, B:289:0x03ac), top: B:343:0x0027, inners: #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:300:0x03c1  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x00dc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:348:0x03e4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:360:0x03cb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:364:0x02ae A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:366:0x0233 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:368:0x033f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:374:0x0296 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:378:0x021b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void j(r rVar) throws com.ss.android.socialbase.downloader.up.j {
        com.ss.android.socialbase.downloader.ae.cw cwVar;
        long jUq;
        long jNanoTime;
        boolean z;
        boolean z2;
        long j;
        long j2;
        long j3;
        long j4;
        Throwable th;
        int i;
        Throwable th2;
        Throwable th3;
        Throwable th4;
        Throwable th5;
        long jNanoTime2;
        long jNanoTime3;
        long j5;
        int i2;
        Throwable th6;
        if (this.oq || this.qv) {
            return;
        }
        com.ss.android.socialbase.downloader.g.xt.up();
        this.tl = null;
        cwVar = this.cw;
        com.ss.android.socialbase.downloader.ws.m mVar = this.m;
        cw cwVar2 = this.ae;
        jUq = cwVar.uq();
        jNanoTime = System.nanoTime();
        z = this.av;
        long jNanoTime4 = 0;
        z2 = true;
        int i3 = 0;
        boolean z3 = false;
        try {
            try {
                cwVar.qa();
                jNanoTime2 = 0;
                jNanoTime3 = 0;
                j5 = 0;
                i2 = 0;
            } catch (Throwable th7) {
                th = th7;
                if (i3 > 0) {
                    try {
                        mVar.xt(i3);
                    } catch (Throwable unused) {
                    }
                }
                if (this.qv) {
                    try {
                        cw();
                        th5 = null;
                    } catch (Throwable th8) {
                        com.ss.android.socialbase.downloader.m.j.r("MultiSegmentWriter", "loopAndWrite: finally sync, e = ".concat(String.valueOf(th8)));
                        th5 = th8;
                        synchronized (this) {
                        }
                    }
                } else {
                    th5 = null;
                }
                synchronized (this) {
                    cw(this.j);
                    this.j.clear();
                }
                com.ss.android.socialbase.downloader.tl.j.j(this.up, cwVar, cwVar.oq(), null, this.oq, this.qv, this.tl, cwVar.uq() - jUq, System.nanoTime() - jNanoTime, z, j2, j, this.i, null);
                if (th5 != null) {
                    if (!this.oq && !this.qv && this.tl == null) {
                        z2 = false;
                    }
                    if (!z2) {
                        try {
                            com.ss.android.socialbase.downloader.az.m.j(th5, "loopAndWrite_finally");
                            throw th;
                        } catch (com.ss.android.socialbase.downloader.up.j e) {
                            this.tl = e;
                            throw e;
                        }
                    }
                    throw th;
                }
                throw th;
            }
        } catch (av e2) {
            e = e2;
            j4 = 0;
        } catch (com.ss.android.socialbase.downloader.up.j e3) {
            e = e3;
            j3 = 0;
            j2 = 0;
        } catch (Throwable th9) {
            th = th9;
            j = 0;
            j2 = 0;
        }
        while (true) {
            if (z) {
                try {
                    jNanoTime2 = System.nanoTime();
                } catch (av e4) {
                    e = e4;
                    i3 = i2;
                    j4 = jNanoTime3;
                } catch (com.ss.android.socialbase.downloader.up.j e5) {
                    e = e5;
                    j2 = jNanoTime4;
                    i = i2;
                    j3 = jNanoTime3;
                    if (!this.up.j("ignore_base_ex_on_stop_status")) {
                    }
                    if (com.ss.android.socialbase.downloader.m.j.j()) {
                    }
                    com.ss.android.socialbase.downloader.m.j.r("MultiSegmentWriter", "loopAndWrite:  BaseException e = ".concat(String.valueOf(e)));
                    this.tl = e;
                    throw e;
                } catch (Throwable th10) {
                    th = th10;
                    j2 = jNanoTime4;
                    i3 = i2;
                    j = jNanoTime3;
                    if (!this.oq) {
                    }
                    if (i3 > 0) {
                    }
                    if (this.qv) {
                    }
                    synchronized (this) {
                    }
                }
            }
            try {
                j jVarJ = rVar.j();
                if (z) {
                    jNanoTime4 += System.nanoTime() - jNanoTime2;
                }
                j2 = jNanoTime4;
                try {
                    int i4 = jVarJ.cw;
                    if (i4 == -1) {
                        try {
                            j(jVarJ.xt);
                            cwVar2.j(jVarJ);
                            jNanoTime4 = j2;
                        } catch (av e6) {
                            e = e6;
                            i3 = i2;
                            j4 = jNanoTime3;
                            jNanoTime4 = j2;
                            this.tl = e;
                            throw e;
                        } catch (com.ss.android.socialbase.downloader.up.j e7) {
                            e = e7;
                            i = i2;
                            j3 = jNanoTime3;
                            if (!this.up.j("ignore_base_ex_on_stop_status")) {
                            }
                            if (com.ss.android.socialbase.downloader.m.j.j()) {
                            }
                            com.ss.android.socialbase.downloader.m.j.r("MultiSegmentWriter", "loopAndWrite:  BaseException e = ".concat(String.valueOf(e)));
                            this.tl = e;
                            throw e;
                        } catch (Throwable th11) {
                            th = th11;
                            i3 = i2;
                            j = jNanoTime3;
                            if (!this.oq) {
                            }
                            if (i3 > 0) {
                            }
                            if (this.qv) {
                            }
                            synchronized (this) {
                            }
                        }
                    } else {
                        if (z) {
                            jNanoTime2 = System.nanoTime();
                        }
                        jVarJ.xt.xt(jVarJ);
                        if (z) {
                            jNanoTime3 += System.nanoTime() - jNanoTime2;
                        }
                        j4 = jNanoTime3;
                        try {
                            cwVar2.j(jVarJ);
                            if (this.g) {
                                if (this.oq) {
                                    break;
                                }
                                try {
                                    if (this.qv) {
                                        break;
                                    } else {
                                        this.g = z3;
                                    }
                                } catch (av e8) {
                                    e = e8;
                                    i3 = i2;
                                    jNanoTime4 = j2;
                                    this.tl = e;
                                    throw e;
                                } catch (com.ss.android.socialbase.downloader.up.j e9) {
                                    e = e9;
                                    i = i2;
                                    j3 = j4;
                                    if (!this.up.j("ignore_base_ex_on_stop_status") && (this.oq || this.qv)) {
                                        if (i > 0) {
                                            try {
                                                mVar.xt(i);
                                            } catch (Throwable unused2) {
                                            }
                                        }
                                        if (this.qv) {
                                            th4 = null;
                                        } else {
                                            try {
                                                cw();
                                                th4 = null;
                                            } catch (Throwable th12) {
                                                th4 = th12;
                                                com.ss.android.socialbase.downloader.m.j.r("MultiSegmentWriter", "loopAndWrite: finally sync, e = ".concat(String.valueOf(th4)));
                                                synchronized (this) {
                                                    cw(this.j);
                                                    this.j.clear();
                                                }
                                                com.ss.android.socialbase.downloader.tl.j.j(this.up, cwVar, cwVar.oq(), null, this.oq, this.qv, this.tl, cwVar.uq() - jUq, System.nanoTime() - jNanoTime, z, j2, j3, this.i, null);
                                                if (th4 != null) {
                                                    if (!this.oq && !this.qv && this.tl == null) {
                                                        z2 = false;
                                                    }
                                                    if (z2) {
                                                        return;
                                                    }
                                                    try {
                                                        com.ss.android.socialbase.downloader.az.m.j(th4, "loopAndWrite_finally");
                                                        return;
                                                    } catch (com.ss.android.socialbase.downloader.up.j e10) {
                                                        this.tl = e10;
                                                        throw e10;
                                                    }
                                                }
                                                return;
                                            }
                                        }
                                        synchronized (this) {
                                        }
                                    } else {
                                        if (com.ss.android.socialbase.downloader.m.j.j()) {
                                            com.bytedance.sdk.component.utils.vl.j(e);
                                        }
                                        com.ss.android.socialbase.downloader.m.j.r("MultiSegmentWriter", "loopAndWrite:  BaseException e = ".concat(String.valueOf(e)));
                                        this.tl = e;
                                        throw e;
                                    }
                                } catch (Throwable th13) {
                                    th = th13;
                                    i3 = i2;
                                    j = j4;
                                    if (!this.oq && !this.qv) {
                                        if (com.ss.android.socialbase.downloader.m.j.j()) {
                                            com.bytedance.sdk.component.utils.vl.j(th);
                                        }
                                        com.ss.android.socialbase.downloader.m.j.r("MultiSegmentWriter", "loopAndWrite:  e = ".concat(String.valueOf(th)));
                                        try {
                                            com.ss.android.socialbase.downloader.az.m.j(th, "loopAndWrite");
                                            if (i3 > 0) {
                                                try {
                                                    mVar.xt(i3);
                                                } catch (Throwable unused3) {
                                                }
                                            }
                                            if (this.qv) {
                                                try {
                                                    cw();
                                                    th3 = null;
                                                } catch (Throwable th14) {
                                                    th3 = th14;
                                                    com.ss.android.socialbase.downloader.m.j.r("MultiSegmentWriter", "loopAndWrite: finally sync, e = ".concat(String.valueOf(th3)));
                                                    synchronized (this) {
                                                        cw(this.j);
                                                        this.j.clear();
                                                    }
                                                    com.ss.android.socialbase.downloader.tl.j.j(this.up, cwVar, cwVar.oq(), null, this.oq, this.qv, this.tl, cwVar.uq() - jUq, System.nanoTime() - jNanoTime, z, j2, j, this.i, null);
                                                    if (th3 != null) {
                                                        if (!this.oq && !this.qv && this.tl == null) {
                                                            z2 = false;
                                                        }
                                                        if (z2) {
                                                            return;
                                                        }
                                                        try {
                                                            com.ss.android.socialbase.downloader.az.m.j(th3, "loopAndWrite_finally");
                                                            return;
                                                        } catch (com.ss.android.socialbase.downloader.up.j e11) {
                                                            this.tl = e11;
                                                            throw e11;
                                                        }
                                                    }
                                                    return;
                                                }
                                            } else {
                                                th3 = null;
                                            }
                                            synchronized (this) {
                                            }
                                        } catch (com.ss.android.socialbase.downloader.up.j e12) {
                                            this.tl = e12;
                                            throw e12;
                                        }
                                    }
                                    if (i3 > 0) {
                                        try {
                                            mVar.xt(i3);
                                        } catch (Throwable unused4) {
                                        }
                                    }
                                    if (this.qv) {
                                        try {
                                            cw();
                                            th2 = null;
                                        } catch (Throwable th15) {
                                            th2 = th15;
                                            com.ss.android.socialbase.downloader.m.j.r("MultiSegmentWriter", "loopAndWrite: finally sync, e = ".concat(String.valueOf(th2)));
                                            synchronized (this) {
                                                cw(this.j);
                                                this.j.clear();
                                            }
                                            com.ss.android.socialbase.downloader.tl.j.j(this.up, cwVar, cwVar.oq(), null, this.oq, this.qv, this.tl, cwVar.uq() - jUq, System.nanoTime() - jNanoTime, z, j2, j, this.i, null);
                                            if (th2 != null) {
                                                if (!this.oq && !this.qv && this.tl == null) {
                                                    z2 = false;
                                                }
                                                if (z2) {
                                                    return;
                                                }
                                                try {
                                                    com.ss.android.socialbase.downloader.az.m.j(th2, "loopAndWrite_finally");
                                                    return;
                                                } catch (com.ss.android.socialbase.downloader.up.j e13) {
                                                    this.tl = e13;
                                                    throw e13;
                                                }
                                            }
                                            return;
                                        }
                                    } else {
                                        th2 = null;
                                    }
                                    synchronized (this) {
                                    }
                                }
                            }
                            i2 += i4;
                            if (i2 >= 65536) {
                                try {
                                    long jUptimeMillis = SystemClock.uptimeMillis();
                                    if (jUptimeMillis - j5 > 100) {
                                        long j6 = jNanoTime2;
                                        try {
                                            j(jUptimeMillis, mVar.xt(i2));
                                            if (!com.ss.android.socialbase.downloader.g.xt.j) {
                                                if (!cwVar.x()) {
                                                    if (cwVar.e() && cwVar.qb()) {
                                                        throw new com.ss.android.socialbase.downloader.up.m();
                                                    }
                                                } else {
                                                    throw new com.ss.android.socialbase.downloader.up.r();
                                                }
                                            }
                                            j5 = jUptimeMillis;
                                            jNanoTime4 = j2;
                                            jNanoTime3 = j4;
                                            jNanoTime2 = j6;
                                            i2 = 0;
                                        } catch (av e14) {
                                            e = e14;
                                            jNanoTime4 = j2;
                                            i3 = 0;
                                            this.tl = e;
                                            throw e;
                                        } catch (com.ss.android.socialbase.downloader.up.j e15) {
                                            e = e15;
                                            j3 = j4;
                                            i = 0;
                                            if (!this.up.j("ignore_base_ex_on_stop_status")) {
                                            }
                                            if (com.ss.android.socialbase.downloader.m.j.j()) {
                                            }
                                            com.ss.android.socialbase.downloader.m.j.r("MultiSegmentWriter", "loopAndWrite:  BaseException e = ".concat(String.valueOf(e)));
                                            this.tl = e;
                                            throw e;
                                        } catch (Throwable th16) {
                                            th = th16;
                                            j = j4;
                                            i3 = 0;
                                            if (!this.oq) {
                                            }
                                            if (i3 > 0) {
                                            }
                                            if (this.qv) {
                                            }
                                            synchronized (this) {
                                            }
                                        }
                                    } else {
                                        jNanoTime4 = j2;
                                        jNanoTime3 = j4;
                                        jNanoTime2 = jNanoTime2;
                                    }
                                    z3 = false;
                                } catch (av e16) {
                                    e = e16;
                                    i3 = i2;
                                    jNanoTime4 = j2;
                                    this.tl = e;
                                    throw e;
                                } catch (com.ss.android.socialbase.downloader.up.j e17) {
                                    e = e17;
                                    i = i2;
                                    j3 = j4;
                                    if (!this.up.j("ignore_base_ex_on_stop_status")) {
                                    }
                                    if (com.ss.android.socialbase.downloader.m.j.j()) {
                                    }
                                    com.ss.android.socialbase.downloader.m.j.r("MultiSegmentWriter", "loopAndWrite:  BaseException e = ".concat(String.valueOf(e)));
                                    this.tl = e;
                                    throw e;
                                } catch (Throwable th17) {
                                    th = th17;
                                    i3 = i2;
                                    j = j4;
                                    if (!this.oq) {
                                    }
                                    if (i3 > 0) {
                                    }
                                    if (this.qv) {
                                    }
                                    synchronized (this) {
                                    }
                                }
                            }
                        } catch (av e18) {
                            e = e18;
                        } catch (com.ss.android.socialbase.downloader.up.j e19) {
                            e = e19;
                        } catch (Throwable th18) {
                            th = th18;
                        }
                    }
                } catch (av e20) {
                    e = e20;
                    i3 = i2;
                    j4 = jNanoTime3;
                } catch (com.ss.android.socialbase.downloader.up.j e21) {
                    e = e21;
                    i = i2;
                    j3 = jNanoTime3;
                    if (!this.up.j("ignore_base_ex_on_stop_status")) {
                    }
                    if (com.ss.android.socialbase.downloader.m.j.j()) {
                    }
                    com.ss.android.socialbase.downloader.m.j.r("MultiSegmentWriter", "loopAndWrite:  BaseException e = ".concat(String.valueOf(e)));
                    this.tl = e;
                    throw e;
                } catch (Throwable th19) {
                    th = th19;
                    i3 = i2;
                    j = jNanoTime3;
                    if (!this.oq) {
                        if (com.ss.android.socialbase.downloader.m.j.j()) {
                        }
                        com.ss.android.socialbase.downloader.m.j.r("MultiSegmentWriter", "loopAndWrite:  e = ".concat(String.valueOf(th)));
                        com.ss.android.socialbase.downloader.az.m.j(th, "loopAndWrite");
                        if (i3 > 0) {
                        }
                        if (this.qv) {
                        }
                        synchronized (this) {
                        }
                    }
                    if (i3 > 0) {
                    }
                    if (this.qv) {
                    }
                    synchronized (this) {
                    }
                }
            } catch (av e22) {
                e = e22;
                i3 = i2;
                j4 = jNanoTime3;
            } catch (com.ss.android.socialbase.downloader.up.j e23) {
                e = e23;
                j2 = jNanoTime4;
            } catch (Throwable th20) {
                th = th20;
                j2 = jNanoTime4;
            }
            try {
                this.tl = e;
                throw e;
            } catch (Throwable th21) {
                th = th21;
                j2 = jNanoTime4;
                j = j4;
                if (i3 > 0) {
                }
                if (this.qv) {
                }
                synchronized (this) {
                }
            }
        }
        if (this.qv) {
            th6 = null;
        } else {
            try {
                cw();
                th6 = null;
            } catch (Throwable th22) {
                th6 = th22;
                com.ss.android.socialbase.downloader.m.j.r("MultiSegmentWriter", "loopAndWrite: finally sync, e = ".concat(String.valueOf(th6)));
                synchronized (this) {
                    cw(this.j);
                    this.j.clear();
                }
                com.ss.android.socialbase.downloader.tl.j.j(this.up, cwVar, cwVar.oq(), null, this.oq, this.qv, this.tl, cwVar.uq() - jUq, System.nanoTime() - jNanoTime, z, j2, j4, this.i, null);
                if (th6 != null) {
                    if (!this.oq && !this.qv && this.tl == null) {
                        z2 = false;
                    }
                    if (z2) {
                        return;
                    }
                    try {
                        com.ss.android.socialbase.downloader.az.m.j(th6, "loopAndWrite_finally");
                        return;
                    } catch (com.ss.android.socialbase.downloader.up.j e24) {
                        this.tl = e24;
                        throw e24;
                    }
                }
                return;
            }
        }
        synchronized (this) {
        }
    }

    private void cw(List<vl> list) {
        Iterator<vl> it = list.iterator();
        while (it.hasNext()) {
            it.next().r();
        }
    }

    private void j(long j, boolean z) throws IOException {
        long j2 = j - this.mi;
        if (this.jy) {
            if (j2 <= (this.vl.xt() ? this.ws : this.az)) {
                return;
            }
        } else {
            long jUq = this.cw.uq() - this.w;
            if (!z && !j(jUq, j2)) {
                return;
            }
        }
        cw();
        this.mi = j;
    }

    private void j(up upVar) {
        synchronized (this) {
            this.xt.add((vl) upVar);
        }
    }

    private void j(List<vl> list) throws IOException {
        Iterator<vl> it = list.iterator();
        while (it.hasNext()) {
            it.next().xt();
        }
    }

    private void j(List<vl> list, Map<Long, g> map) {
        Iterator<vl> it = list.iterator();
        while (it.hasNext()) {
            g gVarUp = it.next().up();
            g gVar = map.get(Long.valueOf(gVarUp.cw()));
            if (gVar == null) {
                map.put(Long.valueOf(gVarUp.cw()), new g(gVarUp));
            } else {
                gVar.j(gVarUp.r());
                gVar.cw(gVarUp.m());
            }
        }
    }

    public void j() {
        this.qv = true;
        this.g = true;
    }
}
