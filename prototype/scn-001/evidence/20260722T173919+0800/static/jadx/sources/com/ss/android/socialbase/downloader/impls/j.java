package com.ss.android.socialbase.downloader.impls;

import android.database.sqlite.SQLiteException;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import com.ss.android.socialbase.downloader.downloader.mi;
import com.ss.android.socialbase.downloader.r.a;
import com.ss.android.socialbase.downloader.r.h;
import com.ss.android.socialbase.downloader.r.tj;
import com.ss.android.socialbase.downloader.r.wq;
import com.ss.android.socialbase.downloader.ws.tl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.LinkedBlockingDeque;

/* JADX INFO: loaded from: classes5.dex */
public abstract class j implements tl.j {
    private final SparseArray<com.ss.android.socialbase.downloader.ae.r> xt = new SparseArray<>();
    private final SparseArray<com.ss.android.socialbase.downloader.ae.r> cw = new SparseArray<>();
    private final SparseArray<com.ss.android.socialbase.downloader.ae.r> r = new SparseArray<>();
    private final SparseArray<com.ss.android.socialbase.downloader.ae.r> up = new SparseArray<>();
    private final SparseArray<com.ss.android.socialbase.downloader.ae.r> m = new SparseArray<>();
    private final SparseArray<SparseArray<com.ss.android.socialbase.downloader.ae.r>> ae = new SparseArray<>();
    private final com.ss.android.socialbase.downloader.az.tl<Integer, com.ss.android.socialbase.downloader.ae.r> tl = new com.ss.android.socialbase.downloader.az.tl<>();
    private final SparseArray<Long> g = new SparseArray<>();
    private final LinkedBlockingDeque<com.ss.android.socialbase.downloader.ae.r> oq = new LinkedBlockingDeque<>();
    protected final com.ss.android.socialbase.downloader.ws.tl j = new com.ss.android.socialbase.downloader.ws.tl(Looper.getMainLooper(), this);
    private final com.ss.android.socialbase.downloader.downloader.vl qv = com.ss.android.socialbase.downloader.downloader.cw.x();

    protected j() {
    }

    private void av(int i) {
        com.ss.android.socialbase.downloader.ae.r first;
        if (this.oq.isEmpty()) {
            return;
        }
        com.ss.android.socialbase.downloader.ae.r first2 = this.oq.getFirst();
        if (first2 != null && first2.i() == i) {
            this.oq.poll();
        }
        if (this.oq.isEmpty() || (first = this.oq.getFirst()) == null) {
            return;
        }
        j(first, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.ss.android.socialbase.downloader.ae.r az(int i) {
        com.ss.android.socialbase.downloader.ae.r rVar = this.xt.get(i);
        if (rVar != null) {
            return rVar;
        }
        com.ss.android.socialbase.downloader.ae.r rVar2 = this.r.get(i);
        if (rVar2 != null) {
            return rVar2;
        }
        com.ss.android.socialbase.downloader.ae.r rVar3 = this.cw.get(i);
        if (rVar3 != null) {
            return rVar3;
        }
        com.ss.android.socialbase.downloader.ae.r rVar4 = this.up.get(i);
        return rVar4 == null ? this.m.get(i) : rVar4;
    }

    private void cw(com.ss.android.socialbase.downloader.ae.r rVar) {
        com.ss.android.socialbase.downloader.ae.cw cwVarJ;
        if (rVar == null || (cwVarJ = rVar.j()) == null) {
            return;
        }
        try {
            if (this.oq.isEmpty()) {
                j(rVar, true);
                this.oq.put(rVar);
                return;
            }
            if (cwVarJ.w() != com.ss.android.socialbase.downloader.xt.ae.ENQUEUE_TAIL) {
                com.ss.android.socialbase.downloader.ae.r first = this.oq.getFirst();
                if (first.i() == rVar.i() && j(rVar.i())) {
                    return;
                }
                up(first.i());
                j(rVar, true);
                if (first.i() != rVar.i()) {
                    this.oq.putFirst(rVar);
                    return;
                }
                return;
            }
            if (this.oq.getFirst().i() == rVar.i() && j(rVar.i())) {
                return;
            }
            Iterator<com.ss.android.socialbase.downloader.ae.r> it = this.oq.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                com.ss.android.socialbase.downloader.ae.r next = it.next();
                if (next != null && next.i() == rVar.i()) {
                    it.remove();
                    break;
                }
            }
            this.oq.put(rVar);
            new com.ss.android.socialbase.downloader.downloader.m(rVar, this.j).j();
        } catch (InterruptedException unused) {
        }
    }

    public synchronized boolean ae(int i) {
        com.ss.android.socialbase.downloader.ae.r rVar = this.r.get(i);
        if (rVar == null) {
            rVar = this.up.get(i);
        }
        if (rVar == null) {
            return false;
        }
        com.ss.android.socialbase.downloader.ae.cw cwVarJ = rVar.j();
        if (cwVarJ != null) {
            cwVarJ.up(false);
        }
        j(rVar);
        return true;
    }

    protected abstract com.ss.android.socialbase.downloader.ws.cw cw(int i);

    public synchronized h g(int i) {
        com.ss.android.socialbase.downloader.ae.r rVar = this.xt.get(i);
        if (rVar != null) {
            return rVar.oq();
        }
        com.ss.android.socialbase.downloader.ae.r rVar2 = this.cw.get(i);
        if (rVar2 != null) {
            return rVar2.oq();
        }
        com.ss.android.socialbase.downloader.ae.r rVar3 = this.r.get(i);
        if (rVar3 != null) {
            return rVar3.oq();
        }
        com.ss.android.socialbase.downloader.ae.r rVar4 = this.up.get(i);
        if (rVar4 != null) {
            return rVar4.oq();
        }
        com.ss.android.socialbase.downloader.ae.r rVar5 = this.m.get(i);
        if (rVar5 == null) {
            return null;
        }
        return rVar5.oq();
    }

    protected abstract List<Integer> j();

    public abstract void j(int i, long j);

    protected abstract void j(int i, com.ss.android.socialbase.downloader.ae.r rVar);

    public abstract void j(com.ss.android.socialbase.downloader.ws.cw cwVar);

    public abstract boolean j(int i);

    public synchronized void jy(int i) {
        com.ss.android.socialbase.downloader.ae.cw cwVarJ;
        com.ss.android.socialbase.downloader.ae.r rVar = this.xt.get(i);
        if (rVar != null && (cwVarJ = rVar.j()) != null) {
            cwVarJ.vl(true);
            j(rVar);
        }
    }

    public synchronized boolean m(int i) {
        com.ss.android.socialbase.downloader.ae.r rVar = this.xt.get(i);
        if (rVar != null) {
            com.ss.android.socialbase.downloader.ae.cw cwVarJ = rVar.j();
            if (cwVarJ != null) {
                cwVarJ.up(false);
            }
            j(rVar);
        } else {
            ae(i);
        }
        return true;
    }

    public synchronized tj oq(int i) {
        com.ss.android.socialbase.downloader.ae.r rVar = this.xt.get(i);
        if (rVar != null) {
            return rVar.ws();
        }
        com.ss.android.socialbase.downloader.ae.r rVar2 = this.cw.get(i);
        if (rVar2 != null) {
            return rVar2.ws();
        }
        com.ss.android.socialbase.downloader.ae.r rVar3 = this.r.get(i);
        if (rVar3 != null) {
            return rVar3.ws();
        }
        com.ss.android.socialbase.downloader.ae.r rVar4 = this.up.get(i);
        if (rVar4 != null) {
            return rVar4.ws();
        }
        com.ss.android.socialbase.downloader.ae.r rVar5 = this.m.get(i);
        if (rVar5 == null) {
            return null;
        }
        return rVar5.ws();
    }

    public synchronized boolean qv(int i) {
        com.ss.android.socialbase.downloader.ae.cw cwVarJ;
        com.ss.android.socialbase.downloader.ae.r rVar = this.up.get(i);
        if (rVar != null && (cwVarJ = rVar.j()) != null) {
            if (cwVarJ.o()) {
                j(rVar, false);
            }
            return true;
        }
        com.ss.android.socialbase.downloader.ae.cw cwVarXt = this.qv.xt(i);
        if (cwVarXt != null && cwVarXt.o()) {
            j(new com.ss.android.socialbase.downloader.ae.r(cwVarXt), false);
        }
        return false;
    }

    public synchronized com.ss.android.socialbase.downloader.ae.cw r(int i) {
        com.ss.android.socialbase.downloader.ae.cw cwVarXt;
        com.ss.android.socialbase.downloader.ae.r rVar;
        cwVarXt = this.qv.xt(i);
        if (cwVarXt == null && (rVar = this.xt.get(i)) != null) {
            cwVarXt = rVar.j();
        }
        return cwVarXt;
    }

    public synchronized wq tl(int i) {
        com.ss.android.socialbase.downloader.ae.r rVar = this.xt.get(i);
        if (rVar != null) {
            return rVar.qv();
        }
        com.ss.android.socialbase.downloader.ae.r rVar2 = this.cw.get(i);
        if (rVar2 != null) {
            return rVar2.qv();
        }
        com.ss.android.socialbase.downloader.ae.r rVar3 = this.r.get(i);
        if (rVar3 != null) {
            return rVar3.qv();
        }
        com.ss.android.socialbase.downloader.ae.r rVar4 = this.up.get(i);
        if (rVar4 != null) {
            return rVar4.qv();
        }
        com.ss.android.socialbase.downloader.ae.r rVar5 = this.m.get(i);
        if (rVar5 == null) {
            return null;
        }
        return rVar5.qv();
    }

    public synchronized boolean up(int i) {
        com.ss.android.socialbase.downloader.m.j.xt("AbsDownloadEngine", "pause id=".concat(String.valueOf(i)));
        com.ss.android.socialbase.downloader.ae.cw cwVarXt = this.qv.xt(i);
        if (cwVarXt != null && cwVarXt.i() == 11) {
            return false;
        }
        synchronized (this.xt) {
            xt(i);
        }
        if (cwVarXt == null) {
            com.ss.android.socialbase.downloader.ae.r rVar = this.xt.get(i);
            if (rVar != null) {
                new com.ss.android.socialbase.downloader.downloader.m(rVar, this.j).r();
                return true;
            }
        } else {
            j(cwVarXt);
            if (cwVarXt.i() == 1) {
                com.ss.android.socialbase.downloader.ae.r rVar2 = this.xt.get(i);
                if (rVar2 != null) {
                    new com.ss.android.socialbase.downloader.downloader.m(rVar2, this.j).r();
                    return true;
                }
            } else if (com.ss.android.socialbase.downloader.xt.m.xt(cwVarXt.i())) {
                cwVarXt.r(-2);
                return true;
            }
        }
        return false;
    }

    public synchronized boolean vl(int i) {
        com.ss.android.socialbase.downloader.ae.cw cwVarJ;
        com.ss.android.socialbase.downloader.ae.r rVar = this.m.get(i);
        if (rVar == null || (cwVarJ = rVar.j()) == null) {
            return false;
        }
        if (cwVarJ.el()) {
            j(rVar);
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0011, code lost:
    
        if (r1.r.get(r2) != null) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized boolean ws(int r2) {
        /*
            r1 = this;
            monitor-enter(r1)
            if (r2 == 0) goto L19
            android.util.SparseArray<com.ss.android.socialbase.downloader.ae.r> r0 = r1.xt     // Catch: java.lang.Throwable -> L16
            java.lang.Object r0 = r0.get(r2)     // Catch: java.lang.Throwable -> L16
            if (r0 != 0) goto L13
            android.util.SparseArray<com.ss.android.socialbase.downloader.ae.r> r0 = r1.r     // Catch: java.lang.Throwable -> L16
            java.lang.Object r2 = r0.get(r2)     // Catch: java.lang.Throwable -> L16
            if (r2 == 0) goto L19
        L13:
            monitor-exit(r1)
            r2 = 1
            return r2
        L16:
            r2 = move-exception
            monitor-exit(r1)
            throw r2
        L19:
            monitor-exit(r1)
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.downloader.impls.j.ws(int):boolean");
    }

    protected abstract void xt(int i);

    private void xt(com.ss.android.socialbase.downloader.ae.r rVar) {
        int iVl = rVar.vl();
        if (iVl == 0 && rVar.jy()) {
            iVl = rVar.mi();
        }
        if (iVl == 0) {
            return;
        }
        SparseArray<com.ss.android.socialbase.downloader.ae.r> sparseArray = this.ae.get(rVar.i());
        if (sparseArray == null) {
            sparseArray = new SparseArray<>();
            this.ae.put(rVar.i(), sparseArray);
        }
        com.ss.android.socialbase.downloader.m.j.xt("AbsDownloadEngine", "tryCacheSameTaskWithListenerHashCode id:" + rVar.i() + " listener hasCode:" + iVl);
        sparseArray.put(iVl, rVar);
    }

    private void j(com.ss.android.socialbase.downloader.ae.r rVar, boolean z) {
        com.ss.android.socialbase.downloader.ae.cw cwVarJ;
        int i;
        com.ss.android.socialbase.downloader.ae.cw cwVarJ2;
        com.ss.android.socialbase.downloader.ae.r rVarRemove;
        if (rVar == null || (cwVarJ = rVar.j()) == null) {
            return;
        }
        if (cwVarJ.yu()) {
            com.ss.android.socialbase.downloader.tl.j.j(rVar.up(), cwVarJ, new com.ss.android.socialbase.downloader.up.j(1003, "downloadInfo is Invalid, url is " + cwVarJ.oq() + " name is " + cwVarJ.tl() + " savePath is " + cwVarJ.qv()), cwVarJ.i());
            return;
        }
        boolean z2 = false;
        if (com.ss.android.socialbase.downloader.jy.j.j(cwVarJ.ae()).j("no_net_opt", 0) == 1 && !com.ss.android.socialbase.downloader.az.m.cw(com.ss.android.socialbase.downloader.downloader.cw.nd()) && !cwVarJ.fz()) {
            new com.ss.android.socialbase.downloader.downloader.m(rVar, this.j).j(new com.ss.android.socialbase.downloader.up.j(1049, "network_not_available"));
            return;
        }
        int iAe = cwVarJ.ae();
        if (z) {
            j(cwVarJ);
        }
        if (this.r.get(iAe) != null) {
            this.r.remove(iAe);
        }
        if (this.cw.get(iAe) != null) {
            this.cw.remove(iAe);
        }
        if (this.up.get(iAe) != null) {
            this.up.remove(iAe);
        }
        if (this.m.get(iAe) != null) {
            this.m.remove(iAe);
        }
        if (j(iAe) && !cwVarJ.el()) {
            com.ss.android.socialbase.downloader.m.j.xt("AbsDownloadEngine", "another task with same id is downloading when tryDownload");
            rVar.w();
            com.ss.android.socialbase.downloader.tl.j.j(rVar.up(), cwVarJ, new com.ss.android.socialbase.downloader.up.j(1003, "downloadInfo is isDownloading and addListenerToSameTask is false"), cwVarJ.i());
            return;
        }
        com.ss.android.socialbase.downloader.m.j.xt("AbsDownloadEngine", "no downloading task :".concat(String.valueOf(iAe)));
        if (cwVarJ.el()) {
            cwVarJ.j(com.ss.android.socialbase.downloader.xt.j.ASYNC_HANDLE_RESTART);
        }
        if (com.ss.android.socialbase.downloader.az.j.j(32768) && (rVarRemove = this.tl.remove(Integer.valueOf(iAe))) != null) {
            rVar.j(rVarRemove);
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        com.ss.android.socialbase.downloader.ae.r rVar2 = this.xt.get(iAe);
        if (rVar2 == null || (cwVarJ2 = rVar2.j()) == null) {
            i = 0;
        } else {
            i = cwVarJ2.i();
            if (com.ss.android.socialbase.downloader.xt.m.xt(i)) {
                z2 = true;
            }
        }
        com.ss.android.socialbase.downloader.m.j.xt("AbsDownloadEngine", "can add listener " + z2 + " , oldTaskStatus is :" + i);
        if (z2) {
            rVar.w();
            return;
        }
        xt(rVar);
        this.xt.put(iAe, rVar);
        this.g.put(iAe, Long.valueOf(jUptimeMillis));
        j(iAe, rVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void r(int i, boolean z) {
        com.ss.android.socialbase.downloader.m.j.xt("AbsDownloadEngine", "clearDownloadDataInSubThread::id=" + i + " deleteTargetFile=" + z);
        try {
            com.ss.android.socialbase.downloader.ae.cw cwVarXt = this.qv.xt(i);
            if (cwVarXt != null) {
                if (z) {
                    com.ss.android.socialbase.downloader.az.m.j(cwVarXt);
                } else {
                    com.ss.android.socialbase.downloader.az.m.cw(cwVarXt.vl(), cwVarXt.jy());
                }
                cwVarXt.ot();
            }
            try {
                this.qv.m(i);
            } catch (SQLiteException e) {
                com.bytedance.sdk.component.utils.vl.j(e);
            }
            j(i, 0, -4);
            if (this.r.get(i) != null) {
                this.r.remove(i);
            }
            if (this.cw.get(i) != null) {
                this.cw.remove(i);
            }
            this.tl.remove(Integer.valueOf(i));
            com.ss.android.socialbase.downloader.jy.j.xt(i);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.j(th);
        }
    }

    public synchronized void xt(List<String> list) {
        com.ss.android.socialbase.downloader.ae.cw cwVarJ;
        try {
            if (com.ss.android.socialbase.downloader.az.m.xt(com.ss.android.socialbase.downloader.downloader.cw.nd())) {
                for (int i = 0; i < this.xt.size(); i++) {
                    com.ss.android.socialbase.downloader.ae.r rVar = this.xt.get(this.xt.keyAt(i));
                    if (rVar != null && (cwVarJ = rVar.j()) != null && cwVarJ.xw() != null && list.contains(cwVarJ.xw()) && xt(cwVarJ)) {
                        cwVarJ.xt(true);
                        cwVarJ.cw(true);
                        j(rVar);
                        cwVarJ.up(true);
                        mi miVarXt = com.ss.android.socialbase.downloader.downloader.ae.xt(com.ss.android.socialbase.downloader.downloader.cw.nd()).xt();
                        if (miVarXt != null) {
                            miVarXt.j(cwVarJ, 5, 2);
                        }
                    }
                }
                return;
            }
            return;
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
    }

    public void cw(final int i, final boolean z) {
        com.ss.android.socialbase.downloader.ae.cw cwVarXt = this.qv.xt(i);
        if (cwVarXt != null) {
            j(cwVarXt);
        }
        this.j.post(new Runnable() { // from class: com.ss.android.socialbase.downloader.impls.j.4
            @Override // java.lang.Runnable
            public void run() {
                com.ss.android.socialbase.downloader.notification.xt.j().m(i);
            }
        });
        com.ss.android.socialbase.downloader.downloader.cw.j(new Runnable() { // from class: com.ss.android.socialbase.downloader.impls.j.5
            @Override // java.lang.Runnable
            public void run() {
                j.this.cw(i);
                j.this.up(i, z);
            }
        }, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void up(int i, boolean z) {
        try {
            com.ss.android.socialbase.downloader.ae.cw cwVarXt = this.qv.xt(i);
            if (cwVarXt != null) {
                com.ss.android.socialbase.downloader.az.m.j(cwVarXt, z);
                cwVarXt.ot();
            }
            try {
                this.qv.r(i);
                this.qv.j(cwVarXt);
            } catch (SQLiteException e) {
                com.bytedance.sdk.component.utils.vl.j(e);
            }
            if (this.r.get(i) != null) {
                this.r.remove(i);
            }
            if (this.cw.get(i) != null) {
                this.cw.remove(i);
            }
            this.tl.remove(Integer.valueOf(i));
            com.ss.android.socialbase.downloader.jy.j.xt(i);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.j(th);
        }
    }

    private boolean xt(com.ss.android.socialbase.downloader.ae.cw cwVar) {
        if (cwVar != null && cwVar.sm()) {
            return cwVar.qb();
        }
        return false;
    }

    public void xt() {
        List<Integer> listJ = j();
        if (listJ == null) {
            return;
        }
        Iterator<Integer> it = listJ.iterator();
        while (it.hasNext()) {
            up(it.next().intValue());
        }
    }

    public void xt(final int i, final boolean z) {
        com.ss.android.socialbase.downloader.ae.cw cwVarXt = this.qv.xt(i);
        if (cwVarXt != null) {
            j(cwVarXt);
        }
        this.j.post(new Runnable() { // from class: com.ss.android.socialbase.downloader.impls.j.2
            @Override // java.lang.Runnable
            public void run() {
                com.ss.android.socialbase.downloader.notification.xt.j().m(i);
            }
        });
        com.ss.android.socialbase.downloader.downloader.cw.j(new Runnable() { // from class: com.ss.android.socialbase.downloader.impls.j.3
            @Override // java.lang.Runnable
            public void run() {
                com.ss.android.socialbase.downloader.ae.r rVarAz;
                if (j.this.cw(i) == null && (rVarAz = j.this.az(i)) != null) {
                    com.ss.android.socialbase.downloader.ae.cw cwVarJ = rVarAz.j();
                    SparseArray<a> sparseArrayJ = rVarAz.j(com.ss.android.socialbase.downloader.xt.tl.SUB);
                    if (sparseArrayJ != null) {
                        synchronized (sparseArrayJ) {
                            for (int i2 = 0; i2 < sparseArrayJ.size(); i2++) {
                                a aVar = sparseArrayJ.get(sparseArrayJ.keyAt(i2));
                                if (aVar != null) {
                                    aVar.m(cwVarJ);
                                }
                            }
                        }
                    }
                }
                j.this.r(i, z);
            }
        }, false);
    }

    public synchronized void xt(int i, int i2, a aVar, com.ss.android.socialbase.downloader.xt.tl tlVar, boolean z) {
        j(i, i2, aVar, tlVar, z, true);
    }

    public List<com.ss.android.socialbase.downloader.ae.cw> xt(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Iterator<Integer> it = j().iterator();
        ArrayList arrayList = new ArrayList();
        while (it.hasNext()) {
            com.ss.android.socialbase.downloader.ae.cw cwVarR = r(it.next().intValue());
            if (cwVarR != null && str.equals(cwVarR.xw())) {
                arrayList.add(cwVarR);
            }
        }
        return arrayList;
    }

    public synchronized void j(com.ss.android.socialbase.downloader.ae.r rVar) {
        if (rVar == null) {
            return;
        }
        com.ss.android.socialbase.downloader.ae.cw cwVarJ = rVar.j();
        if (cwVarJ == null) {
            return;
        }
        cwVarJ.up(false);
        if (cwVarJ.w() != com.ss.android.socialbase.downloader.xt.ae.ENQUEUE_NONE) {
            cw(rVar);
        } else {
            j(rVar, true);
        }
    }

    public void xt(int i, long j) {
        com.ss.android.socialbase.downloader.ae.cw cwVarXt = this.qv.xt(i);
        if (cwVarXt != null) {
            cwVarXt.qv(j);
        }
        j(i, j);
    }

    public synchronized List<com.ss.android.socialbase.downloader.ae.cw> j(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        List<com.ss.android.socialbase.downloader.ae.cw> listJ = this.qv.j(str);
        if (listJ != null && !listJ.isEmpty()) {
            return listJ;
        }
        ArrayList arrayList = new ArrayList();
        int size = this.xt.size();
        for (int i = 0; i < size; i++) {
            com.ss.android.socialbase.downloader.ae.r rVarValueAt = this.xt.valueAt(i);
            if (rVarValueAt != null && rVarValueAt.j() != null && str.equals(rVarValueAt.j().oq())) {
                arrayList.add(rVarValueAt.j());
            }
        }
        return arrayList;
    }

    public synchronized boolean j(int i, boolean z) {
        com.ss.android.socialbase.downloader.ae.r rVarAz = this.xt.get(i);
        if (rVarAz == null && com.ss.android.socialbase.downloader.az.j.j(65536)) {
            rVarAz = az(i);
        }
        if (rVarAz != null) {
            if (!com.ss.android.socialbase.downloader.jy.j.j(i).xt("fix_on_cancel_call_twice", true)) {
                new com.ss.android.socialbase.downloader.downloader.m(rVarAz, this.j).cw();
            }
            final com.ss.android.socialbase.downloader.ae.cw cwVarJ = rVarAz.j();
            final SparseArray<a> sparseArrayJ = rVarAz.j(com.ss.android.socialbase.downloader.xt.tl.MAIN);
            final SparseArray<a> sparseArrayJ2 = rVarAz.j(com.ss.android.socialbase.downloader.xt.tl.NOTIFICATION);
            this.j.post(new Runnable() { // from class: com.ss.android.socialbase.downloader.impls.j.1
                @Override // java.lang.Runnable
                public void run() {
                    SparseArray sparseArray;
                    SparseArray sparseArray2 = sparseArrayJ;
                    if (sparseArray2 != null) {
                        synchronized (sparseArray2) {
                            for (int i2 = 0; i2 < sparseArrayJ.size(); i2++) {
                                a aVar = (a) sparseArrayJ.get(sparseArrayJ.keyAt(i2));
                                if (aVar != null) {
                                    aVar.m(cwVarJ);
                                }
                            }
                        }
                    }
                    com.ss.android.socialbase.downloader.ae.cw cwVar = cwVarJ;
                    if (cwVar == null || !cwVar.oy() || (sparseArray = sparseArrayJ2) == null) {
                        return;
                    }
                    synchronized (sparseArray) {
                        for (int i3 = 0; i3 < sparseArrayJ2.size(); i3++) {
                            a aVar2 = (a) sparseArrayJ2.get(sparseArrayJ2.keyAt(i3));
                            if (aVar2 != null) {
                                aVar2.m(cwVarJ);
                            }
                        }
                    }
                }
            });
        }
        com.ss.android.socialbase.downloader.ae.cw cwVarXt = this.qv.xt(i);
        if (com.ss.android.socialbase.downloader.az.j.j(65536)) {
            if (cwVarXt != null) {
                cwVarXt.r(-4);
            }
        } else if (cwVarXt != null && com.ss.android.socialbase.downloader.xt.m.xt(cwVarXt.i())) {
            cwVarXt.r(-4);
        }
        xt(i, z);
        return true;
    }

    private void j(com.ss.android.socialbase.downloader.ae.cw cwVar) {
        if (cwVar != null) {
            try {
                if (cwVar.i() == 7 || cwVar.rs() != com.ss.android.socialbase.downloader.xt.g.DELAY_RETRY_NONE) {
                    cwVar.r(5);
                    cwVar.j(com.ss.android.socialbase.downloader.xt.g.DELAY_RETRY_NONE);
                    com.ss.android.socialbase.downloader.m.j.xt("AbsDownloadEngine", "cancelAlarm");
                }
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.vl.j(th);
            }
        }
    }

    public synchronized void j(int i, h hVar) {
        com.ss.android.socialbase.downloader.ae.r rVar = this.xt.get(i);
        if (rVar != null) {
            rVar.xt(hVar);
        }
    }

    public synchronized void j(List<String> list) {
        com.ss.android.socialbase.downloader.ae.cw cwVarJ;
        try {
            boolean zXt = com.ss.android.socialbase.downloader.az.j.j(1048576) ? com.ss.android.socialbase.downloader.az.m.xt(com.ss.android.socialbase.downloader.downloader.cw.nd()) : true;
            for (int i = 0; i < this.r.size(); i++) {
                com.ss.android.socialbase.downloader.ae.r rVar = this.r.get(this.r.keyAt(i));
                if (rVar != null && (cwVarJ = rVar.j()) != null && cwVarJ.xw() != null && list.contains(cwVarJ.xw()) && (!cwVarJ.x() || zXt)) {
                    cwVarJ.xt(true);
                    cwVarJ.cw(true);
                    j(rVar);
                }
            }
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
    }

    public synchronized void j(int i, int i2, a aVar, com.ss.android.socialbase.downloader.xt.tl tlVar, boolean z) {
        com.ss.android.socialbase.downloader.ae.r rVarAz = az(i);
        if (rVarAz == null) {
            rVarAz = this.tl.get(Integer.valueOf(i));
        }
        if (rVarAz != null) {
            rVarAz.j(i2, aVar, tlVar, z);
        }
    }

    public synchronized void j(int i, int i2, final a aVar, com.ss.android.socialbase.downloader.xt.tl tlVar, boolean z, boolean z2) {
        com.ss.android.socialbase.downloader.ae.cw cwVarXt;
        com.ss.android.socialbase.downloader.ae.r rVarAz = az(i);
        if (rVarAz != null) {
            rVarAz.xt(i2, aVar, tlVar, z);
            final com.ss.android.socialbase.downloader.ae.cw cwVarJ = rVarAz.j();
            if (z2 && cwVarJ != null && !j(i) && (tlVar == com.ss.android.socialbase.downloader.xt.tl.MAIN || tlVar == com.ss.android.socialbase.downloader.xt.tl.NOTIFICATION)) {
                if (tlVar != com.ss.android.socialbase.downloader.xt.tl.NOTIFICATION || cwVarJ.oy()) {
                    this.j.post(new Runnable() { // from class: com.ss.android.socialbase.downloader.impls.j.6
                        @Override // java.lang.Runnable
                        public void run() {
                            if (aVar != null) {
                                if (cwVarJ.i() == -3) {
                                    aVar.up(cwVarJ);
                                } else if (cwVarJ.i() == -1) {
                                    aVar.j(cwVarJ, new com.ss.android.socialbase.downloader.up.j(1000, "try add listener for failed task"));
                                }
                            }
                        }
                    });
                }
            }
            return;
        }
        if (com.ss.android.socialbase.downloader.az.j.j(32768) && (cwVarXt = this.qv.xt(i)) != null && cwVarXt.i() != -3) {
            com.ss.android.socialbase.downloader.ae.r rVar = this.tl.get(Integer.valueOf(i));
            if (rVar == null) {
                rVar = new com.ss.android.socialbase.downloader.ae.r(cwVarXt);
                this.tl.put(Integer.valueOf(i), rVar);
            }
            rVar.xt(i2, aVar, tlVar, z);
        }
    }

    private void j(int i, com.ss.android.socialbase.downloader.up.j jVar, com.ss.android.socialbase.downloader.ae.r rVar) {
        if (rVar != null) {
            com.ss.android.socialbase.downloader.ae.cw cwVarJ = rVar.j();
            SparseArray<a> sparseArrayJ = rVar.j(com.ss.android.socialbase.downloader.xt.tl.MAIN);
            SparseArray<a> sparseArrayJ2 = rVar.j(com.ss.android.socialbase.downloader.xt.tl.NOTIFICATION);
            boolean z = rVar.az() || cwVarJ.qe();
            com.ss.android.socialbase.downloader.az.cw.j(i, sparseArrayJ, true, cwVarJ, jVar);
            com.ss.android.socialbase.downloader.az.cw.j(i, sparseArrayJ2, z, cwVarJ, jVar);
        }
    }

    private void j(int i, int i2) {
        com.ss.android.socialbase.downloader.m.j.xt("AbsDownloadEngine", "removeTask id: " + i + " listener hasCode: " + i2);
        if (i2 == 0) {
            this.xt.remove(i);
            this.ae.remove(i);
            return;
        }
        SparseArray<com.ss.android.socialbase.downloader.ae.r> sparseArray = this.ae.get(i);
        if (sparseArray != null) {
            sparseArray.remove(i2);
            com.ss.android.socialbase.downloader.m.j.xt("AbsDownloadEngine", "after downloadTaskWithListenerMap removeTask taskArray.size: " + sparseArray.size());
            if (sparseArray.size() == 0) {
                this.xt.remove(i);
                this.ae.remove(i);
                return;
            }
            return;
        }
        this.xt.remove(i);
    }

    public synchronized void j(int i, int i2, int i3) {
        if (i3 != -7) {
            if (i3 != -6) {
                if (i3 == -4) {
                    j(i, i2);
                } else if (i3 == -3) {
                    this.cw.put(i, this.xt.get(i));
                    j(i, i2);
                } else if (i3 != -1) {
                    if (i3 != 7) {
                        if (i3 == 8) {
                            com.ss.android.socialbase.downloader.ae.r rVar = this.xt.get(i);
                            if (rVar != null && this.m.get(i) == null) {
                                this.m.put(i, rVar);
                            }
                        }
                        return;
                    }
                    com.ss.android.socialbase.downloader.ae.r rVar2 = this.xt.get(i);
                    if (rVar2 != null) {
                        if (this.up.get(i) == null) {
                            this.up.put(i, rVar2);
                        }
                        j(i, i2);
                    }
                    av(i);
                    return;
                }
                av(i);
                return;
            }
            this.cw.put(i, this.xt.get(i));
            j(i, i2);
            return;
        }
        com.ss.android.socialbase.downloader.ae.r rVar3 = this.xt.get(i);
        if (rVar3 != null) {
            if (this.r.get(i) == null) {
                this.r.put(i, rVar3);
            }
            j(i, i2);
        }
        av(i);
    }

    @Override // com.ss.android.socialbase.downloader.ws.tl.j
    public void j(Message message) {
        int i = message.arg1;
        int i2 = message.arg2;
        com.ss.android.socialbase.downloader.m.j.xt("AbsDownloadEngine", "handleMsg id: " + i + " listener hasCode: " + i2);
        Object obj = message.obj;
        com.ss.android.socialbase.downloader.ae.r rVar = null;
        com.ss.android.socialbase.downloader.up.j jVar = obj instanceof Exception ? (com.ss.android.socialbase.downloader.up.j) obj : null;
        synchronized (this) {
            if (i2 == 0) {
                rVar = this.xt.get(i);
            } else {
                SparseArray<com.ss.android.socialbase.downloader.ae.r> sparseArray = this.ae.get(i);
                if (sparseArray != null) {
                    rVar = sparseArray.get(i2);
                }
            }
            if (rVar == null) {
                return;
            }
            j(message.what, jVar, rVar);
            j(i, i2, message.what);
        }
    }
}
