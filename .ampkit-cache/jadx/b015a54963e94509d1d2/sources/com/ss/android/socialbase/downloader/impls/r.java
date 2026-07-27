package com.ss.android.socialbase.downloader.impls;

import android.database.sqlite.SQLiteException;
import android.os.Build;
import android.os.Looper;
import android.os.Message;
import android.util.SparseArray;
import com.bytedance.android.live.base.api.push.model.PushUIConfig;
import com.ss.android.socialbase.downloader.downloader.cw;
import com.ss.android.socialbase.downloader.downloader.tj;
import com.ss.android.socialbase.downloader.ws.tl;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class r implements com.ss.android.socialbase.downloader.downloader.vl {
    private volatile boolean cw;
    private com.ss.android.socialbase.downloader.ws.tl m;
    private volatile boolean r;
    private tj xt;
    private tl.j up = new tl.j() { // from class: com.ss.android.socialbase.downloader.impls.r.1
        @Override // com.ss.android.socialbase.downloader.ws.tl.j
        public void j(Message message) {
            if (message.what == 1) {
                com.ss.android.socialbase.downloader.downloader.cw.qv().execute(new Runnable() { // from class: com.ss.android.socialbase.downloader.impls.r.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            r.this.g();
                        } catch (Exception e) {
                            com.bytedance.sdk.component.utils.vl.j(e);
                        }
                    }
                });
            }
        }
    };
    private final qv j = new qv();

    public r() {
        this.m = null;
        if (com.ss.android.socialbase.downloader.jy.j.cw().j("fix_sigbus_downloader_db") && !com.ss.android.socialbase.downloader.az.m.j() && com.ss.android.socialbase.downloader.downloader.cw.hl()) {
            this.xt = com.ss.android.socialbase.downloader.downloader.cw.b().j(new cw.j.InterfaceC0612j() { // from class: com.ss.android.socialbase.downloader.impls.r.2
                @Override // com.ss.android.socialbase.downloader.downloader.cw.j.InterfaceC0612j
                public void j() {
                    r.this.xt = new com.ss.android.socialbase.downloader.cw.up();
                    com.bytedance.sdk.component.utils.vl.r("DefaultDownloadCache", "rebind error,use backup sqlDownloadCache");
                }
            });
        } else {
            this.xt = new com.ss.android.socialbase.downloader.cw.up();
        }
        this.cw = false;
        this.m = new com.ss.android.socialbase.downloader.ws.tl(Looper.getMainLooper(), this.up);
        ae();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void oq() {
        synchronized (this) {
            this.cw = true;
            notifyAll();
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public com.ss.android.socialbase.downloader.ae.cw ae(int i) {
        com.ss.android.socialbase.downloader.ae.cw cwVarAe = this.j.ae(i);
        cw(cwVarAe);
        return cwVarAe;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public List<com.ss.android.socialbase.downloader.ae.cw> cw(String str) {
        return this.j.cw(str);
    }

    public void g() {
        List<String> listJ;
        ArrayList arrayList;
        com.ss.android.socialbase.downloader.ae.cw cwVar;
        com.ss.android.socialbase.downloader.ae.cw cwVar2;
        if (this.cw) {
            if (this.r) {
                com.ss.android.socialbase.downloader.m.j.xt("DefaultDownloadCache", "resumeUnCompleteTask: has resumed, return!!!");
                return;
            }
            this.r = true;
            if (com.ss.android.socialbase.downloader.az.m.j()) {
                com.ss.android.socialbase.downloader.downloader.ws wsVarV = com.ss.android.socialbase.downloader.downloader.cw.v();
                if (wsVarV != null) {
                    listJ = wsVarV.j();
                    arrayList = (listJ == null || listJ.isEmpty()) ? null : new ArrayList();
                } else {
                    listJ = null;
                    arrayList = null;
                }
                SparseArray sparseArray = new SparseArray();
                synchronized (this) {
                    SparseArray<com.ss.android.socialbase.downloader.ae.cw> sparseArrayJ = this.j.j();
                    for (int i = 0; i < sparseArrayJ.size(); i++) {
                        int iKeyAt = sparseArrayJ.keyAt(i);
                        if (iKeyAt != 0 && (cwVar2 = sparseArrayJ.get(iKeyAt)) != null) {
                            sparseArray.put(iKeyAt, cwVar2);
                        }
                    }
                }
                if (sparseArray.size() == 0) {
                    return;
                }
                for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                    int iKeyAt2 = sparseArray.keyAt(i2);
                    if (iKeyAt2 != 0 && (cwVar = (com.ss.android.socialbase.downloader.ae.cw) sparseArray.get(iKeyAt2)) != null) {
                        int iV = cwVar.v();
                        int iCb = cwVar.cb();
                        if (iCb > 0 && iCb <= 11) {
                            com.ss.android.socialbase.downloader.tl.j.j(com.ss.android.socialbase.downloader.downloader.cw.m(), cwVar, (com.ss.android.socialbase.downloader.up.j) null, -5);
                        }
                        if (listJ != null && arrayList != null && cwVar.xw() != null && listJ.contains(cwVar.xw()) && (com.ss.android.socialbase.downloader.jy.j.j(cwVar.ae()).xt("enable_notification_ui") >= 2 || iV != -2 || cwVar.qb())) {
                            cwVar.up(false);
                            arrayList.add(cwVar);
                        }
                    }
                }
                if (wsVarV == null || arrayList == null || arrayList.isEmpty()) {
                    return;
                }
                wsVarV.j(arrayList, 1);
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public void jy(int i) {
        this.j.jy(i);
        this.xt.jy(i);
    }

    public tj m() {
        return this.xt;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public boolean r() {
        return this.cw;
    }

    public void tl() {
        this.m.sendMessageDelayed(this.m.obtainMessage(1), com.ss.android.socialbase.downloader.jy.j.cw().j("task_resume_delay") ? 4000L : Build.VERSION.SDK_INT >= 23 ? 1000L : PushUIConfig.dismissTime);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public boolean up() {
        if (this.cw) {
            return true;
        }
        synchronized (this) {
            if (!this.cw) {
                com.ss.android.socialbase.downloader.m.j.r("DefaultDownloadCache", "ensureDownloadCacheSyncSuccess: waiting start!!!!");
                try {
                    wait(PushUIConfig.dismissTime);
                } catch (InterruptedException e) {
                    com.bytedance.sdk.component.utils.vl.j(e);
                }
                com.ss.android.socialbase.downloader.m.j.r("DefaultDownloadCache", "ensureDownloadCacheSyncSuccess: waiting end!!!!");
            }
        }
        return this.cw;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public Map<Long, com.ss.android.socialbase.downloader.qv.g> vl(int i) {
        Map<Long, com.ss.android.socialbase.downloader.qv.g> mapVl = this.j.vl(i);
        if (mapVl != null && !mapVl.isEmpty()) {
            return mapVl;
        }
        Map<Long, com.ss.android.socialbase.downloader.qv.g> mapVl2 = this.xt.vl(i);
        this.j.j(i, mapVl2);
        return mapVl2;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public List<com.ss.android.socialbase.downloader.qv.g> ws(int i) {
        List<com.ss.android.socialbase.downloader.qv.g> listWs = this.j.ws(i);
        return (listWs == null || listWs.size() == 0) ? this.xt.ws(i) : listWs;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public List<com.ss.android.socialbase.downloader.ae.xt> cw(int i) {
        return this.j.cw(i);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public boolean m(int i) {
        com.ss.android.socialbase.downloader.downloader.az azVarJ;
        if (!com.ss.android.socialbase.downloader.az.m.xt() || (azVarJ = vl.j(true)) == null) {
            this.xt.m(i);
        } else {
            azVarJ.av(i);
        }
        return this.j.m(i);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public List<com.ss.android.socialbase.downloader.ae.cw> r(String str) {
        return this.j.r(str);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public com.ss.android.socialbase.downloader.ae.cw xt(int i) {
        return this.j.xt(i);
    }

    public void ae() {
        List<com.ss.android.socialbase.downloader.ae.xt> list;
        com.ss.android.socialbase.downloader.ae.cw cwVar;
        com.ss.android.socialbase.downloader.downloader.cw.j(com.ss.android.socialbase.downloader.xt.r.SYNC_START);
        final SparseArray<com.ss.android.socialbase.downloader.ae.cw> sparseArray = new SparseArray<>();
        final SparseArray<List<com.ss.android.socialbase.downloader.ae.xt>> sparseArray2 = new SparseArray<>();
        synchronized (this.j) {
            SparseArray<com.ss.android.socialbase.downloader.ae.cw> sparseArrayJ = this.j.j();
            for (int i = 0; i < sparseArrayJ.size(); i++) {
                int iKeyAt = sparseArrayJ.keyAt(i);
                if (iKeyAt != 0 && (cwVar = sparseArrayJ.get(iKeyAt)) != null) {
                    sparseArray.put(iKeyAt, cwVar);
                }
            }
            SparseArray<List<com.ss.android.socialbase.downloader.ae.xt>> sparseArrayM = this.j.m();
            for (int i2 = 0; i2 < sparseArrayM.size(); i2++) {
                int iKeyAt2 = sparseArrayM.keyAt(i2);
                if (iKeyAt2 != 0 && (list = sparseArrayM.get(iKeyAt2)) != null) {
                    sparseArray2.put(iKeyAt2, new CopyOnWriteArrayList(list));
                }
            }
        }
        this.xt.j(sparseArray, sparseArray2, new com.ss.android.socialbase.downloader.cw.r() { // from class: com.ss.android.socialbase.downloader.impls.r.3
            @Override // com.ss.android.socialbase.downloader.cw.r
            public void j() {
                synchronized (r.this.j) {
                    SparseArray<com.ss.android.socialbase.downloader.ae.cw> sparseArrayJ2 = r.this.j.j();
                    if (sparseArray != null) {
                        for (int i3 = 0; i3 < sparseArray.size(); i3++) {
                            int iKeyAt3 = sparseArray.keyAt(i3);
                            if (iKeyAt3 != 0) {
                                sparseArrayJ2.put(iKeyAt3, (com.ss.android.socialbase.downloader.ae.cw) sparseArray.get(iKeyAt3));
                            }
                        }
                    }
                    SparseArray<List<com.ss.android.socialbase.downloader.ae.xt>> sparseArrayM2 = r.this.j.m();
                    if (sparseArray2 != null) {
                        for (int i4 = 0; i4 < sparseArray2.size(); i4++) {
                            int iKeyAt4 = sparseArray2.keyAt(i4);
                            if (iKeyAt4 != 0) {
                                sparseArrayM2.put(iKeyAt4, (List) sparseArray2.get(iKeyAt4));
                            }
                        }
                    }
                }
                r.this.oq();
                r.this.tl();
                com.ss.android.socialbase.downloader.downloader.cw.j(com.ss.android.socialbase.downloader.xt.r.SYNC_SUCCESS);
            }
        });
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public void cw() {
        try {
            this.j.cw();
        } catch (SQLiteException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
        if (com.ss.android.socialbase.downloader.az.m.xt()) {
            com.ss.android.socialbase.downloader.downloader.az azVarJ = vl.j(true);
            if (azVarJ != null) {
                azVarJ.m();
                return;
            } else {
                this.xt.cw();
                return;
            }
        }
        this.xt.cw();
    }

    public qv j() {
        return this.j;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public void r(int i) {
        this.j.r(i);
        if (com.ss.android.socialbase.downloader.az.m.xt()) {
            com.ss.android.socialbase.downloader.downloader.az azVarJ = vl.j(true);
            if (azVarJ != null) {
                azVarJ.az(i);
                return;
            } else {
                this.xt.r(i);
                return;
            }
        }
        this.xt.r(i);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public List<com.ss.android.socialbase.downloader.ae.cw> xt(String str) {
        return this.j.xt(str);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public List<com.ss.android.socialbase.downloader.ae.cw> j(String str) {
        return this.j.j(str);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public List<com.ss.android.socialbase.downloader.ae.cw> xt() {
        return this.j.xt();
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public void j(com.ss.android.socialbase.downloader.ae.xt xtVar) {
        synchronized (this.j) {
            this.j.j(xtVar);
        }
        if (com.ss.android.socialbase.downloader.az.m.xt()) {
            com.ss.android.socialbase.downloader.downloader.az azVarJ = vl.j(true);
            if (azVarJ != null) {
                azVarJ.j(xtVar);
                return;
            } else {
                this.xt.j(xtVar);
                return;
            }
        }
        this.xt.j(xtVar);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public com.ss.android.socialbase.downloader.ae.cw oq(int i) {
        com.ss.android.socialbase.downloader.ae.cw cwVarOq = this.j.oq(i);
        cw(cwVarOq);
        return cwVarOq;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public com.ss.android.socialbase.downloader.ae.cw tl(int i) {
        com.ss.android.socialbase.downloader.ae.cw cwVarTl = this.j.tl(i);
        cw(cwVarTl);
        return cwVarTl;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public void xt(com.ss.android.socialbase.downloader.ae.xt xtVar) {
        if (com.ss.android.socialbase.downloader.az.m.xt()) {
            com.ss.android.socialbase.downloader.downloader.az azVarJ = vl.j(true);
            if (azVarJ != null) {
                azVarJ.j(xtVar);
                return;
            } else {
                this.xt.j(xtVar);
                return;
            }
        }
        this.xt.j(xtVar);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public com.ss.android.socialbase.downloader.ae.cw r(int i, long j) {
        com.ss.android.socialbase.downloader.ae.cw cwVarR = this.j.r(i, j);
        xt(i, (List<com.ss.android.socialbase.downloader.ae.xt>) null);
        return cwVarR;
    }

    private void cw(com.ss.android.socialbase.downloader.ae.cw cwVar) {
        j(cwVar, true);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public com.ss.android.socialbase.downloader.ae.cw xt(int i, long j) {
        com.ss.android.socialbase.downloader.ae.cw cwVarXt = this.j.xt(i, j);
        xt(i, (List<com.ss.android.socialbase.downloader.ae.xt>) null);
        return cwVarXt;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public com.ss.android.socialbase.downloader.ae.cw cw(int i, long j) {
        com.ss.android.socialbase.downloader.ae.cw cwVarCw = this.j.cw(i, j);
        xt(i, (List<com.ss.android.socialbase.downloader.ae.xt>) null);
        return cwVarCw;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public boolean up(int i) {
        com.ss.android.socialbase.downloader.downloader.az azVarJ;
        try {
            if (com.ss.android.socialbase.downloader.az.m.xt() && (azVarJ = vl.j(true)) != null) {
                azVarJ.ws(i);
            } else {
                this.xt.up(i);
            }
        } catch (SQLiteException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
        return this.j.up(i);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public void xt(com.ss.android.socialbase.downloader.ae.cw cwVar) {
        if (cwVar == null) {
            return;
        }
        this.j.j(cwVar);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public void xt(int i, List<com.ss.android.socialbase.downloader.ae.xt> list) {
        try {
            j(this.j.xt(i));
            if (list == null) {
                list = this.j.cw(i);
            }
            if (com.ss.android.socialbase.downloader.az.m.xt()) {
                com.ss.android.socialbase.downloader.downloader.az azVarJ = vl.j(true);
                if (azVarJ != null) {
                    azVarJ.xt(i, list);
                    return;
                } else {
                    this.xt.xt(i, list);
                    return;
                }
            }
            this.xt.xt(i, list);
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public void j(int i, int i2, long j) {
        this.j.j(i, i2, j);
        if (com.ss.android.socialbase.downloader.az.m.xt()) {
            com.ss.android.socialbase.downloader.downloader.az azVarJ = vl.j(true);
            if (azVarJ != null) {
                azVarJ.j(i, i2, j);
                return;
            } else {
                this.xt.j(i, i2, j);
                return;
            }
        }
        this.xt.j(i, i2, j);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public void j(int i, int i2, int i3, long j) {
        if (com.ss.android.socialbase.downloader.az.m.xt()) {
            com.ss.android.socialbase.downloader.downloader.az azVarJ = vl.j(true);
            if (azVarJ != null) {
                azVarJ.j(i, i2, i3, j);
                return;
            } else {
                this.xt.j(i, i2, i3, j);
                return;
            }
        }
        this.xt.j(i, i2, i3, j);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public void j(int i, int i2, int i3, int i4) {
        if (com.ss.android.socialbase.downloader.az.m.xt()) {
            com.ss.android.socialbase.downloader.downloader.az azVarJ = vl.j(true);
            if (azVarJ != null) {
                azVarJ.j(i, i2, i3, i4);
                return;
            } else {
                this.xt.j(i, i2, i3, i4);
                return;
            }
        }
        this.xt.j(i, i2, i3, i4);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public com.ss.android.socialbase.downloader.ae.cw j(int i, int i2) {
        com.ss.android.socialbase.downloader.ae.cw cwVarJ = this.j.j(i, i2);
        cw(cwVarJ);
        return cwVarJ;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public boolean j(com.ss.android.socialbase.downloader.ae.cw cwVar) {
        if (cwVar == null) {
            return false;
        }
        boolean zJ = this.j.j(cwVar);
        cw(cwVar);
        return zJ;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public com.ss.android.socialbase.downloader.ae.cw j(int i, long j, String str, String str2) {
        com.ss.android.socialbase.downloader.ae.cw cwVarJ = this.j.j(i, j, str, str2);
        cw(cwVarJ);
        return cwVarJ;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public com.ss.android.socialbase.downloader.ae.cw g(int i) {
        com.ss.android.socialbase.downloader.ae.cw cwVarG = this.j.g(i);
        cw(cwVarG);
        return cwVarG;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public com.ss.android.socialbase.downloader.ae.cw j(int i, long j) {
        com.ss.android.socialbase.downloader.ae.cw cwVarJ = this.j.j(i, j);
        j(cwVarJ, false);
        return cwVarJ;
    }

    private void j(com.ss.android.socialbase.downloader.ae.cw cwVar, boolean z) {
        if (cwVar == null) {
            return;
        }
        if (!com.ss.android.socialbase.downloader.az.m.xt()) {
            this.xt.j(cwVar);
            return;
        }
        if (z) {
            com.ss.android.socialbase.downloader.downloader.az azVarJ = vl.j(true);
            if (azVarJ != null) {
                azVarJ.cw(cwVar);
            } else {
                this.xt.j(cwVar);
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public void j(int i, List<com.ss.android.socialbase.downloader.ae.xt> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        this.j.j(i, list);
        if (com.ss.android.socialbase.downloader.az.m.cw()) {
            this.xt.xt(i, list);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public boolean j(int i, Map<Long, com.ss.android.socialbase.downloader.qv.g> map) {
        this.j.j(i, map);
        this.xt.j(i, map);
        return false;
    }
}
