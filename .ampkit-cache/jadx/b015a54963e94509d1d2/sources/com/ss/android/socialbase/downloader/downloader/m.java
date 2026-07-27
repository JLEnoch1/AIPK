package com.ss.android.socialbase.downloader.downloader;

import android.content.Context;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import androidx.core.view.PointerIconCompat;
import com.cntrust.securecore.bean.Algorithm;
import com.ss.android.socialbase.downloader.r.a;
import com.ss.android.socialbase.downloader.r.c;
import com.ss.android.socialbase.downloader.r.l;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes5.dex */
public class m {
    private static final String j = "m";
    private SparseArray<a> ae;
    private com.ss.android.socialbase.downloader.r.az av;
    private long az;
    private com.ss.android.socialbase.downloader.ae.cw cw;
    private SparseArray<a> g;
    private l i;
    private com.ss.android.socialbase.downloader.ae.r m;
    private final vl r;
    private SparseArray<a> tl;
    private final Handler up;
    private int ws;
    private final boolean xt;
    private boolean oq = false;
    private volatile long qv = 0;
    private final AtomicLong vl = new AtomicLong();
    private boolean jy = false;

    public m(com.ss.android.socialbase.downloader.ae.r rVar, Handler handler) {
        this.m = rVar;
        oq();
        this.up = handler;
        this.r = cw.x();
        com.ss.android.socialbase.downloader.ae.cw cwVarJ = rVar.j();
        if (cwVarJ != null) {
            this.xt = com.ss.android.socialbase.downloader.jy.j.j(cwVarJ.ae()).j("fix_start_with_file_exist_update_error");
        } else {
            this.xt = false;
        }
    }

    private void jy() throws com.ss.android.socialbase.downloader.up.j {
        List<com.ss.android.socialbase.downloader.r.ws> listTj = this.m.tj();
        if (listTj.isEmpty()) {
            return;
        }
        com.ss.android.socialbase.downloader.ae.cw cwVar = this.cw;
        j(11, (com.ss.android.socialbase.downloader.up.j) null);
        this.r.j(cwVar);
        for (com.ss.android.socialbase.downloader.r.ws wsVar : listTj) {
            try {
                if (wsVar.xt(cwVar)) {
                    wsVar.j(cwVar);
                    this.r.j(cwVar);
                }
            } catch (com.ss.android.socialbase.downloader.up.j e) {
                throw e;
            } catch (Throwable th) {
                throw new com.ss.android.socialbase.downloader.up.j(1071, th);
            }
        }
    }

    private void oq() {
        com.ss.android.socialbase.downloader.ae.r rVar = this.m;
        if (rVar != null) {
            this.cw = rVar.j();
            this.ae = this.m.j(com.ss.android.socialbase.downloader.xt.tl.MAIN);
            this.g = this.m.j(com.ss.android.socialbase.downloader.xt.tl.NOTIFICATION);
            this.tl = this.m.j(com.ss.android.socialbase.downloader.xt.tl.SUB);
            this.av = this.m.r();
            this.i = this.m.up();
        }
    }

    private void qv() {
        ExecutorService executorServiceQv = cw.qv();
        if (executorServiceQv != null) {
            executorServiceQv.execute(new Runnable() { // from class: com.ss.android.socialbase.downloader.downloader.m.1
                @Override // java.lang.Runnable
                public void run() {
                    m.this.r.g(m.this.cw.ae());
                    m.this.j(1, (com.ss.android.socialbase.downloader.up.j) null);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void vl() {
        try {
            com.ss.android.socialbase.downloader.m.j.xt(j, "saveFileAsTargetName onSuccess");
            try {
                jy();
                this.cw.oq(false);
                this.cw.tl(false);
                j(-3, (com.ss.android.socialbase.downloader.up.j) null);
                this.r.cw(this.cw.ae(), this.cw.ka());
                this.r.r(this.cw.ae());
                this.r.jy(this.cw.ae());
            } catch (com.ss.android.socialbase.downloader.up.j e) {
                j(e);
            }
        } catch (Throwable th) {
            j(new com.ss.android.socialbase.downloader.up.j(PointerIconCompat.TYPE_TEXT, com.ss.android.socialbase.downloader.az.m.xt(th, "onCompleted")));
        }
    }

    public void ae() throws com.ss.android.socialbase.downloader.up.j {
        if (!this.xt) {
            jy();
            com.ss.android.socialbase.downloader.m.j.xt(j, "onCompleteForFileExist");
            this.cw.tl(true);
            j(-3, (com.ss.android.socialbase.downloader.up.j) null);
            this.r.cw(this.cw.ae(), this.cw.ka());
            this.r.r(this.cw.ae());
            this.r.jy(this.cw.ae());
            return;
        }
        jy();
        com.ss.android.socialbase.downloader.m.j.xt(j, "onCompleteForFileExist");
        this.cw.tl(true);
        j(-3, (com.ss.android.socialbase.downloader.up.j) null);
        this.r.cw(this.cw.ae(), this.cw.ka());
        this.r.r(this.cw.ae());
        this.r.j(this.cw);
        this.r.jy(this.cw.ae());
    }

    public void m() {
        this.cw.g(false);
        if (!this.cw.nt() && this.cw.uq() != this.cw.ka()) {
            com.ss.android.socialbase.downloader.m.j.xt(j, this.cw.r());
            j(new com.ss.android.socialbase.downloader.up.ae(1027, "current bytes is not equals to total bytes, bytes changed with process : " + this.cw.ik()));
            return;
        }
        if (this.cw.uq() <= 0) {
            com.ss.android.socialbase.downloader.m.j.xt(j, this.cw.r());
            j(new com.ss.android.socialbase.downloader.up.ae(Algorithm.SGD_SM4_CBC_ID, "curBytes is 0, bytes changed with process : " + this.cw.ik()));
            return;
        }
        if (!this.cw.nt() && this.cw.ka() <= 0) {
            com.ss.android.socialbase.downloader.m.j.xt(j, this.cw.r());
            j(new com.ss.android.socialbase.downloader.up.ae(1044, "TotalBytes is 0, bytes changed with process : " + this.cw.ik()));
            return;
        }
        com.ss.android.socialbase.downloader.m.j.xt(j, this.cw.tl() + " onCompleted start save file as target name");
        l lVarUp = this.i;
        com.ss.android.socialbase.downloader.ae.r rVar = this.m;
        if (rVar != null) {
            lVarUp = rVar.up();
        }
        com.ss.android.socialbase.downloader.az.m.j(this.cw, lVarUp, new c() { // from class: com.ss.android.socialbase.downloader.downloader.m.2
            @Override // com.ss.android.socialbase.downloader.r.c
            public void j() {
                m.this.vl();
            }

            @Override // com.ss.android.socialbase.downloader.r.c
            public void j(com.ss.android.socialbase.downloader.up.j jVar) {
                String str = m.j;
                StringBuilder sb = new StringBuilder("saveFileAsTargetName onFailed : ");
                sb.append(jVar != null ? jVar.xt() : "");
                com.ss.android.socialbase.downloader.m.j.xt(str, sb.toString());
                m.this.j(jVar);
            }
        });
    }

    public void r() {
        this.cw.r(-2);
        try {
            this.r.r(this.cw.ae(), this.cw.uq());
        } catch (SQLiteException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
        j(-2, (com.ss.android.socialbase.downloader.up.j) null);
    }

    public void tl() {
        this.cw.r(8);
        this.cw.j(com.ss.android.socialbase.downloader.xt.j.ASYNC_HANDLE_WAITING);
        com.ss.android.socialbase.downloader.impls.j jVarP = cw.p();
        if (jVarP != null) {
            jVarP.j(this.cw.ae(), this.m.vl(), 8);
        }
    }

    public void up() {
        this.cw.r(-7);
        try {
            this.r.oq(this.cw.ae());
        } catch (SQLiteException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
        j(-7, (com.ss.android.socialbase.downloader.up.j) null);
    }

    public void cw() {
        j(-4, (com.ss.android.socialbase.downloader.up.j) null);
    }

    public void xt() {
        if (this.cw.ig()) {
            this.cw.yb();
            return;
        }
        this.r.ae(this.cw.ae());
        if (this.cw.fz()) {
            j(6, (com.ss.android.socialbase.downloader.up.j) null);
        }
        j(2, (com.ss.android.socialbase.downloader.up.j) null);
    }

    private com.ss.android.socialbase.downloader.up.j cw(com.ss.android.socialbase.downloader.up.j jVar) {
        Context contextNd;
        if (com.ss.android.socialbase.downloader.jy.j.j(this.cw.ae()).j("download_failed_check_net", 1) != 1 || !com.ss.android.socialbase.downloader.az.m.g(jVar) || (contextNd = cw.nd()) == null || com.ss.android.socialbase.downloader.az.m.cw(contextNd)) {
            return jVar;
        }
        return new com.ss.android.socialbase.downloader.up.j(this.cw.x() ? PointerIconCompat.TYPE_ALL_SCROLL : 1049, jVar.xt());
    }

    public void j() {
        if (this.cw.ig()) {
            return;
        }
        this.cw.r(1);
        qv();
    }

    public void j(long j2, String str, String str2) {
        this.cw.ae(j2);
        this.cw.up(str);
        if (!TextUtils.isEmpty(str2) && TextUtils.isEmpty(this.cw.tl())) {
            this.cw.m(str2);
        }
        try {
            this.r.j(this.cw.ae(), j2, str, str2);
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
        j(3, (com.ss.android.socialbase.downloader.up.j) null);
        this.az = this.cw.tl(j2);
        this.ws = this.cw.by();
        this.oq = true;
        com.ss.android.socialbase.downloader.impls.w.j().up();
    }

    private void xt(com.ss.android.socialbase.downloader.up.j jVar) {
        Log.getStackTraceString(new Throwable());
        if (jVar != null && jVar.getCause() != null && (jVar.getCause() instanceof SQLiteFullException)) {
            try {
                this.r.m(this.cw.ae());
            } catch (SQLiteException e) {
                com.bytedance.sdk.component.utils.vl.j(e);
            }
        } else {
            try {
                try {
                    this.r.xt(this.cw.ae(), this.cw.uq());
                } catch (SQLiteException e2) {
                    com.bytedance.sdk.component.utils.vl.j(e2);
                }
            } catch (SQLiteException unused) {
                this.r.m(this.cw.ae());
            }
        }
        com.ss.android.socialbase.downloader.up.j jVarCw = cw(jVar);
        this.cw.j(jVarCw);
        j(jVarCw instanceof com.ss.android.socialbase.downloader.up.m ? -2 : -1, jVarCw);
        if (com.ss.android.socialbase.downloader.jy.j.j(this.cw.ae()).j("retry_schedule", 0) > 0) {
            com.ss.android.socialbase.downloader.impls.w.j().j(this.cw);
        }
    }

    public boolean j(long j2) {
        this.vl.addAndGet(j2);
        this.cw.m(j2);
        long jUptimeMillis = SystemClock.uptimeMillis();
        return j(jUptimeMillis, xt(jUptimeMillis));
    }

    private boolean xt(long j2) {
        boolean z = true;
        if (!this.jy) {
            this.jy = true;
            return true;
        }
        long j3 = j2 - this.qv;
        if (this.vl.get() < this.az && j3 < this.ws) {
            z = false;
        }
        if (z) {
            this.qv = j2;
            this.vl.set(0L);
        }
        return z;
    }

    public void j(com.ss.android.socialbase.downloader.up.j jVar, boolean z) {
        this.cw.g(false);
        this.vl.set(0L);
        xt(jVar, z);
    }

    public void j(com.ss.android.socialbase.downloader.ae.xt xtVar, com.ss.android.socialbase.downloader.up.j jVar, boolean z) {
        this.cw.g(false);
        this.vl.set(0L);
        this.r.tl(this.cw.ae());
        j(z ? 10 : 9, jVar, true);
    }

    private void xt(com.ss.android.socialbase.downloader.up.j jVar, boolean z) {
        this.r.tl(this.cw.ae());
        j(z ? 7 : 5, jVar);
    }

    public void j(com.ss.android.socialbase.downloader.up.j jVar) {
        this.cw.g(false);
        xt(jVar);
    }

    public void j(String str) throws com.ss.android.socialbase.downloader.up.j {
        com.ss.android.socialbase.downloader.m.j.xt(j, "onCompleteForFileExist existTargetFileName is " + str + " but curName is " + this.cw.tl());
        if (this.xt) {
            com.ss.android.socialbase.downloader.az.m.j(this.cw, str);
            jy();
            this.cw.tl(true);
            j(-3, (com.ss.android.socialbase.downloader.up.j) null);
            this.r.j(this.cw);
            return;
        }
        this.r.j(this.cw);
        com.ss.android.socialbase.downloader.az.m.j(this.cw, str);
        this.cw.tl(true);
        jy();
        j(-3, (com.ss.android.socialbase.downloader.up.j) null);
    }

    private boolean j(long j2, boolean z) {
        boolean z2 = false;
        if (this.cw.uq() == this.cw.ka()) {
            try {
                this.r.j(this.cw.ae(), this.cw.uq());
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.vl.j(e);
            }
            return false;
        }
        if (this.oq) {
            this.oq = false;
            this.cw.r(4);
        }
        if (this.cw.sf() && z) {
            z2 = true;
        }
        j(4, (com.ss.android.socialbase.downloader.up.j) null, z2);
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(int i, com.ss.android.socialbase.downloader.up.j jVar) {
        j(i, jVar, true);
    }

    private void j(int i, com.ss.android.socialbase.downloader.up.j jVar, boolean z) {
        SparseArray<a> sparseArray;
        SparseArray<a> sparseArray2;
        int i2 = this.cw.i();
        if (i2 == -3 && i == 4) {
            return;
        }
        oq();
        if (i != 4 && com.ss.android.socialbase.downloader.xt.m.up(i)) {
            this.cw.ae(false);
            if (com.ss.android.socialbase.downloader.xt.m.r(i)) {
                this.cw.pz();
            }
        }
        if (!this.cw.uc()) {
            com.ss.android.socialbase.downloader.tl.j.j(this.m, jVar, i);
        }
        if (i == 6) {
            this.cw.r(2);
        } else if (i == -6) {
            this.cw.r(-3);
        } else {
            this.cw.r(i);
        }
        if (i2 == -3 || i2 == -1) {
            if (this.cw.rs() == com.ss.android.socialbase.downloader.xt.g.DELAY_RETRY_DOWNLOADING) {
                this.cw.j(com.ss.android.socialbase.downloader.xt.g.DELAY_RETRY_DOWNLOADED);
            }
            if (this.cw.jl() == com.ss.android.socialbase.downloader.xt.j.ASYNC_HANDLE_DOWNLOADING) {
                this.cw.j(com.ss.android.socialbase.downloader.xt.j.ASYNC_HANDLE_DOWNLOADED);
            }
            if (this.cw.ik() == com.ss.android.socialbase.downloader.xt.xt.BYTE_INVALID_RETRY_STATUS_DOWNLOADING) {
                this.cw.j(com.ss.android.socialbase.downloader.xt.xt.BYTE_INVALID_RETRY_STATUS_DOWNLOADED);
            }
        }
        com.ss.android.socialbase.downloader.az.cw.j(i, this.tl, true, this.cw, jVar);
        if (i == -4) {
            return;
        }
        if (z && this.up != null && (((sparseArray = this.ae) != null && sparseArray.size() > 0) || ((sparseArray2 = this.g) != null && sparseArray2.size() > 0 && (this.cw.oy() || this.cw.qe())))) {
            this.up.obtainMessage(i, this.cw.ae(), this.m.vl(), jVar).sendToTarget();
            return;
        }
        com.ss.android.socialbase.downloader.impls.j jVarP = cw.p();
        if (jVarP != null) {
            jVarP.j(this.cw.ae(), this.m.vl(), i);
        }
    }
}
