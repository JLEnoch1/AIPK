package com.ss.android.socialbase.downloader.impls;

import android.app.Notification;
import android.os.IBinder;
import android.os.RemoteException;
import com.ss.android.socialbase.downloader.downloader.CSJIndependentProcessDownloadService;
import com.ss.android.socialbase.downloader.downloader.qv;
import com.ss.android.socialbase.downloader.r.a;
import com.ss.android.socialbase.downloader.r.h;
import com.ss.android.socialbase.downloader.r.n;
import com.ss.android.socialbase.downloader.r.tj;
import com.ss.android.socialbase.downloader.r.wq;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class az implements com.ss.android.socialbase.downloader.downloader.av, com.ss.android.socialbase.downloader.downloader.az {
    private static final String j = "az";
    private com.ss.android.socialbase.downloader.downloader.i<CSJIndependentProcessDownloadService> cw;
    private com.ss.android.socialbase.downloader.downloader.az r = new av();
    private volatile com.ss.android.socialbase.downloader.downloader.qv xt;

    public az() {
        com.ss.android.socialbase.downloader.downloader.i<CSJIndependentProcessDownloadService> iVarS = com.ss.android.socialbase.downloader.downloader.cw.s();
        this.cw = iVarS;
        iVarS.j(this);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public boolean ae(int i) {
        if (this.xt == null) {
            return false;
        }
        try {
            return this.xt.ae(i);
        } catch (RemoteException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
            return false;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public boolean av(int i) {
        if (this.xt == null) {
            return this.r.av(i);
        }
        try {
            return this.xt.av(i);
        } catch (RemoteException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
            return false;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public void az(int i) {
        if (this.xt == null) {
            this.r.az(i);
            return;
        }
        try {
            this.xt.az(i);
        } catch (RemoteException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public void cw(int i) {
        if (this.xt == null) {
            return;
        }
        try {
            this.xt.cw(i);
        } catch (RemoteException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public List<com.ss.android.socialbase.downloader.ae.xt> g(int i) {
        if (this.xt == null) {
            return this.r.g(i);
        }
        try {
            return this.xt.g(i);
        } catch (RemoteException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
            return null;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public h i(int i) {
        if (this.xt == null) {
            return null;
        }
        try {
            return com.ss.android.socialbase.downloader.az.ae.j(this.xt.i(i));
        } catch (RemoteException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
            return null;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public void j(int i) {
        if (this.xt == null) {
            return;
        }
        try {
            this.xt.j(i);
        } catch (RemoteException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public int jy(int i) {
        if (this.xt == null) {
            return com.ss.android.socialbase.downloader.downloader.r.j().xt(i);
        }
        try {
            return this.xt.jy(i);
        } catch (RemoteException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
            return -1;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public int m(int i) {
        if (this.xt == null) {
            return 0;
        }
        try {
            return this.xt.m(i);
        } catch (RemoteException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
            return 0;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public tj mi(int i) {
        if (this.xt == null) {
            return null;
        }
        try {
            return com.ss.android.socialbase.downloader.az.ae.j(this.xt.mi(i));
        } catch (RemoteException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
            return null;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public void oq(int i) {
        if (this.xt == null) {
            this.r.oq(i);
            return;
        }
        try {
            this.xt.oq(i);
        } catch (RemoteException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public void qv(int i) {
        com.ss.android.socialbase.downloader.downloader.i<CSJIndependentProcessDownloadService> iVar = this.cw;
        if (iVar != null) {
            iVar.j(i);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public void r(int i) {
        if (this.xt == null) {
            return;
        }
        try {
            this.xt.r(i);
        } catch (RemoteException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public void startService() {
        com.ss.android.socialbase.downloader.downloader.i<CSJIndependentProcessDownloadService> iVar = this.cw;
        if (iVar != null) {
            iVar.startService();
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public com.ss.android.socialbase.downloader.ae.cw tl(int i) {
        if (this.xt == null) {
            return this.r.tl(i);
        }
        try {
            return this.xt.tl(i);
        } catch (RemoteException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
            return null;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public long up(int i) {
        if (this.xt == null) {
            return 0L;
        }
        try {
            return this.xt.up(i);
        } catch (RemoteException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
            return 0L;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public boolean vl(int i) {
        if (this.xt == null) {
            return false;
        }
        try {
            return this.xt.qv(i);
        } catch (RemoteException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
            return false;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public wq w(int i) {
        if (this.xt == null) {
            return null;
        }
        try {
            return com.ss.android.socialbase.downloader.az.ae.j(this.xt.w(i));
        } catch (RemoteException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
            return null;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public boolean ws(int i) {
        if (this.xt == null) {
            return this.r.ws(i);
        }
        try {
            return this.xt.ws(i);
        } catch (RemoteException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
            return false;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public void xt(com.ss.android.socialbase.downloader.ae.cw cwVar) {
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public boolean xt(int i) {
        if (this.xt == null) {
            return false;
        }
        try {
            return this.xt.xt(i);
        } catch (RemoteException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
            return false;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public boolean ae() {
        return this.xt != null;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public List<com.ss.android.socialbase.downloader.ae.cw> cw(String str) {
        if (this.xt == null) {
            return this.r.cw(str);
        }
        try {
            return this.xt.cw(str);
        } catch (RemoteException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
            return null;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public void j(int i, boolean z) {
        if (this.xt == null) {
            return;
        }
        try {
            this.xt.j(i, z);
        } catch (RemoteException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public void m() {
        if (this.xt == null) {
            this.r.m();
            return;
        }
        try {
            this.xt.up();
        } catch (RemoteException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public List<com.ss.android.socialbase.downloader.ae.cw> r() {
        if (this.xt == null) {
            return this.r.r();
        }
        try {
            return this.xt.xt();
        } catch (RemoteException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
            return null;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public List<com.ss.android.socialbase.downloader.ae.cw> up(String str) {
        if (this.xt == null) {
            return null;
        }
        try {
            return this.xt.r(str);
        } catch (RemoteException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
            return null;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public com.ss.android.socialbase.downloader.ae.cw xt(String str, String str2) {
        return tl(j(str, str2));
    }

    @Override // com.ss.android.socialbase.downloader.downloader.av
    public void tl() {
        this.xt = null;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public List<com.ss.android.socialbase.downloader.ae.cw> xt(String str) {
        if (this.xt == null) {
            return this.r.xt(str);
        }
        try {
            return this.xt.xt(str);
        } catch (RemoteException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
            return null;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public void j() {
        if (this.xt == null) {
            return;
        }
        try {
            this.xt.j();
        } catch (RemoteException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public boolean up() {
        if (this.xt == null) {
            return this.r.up();
        }
        try {
            return this.xt.r();
        } catch (RemoteException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
            return false;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public boolean cw() {
        return com.ss.android.socialbase.downloader.downloader.cw.rh();
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public List<com.ss.android.socialbase.downloader.ae.cw> r(String str) {
        if (this.xt == null) {
            return this.r.r(str);
        }
        try {
            return this.xt.up(str);
        } catch (RemoteException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
            return null;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public void cw(int i, boolean z) {
        if (this.xt == null) {
            return;
        }
        try {
            this.xt.r(i, z);
        } catch (RemoteException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public List<com.ss.android.socialbase.downloader.ae.cw> j(String str) {
        if (this.xt == null) {
            return this.r.j(str);
        }
        try {
            return this.xt.j(str);
        } catch (RemoteException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
            return null;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public void xt(List<String> list) {
        if (this.xt == null) {
            this.r.xt(list);
            return;
        }
        try {
            this.xt.xt(list);
        } catch (RemoteException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public boolean cw(com.ss.android.socialbase.downloader.ae.cw cwVar) {
        if (this.xt == null) {
            return this.r.cw(cwVar);
        }
        try {
            return this.xt.xt(cwVar);
        } catch (RemoteException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
            return false;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public int j(String str, String str2) {
        return com.ss.android.socialbase.downloader.downloader.cw.j(str, str2);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public void xt(int i, boolean z) {
        if (this.xt == null) {
            this.r.xt(i, z);
            return;
        }
        try {
            this.xt.xt(i, z);
        } catch (RemoteException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public void j(List<String> list) {
        if (this.xt == null) {
            this.r.j(list);
            return;
        }
        try {
            this.xt.j(list);
        } catch (RemoteException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public void xt(int i, int i2, a aVar, com.ss.android.socialbase.downloader.xt.tl tlVar, boolean z) {
        if (this.xt == null) {
            return;
        }
        try {
            this.xt.j(i, i2, com.ss.android.socialbase.downloader.az.ae.j(aVar, tlVar != com.ss.android.socialbase.downloader.xt.tl.SUB), tlVar.ordinal(), z);
        } catch (RemoteException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public void j(int i, int i2, a aVar, com.ss.android.socialbase.downloader.xt.tl tlVar, boolean z) {
        if (this.xt == null) {
            return;
        }
        try {
            this.xt.xt(i, i2, com.ss.android.socialbase.downloader.az.ae.j(aVar, tlVar != com.ss.android.socialbase.downloader.xt.tl.SUB), tlVar.ordinal(), z);
        } catch (RemoteException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public boolean xt() {
        if (this.xt == null) {
            com.ss.android.socialbase.downloader.m.j.r(j, "isServiceForeground, aidlService is null");
            return false;
        }
        com.ss.android.socialbase.downloader.m.j.cw(j, "aidlService.isServiceForeground");
        try {
            return this.xt.m();
        } catch (RemoteException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
            return false;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public void j(int i, int i2, a aVar, com.ss.android.socialbase.downloader.xt.tl tlVar, boolean z, boolean z2) {
        if (this.xt == null) {
            return;
        }
        try {
            this.xt.j(i, i2, com.ss.android.socialbase.downloader.az.ae.j(aVar, tlVar != com.ss.android.socialbase.downloader.xt.tl.SUB), tlVar.ordinal(), z, z2);
        } catch (RemoteException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public boolean j(com.ss.android.socialbase.downloader.ae.cw cwVar) {
        if (this.xt == null) {
            return this.r.j(cwVar);
        }
        try {
            this.xt.j(cwVar);
            return false;
        } catch (RemoteException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
            return false;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public void xt(com.ss.android.socialbase.downloader.ae.r rVar) {
        com.ss.android.socialbase.downloader.downloader.i<CSJIndependentProcessDownloadService> iVar;
        if (rVar == null || (iVar = this.cw) == null) {
            return;
        }
        iVar.cw(rVar);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public void xt(int i, List<com.ss.android.socialbase.downloader.ae.xt> list) {
        if (this.xt == null) {
            this.r.xt(i, list);
            return;
        }
        try {
            this.xt.j(i, list);
        } catch (RemoteException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public void j(int i, Notification notification) {
        if (this.xt == null) {
            com.ss.android.socialbase.downloader.m.j.r(j, "startForeground, aidlService is null");
            return;
        }
        com.ss.android.socialbase.downloader.m.j.cw(j, "aidlService.startForeground, id = ".concat(String.valueOf(i)));
        try {
            this.xt.j(i, notification);
        } catch (RemoteException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public void j(boolean z, boolean z2) {
        if (this.xt == null) {
            com.ss.android.socialbase.downloader.m.j.r(j, "stopForeground, aidlService is null");
            return;
        }
        com.ss.android.socialbase.downloader.m.j.cw(j, "aidlService.stopForeground");
        try {
            this.xt.j(z2);
        } catch (RemoteException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public void j(com.ss.android.socialbase.downloader.ae.r rVar) {
        com.ss.android.socialbase.downloader.downloader.i<CSJIndependentProcessDownloadService> iVar;
        if (rVar == null || (iVar = this.cw) == null) {
            return;
        }
        iVar.xt(rVar);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public void j(int i, List<com.ss.android.socialbase.downloader.ae.xt> list) {
        if (this.xt == null) {
            return;
        }
        try {
            this.xt.xt(i, list);
        } catch (RemoteException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public void j(com.ss.android.socialbase.downloader.ae.xt xtVar) {
        if (this.xt == null) {
            this.r.j(xtVar);
            return;
        }
        try {
            this.xt.j(xtVar);
        } catch (RemoteException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public void j(int i, int i2, long j2) {
        if (this.xt == null) {
            this.r.j(i, i2, j2);
            return;
        }
        try {
            this.xt.j(i, i2, j2);
        } catch (RemoteException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public void j(int i, int i2, int i3, long j2) {
        if (this.xt == null) {
            this.r.j(i, i2, i3, j2);
            return;
        }
        try {
            this.xt.j(i, i2, i3, j2);
        } catch (RemoteException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public void j(int i, int i2, int i3, int i4) {
        if (this.xt == null) {
            this.r.j(i, i2, i3, i4);
            return;
        }
        try {
            this.xt.j(i, i2, i3, i4);
        } catch (RemoteException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public void j(n nVar) {
        if (this.xt != null) {
            try {
                this.xt.j(com.ss.android.socialbase.downloader.az.ae.j(nVar));
            } catch (RemoteException e) {
                com.bytedance.sdk.component.utils.vl.j(e);
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public void j(int i, int i2) {
        if (this.xt != null) {
            try {
                this.xt.j(i, i2);
            } catch (RemoteException e) {
                com.bytedance.sdk.component.utils.vl.j(e);
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public void j(int i, h hVar) {
        if (this.xt != null) {
            try {
                this.xt.j(i, com.ss.android.socialbase.downloader.az.ae.j(hVar));
            } catch (RemoteException e) {
                com.bytedance.sdk.component.utils.vl.j(e);
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.av
    public void j(IBinder iBinder) {
        this.xt = qv.j.j(iBinder);
        if (com.ss.android.socialbase.downloader.az.m.j()) {
            j(new n() { // from class: com.ss.android.socialbase.downloader.impls.az.1
                @Override // com.ss.android.socialbase.downloader.r.n
                public void j(int i, int i2) {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            com.ss.android.socialbase.downloader.downloader.ae.xt(com.ss.android.socialbase.downloader.downloader.cw.nd()).xt(i);
                        }
                    } else {
                        com.ss.android.socialbase.downloader.downloader.ae.xt(com.ss.android.socialbase.downloader.downloader.cw.nd()).j(i);
                        List<com.ss.android.socialbase.downloader.ae.xt> listG = vl.j(false).g(i);
                        if (listG != null) {
                            vl.j(true).j(i, com.ss.android.socialbase.downloader.az.m.j(listG));
                        }
                    }
                }
            });
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.az
    public void j(int i, long j2) {
        if (this.xt == null) {
            return;
        }
        try {
            this.xt.j(i, j2);
        } catch (RemoteException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
    }
}
