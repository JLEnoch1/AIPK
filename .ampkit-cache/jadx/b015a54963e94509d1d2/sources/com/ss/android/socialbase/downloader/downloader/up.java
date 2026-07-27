package com.ss.android.socialbase.downloader.downloader;

import android.os.SystemClock;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes5.dex */
public class up {
    private static String xt = "ResponseHandler";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f17858a;
    private vl ae;
    private long av;
    private long az;
    private final boolean ch;
    private final com.ss.android.socialbase.downloader.ae.cw cw;
    private final boolean f;
    private tj g;
    private long h;
    private volatile long i;
    private volatile boolean jy;
    private final com.ss.android.socialbase.downloader.jy.j kt;
    private long l;
    private final com.ss.android.socialbase.downloader.g.g m;
    private final boolean mi;
    private com.ss.android.socialbase.downloader.ae.ae oq;
    private long p;
    private com.ss.android.socialbase.downloader.up.j qv;
    private final String r;
    private boolean s;
    private final com.ss.android.socialbase.downloader.j.j tj;
    private com.ss.android.socialbase.downloader.impls.qv tl;
    private final com.ss.android.socialbase.downloader.ae.xt up;
    private final long v;
    private volatile boolean vl;
    private volatile long w;
    private final com.ss.android.socialbase.downloader.ws.m ws;
    private final long x;
    boolean j = false;
    private volatile long la = 0;
    private volatile long gq = 0;

    public up(com.ss.android.socialbase.downloader.ae.cw cwVar, String str, com.ss.android.socialbase.downloader.g.g gVar, com.ss.android.socialbase.downloader.ae.xt xtVar, com.ss.android.socialbase.downloader.ws.m mVar) {
        this.cw = cwVar;
        this.r = str;
        vl vlVarX = cw.x();
        this.ae = vlVarX;
        if (vlVarX instanceof com.ss.android.socialbase.downloader.impls.r) {
            com.ss.android.socialbase.downloader.impls.r rVar = (com.ss.android.socialbase.downloader.impls.r) vlVarX;
            this.tl = rVar.j();
            this.g = rVar.m();
        }
        this.m = gVar;
        this.up = xtVar;
        this.ws = mVar;
        long jWs = xtVar.ws();
        this.az = jWs;
        this.av = jWs;
        if (xtVar.r()) {
            this.w = xtVar.i();
        } else {
            this.w = xtVar.cw(false);
        }
        this.i = xtVar.av();
        this.tj = com.ss.android.socialbase.downloader.j.j.j();
        com.ss.android.socialbase.downloader.jy.j jVarJ = com.ss.android.socialbase.downloader.jy.j.j(cwVar.ae());
        this.kt = jVarJ;
        boolean z = jVarJ.j("sync_strategy", 0) == 1;
        this.f = z;
        if (z) {
            long j = jVarJ.j("sync_interval_ms_fg", 5000);
            long j2 = jVarJ.j("sync_interval_ms_bg", 1000);
            this.v = Math.max(j, 500L);
            this.x = Math.max(j2, 500L);
        } else {
            this.v = 0L;
            this.x = 0L;
        }
        this.ch = jVarJ.xt("monitor_rw") == 1;
        this.mi = com.ss.android.socialbase.downloader.az.j.j(65536);
    }

    private void ae() {
        ExecutorService executorServiceQv;
        if (this.m == null || (executorServiceQv = cw.qv()) == null) {
            return;
        }
        executorServiceQv.execute(new Runnable() { // from class: com.ss.android.socialbase.downloader.downloader.up.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    up.this.m.r();
                } catch (Throwable unused) {
                }
            }
        });
    }

    private boolean m() {
        return this.vl || this.jy;
    }

    private void tl() {
        boolean z;
        long jNanoTime = this.ch ? System.nanoTime() : 0L;
        try {
            this.oq.j();
            z = true;
        } catch (Exception unused) {
            z = false;
        }
        if (z) {
            this.cw.ae(true);
            boolean z2 = this.cw.kj() > 1;
            az azVarJ = com.ss.android.socialbase.downloader.impls.vl.j(com.ss.android.socialbase.downloader.az.m.xt());
            if (z2) {
                j(this.g);
                if (azVarJ != null) {
                    azVarJ.cw(this.cw);
                } else {
                    this.g.j(this.cw.ae(), this.cw.uq());
                }
            } else if (azVarJ != null) {
                azVarJ.cw(this.cw);
            } else {
                this.g.j(this.up.qv(), this.az);
            }
            this.la = this.az;
        }
        if (this.ch) {
            this.p += System.nanoTime() - jNanoTime;
        }
    }

    private boolean xt(long j, long j2) {
        return j > 65536 && j2 > 500;
    }

    public void cw() {
        if (this.jy) {
            return;
        }
        synchronized (this.ws) {
            this.jy = true;
        }
        ae();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0242 A[Catch: all -> 0x0293, TryCatch #25 {all -> 0x0293, blocks: (B:148:0x023e, B:150:0x0242, B:151:0x0244, B:161:0x0259, B:162:0x025a, B:164:0x0263, B:152:0x0245, B:154:0x0249, B:156:0x0252, B:157:0x0255), top: B:349:0x023e, inners: #29 }] */
    /* JADX WARN: Removed duplicated region for block: B:162:0x025a A[Catch: all -> 0x0293, TryCatch #25 {all -> 0x0293, blocks: (B:148:0x023e, B:150:0x0242, B:151:0x0244, B:161:0x0259, B:162:0x025a, B:164:0x0263, B:152:0x0245, B:154:0x0249, B:156:0x0252, B:157:0x0255), top: B:349:0x023e, inners: #29 }] */
    /* JADX WARN: Removed duplicated region for block: B:192:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0361 A[Catch: all -> 0x04de, TRY_ENTER, TryCatch #35 {all -> 0x04de, blocks: (B:190:0x02ea, B:219:0x0361, B:221:0x0367, B:222:0x036a, B:263:0x045d, B:264:0x045f, B:268:0x0465, B:270:0x047e, B:298:0x04d2, B:300:0x04d8, B:301:0x04db, B:302:0x04dd), top: B:358:0x0028, inners: #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:248:0x03eb A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:249:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x04d8 A[Catch: all -> 0x04de, TryCatch #35 {all -> 0x04de, blocks: (B:190:0x02ea, B:219:0x0361, B:221:0x0367, B:222:0x036a, B:263:0x045d, B:264:0x045f, B:268:0x0465, B:270:0x047e, B:298:0x04d2, B:300:0x04d8, B:301:0x04db, B:302:0x04dd), top: B:358:0x0028, inners: #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:378:0x022f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0119 A[Catch: all -> 0x0107, j -> 0x010e, TRY_ENTER, TRY_LEAVE, TryCatch #31 {j -> 0x010e, all -> 0x0107, blocks: (B:48:0x0102, B:56:0x0119), top: B:371:0x0102 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0129 A[Catch: all -> 0x02a0, j -> 0x02a7, TRY_LEAVE, TryCatch #37 {j -> 0x02a7, all -> 0x02a0, blocks: (B:54:0x0113, B:57:0x0125, B:59:0x0129), top: B:361:0x0113 }] */
    /* JADX WARN: Type inference failed for: r21v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r21v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r21v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r4v37 */
    /* JADX WARN: Type inference failed for: r4v38 */
    /* JADX WARN: Type inference failed for: r4v39 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v40 */
    /* JADX WARN: Type inference failed for: r4v41 */
    /* JADX WARN: Type inference failed for: r4v42 */
    /* JADX WARN: Type inference failed for: r4v43 */
    /* JADX WARN: Type inference failed for: r4v44 */
    /* JADX WARN: Type inference failed for: r4v45 */
    /* JADX WARN: Type inference failed for: r4v46 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void r() throws com.ss.android.socialbase.downloader.up.j {
        com.ss.android.socialbase.downloader.oq.xt xtVarJ;
        long j;
        long j2;
        com.ss.android.socialbase.downloader.jy.j jVar;
        com.ss.android.socialbase.downloader.ae.cw cwVar;
        String str;
        com.ss.android.socialbase.downloader.g.g gVar;
        boolean z;
        boolean z2;
        com.ss.android.socialbase.downloader.up.j jVar2;
        long j3;
        boolean z3;
        boolean z4;
        com.ss.android.socialbase.downloader.g.g gVar2;
        String str2;
        com.ss.android.socialbase.downloader.ae.cw cwVar2;
        com.ss.android.socialbase.downloader.jy.j jVar3;
        ?? r4;
        ?? r42;
        ?? r43;
        ?? r44;
        int i;
        InputStream inputStreamJ;
        long j4;
        long j5;
        long jCurrentTimeMillis;
        long jNanoTime;
        long j6;
        int i2;
        com.ss.android.socialbase.downloader.oq.xt xtVar;
        com.ss.android.socialbase.downloader.g.g gVar3;
        com.ss.android.socialbase.downloader.oq.xt xtVar2;
        if (m() || this.up == null) {
            return;
        }
        long j7 = com.ss.android.socialbase.downloader.az.m.j(this.m);
        ?? r45 = 0;
        ?? r46 = 0;
        ?? r47 = 0;
        if (j7 == 0) {
            throw new com.ss.android.socialbase.downloader.up.ae(1004, "the content-length is 0");
        }
        long jVl = this.up.vl();
        long jNanoTime2 = System.nanoTime();
        boolean z5 = this.ch;
        int i3 = 1;
        try {
            try {
                try {
                    com.ss.android.socialbase.downloader.ae.cw cwVar3 = this.cw;
                    i = -1;
                    com.ss.android.socialbase.downloader.ae.ae aeVarJ = com.ss.android.socialbase.downloader.az.m.j(cwVar3, cwVar3.vl(), this.cw.jy(), this.kt.j("flush_buffer_size_byte", -1));
                    this.oq = aeVarJ;
                    try {
                        aeVarJ.j(this.az);
                        inputStreamJ = this.m.j();
                    } catch (IOException e) {
                        throw new com.ss.android.socialbase.downloader.up.j(1054, e);
                    }
                } catch (Throwable th) {
                    com.ss.android.socialbase.downloader.g.g gVar4 = this.m;
                    if (gVar4 != null) {
                        gVar4.r();
                    }
                    if (xtVarJ != null) {
                        xtVarJ.xt();
                    }
                    try {
                        if (this.mi) {
                            synchronized (this.ws) {
                                if (!this.jy) {
                                    j(this.tl);
                                    if (this.oq != null) {
                                        tl();
                                    }
                                }
                            }
                        } else {
                            j(this.tl);
                            if (this.oq != null) {
                                tl();
                            }
                        }
                        com.ss.android.socialbase.downloader.az.m.j(this.oq);
                        this.h = System.nanoTime() - j2;
                        com.ss.android.socialbase.downloader.tl.j.j(this.kt, this.cw, this.r, this.m, this.vl, this.jy, this.qv, this.az - this.av, this.h, r45, this.f17858a, this.l, this.p, null);
                        throw th;
                    } catch (Throwable th2) {
                        com.ss.android.socialbase.downloader.az.m.j(this.oq);
                        throw th2;
                    }
                }
            } catch (com.ss.android.socialbase.downloader.up.j e2) {
                e = e2;
                j2 = jNanoTime2;
                r46 = z5 ? 1 : 0;
            } catch (Throwable th3) {
                th = th3;
                j = jVl;
                j2 = jNanoTime2;
                r47 = z5 ? 1 : 0;
                xtVarJ = null;
                r45 = r47;
                com.ss.android.socialbase.downloader.m.j.r(xt, "handleResponse: e = ".concat(String.valueOf(th)));
                if (!m()) {
                }
            }
        } catch (com.ss.android.socialbase.downloader.up.j e3) {
            e = e3;
        } catch (Throwable th4) {
            th = th4;
            xtVarJ = null;
            r45 = r47;
            com.ss.android.socialbase.downloader.m.j.r(xt, "handleResponse: e = ".concat(String.valueOf(th)));
            if (!m()) {
            }
        }
        if (inputStreamJ == null) {
            throw new com.ss.android.socialbase.downloader.up.j(1042, new IOException("inputStream is null"));
        }
        this.cw.qa();
        xtVarJ = j(inputStreamJ);
        try {
            this.cw.m(this.s);
            this.j = this.cw.mz();
            long j8 = com.ss.android.socialbase.downloader.xt.up.r;
            j4 = com.ss.android.socialbase.downloader.xt.up.up;
            j5 = j8 / (1000 / j4);
            jCurrentTimeMillis = System.currentTimeMillis();
            jNanoTime = 0;
            j6 = 0;
            z5 = z5;
        } catch (com.ss.android.socialbase.downloader.up.j e4) {
            e = e4;
            j2 = jNanoTime2;
            r43 = z5;
        } catch (Throwable th5) {
            th = th5;
            j = jVl;
            j2 = jNanoTime2;
            r45 = z5;
        }
        try {
            while (!m()) {
                boolean z6 = z5 ? 1 : 0;
                if (z6) {
                    try {
                        jNanoTime = System.nanoTime();
                        try {
                            com.ss.android.socialbase.downloader.qv.j jVarJ = xtVarJ.j();
                            if (z6) {
                                this.f17858a += System.nanoTime() - jNanoTime;
                            }
                            i2 = jVarJ.cw;
                            if (i2 == i) {
                                if (this.cw.nt()) {
                                    j = jVl;
                                    j2 = jNanoTime2;
                                    xtVar2 = xtVarJ;
                                } else {
                                    j = jVl;
                                    try {
                                        j2 = jNanoTime2;
                                        try {
                                            xtVar2 = xtVarJ;
                                            try {
                                                if (this.w > this.az - this.av && this.w < (this.az - this.av) + ((long) i2)) {
                                                    i2 = (int) (this.w - (this.az - this.av));
                                                }
                                            } catch (com.ss.android.socialbase.downloader.up.j e5) {
                                                e = e5;
                                                xtVarJ = xtVar2;
                                                r43 = z6;
                                            } catch (Throwable th6) {
                                                th = th6;
                                                xtVarJ = xtVar2;
                                                r45 = z6;
                                                com.ss.android.socialbase.downloader.m.j.r(xt, "handleResponse: e = ".concat(String.valueOf(th)));
                                                if (!m()) {
                                                }
                                            }
                                        } catch (com.ss.android.socialbase.downloader.up.j e6) {
                                            e = e6;
                                            r43 = z6;
                                        } catch (Throwable th7) {
                                            th = th7;
                                            r45 = z6;
                                            com.ss.android.socialbase.downloader.m.j.r(xt, "handleResponse: e = ".concat(String.valueOf(th)));
                                            if (!m()) {
                                            }
                                        }
                                    } catch (com.ss.android.socialbase.downloader.up.j e7) {
                                        e = e7;
                                        j2 = jNanoTime2;
                                    } catch (Throwable th8) {
                                        th = th8;
                                        j2 = jNanoTime2;
                                    }
                                }
                                if (z6) {
                                    jNanoTime = System.nanoTime();
                                }
                                try {
                                    this.oq.j(jVarJ.j, 0, i2);
                                    if (z6) {
                                        this.l += System.nanoTime() - jNanoTime;
                                    }
                                    xtVar = xtVar2;
                                    try {
                                        xtVar.j(jVarJ);
                                        long j9 = i2;
                                        this.az += j9;
                                        j6 += j9;
                                        synchronized (this.ws) {
                                            if (!this.mi || !this.jy) {
                                                boolean zXt = this.ws.xt(j9);
                                                j(this.tl);
                                                j(zXt);
                                            }
                                        }
                                        if (!this.cw.dj()) {
                                            throw new com.ss.android.socialbase.downloader.up.r();
                                        }
                                        if (!this.cw.kk()) {
                                            throw new com.ss.android.socialbase.downloader.up.m();
                                        }
                                        if (this.cw.nt() || this.w < 0 || this.w > this.az - this.av) {
                                            if (this.j && j6 > j5) {
                                                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                                if (jCurrentTimeMillis2 < j4) {
                                                    try {
                                                        Thread.sleep(j4 - jCurrentTimeMillis2);
                                                    } catch (InterruptedException e8) {
                                                        com.bytedance.sdk.component.utils.vl.j(e8);
                                                    }
                                                }
                                                jCurrentTimeMillis = System.currentTimeMillis();
                                                j6 = 0;
                                            }
                                            z5 = z6;
                                            xtVarJ = xtVar;
                                            jNanoTime2 = j2;
                                            jVl = j;
                                            i = -1;
                                            i3 = 1;
                                        }
                                    } catch (com.ss.android.socialbase.downloader.up.j e9) {
                                        e = e9;
                                        xtVarJ = xtVar;
                                        r43 = z6;
                                        com.ss.android.socialbase.downloader.m.j.r(xt, "handleResponse: BaseException e = ".concat(String.valueOf(e)));
                                        if (this.kt.j("ignore_base_ex_on_stop_status")) {
                                        }
                                        if (com.ss.android.socialbase.downloader.m.j.j()) {
                                        }
                                        this.qv = e;
                                        throw e;
                                    } catch (Throwable th9) {
                                        th = th9;
                                        xtVarJ = xtVar;
                                        r45 = z6;
                                        com.ss.android.socialbase.downloader.m.j.r(xt, "handleResponse: e = ".concat(String.valueOf(th)));
                                        if (!m()) {
                                            com.ss.android.socialbase.downloader.g.g gVar5 = this.m;
                                            if (gVar5 != null) {
                                                gVar5.r();
                                            }
                                            if (xtVarJ != null) {
                                                xtVarJ.xt();
                                            }
                                            try {
                                                if (this.mi) {
                                                    synchronized (this.ws) {
                                                        if (!this.jy) {
                                                            j(this.tl);
                                                            if (this.oq != null) {
                                                                tl();
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    j(this.tl);
                                                    if (this.oq != null) {
                                                        tl();
                                                    }
                                                }
                                                com.ss.android.socialbase.downloader.az.m.j(this.oq);
                                                r42 = r45;
                                                this.h = System.nanoTime() - j2;
                                                jVar3 = this.kt;
                                                cwVar2 = this.cw;
                                                str2 = this.r;
                                                gVar2 = this.m;
                                                z4 = this.vl;
                                                z3 = this.jy;
                                                r4 = r42;
                                                com.ss.android.socialbase.downloader.tl.j.j(jVar3, cwVar2, str2, gVar2, z4, z3, this.qv, this.az - this.av, this.h, r4, this.f17858a, this.l, this.p, null);
                                            } catch (Throwable th10) {
                                                com.ss.android.socialbase.downloader.az.m.j(this.oq);
                                                throw th10;
                                            }
                                        }
                                        if (com.ss.android.socialbase.downloader.m.j.j()) {
                                            com.bytedance.sdk.component.utils.vl.j(th);
                                        }
                                        try {
                                            com.ss.android.socialbase.downloader.az.m.j(th, "ResponseHandler");
                                            com.ss.android.socialbase.downloader.g.g gVar6 = this.m;
                                            if (gVar6 != null) {
                                                gVar6.r();
                                            }
                                            if (xtVarJ != null) {
                                                xtVarJ.xt();
                                            }
                                            try {
                                                if (this.mi) {
                                                    synchronized (this.ws) {
                                                        if (!this.jy) {
                                                            j(this.tl);
                                                            if (this.oq != null) {
                                                                tl();
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    j(this.tl);
                                                    if (this.oq != null) {
                                                        tl();
                                                    }
                                                }
                                                com.ss.android.socialbase.downloader.az.m.j(this.oq);
                                                this.h = System.nanoTime() - j2;
                                                jVar = this.kt;
                                                cwVar = this.cw;
                                                str = this.r;
                                                gVar = this.m;
                                                z = this.vl;
                                                z2 = this.jy;
                                                jVar2 = this.qv;
                                                j3 = this.az - this.av;
                                                r44 = r45;
                                                com.ss.android.socialbase.downloader.tl.j.j(jVar, cwVar, str, gVar, z, z2, jVar2, j3, this.h, r44, this.f17858a, this.l, this.p, null);
                                                if (this.cw.nt()) {
                                                }
                                            } catch (Throwable th11) {
                                                com.ss.android.socialbase.downloader.az.m.j(this.oq);
                                                throw th11;
                                            }
                                        } catch (com.ss.android.socialbase.downloader.up.j e10) {
                                            this.qv = e10;
                                            throw e10;
                                        }
                                    }
                                } catch (com.ss.android.socialbase.downloader.up.j e11) {
                                    e = e11;
                                    xtVar = xtVar2;
                                } catch (Throwable th12) {
                                    th = th12;
                                    xtVar = xtVar2;
                                }
                            } else {
                                j = jVl;
                                j2 = jNanoTime2;
                                xtVar = xtVarJ;
                            }
                            gVar3 = this.m;
                            if (gVar3 != null) {
                                gVar3.r();
                            }
                            xtVar.xt();
                            try {
                                if (this.mi) {
                                    j(this.tl);
                                    if (this.oq != null) {
                                        tl();
                                    }
                                } else {
                                    synchronized (this.ws) {
                                        if (!this.jy) {
                                            j(this.tl);
                                            if (this.oq != null) {
                                                tl();
                                            }
                                        }
                                    }
                                }
                                com.ss.android.socialbase.downloader.az.m.j(this.oq);
                                this.h = System.nanoTime() - j2;
                                jVar = this.kt;
                                cwVar = this.cw;
                                str = this.r;
                                gVar = this.m;
                                z = this.vl;
                                z2 = this.jy;
                                jVar2 = this.qv;
                                j3 = this.az - this.av;
                                r44 = z6;
                            } catch (Throwable th13) {
                                com.ss.android.socialbase.downloader.az.m.j(this.oq);
                                throw th13;
                            }
                        } catch (com.ss.android.socialbase.downloader.up.j e12) {
                            e = e12;
                            j2 = jNanoTime2;
                            r43 = z6;
                        } catch (Throwable th14) {
                            th = th14;
                            j = jVl;
                            j2 = jNanoTime2;
                            r45 = z6;
                        }
                    } catch (com.ss.android.socialbase.downloader.up.j e13) {
                        e = e13;
                        j2 = jNanoTime2;
                        r43 = z6;
                    } catch (Throwable th15) {
                        th = th15;
                        j = jVl;
                        j2 = jNanoTime2;
                        r45 = z6;
                        com.ss.android.socialbase.downloader.m.j.r(xt, "handleResponse: e = ".concat(String.valueOf(th)));
                        if (!m()) {
                        }
                    }
                    com.ss.android.socialbase.downloader.tl.j.j(jVar, cwVar, str, gVar, z, z2, jVar2, j3, this.h, r44, this.f17858a, this.l, this.p, null);
                    if (this.cw.nt()) {
                        return;
                    }
                    long j10 = this.az - this.av;
                    if (j10 >= 0 && this.w >= 0 && this.w != j10) {
                        throw new com.ss.android.socialbase.downloader.up.j(1051, String.format("handle data length[%d] != content length[%d] downloadChunkContentLen[%d], range[%d, %d) , current offset[%d] , handle start from %d", Long.valueOf(j10), Long.valueOf(j7), Long.valueOf(this.w), Long.valueOf(j), Long.valueOf(this.i), Long.valueOf(this.az), Long.valueOf(this.av)));
                    }
                    return;
                }
                com.ss.android.socialbase.downloader.qv.j jVarJ2 = xtVarJ.j();
                if (z6) {
                }
                i2 = jVarJ2.cw;
                if (i2 == i) {
                }
                gVar3 = this.m;
                if (gVar3 != null) {
                }
                xtVar.xt();
                if (this.mi) {
                }
                com.ss.android.socialbase.downloader.az.m.j(this.oq);
                this.h = System.nanoTime() - j2;
                jVar = this.kt;
                cwVar = this.cw;
                str = this.r;
                gVar = this.m;
                z = this.vl;
                z2 = this.jy;
                jVar2 = this.qv;
                j3 = this.az - this.av;
                r44 = z6;
                com.ss.android.socialbase.downloader.tl.j.j(jVar, cwVar, str, gVar, z, z2, jVar2, j3, this.h, r44, this.f17858a, this.l, this.p, null);
                if (this.cw.nt()) {
                }
                com.ss.android.socialbase.downloader.tl.j.j(jVar3, cwVar2, str2, gVar2, z4, z3, this.qv, this.az - this.av, this.h, r4, this.f17858a, this.l, this.p, null);
            }
            if (this.mi) {
                synchronized (this.ws) {
                    if (!this.jy) {
                        j(this.tl);
                        if (this.oq != null) {
                            tl();
                        }
                    }
                }
            } else {
                j(this.tl);
                if (this.oq != null) {
                    tl();
                }
            }
            Closeable[] closeableArr = new Closeable[i3];
            closeableArr[0] = this.oq;
            com.ss.android.socialbase.downloader.az.m.j(closeableArr);
            this.h = System.nanoTime() - jNanoTime2;
            jVar3 = this.kt;
            cwVar2 = this.cw;
            str2 = this.r;
            gVar2 = this.m;
            z4 = this.vl;
            boolean z7 = this.jy;
            r4 = z5 ? 1 : 0;
            z3 = z7;
            com.ss.android.socialbase.downloader.tl.j.j(jVar3, cwVar2, str2, gVar2, z4, z3, this.qv, this.az - this.av, this.h, r4, this.f17858a, this.l, this.p, null);
        } catch (Throwable th16) {
            Closeable[] closeableArr2 = new Closeable[i3];
            closeableArr2[0] = this.oq;
            com.ss.android.socialbase.downloader.az.m.j(closeableArr2);
            throw th16;
        }
        com.ss.android.socialbase.downloader.g.g gVar7 = this.m;
        if (gVar7 != null) {
            gVar7.r();
        }
        if (xtVarJ != null) {
            xtVarJ.xt();
        }
        xtVarJ = null;
        r43 = r46;
        com.ss.android.socialbase.downloader.m.j.r(xt, "handleResponse: BaseException e = ".concat(String.valueOf(e)));
        if (this.kt.j("ignore_base_ex_on_stop_status") || !m()) {
            if (com.ss.android.socialbase.downloader.m.j.j()) {
                com.bytedance.sdk.component.utils.vl.j(e);
            }
            this.qv = e;
            throw e;
        }
        com.ss.android.socialbase.downloader.g.g gVar8 = this.m;
        if (gVar8 != null) {
            gVar8.r();
        }
        if (xtVarJ != null) {
            xtVarJ.xt();
        }
        try {
            if (this.mi) {
                synchronized (this.ws) {
                    if (!this.jy) {
                        j(this.tl);
                        if (this.oq != null) {
                            tl();
                        }
                    }
                }
            } else {
                j(this.tl);
                if (this.oq != null) {
                    tl();
                }
            }
            com.ss.android.socialbase.downloader.az.m.j(this.oq);
            r42 = r43;
            this.h = System.nanoTime() - j2;
            jVar3 = this.kt;
            cwVar2 = this.cw;
            str2 = this.r;
            gVar2 = this.m;
            z4 = this.vl;
            z3 = this.jy;
            r4 = r42;
            com.ss.android.socialbase.downloader.tl.j.j(jVar3, cwVar2, str2, gVar2, z4, z3, this.qv, this.az - this.av, this.h, r4, this.f17858a, this.l, this.p, null);
        } catch (Throwable th17) {
            com.ss.android.socialbase.downloader.az.m.j(this.oq);
            throw th17;
        }
    }

    public long up() {
        return this.la;
    }

    public void xt() {
        if (this.vl) {
            return;
        }
        this.vl = true;
        ae();
    }

    public long j() {
        return this.az;
    }

    public void j(long j, long j2, long j3) {
        this.az = j;
        this.av = j;
        this.i = j2;
        this.w = j3;
    }

    public void j(long j, long j2) {
        this.i = j;
        this.w = j2;
    }

    private com.ss.android.socialbase.downloader.oq.xt j(InputStream inputStream) {
        int iWq = cw.wq();
        if (this.kt.j("rw_concurrent", 0) == 1 && this.cw.kj() == 1 && this.cw.ka() > 20971520) {
            try {
                com.ss.android.socialbase.downloader.oq.j jVar = new com.ss.android.socialbase.downloader.oq.j(inputStream, iWq, this.kt.j("rw_concurrent_max_buffer_count", 4));
                this.s = true;
                return jVar;
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.vl.j(th);
            }
        }
        com.ss.android.socialbase.downloader.oq.cw cwVar = new com.ss.android.socialbase.downloader.oq.cw(inputStream, iWq);
        this.s = false;
        return cwVar;
    }

    private void j(boolean z) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        long j = jUptimeMillis - this.gq;
        if (this.f) {
            if (j <= (this.tj.xt() ? this.v : this.x)) {
                return;
            }
        } else {
            long j2 = this.az - this.la;
            if (!z && !xt(j2, j)) {
                return;
            }
        }
        tl();
        this.gq = jUptimeMillis;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void j(vl vlVar) {
        az azVarJ;
        com.ss.android.socialbase.downloader.ae.xt xtVarUp;
        com.ss.android.socialbase.downloader.ae.xt xtVar;
        boolean z;
        if (vlVar == null) {
            return;
        }
        boolean z2 = vlVar instanceof com.ss.android.socialbase.downloader.cw.up;
        if (z2) {
            azVarJ = com.ss.android.socialbase.downloader.impls.vl.j(com.ss.android.socialbase.downloader.az.m.xt());
            if (azVarJ == null) {
                return;
            }
        } else {
            azVarJ = null;
        }
        az azVar = azVarJ;
        if (this.up.r()) {
            xtVarUp = this.up.up();
        } else {
            xtVarUp = this.up;
        }
        com.ss.android.socialbase.downloader.ae.xt xtVar2 = xtVarUp;
        if (xtVar2 != null) {
            xtVar2.xt(this.az);
            if (z2 && azVar != null) {
                azVar.j(xtVar2.qv(), xtVar2.mi(), xtVar2.xt(), this.az);
                xtVar = xtVar2;
            } else {
                xtVar = xtVar2;
                vlVar.j(xtVar2.qv(), xtVar2.mi(), xtVar2.xt(), this.az);
            }
            if (xtVar.tl()) {
                if (xtVar.g()) {
                    long jOq = xtVar.oq();
                    if (jOq > this.az) {
                        if (z2 && azVar != null) {
                            azVar.j(xtVar.qv(), xtVar.xt(), jOq);
                        } else {
                            vlVar.j(xtVar.qv(), xtVar.xt(), jOq);
                        }
                        z = true;
                    } else {
                        z = false;
                    }
                }
                if (z) {
                    return;
                }
                if (z2 && azVar != null) {
                    azVar.j(xtVar.qv(), xtVar.xt(), this.az);
                    return;
                } else {
                    vlVar.j(xtVar.qv(), xtVar.xt(), this.az);
                    return;
                }
            }
            return;
        }
        if (this.up.r()) {
            if (z2 && azVar != null) {
                azVar.j(this.up.qv(), this.up.mi(), this.az);
            } else {
                vlVar.j(this.up.qv(), this.up.mi(), this.az);
            }
        }
    }
}
