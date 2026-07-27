package com.ss.android.socialbase.downloader.downloader;

import android.os.SystemClock;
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
        To view partially-correct add '--show-bad-code' argument
    */
    public void r() throws com.ss.android.socialbase.downloader.up.j {
        /*
            Method dump skipped, instruction units count: 1388
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.downloader.downloader.up.r():void");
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
        To view partially-correct add '--show-bad-code' argument
    */
    private void j(com.ss.android.socialbase.downloader.downloader.vl r17) {
        /*
            Method dump skipped, instruction units count: 228
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.downloader.downloader.up.j(com.ss.android.socialbase.downloader.downloader.vl):void");
    }
}
