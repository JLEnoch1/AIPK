package com.ss.android.socialbase.downloader.ws;

import com.ss.android.socialbase.downloader.downloader.vl;
import com.ss.android.socialbase.downloader.g.g;

/* JADX INFO: loaded from: classes5.dex */
public class xt implements Runnable {
    private static final String j = "xt";
    private final m ae;
    private com.ss.android.socialbase.downloader.ae.xt cw;
    private vl g;
    private com.ss.android.socialbase.downloader.ae.cw m;
    private volatile boolean oq;
    private volatile boolean qv;
    private com.ss.android.socialbase.downloader.downloader.up r;
    private g tl;
    private final com.ss.android.socialbase.downloader.ae.r up;
    private boolean vl;
    private com.ss.android.socialbase.downloader.ae.xt xt;

    public xt(com.ss.android.socialbase.downloader.ae.xt xtVar, com.ss.android.socialbase.downloader.ae.r rVar, m mVar) {
        this.vl = false;
        this.cw = xtVar;
        this.up = rVar;
        if (rVar != null) {
            this.m = rVar.j();
        }
        this.ae = mVar;
        this.g = com.ss.android.socialbase.downloader.downloader.cw.x();
        this.cw.j(this);
    }

    private String cw() {
        return this.m.ol();
    }

    private void r() {
        g gVar = this.tl;
        if (gVar != null) {
            gVar.r();
            this.tl = null;
        }
    }

    private boolean up() {
        return this.oq || this.qv;
    }

    public void j(long j2, long j3) {
        com.ss.android.socialbase.downloader.downloader.up upVar = this.r;
        if (upVar == null) {
            return;
        }
        upVar.j(j2, j3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0017, code lost:
    
        r3.xt.j(false);
     */
    @Override // java.lang.Runnable
    @android.annotation.SuppressLint({"DefaultLocale"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void run() {
        /*
            r3 = this;
            r0 = 10
            android.os.Process.setThreadPriority(r0)
            com.ss.android.socialbase.downloader.ae.xt r0 = r3.cw
            r3.xt = r0
        L9:
            r0 = 0
            com.ss.android.socialbase.downloader.ae.xt r1 = r3.xt     // Catch: java.lang.Throwable -> L5b
            r1.j(r3)     // Catch: java.lang.Throwable -> L5b
            com.ss.android.socialbase.downloader.ae.xt r1 = r3.xt     // Catch: java.lang.Throwable -> L5b
            boolean r1 = r3.j(r1)     // Catch: java.lang.Throwable -> L5b
            if (r1 != 0) goto L1d
            com.ss.android.socialbase.downloader.ae.xt r1 = r3.xt     // Catch: java.lang.Throwable -> L5b
            r1.j(r0)     // Catch: java.lang.Throwable -> L5b
            goto L4b
        L1d:
            com.ss.android.socialbase.downloader.ae.xt r1 = r3.xt     // Catch: java.lang.Throwable -> L5b
            r1.j(r0)     // Catch: java.lang.Throwable -> L5b
            boolean r1 = r3.up()     // Catch: java.lang.Throwable -> L5b
            if (r1 != 0) goto L4b
            com.ss.android.socialbase.downloader.ws.m r1 = r3.ae     // Catch: java.lang.Throwable -> L5b
            com.ss.android.socialbase.downloader.ae.xt r2 = r3.xt     // Catch: java.lang.Throwable -> L5b
            int r2 = r2.mi()     // Catch: java.lang.Throwable -> L5b
            com.ss.android.socialbase.downloader.ae.xt r1 = r1.j(r2)     // Catch: java.lang.Throwable -> L5b
            r3.xt = r1     // Catch: java.lang.Throwable -> L5b
            boolean r1 = r3.up()     // Catch: java.lang.Throwable -> L5b
            if (r1 != 0) goto L4b
            com.ss.android.socialbase.downloader.ae.xt r1 = r3.xt     // Catch: java.lang.Throwable -> L5b
            if (r1 == 0) goto L4b
            r1 = 50
            java.lang.Thread.sleep(r1)     // Catch: java.lang.Throwable -> L46
            goto L9
        L46:
            r1 = move-exception
            com.bytedance.sdk.component.utils.vl.j(r1)     // Catch: java.lang.Throwable -> L5b
            goto L9
        L4b:
            com.ss.android.socialbase.downloader.ae.xt r1 = r3.xt
            if (r1 == 0) goto L52
            r1.j(r0)
        L52:
            r3.r()
            com.ss.android.socialbase.downloader.ws.m r0 = r3.ae
            r0.j(r3)
            return
        L5b:
            r1 = move-exception
            com.ss.android.socialbase.downloader.ae.xt r2 = r3.xt
            if (r2 == 0) goto L63
            r2.j(r0)
        L63:
            r3.r()
            com.ss.android.socialbase.downloader.ws.m r0 = r3.ae
            r0.j(r3)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.downloader.ws.xt.run():void");
    }

    public void xt() {
        this.qv = true;
        com.ss.android.socialbase.downloader.downloader.up upVar = this.r;
        if (upVar != null) {
            upVar.cw();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:220:0x00fa A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00fe A[Catch: all -> 0x01b1, j -> 0x01cd, TRY_ENTER, TryCatch #4 {j -> 0x01cd, blocks: (B:22:0x004e, B:26:0x0058, B:30:0x0063, B:62:0x00f4, B:66:0x00fe, B:68:0x0102, B:79:0x0130, B:51:0x00da), top: B:200:0x004e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean j(com.ss.android.socialbase.downloader.ae.xt r31) {
        /*
            Method dump skipped, instruction units count: 675
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.downloader.ws.xt.j(com.ss.android.socialbase.downloader.ae.xt):boolean");
    }

    public xt(com.ss.android.socialbase.downloader.ae.xt xtVar, com.ss.android.socialbase.downloader.ae.r rVar, g gVar, m mVar) {
        this(xtVar, rVar, mVar);
        this.tl = gVar;
    }

    private void j(com.ss.android.socialbase.downloader.ae.xt xtVar, long j2) {
        com.ss.android.socialbase.downloader.ae.xt xtVarUp = xtVar.r() ? xtVar.up() : xtVar;
        if (xtVarUp != null) {
            if (xtVarUp.tl()) {
                this.g.j(xtVarUp.qv(), xtVarUp.xt(), j2);
            }
            xtVarUp.xt(j2);
            this.g.j(xtVarUp.qv(), xtVarUp.mi(), xtVarUp.xt(), j2);
            return;
        }
        if (xtVar.r()) {
            this.g.j(xtVar.qv(), xtVar.mi(), j2);
        }
    }

    public void j() {
        this.oq = true;
        com.ss.android.socialbase.downloader.downloader.up upVar = this.r;
        if (upVar != null) {
            upVar.xt();
        }
    }
}
