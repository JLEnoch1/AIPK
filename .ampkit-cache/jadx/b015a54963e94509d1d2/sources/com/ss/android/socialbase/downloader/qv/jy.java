package com.ss.android.socialbase.downloader.qv;

import android.os.Process;
import android.text.TextUtils;
import androidx.core.location.LocationRequestCompat;
import com.netease.nimlib.sdk.SDKOptions;
import com.umeng.analytics.pro.bd;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes5.dex */
class jy implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Thread f17859a;
    volatile long ae;
    private com.ss.android.socialbase.downloader.ae.m av;
    private com.ss.android.socialbase.downloader.g.g az;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f17860c;
    private volatile boolean ch;
    final int cw;
    private boolean ed;
    private volatile long f;
    String g;
    private long gq;
    private com.ss.android.socialbase.downloader.az.up gx;
    private int h;
    volatile g j;
    private final com.ss.android.socialbase.downloader.ae.cw jy;
    private volatile long kt;
    private volatile boolean l;
    private int la;
    volatile long m;
    private volatile long mi;
    String oq;
    private int p;
    private final m qv;
    volatile long r;
    private int rn;
    private volatile boolean s;
    String tl;
    private com.ss.android.socialbase.downloader.up.j uf;
    volatile long up;
    private Future v;
    private final cw vl;
    private long w;
    private boolean wq;
    private final com.ss.android.socialbase.downloader.jy.j ws;
    private volatile boolean x;
    i xt;
    private final List<g> i = new ArrayList();
    private volatile long tj = -1;

    jy(com.ss.android.socialbase.downloader.ae.cw cwVar, qv qvVar, cw cwVar2, i iVar, int i) {
        this.jy = cwVar;
        this.qv = qvVar;
        this.vl = cwVar2;
        this.ws = com.ss.android.socialbase.downloader.jy.j.j(cwVar.ae());
        this.xt = iVar;
        this.cw = i;
    }

    private void cw(g gVar) throws com.ss.android.socialbase.downloader.up.j {
        String strReplaceFirst;
        String str;
        com.ss.android.socialbase.downloader.g.g gVarJ;
        try {
            try {
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    this.up = 0L;
                    this.r = jCurrentTimeMillis;
                    this.w = gVar.up();
                    this.kt = gVar.m();
                    if (this.kt > 0 && this.w > this.kt) {
                        throw new oq(6, "createConn, ".concat(String.valueOf(gVar)));
                    }
                    this.gx = new com.ss.android.socialbase.downloader.az.up();
                    List<com.ss.android.socialbase.downloader.ae.up> listJ = com.ss.android.socialbase.downloader.az.m.j(this.jy.uf(), this.jy.u(), this.w, this.kt);
                    listJ.add(new com.ss.android.socialbase.downloader.ae.up("Segment-Index", String.valueOf(gVar.ae())));
                    listJ.add(new com.ss.android.socialbase.downloader.ae.up("Thread-Index", String.valueOf(this.cw)));
                    com.ss.android.socialbase.downloader.az.m.j(listJ, this.jy);
                    com.ss.android.socialbase.downloader.az.m.xt(listJ, this.jy);
                    strReplaceFirst = this.xt.j;
                    if (this.wq && !TextUtils.isEmpty(strReplaceFirst) && strReplaceFirst.startsWith("https")) {
                        strReplaceFirst = strReplaceFirst.replaceFirst("https", "http");
                    }
                    str = this.xt.xt;
                    com.ss.android.socialbase.downloader.m.j.cw("SegmentReader", "createConnectionBegin: url = " + strReplaceFirst + ", ip = " + str + ", segment = " + gVar + ", threadIndex = " + this.cw);
                    this.tl = strReplaceFirst;
                    this.g = str;
                    gVarJ = com.ss.android.socialbase.downloader.downloader.cw.j(this.jy.az(), this.jy.ed(), strReplaceFirst, str, listJ, 0, jCurrentTimeMillis - this.gq > SDKOptions.MIN_MSG_TYPING_EVENT_INTERVAL && this.ws.xt("monitor_download_connect") > 0, this.jy);
                } catch (com.ss.android.socialbase.downloader.up.j e) {
                    throw e;
                }
            } catch (Throwable th) {
                com.ss.android.socialbase.downloader.az.m.j(th, "createConn");
            }
            if (gVarJ == null) {
                throw new com.ss.android.socialbase.downloader.up.j(1022, new IOException("download can't continue, chunk connection is null"));
            }
            this.az = gVarJ;
            this.av = new com.ss.android.socialbase.downloader.ae.m(strReplaceFirst, gVarJ);
            if (this.x) {
                throw new av("createConn");
            }
            if (gVarJ instanceof com.ss.android.socialbase.downloader.g.j) {
                this.oq = ((com.ss.android.socialbase.downloader.g.j) gVarJ).up();
            }
            com.bytedance.sdk.component.utils.vl.j("SegmentReader", "createConnectionSuccess: url = " + strReplaceFirst + ", ip = " + str + ", hostRealIp = " + this.oq + ", threadIndex = " + this.cw);
            this.up = System.currentTimeMillis();
        } catch (Throwable th2) {
            this.up = System.currentTimeMillis();
            throw th2;
        }
    }

    private void g() {
        this.gq = this.r;
        this.r = -1L;
        this.up = -1L;
        this.m = -1L;
        this.ae = -1L;
        oq();
    }

    private boolean j(g gVar) throws com.ss.android.socialbase.downloader.up.j {
        qv();
        while (true) {
            try {
                xt(gVar);
                r(gVar);
                g();
                return true;
            } catch (oq e) {
                this.uf = e;
                throw e;
            } catch (Throwable th) {
                try {
                    com.ss.android.socialbase.downloader.m.j.up("SegmentReader", "download: e = " + th + ", threadIndex = " + this.cw + ", reconnect = " + this.ch + ", closed = " + this.x);
                    if (this.x) {
                        return false;
                    }
                    if (this.ch) {
                        this.ch = false;
                        try {
                            Thread.interrupted();
                        } catch (Throwable th2) {
                            com.bytedance.sdk.component.utils.vl.j(th2);
                        }
                        if (this.s) {
                            this.s = false;
                            throw new oq(5, "download");
                        }
                    } else {
                        com.bytedance.sdk.component.utils.vl.j(th);
                        if (th instanceof com.ss.android.socialbase.downloader.up.j) {
                            e = th;
                        } else {
                            try {
                                com.ss.android.socialbase.downloader.az.m.j((Throwable) th, "download");
                                e = null;
                            } catch (com.ss.android.socialbase.downloader.up.j e2) {
                                e = e2;
                            }
                        }
                        if (e == null || !j(gVar, e)) {
                            return false;
                        }
                    }
                } finally {
                    g();
                }
            }
        }
        return false;
    }

    private long jy() {
        long j = this.mi;
        this.mi = 0L;
        return j <= 0 ? LocationRequestCompat.PASSIVE_INTERVAL : j;
    }

    private void oq() {
        com.ss.android.socialbase.downloader.g.g gVar = this.az;
        if (gVar != null) {
            try {
                com.ss.android.socialbase.downloader.m.j.cw("SegmentReader", "closeConnection: thread = " + this.cw);
                gVar.r();
                gVar.cw();
            } catch (Throwable unused) {
            }
        }
    }

    private void qv() {
        this.wq = false;
        vl();
    }

    /* JADX WARN: Removed duplicated region for block: B:202:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0173 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x017a A[Catch: all -> 0x026c, j -> 0x026e, TryCatch #19 {j -> 0x026e, all -> 0x026c, blocks: (B:27:0x006e, B:28:0x0072, B:49:0x00db, B:87:0x0168, B:89:0x0173, B:90:0x017a, B:92:0x0180, B:94:0x0186, B:97:0x018f, B:98:0x0193, B:132:0x025d), top: B:240:0x005d }] */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:78:0x0156
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1182)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void r(com.ss.android.socialbase.downloader.qv.g r32) throws com.ss.android.socialbase.downloader.up.j {
        /*
            Method dump skipped, instruction units count: 925
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.downloader.qv.jy.r(com.ss.android.socialbase.downloader.qv.g):void");
    }

    private void vl() {
        this.h = this.xt.r ? this.jy.c() : this.jy.gx();
        this.la = 0;
    }

    private void xt(g gVar) throws com.ss.android.socialbase.downloader.up.j, com.ss.android.socialbase.downloader.up.oq {
        cw(gVar);
        this.qv.j(this, gVar, this.xt, this.av);
        this.xt.cw();
    }

    boolean ae() {
        return this.ed;
    }

    public void m() {
        j(false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0075, code lost:
    
        r5.j = null;
        r2 = r5.qv;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        g gVarJ;
        m mVar;
        Process.setThreadPriority(10);
        try {
            this.f17859a = Thread.currentThread();
            this.qv.j(this);
            this.xt.j(this);
            while (true) {
                gVarJ = this.qv.j(this, this.xt);
                if (gVarJ == null) {
                    com.ss.android.socialbase.downloader.m.j.cw("SegmentReader", "no more segment, thread_index = " + this.cw);
                    break;
                }
                this.j = gVarJ;
                try {
                    try {
                        if (!j(gVarJ)) {
                            if (!this.x) {
                                com.ss.android.socialbase.downloader.m.j.up("SegmentReader", "download segment failed, segment = " + gVarJ + ", thread_index = " + this.cw + ", failedException = " + this.uf);
                                break;
                            }
                            break;
                        }
                        this.i.add(gVarJ);
                        this.j = null;
                        mVar = this.qv;
                    } catch (oq e) {
                        com.ss.android.socialbase.downloader.m.j.up("SegmentReader", "run: SegmentApplyException, e = ".concat(String.valueOf(e)));
                        int i = this.p;
                        if (i >= 50) {
                            com.ss.android.socialbase.downloader.m.j.up("SegmentReader", "segment apply failed " + this.p + "times, thread_index = " + this.cw);
                            this.j = null;
                            m mVar2 = this.qv;
                            mVar2.j(this, gVarJ);
                        } else {
                            this.p = i + 1;
                            this.j = null;
                            mVar = this.qv;
                        }
                    }
                    mVar.j(this, gVarJ);
                } catch (Throwable th) {
                    this.j = null;
                    this.qv.j(this, gVarJ);
                    throw th;
                }
            }
            mVar2.j(this, gVarJ);
        } catch (Throwable th2) {
            try {
                com.bytedance.sdk.component.utils.vl.j(th2);
                try {
                    this.xt.xt(this);
                    this.qv.xt(this);
                } catch (Throwable unused) {
                }
                this.f17859a = null;
            } finally {
                try {
                    this.xt.xt(this);
                    this.qv.xt(this);
                } catch (Throwable unused2) {
                }
                this.f17859a = null;
            }
        }
    }

    long tl() {
        return this.w;
    }

    public void up() {
        com.ss.android.socialbase.downloader.m.j.cw("SegmentReader", "close: threadIndex = " + this.cw);
        synchronized (this) {
            this.x = true;
            this.l = true;
        }
        oq();
        Future future = this.v;
        if (future != null) {
            this.v = null;
            try {
                future.cancel(true);
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.vl.j(th);
            }
        }
    }

    public long xt() {
        long jCw;
        synchronized (this.qv) {
            jCw = this.f + cw();
        }
        return jCw;
    }

    void xt(boolean z) {
        this.ed = z;
    }

    void xt(long j) {
        long j2 = this.tj;
        com.ss.android.socialbase.downloader.az.up upVar = this.gx;
        if (j2 < 0 || upVar == null) {
            return;
        }
        com.bytedance.sdk.component.utils.vl.j("SegmentReader", "markProgress: curSegmentReadOffset = " + j2 + ", threadIndex = " + this.cw);
        upVar.j(j2, j);
    }

    boolean j(i iVar) {
        int i = this.rn;
        if (i >= 30) {
            return false;
        }
        this.rn = i + 1;
        i iVar2 = this.xt;
        if (iVar2 != null) {
            iVar2.xt(this);
        }
        iVar.j(this);
        this.xt = iVar;
        vl();
        return true;
    }

    private boolean j(g gVar, com.ss.android.socialbase.downloader.up.j jVar) {
        com.ss.android.socialbase.downloader.m.j.up("SegmentReader", "handleDownloadFailed:  e = " + jVar + ", curRetryCount = " + this.la + ", retryCount = " + this.h);
        this.uf = jVar;
        this.xt.xt();
        this.qv.j(this, this.xt, gVar, jVar, this.la, this.h);
        int i = this.la;
        if (i < this.h) {
            this.la = i + 1;
            return true;
        }
        if (j(jVar)) {
            return true;
        }
        this.qv.j(this, this.xt, gVar, jVar);
        return false;
    }

    public long cw() {
        synchronized (this.qv) {
            long j = this.tj;
            long j2 = this.w;
            if (j2 < 0 || j <= j2) {
                return 0L;
            }
            return j - j2;
        }
    }

    private boolean j(com.ss.android.socialbase.downloader.up.j jVar) {
        if (!com.ss.android.socialbase.downloader.az.m.cw(jVar)) {
            return false;
        }
        String str = this.xt.j;
        if (TextUtils.isEmpty(str) || !str.startsWith("https") || !this.jy.d() || this.wq) {
            return false;
        }
        this.wq = true;
        vl();
        return true;
    }

    public void cw(boolean z) {
        this.f17860c = z;
    }

    private j j(cw cwVar, InputStream inputStream) throws Throwable {
        int i;
        j jVarXt = cwVar.xt();
        try {
            i = inputStream.read(jVarXt.j);
        } catch (Throwable th) {
            th = th;
            i = -1;
        }
        try {
            if (i != -1) {
                jVarXt.cw = i;
                if (i == -1) {
                    cwVar.j(jVarXt);
                }
                return jVarXt;
            }
            throw new com.ss.android.socialbase.downloader.up.j(1073, bd.s);
        } catch (Throwable th2) {
            th = th2;
            if (i == -1) {
                cwVar.j(jVarXt);
            }
            throw th;
        }
    }

    public boolean j(long j) {
        long j2 = this.kt;
        if (j <= 0 && j2 > 0) {
            return false;
        }
        if (j > j2 && j2 > 0) {
            return false;
        }
        this.mi = j;
        this.l = true;
        return true;
    }

    void j() {
        i iVar = this.xt;
        try {
            synchronized (this.qv) {
                long jCw = cw();
                if (jCw > 0) {
                    this.f += jCw;
                    iVar.j(jCw);
                }
                this.tj = -1L;
            }
        } catch (Throwable unused) {
        }
    }

    public void j(boolean z) {
        com.ss.android.socialbase.downloader.m.j.cw("SegmentReader", "reconnect: threadIndex = " + this.cw);
        synchronized (this) {
            this.s = z;
            this.ch = true;
            this.l = true;
        }
        oq();
        Thread thread = this.f17859a;
        if (thread != null) {
            try {
                com.bytedance.sdk.component.utils.vl.j("SegmentReader", "reconnect: t.interrupt threadIndex = " + this.cw);
                thread.interrupt();
            } catch (Throwable unused) {
            }
        }
    }

    void j(Future future) {
        this.v = future;
    }

    long j(long j, long j2) {
        com.ss.android.socialbase.downloader.az.up upVar = this.gx;
        if (upVar == null) {
            return -1L;
        }
        return upVar.xt(j, j2);
    }

    public long r() {
        return this.tj;
    }
}
