package com.ss.android.socialbase.downloader.ws;

import android.os.Handler;
import android.os.Process;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.view.PointerIconCompat;
import com.bykv.vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.cntrust.securecore.bean.Algorithm;
import com.ss.android.socialbase.downloader.ae.xt;
import com.ss.android.socialbase.downloader.downloader.g;
import com.ss.android.socialbase.downloader.downloader.kt;
import com.ss.android.socialbase.downloader.downloader.oq;
import com.ss.android.socialbase.downloader.downloader.vl;
import com.ss.android.socialbase.downloader.impls.i;
import com.ss.android.socialbase.downloader.impls.w;
import com.ss.android.socialbase.downloader.qv.qv;
import com.ss.android.socialbase.downloader.qv.ws;
import com.ss.android.socialbase.downloader.r.ch;
import com.ss.android.socialbase.downloader.r.l;
import com.ss.android.socialbase.downloader.r.mi;
import com.ss.android.socialbase.downloader.r.s;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import javax.net.ssl.SSLHandshakeException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class cw implements m, Runnable {
    private static final String j = "cw";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private mi f17862a;
    private volatile com.ss.android.socialbase.downloader.downloader.up ae;
    private com.ss.android.socialbase.downloader.ae.cw av;
    private final vl az;
    private com.ss.android.socialbase.downloader.g.ae ch;
    private final com.ss.android.socialbase.downloader.ae.r cw;
    private final com.ss.android.socialbase.downloader.downloader.m f;
    private boolean g;
    private oq i;
    private final AtomicBoolean jy;
    private final g kt;
    private String la;
    private g mi;
    private boolean oq;
    private boolean qv;
    private long rn;
    private ch s;
    private kt tj;
    private boolean tl;
    private final com.ss.android.socialbase.downloader.jy.j uf;
    private AtomicInteger up;
    private volatile com.ss.android.socialbase.downloader.up.j v;
    private boolean vl;
    private final oq w;
    private long wq;
    private com.ss.android.socialbase.downloader.g.g x;
    private Future xt;
    private volatile boolean r = false;
    private final ArrayList<xt> m = new ArrayList<>();
    private volatile com.ss.android.socialbase.downloader.xt.oq ws = com.ss.android.socialbase.downloader.xt.oq.RUN_STATUS_NONE;
    private volatile int l = 5;
    private boolean p = false;
    private boolean h = false;
    private boolean gq = false;
    private int ed = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile qv f17863c = null;

    public cw(com.ss.android.socialbase.downloader.ae.r rVar, Handler handler) {
        this.cw = rVar;
        if (rVar != null) {
            this.av = rVar.j();
            this.i = rVar.m();
            this.mi = rVar.kt();
            this.s = rVar.tl();
            this.f17862a = rVar.g();
            this.tj = j(rVar);
            this.uf = com.ss.android.socialbase.downloader.jy.j.j(this.av.ae());
        } else {
            this.uf = com.ss.android.socialbase.downloader.jy.j.cw();
        }
        tl();
        this.az = com.ss.android.socialbase.downloader.downloader.cw.x();
        this.w = com.ss.android.socialbase.downloader.downloader.cw.uf();
        this.kt = com.ss.android.socialbase.downloader.downloader.cw.c();
        this.f = new com.ss.android.socialbase.downloader.downloader.m(rVar, handler);
        this.jy = new AtomicBoolean(true);
    }

    private long a() {
        return this.tj.j(this.av.nd(), this.av.n());
    }

    private void av() {
        boolean zV;
        boolean z;
        com.ss.android.socialbase.downloader.m.j.xt(j, "endDownloadRunnable::runStatus=" + this.ws);
        boolean z2 = (this.ws == com.ss.android.socialbase.downloader.xt.oq.RUN_STATUS_PAUSE || this.ws == com.ss.android.socialbase.downloader.xt.oq.RUN_STATUS_CANCELED) ? false : true;
        try {
            zV = v();
            z = false;
        } catch (Exception e) {
            if (e instanceof com.ss.android.socialbase.downloader.up.j) {
                this.f.j((com.ss.android.socialbase.downloader.up.j) e);
            } else {
                this.f.j(new com.ss.android.socialbase.downloader.up.j(1046, e));
            }
            zV = true;
            z = true;
        }
        if (!zV && !z) {
            this.p = true;
            com.ss.android.socialbase.downloader.m.j.xt(j, "jump to restart");
            return;
        }
        this.jy.set(false);
        if (z2) {
            try {
                com.ss.android.socialbase.downloader.impls.j jVarP = com.ss.android.socialbase.downloader.downloader.cw.p();
                if (jVarP != null) {
                    jVarP.j(this);
                }
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.vl.j(th);
                l lVarUp = this.cw.up();
                com.ss.android.socialbase.downloader.ae.cw cwVar = this.av;
                com.ss.android.socialbase.downloader.up.j jVar = new com.ss.android.socialbase.downloader.up.j(PointerIconCompat.TYPE_HORIZONTAL_DOUBLE_ARROW, com.ss.android.socialbase.downloader.az.m.xt(th, "removeDownloadRunnable"));
                com.ss.android.socialbase.downloader.ae.cw cwVar2 = this.av;
                com.ss.android.socialbase.downloader.tl.j.j(lVarUp, cwVar, jVar, cwVar2 != null ? cwVar2.i() : 0);
            }
        }
    }

    private void az() {
        if (com.ss.android.socialbase.downloader.jy.j.j(this.av.ae()).j("reset_retain_retry_times", 0) != 1 || this.ed >= 3) {
            return;
        }
        this.up.set(this.av.hh() ? this.av.gx() : this.av.c());
        this.ed++;
    }

    private boolean c() {
        return false;
    }

    private boolean ch() {
        if (this.av.zk()) {
            com.ss.android.socialbase.downloader.ae.cw cwVar = this.av;
            cwVar.ae(cwVar.uq());
        }
        com.ss.android.socialbase.downloader.m.j.cw(j, "checkCompletedByteValid: downloadInfo.getCurBytes() = " + this.av.uq() + ",  downloadInfo.getTotalBytes() = " + this.av.ka());
        if (this.av.uq() > 0) {
            if (this.av.nt()) {
                return true;
            }
            if (this.av.ka() > 0 && this.av.uq() == this.av.ka()) {
                return true;
            }
        }
        this.av.j(com.ss.android.socialbase.downloader.xt.xt.BYTE_INVALID_RETRY_STATUS_RESTART);
        this.av.so();
        this.az.j(this.av);
        this.az.r(this.av.ae());
        this.az.jy(this.av.ae());
        com.ss.android.socialbase.downloader.az.m.j(this.av);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ed() {
        com.ss.android.socialbase.downloader.impls.j jVarP;
        if (f() || (jVarP = com.ss.android.socialbase.downloader.downloader.cw.p()) == null) {
            return;
        }
        jVarP.vl(this.av.ae());
    }

    private boolean f() {
        if (!tj() && this.av.i() != -2) {
            return false;
        }
        if (tj()) {
            return true;
        }
        if (this.av.i() == -2) {
            this.ws = com.ss.android.socialbase.downloader.xt.oq.RUN_STATUS_PAUSE;
            return true;
        }
        if (this.av.i() != -4) {
            return true;
        }
        this.ws = com.ss.android.socialbase.downloader.xt.oq.RUN_STATUS_CANCELED;
        return true;
    }

    private boolean g() {
        int i = this.av.i();
        if (i == 1 || this.av.ig()) {
            return true;
        }
        if (i == -2 || i == -4) {
            return false;
        }
        xt(new com.ss.android.socialbase.downloader.up.j(1000, "The download Task can't start, because its status is not prepare:" + i));
        return false;
    }

    private void gq() throws com.ss.android.socialbase.downloader.up.j {
        if (TextUtils.isEmpty(this.av.qv())) {
            throw new com.ss.android.socialbase.downloader.up.j(Algorithm.SGD_SM4_CFB_ID, "download savePath can not be empty");
        }
        if (TextUtils.isEmpty(this.av.tl())) {
            throw new com.ss.android.socialbase.downloader.up.j(1029, "download name can not be empty");
        }
        File file = new File(this.av.qv());
        if (file.exists()) {
            if (file.isDirectory()) {
                return;
            }
            if (!com.ss.android.socialbase.downloader.az.r.xt(this.av)) {
                throw new com.ss.android.socialbase.downloader.up.j(1031, "download savePath is not a directory:" + this.av.qv());
            }
            file.delete();
            if (file.mkdirs() || file.exists()) {
                return;
            }
            throw new com.ss.android.socialbase.downloader.up.j(1031, "download savePath is not directory:path=" + this.av.qv());
        }
        boolean zMkdirs = file.mkdirs();
        if (zMkdirs || file.exists()) {
            return;
        }
        int i = 0;
        if (com.ss.android.socialbase.downloader.jy.j.j(this.av.ae()).j("opt_mkdir_failed", 0) != 1) {
            throw new com.ss.android.socialbase.downloader.up.j(AVMDLDataLoader.KeyIsPreloadStragetyWhenPlay, "download savePath directory can not created:" + this.av.qv());
        }
        while (!zMkdirs) {
            int i2 = i + 1;
            if (i >= 3) {
                break;
            }
            try {
                Thread.sleep(10L);
                zMkdirs = file.mkdirs();
                i = i2;
            } catch (InterruptedException unused) {
            }
        }
        if (zMkdirs || file.exists()) {
            return;
        }
        if (com.ss.android.socialbase.downloader.az.m.r(this.av.qv()) < PlaybackStateCompat.ACTION_PREPARE) {
            throw new com.ss.android.socialbase.downloader.up.j(1006, "download savePath directory can not created:" + this.av.qv());
        }
        throw new com.ss.android.socialbase.downloader.up.j(AVMDLDataLoader.KeyIsPreloadStragetyWhenPlay, "download savePath directory can not created:" + this.av.qv());
    }

    private void h() throws com.ss.android.socialbase.downloader.up.j {
        long jR;
        int iJ;
        try {
            jR = com.ss.android.socialbase.downloader.az.m.r(this.av.vl());
        } catch (com.ss.android.socialbase.downloader.up.j unused) {
            jR = 0;
        }
        String str = j;
        com.ss.android.socialbase.downloader.m.j.cw(str, "checkSpaceOverflowInProgress: available = " + com.ss.android.socialbase.downloader.az.m.j(jR) + "MB");
        if (jR > 0) {
            long jKa = this.av.ka() - this.av.uq();
            if (jR < jKa && (iJ = com.ss.android.socialbase.downloader.jy.j.j(this.av.ae()).j("space_fill_min_keep_mb", 100)) > 0) {
                long j2 = jR - (((long) iJ) * 1048576);
                com.ss.android.socialbase.downloader.m.j.cw(str, "checkSpaceOverflowInProgress: minKeep  = " + iJ + "MB, canDownload = " + com.ss.android.socialbase.downloader.az.m.j(j2) + "MB");
                if (j2 > 0) {
                    this.rn = this.av.uq() + j2 + 1048576;
                    return;
                } else {
                    this.rn = 0L;
                    throw new com.ss.android.socialbase.downloader.up.up(jR, jKa);
                }
            }
        }
        this.rn = 0L;
    }

    private void i() {
        com.ss.android.socialbase.downloader.g.ae aeVar = this.ch;
        if (aeVar != null) {
            aeVar.cw();
            this.ch = null;
        }
    }

    private void jy() {
        com.ss.android.socialbase.downloader.m.j.xt(j, "finishWithFileExist");
        if (com.ss.android.socialbase.downloader.jy.j.cw().xt("fix_end_for_file_exist_error", true)) {
            if (this.la.equals(this.av.tl())) {
                this.ws = com.ss.android.socialbase.downloader.xt.oq.RUN_STATUS_END_RIGHT_NOW;
                return;
            } else {
                this.ws = com.ss.android.socialbase.downloader.xt.oq.RUN_STATUS_END_FOR_FILE_EXIST;
                return;
            }
        }
        if (this.la.equals(this.av.ws())) {
            this.ws = com.ss.android.socialbase.downloader.xt.oq.RUN_STATUS_END_RIGHT_NOW;
        } else {
            this.ws = com.ss.android.socialbase.downloader.xt.oq.RUN_STATUS_END_FOR_FILE_EXIST;
        }
    }

    private void kt() throws com.ss.android.socialbase.downloader.up.j {
        if (this.ae != null) {
            if (this.ws == com.ss.android.socialbase.downloader.xt.oq.RUN_STATUS_CANCELED) {
                this.av.r(-4);
                this.ae.cw();
            } else if (this.ws != com.ss.android.socialbase.downloader.xt.oq.RUN_STATUS_PAUSE) {
                this.ae.r();
            } else {
                this.av.r(-2);
                this.ae.xt();
            }
        }
    }

    private void l() throws com.ss.android.socialbase.downloader.up.j, com.ss.android.socialbase.downloader.up.oq {
        com.ss.android.socialbase.downloader.impls.j jVarP;
        int iAe = this.av.ae();
        int iJ = com.ss.android.socialbase.downloader.downloader.cw.j(this.av);
        if (this.av.m131if() && !this.av.ki() && !this.gq) {
            throw new com.ss.android.socialbase.downloader.up.j(PointerIconCompat.TYPE_VERTICAL_TEXT, "file has downloaded");
        }
        com.ss.android.socialbase.downloader.ae.cw cwVarXt = this.az.xt(iJ);
        if (cwVarXt == null || (jVarP = com.ss.android.socialbase.downloader.downloader.cw.p()) == null || cwVarXt.ae() == iAe || !cwVarXt.xt(this.av)) {
            return;
        }
        if (jVarP.j(cwVarXt.ae())) {
            this.az.m(iAe);
            throw new com.ss.android.socialbase.downloader.up.j(1025, "another same task is downloading");
        }
        List<com.ss.android.socialbase.downloader.ae.xt> listCw = this.az.cw(iJ);
        com.ss.android.socialbase.downloader.az.m.j(this.av);
        this.az.m(iJ);
        if (cwVarXt.xj()) {
            this.av.j(cwVarXt, false);
            this.az.j(this.av);
            if (listCw != null) {
                for (com.ss.android.socialbase.downloader.ae.xt xtVar : listCw) {
                    xtVar.xt(iAe);
                    this.az.j(xtVar);
                }
            }
            throw new com.ss.android.socialbase.downloader.up.oq("retry task because id generator changed");
        }
    }

    private void la() throws com.ss.android.socialbase.downloader.up.ae {
        if (this.av.x() && !com.ss.android.socialbase.downloader.az.m.j(com.ss.android.socialbase.downloader.downloader.cw.nd(), "android.permission.ACCESS_NETWORK_STATE")) {
            throw new com.ss.android.socialbase.downloader.up.ae(PointerIconCompat.TYPE_ZOOM_OUT, String.format("download task need permission:%s", "android.permission.ACCESS_NETWORK_STATE"));
        }
        if (!this.av.dj()) {
            throw new com.ss.android.socialbase.downloader.up.r();
        }
        if (!this.av.kk()) {
            throw new com.ss.android.socialbase.downloader.up.m();
        }
    }

    private void mi() {
        i();
        w();
    }

    /* JADX WARN: Not initialized variable reg: 4, insn: 0x00e9: IF  (r4 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:80:0x00f3 (LINE:234), block:B:77:0x00e9 */
    /* JADX WARN: Removed duplicated region for block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00aa A[Catch: all -> 0x00e6, TryCatch #5 {all -> 0x00e6, blocks: (B:58:0x00a6, B:60:0x00aa, B:62:0x00ae, B:74:0x00e5), top: B:89:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00f3 A[Catch: SQLiteException -> 0x00fb, TRY_LEAVE, TryCatch #6 {SQLiteException -> 0x00fb, blocks: (B:78:0x00eb, B:80:0x00f3), top: B:90:0x00eb }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void oq() throws com.ss.android.socialbase.downloader.up.xt {
        /*
            Method dump skipped, instruction units count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.downloader.ws.cw.oq():void");
    }

    private boolean p() {
        com.ss.android.socialbase.downloader.ae.cw cwVar = this.av;
        return (cwVar == null || cwVar.ki() || (this.g && this.av.kj() <= 1) || this.av.qg() || !this.oq || this.vl) ? false : true;
    }

    private void qv() {
        Process.setThreadPriority(10);
        try {
            com.ss.android.socialbase.downloader.ae.cw cwVar = this.av;
            if (cwVar != null && this.wq > 0) {
                cwVar.cw(System.currentTimeMillis() - this.wq);
            }
        } catch (Throwable unused) {
        }
        try {
            s sVarCw = this.cw.cw();
            if (sVarCw != null) {
                if (sVarCw.j()) {
                    this.f.up();
                    return;
                }
            }
        } finally {
        }
        if (!g()) {
            l lVarUp = this.cw.up();
            com.ss.android.socialbase.downloader.ae.cw cwVar2 = this.av;
            com.ss.android.socialbase.downloader.up.j jVar = new com.ss.android.socialbase.downloader.up.j(1003, "task status is invalid");
            com.ss.android.socialbase.downloader.ae.cw cwVar3 = this.av;
            com.ss.android.socialbase.downloader.tl.j.j(lVarUp, cwVar2, jVar, cwVar3 != null ? cwVar3.i() : 0);
            return;
        }
        while (true) {
            vl();
            if (!this.p) {
                return;
            }
            if (this.l > 0) {
                this.l--;
            } else {
                if (this.av.uq() != this.av.ka()) {
                    com.ss.android.socialbase.downloader.m.j.xt(j, this.av.r());
                    this.f.j(new com.ss.android.socialbase.downloader.up.ae(1027, "current bytes is not equals to total bytes, bytes invalid retry status is : " + this.av.ik()));
                    return;
                }
                if (this.av.uq() <= 0) {
                    com.ss.android.socialbase.downloader.m.j.xt(j, this.av.r());
                    this.f.j(new com.ss.android.socialbase.downloader.up.ae(Algorithm.SGD_SM4_CBC_ID, "curBytes is 0, bytes invalid retry status is : " + this.av.ik()));
                    return;
                }
                if (this.av.ka() <= 0) {
                    com.ss.android.socialbase.downloader.m.j.xt(j, this.av.r());
                    this.f.j(new com.ss.android.socialbase.downloader.up.ae(1044, "TotalBytes is 0, bytes invalid retry status is : " + this.av.ik()));
                    return;
                }
            }
        }
    }

    private void rn() {
        long jM = com.ss.android.socialbase.downloader.az.m.m(this.av);
        long jUq = this.av.uq();
        if (jM != jUq) {
            com.ss.android.socialbase.downloader.m.j.r(j, "checkTaskCanResume: offset = " + jM + ", curBytes = " + jUq);
        }
        this.av.up(jM);
        boolean z = jM > 0;
        this.g = z;
        if (z || this.gq) {
            return;
        }
        com.ss.android.socialbase.downloader.m.j.cw(j, "checkTaskCanResume: deleteAllDownloadFiles");
        this.az.r(this.av.ae());
        this.az.jy(this.av.ae());
        com.ss.android.socialbase.downloader.az.m.j(this.av);
    }

    private void s() {
        this.ws = com.ss.android.socialbase.downloader.xt.oq.RUN_STATUS_NONE;
    }

    private boolean tj() {
        return this.ws == com.ss.android.socialbase.downloader.xt.oq.RUN_STATUS_CANCELED || this.ws == com.ss.android.socialbase.downloader.xt.oq.RUN_STATUS_PAUSE;
    }

    private void tl() {
        com.ss.android.socialbase.downloader.ae.cw cwVar = this.av;
        if (cwVar == null) {
            return;
        }
        int iC = cwVar.c() - this.av.fx();
        if (iC < 0) {
            iC = 0;
        }
        AtomicInteger atomicInteger = this.up;
        if (atomicInteger == null) {
            this.up = new AtomicInteger(iC);
        } else {
            atomicInteger.set(iC);
        }
    }

    private void uf() {
        try {
            for (xt xtVar : (ArrayList) this.m.clone()) {
                if (xtVar != null) {
                    xtVar.xt();
                }
            }
        } catch (Throwable th) {
            com.ss.android.socialbase.downloader.m.j.cw(j, "cancelAllChunkRunnable: " + th.toString());
        }
    }

    private boolean v() {
        if (this.ws == com.ss.android.socialbase.downloader.xt.oq.RUN_STATUS_ERROR) {
            this.f.j(this.v);
        } else if (this.ws == com.ss.android.socialbase.downloader.xt.oq.RUN_STATUS_CANCELED) {
            this.f.cw();
        } else if (this.ws == com.ss.android.socialbase.downloader.xt.oq.RUN_STATUS_PAUSE) {
            this.f.r();
        } else if (this.ws == com.ss.android.socialbase.downloader.xt.oq.RUN_STATUS_END_RIGHT_NOW) {
            try {
                this.f.ae();
            } catch (com.ss.android.socialbase.downloader.up.j e) {
                this.f.j(e);
            }
        } else if (this.ws == com.ss.android.socialbase.downloader.xt.oq.RUN_STATUS_END_FOR_FILE_EXIST) {
            try {
                this.f.j(this.la);
            } catch (com.ss.android.socialbase.downloader.up.j e2) {
                this.f.j(e2);
            }
        } else {
            if (this.ws == com.ss.android.socialbase.downloader.xt.oq.RUN_STATUS_ALL_CHUNK_RETRY_WITH_RESET) {
                this.f.j(this.v, false);
                return false;
            }
            if (this.ws == com.ss.android.socialbase.downloader.xt.oq.RUN_STATUS_WAITING_ASYNC_HANDLER) {
                return true;
            }
            com.ss.android.socialbase.downloader.xt.oq oqVar = this.ws;
            com.ss.android.socialbase.downloader.xt.oq oqVar2 = com.ss.android.socialbase.downloader.xt.oq.RUN_STATUS_RETRY_DELAY;
            if (oqVar == oqVar2 && !x()) {
                com.ss.android.socialbase.downloader.m.j.xt(j, "doTaskStatusHandle retryDelay");
                s();
                return this.ws == oqVar2;
            }
            try {
                if (!ch()) {
                    return false;
                }
                this.f.m();
                w.j().r();
            } catch (Throwable th) {
                xt(new com.ss.android.socialbase.downloader.up.j(PointerIconCompat.TYPE_TEXT, com.ss.android.socialbase.downloader.az.m.xt(th, "doTaskStatusHandle onComplete")));
            }
        }
        return true;
    }

    private void vl() {
        boolean z;
        List<com.ss.android.socialbase.downloader.ae.xt> listCw;
        try {
            this.ws = com.ss.android.socialbase.downloader.xt.oq.RUN_STATUS_NONE;
            this.av.z();
            this.av.wf();
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.av.j(-1L);
            try {
                oq();
                z = false;
            } catch (com.ss.android.socialbase.downloader.up.xt e) {
                com.ss.android.socialbase.downloader.m.j.xt(j, "file exist " + e.r());
                this.la = e.r();
                z = true;
            }
            if (!this.p) {
                this.f.xt();
            }
            this.p = false;
            if (f()) {
                return;
            }
            if (!TextUtils.isEmpty(this.la) && z) {
                if (this.av.ki()) {
                    this.gq = com.ss.android.socialbase.downloader.az.m.r(this.av);
                }
                if (!this.gq) {
                    jy();
                    return;
                }
            }
            while (!f()) {
                try {
                    try {
                        try {
                            try {
                                gq();
                                l();
                                la();
                                listCw = this.az.cw(this.av.ae());
                                rn();
                            } catch (com.ss.android.socialbase.downloader.up.xt unused) {
                                jy();
                            }
                        } catch (com.ss.android.socialbase.downloader.up.j e2) {
                            com.ss.android.socialbase.downloader.m.j.r(j, "downloadInner: baseException = " + e2);
                            if (this.ws != com.ss.android.socialbase.downloader.xt.oq.RUN_STATUS_PAUSE) {
                                if (e2.j() != 1025 && e2.j() != 1009) {
                                    if (j(e2)) {
                                        if (com.ss.android.socialbase.downloader.az.m.j(e2)) {
                                            wq();
                                        }
                                        if (j(e2, 0L) == com.ss.android.socialbase.downloader.up.g.RETURN) {
                                            mi();
                                            return;
                                        }
                                        mi();
                                    } else {
                                        xt(e2);
                                    }
                                }
                                this.ws = com.ss.android.socialbase.downloader.xt.oq.RUN_STATUS_END_RIGHT_NOW;
                                mi();
                                return;
                            }
                        }
                    } catch (Throwable th) {
                        com.ss.android.socialbase.downloader.m.j.r(j, "downloadInner: throwable =  " + th);
                        if (this.ws != com.ss.android.socialbase.downloader.xt.oq.RUN_STATUS_PAUSE) {
                            xt(new com.ss.android.socialbase.downloader.up.j(1045, th));
                        }
                    }
                } catch (com.ss.android.socialbase.downloader.up.oq e3) {
                    try {
                        com.ss.android.socialbase.downloader.m.j.r(j, "downloadInner: retry throwable for " + e3.j());
                        if (this.ws != com.ss.android.socialbase.downloader.xt.oq.RUN_STATUS_PAUSE) {
                            AtomicInteger atomicInteger = this.up;
                            if (atomicInteger != null && atomicInteger.get() > 0) {
                                this.av.g(this.up.decrementAndGet());
                                this.av.r(5);
                            } else if (this.up == null) {
                                xt(new com.ss.android.socialbase.downloader.up.j(1043, "retry for Throwable, but retain retry time is NULL, last error is" + e3.j()));
                            } else if (this.av.os()) {
                                this.av.r(5);
                                this.up.set(this.av.c());
                                this.av.g(this.up.get());
                            } else {
                                xt(new com.ss.android.socialbase.downloader.up.j(PointerIconCompat.TYPE_ZOOM_IN, String.format("retry for Throwable, but retry Time %s all used, last error is %s", String.valueOf(this.av.c()), e3.j())));
                            }
                            mi();
                        }
                    } catch (Throwable th2) {
                        mi();
                        throw th2;
                    }
                }
                if (ws()) {
                    com.ss.android.socialbase.downloader.m.j.cw(j, "downloadSegments return");
                    mi();
                    return;
                }
                String strOl = this.av.ol();
                if (f()) {
                    mi();
                    return;
                }
                long jUp = this.g ? com.ss.android.socialbase.downloader.az.m.up(this.av) : 0L;
                com.ss.android.socialbase.downloader.ae.xt xtVarJ = j(this.av, jUp);
                List<com.ss.android.socialbase.downloader.ae.up> listJ = j(xtVarJ);
                com.ss.android.socialbase.downloader.az.m.j(listJ, this.av);
                com.ss.android.socialbase.downloader.az.m.xt(listJ, this.av);
                this.av.az(0);
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                try {
                    j(strOl, listJ, jUp);
                    this.av.xt(System.currentTimeMillis() - jCurrentTimeMillis2);
                    if (f()) {
                        mi();
                        return;
                    }
                    long jKa = this.av.ka();
                    j(jKa);
                    int iJ = j(jKa, listCw);
                    if (f()) {
                        mi();
                        return;
                    }
                    if (iJ <= 0) {
                        throw new com.ss.android.socialbase.downloader.up.j(Algorithm.SGD_SM4_OFB_ID, "chunkCount is 0");
                    }
                    boolean z2 = iJ == 1;
                    this.tl = z2;
                    if (z2) {
                        if (this.x == null) {
                            try {
                                jCurrentTimeMillis2 = System.currentTimeMillis();
                                j(strOl, listJ);
                                this.av.xt(System.currentTimeMillis() - jCurrentTimeMillis2);
                            } finally {
                            }
                        }
                        if (f()) {
                            mi();
                            return;
                        } else {
                            this.av.j(System.currentTimeMillis() - jCurrentTimeMillis);
                            az();
                            j(xtVarJ, strOl, this.x);
                        }
                    } else {
                        if (!this.av.ln()) {
                            w();
                        }
                        if (f()) {
                            mi();
                            return;
                        }
                        az();
                        this.av.j(System.currentTimeMillis() - jCurrentTimeMillis);
                        if (this.g) {
                            j(iJ, listCw);
                        } else {
                            j(jKa, iJ);
                        }
                    }
                    mi();
                    return;
                } finally {
                }
            }
        } finally {
            av();
        }
    }

    private void w() {
        com.ss.android.socialbase.downloader.g.g gVar = this.x;
        if (gVar != null) {
            gVar.r();
            this.x = null;
        }
    }

    private void wq() {
        com.ss.android.socialbase.downloader.m.j.r(j, "clearCurrentDownloadData::" + Log.getStackTraceString(new Throwable()));
        try {
            this.az.r(this.av.ae());
            this.az.jy(this.av.ae());
            com.ss.android.socialbase.downloader.az.m.j(this.av);
            this.g = false;
            this.av.vl("");
            this.az.j(this.av);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.j(th);
        }
    }

    private boolean ws() throws com.ss.android.socialbase.downloader.up.j, InterruptedException {
        if (this.av.ki() || this.av.kj() != 1 || this.av.sh() > 0) {
            return false;
        }
        JSONObject jSONObjectR = com.ss.android.socialbase.downloader.jy.j.j(this.av.ae()).r("segment_config");
        List<com.ss.android.socialbase.downloader.qv.g> listWs = this.az.ws(this.av.ae());
        if (this.av.uq() > 0) {
            if (listWs == null || listWs.isEmpty()) {
                return false;
            }
            if (jSONObjectR == null) {
                jSONObjectR = new JSONObject();
            }
        }
        if (jSONObjectR == null) {
            return false;
        }
        this.f17863c = new qv(this.av, ws.j(jSONObjectR), this);
        if (!f()) {
            return this.f17863c.j(listWs);
        }
        com.ss.android.socialbase.downloader.m.j.cw(j, "downloadSegments: is stopped by user");
        if (this.ws == com.ss.android.socialbase.downloader.xt.oq.RUN_STATUS_CANCELED) {
            this.f17863c.j();
        } else {
            this.f17863c.xt();
        }
        return true;
    }

    private boolean x() {
        if (this.av.kj() <= 1) {
            return this.av.uq() > 0 && this.av.uq() == this.av.ka();
        }
        List<com.ss.android.socialbase.downloader.ae.xt> listCw = this.az.cw(this.av.ae());
        if (listCw == null || listCw.size() <= 1) {
            return false;
        }
        for (com.ss.android.socialbase.downloader.ae.xt xtVar : listCw) {
            if (xtVar == null || !xtVar.g()) {
                return false;
            }
        }
        return true;
    }

    public Future ae() {
        return this.xt;
    }

    public com.ss.android.socialbase.downloader.ae.r cw() {
        return this.cw;
    }

    public void m() {
        this.wq = System.currentTimeMillis();
        this.f.j();
    }

    public boolean r() {
        return this.jy.get();
    }

    @Override // java.lang.Runnable
    public void run() {
        com.ss.android.socialbase.downloader.downloader.cw.j(this.cw, 3);
        try {
            com.ss.android.socialbase.downloader.g.xt.j().xt();
            qv();
            com.ss.android.socialbase.downloader.g.xt.j().cw();
            com.ss.android.socialbase.downloader.downloader.cw.xt(this.cw, 3);
        } catch (Throwable th) {
            com.ss.android.socialbase.downloader.g.xt.j().cw();
            throw th;
        }
    }

    public int up() {
        com.ss.android.socialbase.downloader.ae.cw cwVar = this.av;
        if (cwVar != null) {
            return cwVar.ae();
        }
        return 0;
    }

    public void xt() {
        com.ss.android.socialbase.downloader.xt.oq oqVar = com.ss.android.socialbase.downloader.xt.oq.RUN_STATUS_CANCELED;
        this.ws = oqVar;
        if (this.f17863c != null) {
            this.f17863c.j();
        }
        if (this.ae != null) {
            this.ae.cw();
        }
        if (this.f17863c == null && this.ae == null) {
            mi();
            this.ws = oqVar;
            av();
        }
        uf();
    }

    private boolean r(com.ss.android.socialbase.downloader.up.j jVar) {
        AtomicInteger atomicInteger = this.up;
        boolean z = true;
        if (atomicInteger == null) {
            xt(new com.ss.android.socialbase.downloader.up.j(1043, "retry for exception, but retain retry time is null, last error is :" + jVar.xt()));
            return true;
        }
        if (atomicInteger.get() <= 0 || (jVar != null && jVar.j() == 1070)) {
            if (this.av.os()) {
                this.up.set(this.av.gx());
                this.av.g(this.up.get());
            } else {
                if (jVar == null || ((jVar.j() != 1011 && (jVar.getCause() == null || !(jVar.getCause() instanceof SSLHandshakeException))) || !this.av.ej())) {
                    xt(new com.ss.android.socialbase.downloader.up.j(jVar.j(), String.format("retry for exception, but current retry time : %s , retry Time %s all used, last error is %s", String.valueOf(this.up), String.valueOf(this.av.c()), jVar.xt())));
                    return true;
                }
                this.up.set(this.av.c());
                this.av.g(this.up.get());
                this.av.jy(true);
            }
            z = false;
        }
        if (this.ws != com.ss.android.socialbase.downloader.xt.oq.RUN_STATUS_RETRY_DELAY && z) {
            this.av.g(this.up.decrementAndGet());
        }
        return false;
    }

    @Override // com.ss.android.socialbase.downloader.ws.m
    public void cw(com.ss.android.socialbase.downloader.up.j jVar) {
        com.ss.android.socialbase.downloader.ae.cw cwVar = this.av;
        if (cwVar != null) {
            cwVar.ws(true);
        }
        j(jVar, false);
    }

    public void j() {
        com.ss.android.socialbase.downloader.xt.oq oqVar = com.ss.android.socialbase.downloader.xt.oq.RUN_STATUS_PAUSE;
        this.ws = oqVar;
        if (this.f17863c != null) {
            this.f17863c.xt();
        }
        if (this.ae != null) {
            this.ae.xt();
        }
        if (this.f17863c == null && this.ae == null) {
            mi();
            this.ws = oqVar;
            av();
        }
        try {
            for (xt xtVar : (ArrayList) this.m.clone()) {
                if (xtVar != null) {
                    xtVar.j();
                }
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.j(th);
        }
    }

    private void xt(String str, List<com.ss.android.socialbase.downloader.ae.up> list, long j2) throws com.ss.android.socialbase.downloader.up.j, com.ss.android.socialbase.downloader.up.oq {
        com.ss.android.socialbase.downloader.g.j.cw cwVarJ;
        boolean z = true;
        if (this.av.kj() == 1 && (cwVarJ = com.ss.android.socialbase.downloader.g.j.j.j().j(str, list)) != null) {
            this.ch = cwVarJ;
            this.av.az(1);
        }
        if (this.ch == null && !this.h && this.av.y()) {
            try {
                int iXt = this.uf.xt("net_lib_strategy");
                if (this.uf.j("monitor_download_connect", 0) <= 0) {
                    z = false;
                }
                this.ch = com.ss.android.socialbase.downloader.downloader.cw.j(str, list, iXt, z, this.av);
            } catch (Throwable th) {
                this.av.j(com.ss.android.socialbase.downloader.az.m.oq(th));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int j(long r7, java.util.List<com.ss.android.socialbase.downloader.ae.xt> r9) {
        /*
            r6 = this;
            boolean r0 = r6.p()
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L5e
            boolean r0 = r6.g
            if (r0 == 0) goto L1a
            if (r9 == 0) goto L13
            int r9 = r9.size()
            goto L5c
        L13:
            com.ss.android.socialbase.downloader.ae.cw r9 = r6.av
            int r9 = r9.kj()
            goto L5c
        L1a:
            com.ss.android.socialbase.downloader.downloader.oq r9 = r6.i
            if (r9 == 0) goto L23
            int r9 = r9.j(r7)
            goto L29
        L23:
            com.ss.android.socialbase.downloader.downloader.oq r9 = r6.w
            int r9 = r9.j(r7)
        L29:
            com.ss.android.socialbase.downloader.g.vl r0 = com.ss.android.socialbase.downloader.g.vl.j()
            com.ss.android.socialbase.downloader.g.jy r0 = r0.xt()
            java.lang.String r3 = com.ss.android.socialbase.downloader.ws.cw.j
            java.lang.Object[] r4 = new java.lang.Object[r2]
            java.lang.String r5 = r0.name()
            r4[r1] = r5
            java.lang.String r5 = "NetworkQuality is : %s"
            java.lang.String r4 = java.lang.String.format(r5, r4)
            com.ss.android.socialbase.downloader.m.j.xt(r3, r4)
            com.ss.android.socialbase.downloader.ae.cw r3 = r6.av
            java.lang.String r4 = r0.name()
            r3.tl(r4)
            com.ss.android.socialbase.downloader.downloader.g r3 = r6.mi
            if (r3 == 0) goto L56
            int r9 = r3.j(r9, r0)
            goto L5c
        L56:
            com.ss.android.socialbase.downloader.downloader.g r3 = r6.kt
            int r9 = r3.j(r9, r0)
        L5c:
            if (r9 > 0) goto L5f
        L5e:
            r9 = 1
        L5f:
            boolean r0 = com.ss.android.socialbase.downloader.m.j.j()
            if (r0 == 0) goto L88
            java.lang.String r0 = com.ss.android.socialbase.downloader.ws.cw.j
            r3 = 3
            java.lang.Object[] r3 = new java.lang.Object[r3]
            java.lang.String r4 = java.lang.String.valueOf(r9)
            r3[r1] = r4
            com.ss.android.socialbase.downloader.ae.cw r1 = r6.av
            java.lang.String r1 = r1.tl()
            r3[r2] = r1
            r1 = 2
            java.lang.String r7 = java.lang.String.valueOf(r7)
            r3[r1] = r7
            java.lang.String r7 = "chunk count : %s for %s contentLen:%s"
            java.lang.String r7 = java.lang.String.format(r7, r3)
            com.ss.android.socialbase.downloader.m.j.xt(r0, r7)
        L88:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.downloader.ws.cw.j(long, java.util.List):int");
    }

    @Override // com.ss.android.socialbase.downloader.ws.m
    public boolean xt(long j2) throws com.ss.android.socialbase.downloader.up.j {
        if (this.rn > 0 && this.av.uq() > this.rn) {
            h();
        }
        return this.f.j(j2);
    }

    @Override // com.ss.android.socialbase.downloader.ws.m
    public void xt(com.ss.android.socialbase.downloader.up.j jVar) {
        com.ss.android.socialbase.downloader.m.j.xt(j, "onError:" + jVar.getMessage());
        this.ws = com.ss.android.socialbase.downloader.xt.oq.RUN_STATUS_ERROR;
        this.v = jVar;
        uf();
    }

    private void j(String str, List<com.ss.android.socialbase.downloader.ae.up> list, long j2) throws com.ss.android.socialbase.downloader.up.j, com.ss.android.socialbase.downloader.up.oq {
        xt(str, list, j2);
        com.ss.android.socialbase.downloader.g.ae aeVar = this.ch;
        if (aeVar != null) {
            try {
                j(str, aeVar, j2);
            } catch (Throwable unused) {
                this.h = true;
            }
        }
        if (this.ch == null || this.h) {
            j(str, list);
            j(str, this.x, j2);
        }
    }

    private void j(String str, List<com.ss.android.socialbase.downloader.ae.up> list) throws com.ss.android.socialbase.downloader.up.j, com.ss.android.socialbase.downloader.up.oq {
        com.ss.android.socialbase.downloader.g.g gVarJ;
        if (this.x != null) {
            return;
        }
        com.ss.android.socialbase.downloader.g.j.r rVarXt = this.av.kj() == 1 ? com.ss.android.socialbase.downloader.g.j.j.j().xt(str, list) : null;
        try {
            if (rVarXt != null) {
                j(this.x);
                this.av.az(2);
                this.x = rVarXt;
            } else {
                try {
                    gVarJ = com.ss.android.socialbase.downloader.downloader.cw.j(this.av.az(), this.av.ed(), str, null, list, this.uf.xt("net_lib_strategy"), this.uf.j("monitor_download_connect", 0) > 0, this.av);
                    this.x = gVarJ;
                } catch (com.ss.android.socialbase.downloader.up.j e) {
                    throw e;
                } catch (Throwable th) {
                    if (this.av.ki() && com.ss.android.socialbase.downloader.az.m.ae(th) && com.ss.android.socialbase.downloader.az.m.cw(list)) {
                        com.ss.android.socialbase.downloader.m.j.xt(j, "dcache=execepiton responseCode=304 lastModified not changed, use local file.. old cacheControl=" + this.av.ry());
                        long jG = com.ss.android.socialbase.downloader.az.m.g(this.av.ry());
                        if (jG <= 0) {
                            jG = com.ss.android.socialbase.downloader.jy.j.j(this.av.ae()).j("default_304_max_age", 300);
                        }
                        this.av.r(System.currentTimeMillis() + (jG * 1000));
                        throw new com.ss.android.socialbase.downloader.up.xt(this.la);
                    }
                    if (com.ss.android.socialbase.downloader.az.m.m(th)) {
                        j("", "http code 416");
                    } else if (com.ss.android.socialbase.downloader.az.m.up(th)) {
                        j("", "http code 412");
                    } else {
                        com.ss.android.socialbase.downloader.az.m.j(th, "CreateFirstConnection");
                    }
                    gVarJ = this.x;
                }
                j(gVarJ);
            }
            if (this.x == null) {
                throw new com.ss.android.socialbase.downloader.up.j(1022, new IOException("download can't continue, firstConnection is null"));
            }
        } catch (Throwable th2) {
            j(this.x);
            throw th2;
        }
    }

    public static com.ss.android.socialbase.downloader.ae.xt j(com.ss.android.socialbase.downloader.ae.cw cwVar, long j2) {
        return new xt.j(cwVar.ae()).j(-1).j(0L).up(j2).xt(j2).cw(0L).r(cwVar.ka() - j2).j();
    }

    private List<com.ss.android.socialbase.downloader.ae.up> j(com.ss.android.socialbase.downloader.ae.xt xtVar) {
        List<com.ss.android.socialbase.downloader.ae.up> listJ = com.ss.android.socialbase.downloader.az.m.j(this.av.uf(), this.av.u(), xtVar);
        if (this.av.ki() && this.gq && this.av.zz() != null) {
            listJ.add(new com.ss.android.socialbase.downloader.ae.up("if-modified-since", this.av.zz()));
            listJ.add(new com.ss.android.socialbase.downloader.ae.up("download-tc21-1-15", "download-tc21-1-15"));
            com.ss.android.socialbase.downloader.m.j.xt(j, "dcache::add head IF_MODIFIED_SINCE=" + this.av.zz());
        }
        return listJ;
    }

    private void j(int i, List<com.ss.android.socialbase.downloader.ae.xt> list) throws com.ss.android.socialbase.downloader.up.j {
        if (list.size() == i) {
            j(list, this.av.ka());
            return;
        }
        throw new com.ss.android.socialbase.downloader.up.j(1033, new IllegalArgumentException());
    }

    private void j(long j2, int i) throws com.ss.android.socialbase.downloader.up.j {
        long j3 = j2 / ((long) i);
        int iAe = this.av.ae();
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        long j4 = 0;
        while (i2 < i) {
            com.ss.android.socialbase.downloader.ae.xt xtVarJ = new xt.j(iAe).j(i2).j(j4).up(j4).xt(j4).cw(i2 == i + (-1) ? 0L : (j4 + j3) - 1).j();
            arrayList.add(xtVarJ);
            this.az.j(xtVarJ);
            j4 += j3;
            i2++;
        }
        this.av.up(i);
        this.az.j(iAe, i);
        j(arrayList, j2);
    }

    private void j(List<com.ss.android.socialbase.downloader.ae.xt> list, long j2) throws com.ss.android.socialbase.downloader.up.j {
        long jAv;
        for (com.ss.android.socialbase.downloader.ae.xt xtVar : list) {
            if (xtVar != null) {
                if (xtVar.av() == 0) {
                    jAv = j2 - xtVar.ws();
                } else {
                    jAv = (xtVar.av() - xtVar.ws()) + 1;
                }
                if (jAv > 0) {
                    xtVar.j(jAv);
                    if (this.av.ln() && this.x != null && (!this.av.y() || this.h)) {
                        if (xtVar.mi() == 0) {
                            this.m.add(new xt(xtVar, this.cw, this.x, this));
                        } else if (xtVar.mi() > 0) {
                            this.m.add(new xt(xtVar, this.cw, this));
                        }
                    } else {
                        this.m.add(new xt(xtVar, this.cw, this));
                    }
                }
            }
        }
        if (com.ss.android.socialbase.downloader.az.j.j(64)) {
            ArrayList arrayList = new ArrayList(this.m.size());
            for (xt xtVar2 : this.m) {
                if (this.ws == com.ss.android.socialbase.downloader.xt.oq.RUN_STATUS_CANCELED) {
                    xtVar2.xt();
                } else if (this.ws == com.ss.android.socialbase.downloader.xt.oq.RUN_STATUS_PAUSE) {
                    xtVar2.j();
                } else {
                    arrayList.add(xtVar2);
                }
            }
            try {
                List<Future> listR = com.ss.android.socialbase.downloader.impls.up.r(arrayList);
                for (Runnable runnableUp = (Runnable) arrayList.remove(0); runnableUp != null; runnableUp = com.ss.android.socialbase.downloader.impls.up.up(listR)) {
                    if (f()) {
                        return;
                    }
                    try {
                        runnableUp.run();
                    } catch (Throwable th) {
                        com.bytedance.sdk.component.utils.vl.j(th);
                    }
                }
                if (listR == null || listR.isEmpty()) {
                    return;
                }
                for (Future future : listR) {
                    if (future != null && !future.isDone()) {
                        try {
                            future.get();
                        } catch (Throwable unused) {
                        }
                    }
                }
                return;
            } catch (Throwable unused2) {
                return;
            }
        }
        ArrayList arrayList2 = new ArrayList(this.m.size());
        for (xt xtVar3 : this.m) {
            if (this.ws == com.ss.android.socialbase.downloader.xt.oq.RUN_STATUS_CANCELED) {
                xtVar3.xt();
            } else if (this.ws == com.ss.android.socialbase.downloader.xt.oq.RUN_STATUS_PAUSE) {
                xtVar3.j();
            } else {
                arrayList2.add(Executors.callable(xtVar3));
            }
        }
        if (f()) {
            return;
        }
        try {
            com.ss.android.socialbase.downloader.impls.up.cw(arrayList2);
        } catch (InterruptedException e) {
            throw new com.ss.android.socialbase.downloader.up.j(1020, e);
        }
    }

    private void j(com.ss.android.socialbase.downloader.ae.xt xtVar, String str, com.ss.android.socialbase.downloader.g.g gVar) throws com.ss.android.socialbase.downloader.up.j {
        xtVar.j(this.av.ka() - xtVar.ws());
        this.av.up(1);
        this.az.j(this.av.ae(), 1);
        this.ae = new com.ss.android.socialbase.downloader.downloader.up(this.av, str, gVar, xtVar, this);
        kt();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:85|6|7|(9:9|(1:11)|12|(2:14|(4:16|(2:18|(1:20)(2:21|22))(1:23)|24|(3:26|(1:28)|49))(2:29|(1:31)(4:32|(1:34)(1:35)|36|37)))|81|50|51|72|73)(2:38|(4:40|(1:42)(1:43)|44|45)(2:46|(2:76|77)))|48|49|81|50|51|72|73) */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0162, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0164, code lost:
    
        com.ss.android.socialbase.downloader.m.j.up(com.ss.android.socialbase.downloader.ws.cw.j, "checkSpaceOverflow: setLength1 e = " + r0 + ", mustSetLength = " + r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0183, code lost:
    
        if (r5 >= r24) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x018f, code lost:
    
        r7.xt(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0193, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0195, code lost:
    
        com.ss.android.socialbase.downloader.m.j.up(com.ss.android.socialbase.downloader.ws.cw.j, "checkSpaceOverflow: setLength2 ex = " + r0 + ", mustSetLength = " + r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x01ae, code lost:
    
        if (r4 == false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x01b6, code lost:
    
        throw new com.ss.android.socialbase.downloader.up.j(1040, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01b7, code lost:
    
        if (r4 != false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x01c8, code lost:
    
        throw new com.ss.android.socialbase.downloader.up.j(1040, r0);
     */
    @Override // com.ss.android.socialbase.downloader.ws.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void j(long r24) throws com.ss.android.socialbase.downloader.up.j {
        /*
            Method dump skipped, instruction units count: 474
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.downloader.ws.cw.j(long):void");
    }

    private boolean j(int i, String str, String str2) {
        if (i == 412) {
            return true;
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || str.equals(str2) || !(this.qv || this.oq)) {
            return (i == 201 || i == 416) && this.av.uq() > 0;
        }
        return true;
    }

    private void j(String str, String str2) throws com.ss.android.socialbase.downloader.up.oq {
        this.az.r(this.av.ae());
        this.az.jy(this.av.ae());
        com.ss.android.socialbase.downloader.az.m.j(this.av);
        this.g = false;
        this.av.vl(str);
        this.az.j(this.av);
        throw new com.ss.android.socialbase.downloader.up.oq(str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0134 A[Catch: all -> 0x032d, oq -> 0x0335, j -> 0x0338, TryCatch #2 {j -> 0x0338, oq -> 0x0335, all -> 0x032d, blocks: (B:5:0x000f, B:7:0x0028, B:9:0x002e, B:10:0x0033, B:12:0x00d6, B:14:0x00e3, B:15:0x00f5, B:17:0x00fd, B:19:0x0101, B:33:0x0134, B:34:0x013a, B:35:0x0158, B:24:0x010f, B:26:0x011c, B:29:0x0125, B:38:0x015f, B:40:0x0167, B:42:0x0173, B:43:0x017d, B:45:0x0183, B:46:0x0188, B:48:0x0192, B:50:0x0198, B:52:0x019e, B:55:0x01a5, B:59:0x01b3, B:61:0x01b9, B:66:0x01c2, B:67:0x01cb, B:68:0x01cc, B:69:0x01df, B:70:0x01e0, B:73:0x01e6, B:75:0x01ea, B:76:0x01f0, B:77:0x01f7, B:78:0x01f8, B:82:0x0205, B:85:0x020e, B:86:0x0213, B:87:0x0214, B:89:0x0220, B:91:0x022c, B:95:0x0238, B:98:0x023d, B:99:0x0242, B:101:0x0245, B:103:0x0262, B:105:0x026d, B:108:0x02a2, B:110:0x02ae, B:112:0x02b8, B:114:0x02c2, B:116:0x02c6, B:117:0x02cc, B:118:0x02d3, B:119:0x02d4, B:122:0x02db, B:124:0x02e5, B:126:0x02f8, B:129:0x0303, B:130:0x0326, B:131:0x0327, B:106:0x0283, B:56:0x01ab, B:57:0x01b0), top: B:142:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x013a A[Catch: all -> 0x032d, oq -> 0x0335, j -> 0x0338, TryCatch #2 {j -> 0x0338, oq -> 0x0335, all -> 0x032d, blocks: (B:5:0x000f, B:7:0x0028, B:9:0x002e, B:10:0x0033, B:12:0x00d6, B:14:0x00e3, B:15:0x00f5, B:17:0x00fd, B:19:0x0101, B:33:0x0134, B:34:0x013a, B:35:0x0158, B:24:0x010f, B:26:0x011c, B:29:0x0125, B:38:0x015f, B:40:0x0167, B:42:0x0173, B:43:0x017d, B:45:0x0183, B:46:0x0188, B:48:0x0192, B:50:0x0198, B:52:0x019e, B:55:0x01a5, B:59:0x01b3, B:61:0x01b9, B:66:0x01c2, B:67:0x01cb, B:68:0x01cc, B:69:0x01df, B:70:0x01e0, B:73:0x01e6, B:75:0x01ea, B:76:0x01f0, B:77:0x01f7, B:78:0x01f8, B:82:0x0205, B:85:0x020e, B:86:0x0213, B:87:0x0214, B:89:0x0220, B:91:0x022c, B:95:0x0238, B:98:0x023d, B:99:0x0242, B:101:0x0245, B:103:0x0262, B:105:0x026d, B:108:0x02a2, B:110:0x02ae, B:112:0x02b8, B:114:0x02c2, B:116:0x02c6, B:117:0x02cc, B:118:0x02d3, B:119:0x02d4, B:122:0x02db, B:124:0x02e5, B:126:0x02f8, B:129:0x0303, B:130:0x0326, B:131:0x0327, B:106:0x0283, B:56:0x01ab, B:57:0x01b0), top: B:142:0x000f }] */
    @Override // com.ss.android.socialbase.downloader.ws.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void j(java.lang.String r20, com.ss.android.socialbase.downloader.g.ae r21, long r22) throws com.ss.android.socialbase.downloader.up.j, com.ss.android.socialbase.downloader.up.oq {
        /*
            Method dump skipped, instruction units count: 827
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.downloader.ws.cw.j(java.lang.String, com.ss.android.socialbase.downloader.g.ae, long):void");
    }

    @Override // com.ss.android.socialbase.downloader.ws.m
    public void j(xt xtVar) {
        if (this.tl) {
            return;
        }
        synchronized (this) {
            this.m.remove(xtVar);
        }
    }

    @Override // com.ss.android.socialbase.downloader.ws.m
    public boolean j(com.ss.android.socialbase.downloader.up.j jVar) {
        if (this.f17863c != null && com.ss.android.socialbase.downloader.az.m.g(jVar) && this.up.get() < this.av.c()) {
            return false;
        }
        if (com.ss.android.socialbase.downloader.az.m.xt(jVar)) {
            if (this.tl && !this.r) {
                com.ss.android.socialbase.downloader.az.m.j(this.av);
                this.r = true;
            }
            return true;
        }
        AtomicInteger atomicInteger = this.up;
        return ((atomicInteger != null && atomicInteger.get() > 0) || this.av.to() || (jVar != null && ((jVar.j() == 1011 || (jVar.getCause() != null && (jVar.getCause() instanceof SSLHandshakeException))) && this.av.ej()))) && !(jVar instanceof com.ss.android.socialbase.downloader.up.ae);
    }

    @Override // com.ss.android.socialbase.downloader.ws.m
    public void j(com.ss.android.socialbase.downloader.up.j jVar, boolean z) {
        com.ss.android.socialbase.downloader.m.j.xt(j, "onAllChunkRetryWithReset");
        this.ws = com.ss.android.socialbase.downloader.xt.oq.RUN_STATUS_ALL_CHUNK_RETRY_WITH_RESET;
        this.v = jVar;
        uf();
        if (z ? r(jVar) : false) {
            return;
        }
        wq();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(List<String> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        this.av.j(list, this.ws == com.ss.android.socialbase.downloader.xt.oq.RUN_STATUS_WAITING_ASYNC_HANDLER);
        com.ss.android.socialbase.downloader.impls.j jVarP = com.ss.android.socialbase.downloader.downloader.cw.p();
        if (jVarP != null) {
            jVarP.vl(this.av.ae());
        }
    }

    @Override // com.ss.android.socialbase.downloader.ws.m
    public com.ss.android.socialbase.downloader.up.g j(com.ss.android.socialbase.downloader.ae.xt xtVar, com.ss.android.socialbase.downloader.up.j jVar, long j2) {
        if (tj()) {
            return com.ss.android.socialbase.downloader.up.g.RETURN;
        }
        if (jVar != null && (jVar.j() == 1047 || com.ss.android.socialbase.downloader.az.m.tl(jVar))) {
            return j(jVar, j2);
        }
        this.v = jVar;
        this.av.m(-j2);
        this.az.j(this.av);
        if (r(jVar)) {
            return com.ss.android.socialbase.downloader.up.g.RETURN;
        }
        com.ss.android.socialbase.downloader.downloader.m mVar = this.f;
        com.ss.android.socialbase.downloader.xt.oq oqVar = this.ws;
        com.ss.android.socialbase.downloader.xt.oq oqVar2 = com.ss.android.socialbase.downloader.xt.oq.RUN_STATUS_RETRY_DELAY;
        mVar.j(xtVar, jVar, oqVar == oqVar2);
        if (this.ws != oqVar2 && this.av.wi()) {
            long jA = a();
            if (jA > 0) {
                com.ss.android.socialbase.downloader.m.j.cw(j, "onSingleChunkRetry with delay time " + jA);
                try {
                    Thread.sleep(jA);
                } catch (Throwable th) {
                    com.ss.android.socialbase.downloader.m.j.r(j, "onSingleChunkRetry:" + th.getMessage());
                }
            }
        }
        return com.ss.android.socialbase.downloader.up.g.CONTINUE;
    }

    @Override // com.ss.android.socialbase.downloader.ws.m
    public com.ss.android.socialbase.downloader.up.g j(com.ss.android.socialbase.downloader.up.j jVar, long j2) {
        long jR;
        long jKa;
        boolean z;
        this.v = jVar;
        this.av.m(-j2);
        this.az.j(this.av);
        if (tj()) {
            return com.ss.android.socialbase.downloader.up.g.RETURN;
        }
        if (jVar != null && jVar.j() == 1047) {
            if (this.s != null && !this.av.na()) {
                com.ss.android.socialbase.downloader.r.xt xtVar = new com.ss.android.socialbase.downloader.r.xt() { // from class: com.ss.android.socialbase.downloader.ws.cw.1
                    @Override // com.ss.android.socialbase.downloader.r.xt, com.ss.android.socialbase.downloader.r.x
                    public void j(List<String> list) {
                        super.j(list);
                        cw.this.j(list);
                    }
                };
                boolean zJ = this.s.j(xtVar);
                this.av.gr();
                if (zJ) {
                    if (!xtVar.j()) {
                        uf();
                        this.f.tl();
                        this.ws = com.ss.android.socialbase.downloader.xt.oq.RUN_STATUS_WAITING_ASYNC_HANDLER;
                        return com.ss.android.socialbase.downloader.up.g.RETURN;
                    }
                    z = true;
                }
            } else if (r(jVar)) {
                return com.ss.android.socialbase.downloader.up.g.RETURN;
            }
            z = false;
        } else if (com.ss.android.socialbase.downloader.az.m.tl(jVar)) {
            if (this.f17862a == null) {
                xt(jVar);
                return com.ss.android.socialbase.downloader.up.g.RETURN;
            }
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            com.ss.android.socialbase.downloader.r.w wVar = new com.ss.android.socialbase.downloader.r.w() { // from class: com.ss.android.socialbase.downloader.ws.cw.2
                @Override // com.ss.android.socialbase.downloader.r.w
                public void j() {
                    synchronized (cw.this) {
                        atomicBoolean.set(true);
                        cw.this.ed();
                    }
                }
            };
            if (jVar instanceof com.ss.android.socialbase.downloader.up.up) {
                com.ss.android.socialbase.downloader.up.up upVar = (com.ss.android.socialbase.downloader.up.up) jVar;
                jR = upVar.r();
                jKa = upVar.up();
            } else {
                jR = -1;
                jKa = this.av.ka();
            }
            synchronized (this) {
                if (this.f17862a.j(jR, jKa, wVar)) {
                    if (!com.ss.android.socialbase.downloader.jy.j.j(this.av.ae()).xt("not_delete_when_clean_space", false)) {
                        ch();
                    }
                    if (!atomicBoolean.get()) {
                        com.ss.android.socialbase.downloader.xt.oq oqVar = this.ws;
                        com.ss.android.socialbase.downloader.xt.oq oqVar2 = com.ss.android.socialbase.downloader.xt.oq.RUN_STATUS_WAITING_ASYNC_HANDLER;
                        if (oqVar != oqVar2) {
                            this.ws = oqVar2;
                            uf();
                            this.f.tl();
                        }
                        return com.ss.android.socialbase.downloader.up.g.RETURN;
                    }
                    if (r(jVar)) {
                        return com.ss.android.socialbase.downloader.up.g.RETURN;
                    }
                    z = true;
                } else {
                    if (this.ws == com.ss.android.socialbase.downloader.xt.oq.RUN_STATUS_WAITING_ASYNC_HANDLER) {
                        return com.ss.android.socialbase.downloader.up.g.RETURN;
                    }
                    xt(jVar);
                    return com.ss.android.socialbase.downloader.up.g.RETURN;
                }
            }
        } else {
            if (r(jVar)) {
                return com.ss.android.socialbase.downloader.up.g.RETURN;
            }
            z = false;
        }
        if (!z && c()) {
            uf();
        }
        com.ss.android.socialbase.downloader.downloader.m mVar = this.f;
        com.ss.android.socialbase.downloader.xt.oq oqVar3 = this.ws;
        com.ss.android.socialbase.downloader.xt.oq oqVar4 = com.ss.android.socialbase.downloader.xt.oq.RUN_STATUS_RETRY_DELAY;
        mVar.j(jVar, oqVar3 == oqVar4);
        return this.ws == oqVar4 ? com.ss.android.socialbase.downloader.up.g.RETURN : com.ss.android.socialbase.downloader.up.g.CONTINUE;
    }

    @Override // com.ss.android.socialbase.downloader.ws.m
    public synchronized com.ss.android.socialbase.downloader.ae.xt j(int i) {
        com.ss.android.socialbase.downloader.ae.xt xtVarJ;
        if (this.av.kj() < 2) {
            return null;
        }
        List<com.ss.android.socialbase.downloader.ae.xt> listCw = this.az.cw(this.av.ae());
        if (listCw != null && !listCw.isEmpty()) {
            for (int i2 = 0; i2 < listCw.size(); i2++) {
                com.ss.android.socialbase.downloader.ae.xt xtVar = listCw.get(i2);
                if (xtVar != null && (xtVarJ = j(xtVar, i)) != null) {
                    return xtVarJ;
                }
            }
            return null;
        }
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.ws.m
    public void j(com.ss.android.socialbase.downloader.g.ae aeVar) {
        boolean z;
        if (aeVar != null) {
            try {
                int iXt = aeVar.xt();
                this.av.ae(iXt);
                this.av.g(com.ss.android.socialbase.downloader.az.xt.j(iXt));
                z = true;
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.vl.j(th);
                z = false;
            }
        } else {
            z = false;
        }
        if (z) {
            return;
        }
        this.av.ae(-1);
        this.av.g("");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.ss.android.socialbase.downloader.ae.xt j(com.ss.android.socialbase.downloader.ae.xt r9, int r10) {
        /*
            Method dump skipped, instruction units count: 303
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.downloader.ws.cw.j(com.ss.android.socialbase.downloader.ae.xt, int):com.ss.android.socialbase.downloader.ae.xt");
    }

    private kt j(com.ss.android.socialbase.downloader.ae.r rVar) {
        kt ktVarAe = rVar.ae();
        if (ktVarAe != null) {
            return ktVarAe;
        }
        com.ss.android.socialbase.downloader.ae.cw cwVarJ = rVar.j();
        if (cwVarJ != null) {
            String strTk = cwVarJ.tk();
            if (!TextUtils.isEmpty(strTk)) {
                return new i(strTk);
            }
        }
        return com.ss.android.socialbase.downloader.downloader.cw.gx();
    }

    public void j(Future future) {
        this.xt = future;
    }
}
