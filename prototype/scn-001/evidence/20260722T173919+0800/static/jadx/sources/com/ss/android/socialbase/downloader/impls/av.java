package com.ss.android.socialbase.downloader.impls;

import android.app.Notification;
import com.ss.android.socialbase.downloader.r.a;
import com.ss.android.socialbase.downloader.r.h;
import com.ss.android.socialbase.downloader.r.n;
import com.ss.android.socialbase.downloader.r.tj;
import com.ss.android.socialbase.downloader.r.wq;
import com.taobao.accs.utl.BaseMonitor;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class av implements com.ss.android.socialbase.downloader.downloader.az {
    private final com.ss.android.socialbase.downloader.downloader.i cw;
    private final j j;
    private final boolean r;
    private final com.ss.android.socialbase.downloader.downloader.vl xt;

    public av() {
        this(false);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public boolean ae(int i) {
        j jVar = this.j;
        if (jVar != null) {
            return jVar.j(i);
        }
        return false;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public boolean av(int i) {
        return this.xt.m(i);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public void az(int i) {
        this.xt.r(i);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public void cw(int i) {
        j jVar = this.j;
        if (jVar != null) {
            jVar.m(i);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public List<com.ss.android.socialbase.downloader.ae.xt> g(int i) {
        return this.xt.cw(i);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public h i(int i) {
        j jVar = this.j;
        if (jVar != null) {
            return jVar.g(i);
        }
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public void j(int i) {
        j jVar = this.j;
        if (jVar != null) {
            jVar.up(i);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public int jy(int i) {
        return com.ss.android.socialbase.downloader.downloader.r.j().j(i);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public int m(int i) {
        com.ss.android.socialbase.downloader.ae.cw cwVarR;
        j jVar = this.j;
        if (jVar == null || (cwVarR = jVar.r(i)) == null) {
            return 0;
        }
        return cwVarR.i();
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public tj mi(int i) {
        j jVar = this.j;
        if (jVar != null) {
            return jVar.oq(i);
        }
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public void oq(int i) {
        j jVar = this.j;
        if (jVar != null) {
            jVar.jy(i);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public void qv(int i) {
        com.ss.android.socialbase.downloader.m.j.j(i);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public void r(int i) {
        j jVar = this.j;
        if (jVar != null) {
            jVar.ae(i);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public void startService() {
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public com.ss.android.socialbase.downloader.ae.cw tl(int i) {
        j jVar = this.j;
        if (jVar != null) {
            return jVar.r(i);
        }
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public long up(int i) {
        com.ss.android.socialbase.downloader.ae.cw cwVarXt;
        com.ss.android.socialbase.downloader.downloader.vl vlVar = this.xt;
        if (vlVar == null || (cwVarXt = vlVar.xt(i)) == null) {
            return 0L;
        }
        int iKj = cwVarXt.kj();
        if (iKj <= 1) {
            return cwVarXt.uq();
        }
        List<com.ss.android.socialbase.downloader.ae.xt> listCw = this.xt.cw(i);
        if (listCw == null || listCw.size() != iKj) {
            return 0L;
        }
        return com.ss.android.socialbase.downloader.az.m.xt(listCw);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public boolean vl(int i) {
        j jVar = this.j;
        if (jVar != null) {
            return jVar.qv(i);
        }
        return false;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public wq w(int i) {
        j jVar = this.j;
        wq wqVarTl = jVar != null ? jVar.tl(i) : null;
        return wqVarTl == null ? com.ss.android.socialbase.downloader.downloader.cw.ed() : wqVarTl;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public boolean ws(int i) {
        return this.xt.up(i);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public boolean xt(int i) {
        j jVar = this.j;
        if (jVar != null) {
            return jVar.ws(i);
        }
        return false;
    }

    public av(boolean z) {
        this.j = com.ss.android.socialbase.downloader.downloader.cw.p();
        this.xt = com.ss.android.socialbase.downloader.downloader.cw.x();
        if (z) {
            this.cw = com.ss.android.socialbase.downloader.downloader.cw.s();
        } else {
            this.cw = com.ss.android.socialbase.downloader.downloader.cw.ch();
        }
        this.r = com.ss.android.socialbase.downloader.jy.j.cw().xt(BaseMonitor.COUNT_SERVICE_ALIVE, false);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public boolean ae() {
        com.ss.android.socialbase.downloader.downloader.i iVar;
        return this.r && (iVar = this.cw) != null && iVar.j();
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public List<com.ss.android.socialbase.downloader.ae.cw> cw(String str) {
        com.ss.android.socialbase.downloader.downloader.vl vlVar = this.xt;
        if (vlVar != null) {
            return vlVar.cw(str);
        }
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public void j(int i, boolean z) {
        j jVar = this.j;
        if (jVar != null) {
            jVar.j(i, z);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public List<com.ss.android.socialbase.downloader.ae.cw> r() {
        com.ss.android.socialbase.downloader.downloader.vl vlVar = this.xt;
        if (vlVar != null) {
            return vlVar.xt();
        }
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public List<com.ss.android.socialbase.downloader.ae.cw> xt(String str) {
        com.ss.android.socialbase.downloader.downloader.vl vlVar = this.xt;
        if (vlVar != null) {
            return vlVar.xt(str);
        }
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public void m() {
        this.xt.cw();
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public boolean cw() {
        return com.ss.android.socialbase.downloader.downloader.cw.rh();
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public void j() {
        j jVar = this.j;
        if (jVar != null) {
            jVar.xt();
        }
    }

    public void r(int i, boolean z) {
        j jVar = this.j;
        if (jVar != null) {
            jVar.cw(i, z);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public void xt(List<String> list) {
        j jVar = this.j;
        if (jVar != null) {
            jVar.xt(list);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public void cw(int i, boolean z) {
        com.ss.android.socialbase.downloader.downloader.r.j().j(i, z);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public boolean cw(com.ss.android.socialbase.downloader.ae.cw cwVar) {
        return this.xt.j(cwVar);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public void j(List<String> list) {
        j jVar = this.j;
        if (jVar != null) {
            jVar.j(list);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public List<com.ss.android.socialbase.downloader.ae.cw> r(String str) {
        com.ss.android.socialbase.downloader.downloader.vl vlVar = this.xt;
        if (vlVar != null) {
            return vlVar.r(str);
        }
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public com.ss.android.socialbase.downloader.ae.cw xt(String str, String str2) {
        return tl(com.ss.android.socialbase.downloader.downloader.cw.j(str, str2));
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public List<com.ss.android.socialbase.downloader.ae.cw> up(String str) {
        j jVar = this.j;
        if (jVar != null) {
            return jVar.xt(str);
        }
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public List<com.ss.android.socialbase.downloader.ae.cw> j(String str) {
        j jVar = this.j;
        if (jVar != null) {
            return jVar.j(str);
        }
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public void xt(int i, boolean z) {
        j jVar = this.j;
        if (jVar != null) {
            jVar.xt(i, z);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public boolean up() {
        return this.xt.r();
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public int j(String str, String str2) {
        return com.ss.android.socialbase.downloader.downloader.cw.j(str, str2);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public void xt(int i, int i2, a aVar, com.ss.android.socialbase.downloader.xt.tl tlVar, boolean z) {
        j jVar = this.j;
        if (jVar != null) {
            jVar.j(i, i2, aVar, tlVar, z);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public void j(int i, int i2, a aVar, com.ss.android.socialbase.downloader.xt.tl tlVar, boolean z) {
        j jVar = this.j;
        if (jVar != null) {
            jVar.xt(i, i2, aVar, tlVar, z);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public boolean xt() {
        com.ss.android.socialbase.downloader.downloader.i iVar = this.cw;
        if (iVar != null) {
            return iVar.xt();
        }
        return false;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public void j(int i, int i2, a aVar, com.ss.android.socialbase.downloader.xt.tl tlVar, boolean z, boolean z2) {
        j jVar = this.j;
        if (jVar != null) {
            jVar.j(i, i2, aVar, tlVar, z, z2);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public void xt(com.ss.android.socialbase.downloader.ae.r rVar) {
        com.ss.android.socialbase.downloader.downloader.i iVar = this.cw;
        if (iVar != null) {
            iVar.cw(rVar);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public boolean j(com.ss.android.socialbase.downloader.ae.cw cwVar) {
        if (cwVar == null) {
            return false;
        }
        boolean zJ = com.ss.android.socialbase.downloader.az.m.j(cwVar.i(), cwVar.qv(), cwVar.tl());
        if (zJ) {
            if (com.ss.android.socialbase.downloader.az.j.j(33554432)) {
                xt(cwVar.ae(), true);
            } else {
                r(cwVar.ae(), true);
            }
        }
        return zJ;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public void xt(com.ss.android.socialbase.downloader.ae.cw cwVar) {
        this.xt.xt(cwVar);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public void xt(int i, List<com.ss.android.socialbase.downloader.ae.xt> list) {
        this.xt.xt(i, list);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public void j(int i, Notification notification) {
        com.ss.android.socialbase.downloader.downloader.i iVar = this.cw;
        if (iVar != null) {
            iVar.j(i, notification);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public void j(boolean z, boolean z2) {
        com.ss.android.socialbase.downloader.downloader.i iVar = this.cw;
        if (iVar != null) {
            iVar.j(z2);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public void j(com.ss.android.socialbase.downloader.ae.r rVar) {
        com.ss.android.socialbase.downloader.downloader.i iVar = this.cw;
        if (iVar != null) {
            iVar.xt(rVar);
        } else if (rVar != null) {
            com.ss.android.socialbase.downloader.tl.j.j(rVar.up(), rVar.j(), new com.ss.android.socialbase.downloader.up.j(1003, "downloadServiceHandler is null"), rVar.j() != null ? rVar.j().i() : 0);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public void j(int i, List<com.ss.android.socialbase.downloader.ae.xt> list) {
        this.xt.j(i, list);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public void j(com.ss.android.socialbase.downloader.ae.xt xtVar) {
        this.xt.j(xtVar);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public void j(int i, int i2, long j) {
        this.xt.j(i, i2, j);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public void j(int i, int i2, int i3, long j) {
        this.xt.j(i, i2, i3, j);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public void j(int i, int i2, int i3, int i4) {
        this.xt.j(i, i2, i3, i4);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public void j(n nVar) {
        com.ss.android.socialbase.downloader.downloader.cw.j(nVar);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public void j(int i, int i2) {
        if (com.ss.android.socialbase.downloader.downloader.cw.r() != null) {
            for (n nVar : com.ss.android.socialbase.downloader.downloader.cw.r()) {
                if (nVar != null) {
                    nVar.j(i2, i);
                }
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public void j(int i, h hVar) {
        j jVar = this.j;
        if (jVar != null) {
            jVar.j(i, hVar);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public void j(int i, long j) {
        j jVar = this.j;
        if (jVar != null) {
            jVar.xt(i, j);
        }
    }
}
