package com.ss.android.socialbase.downloader.downloader;

import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import com.ss.android.socialbase.downloader.impls.DownloadHandleService;
import com.ss.android.socialbase.downloader.r.a;
import com.ss.android.socialbase.downloader.r.h;
import com.ss.android.socialbase.downloader.r.wq;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class r {
    private static volatile r j;
    private volatile SparseArray<Boolean> xt = new SparseArray<>();
    private Handler cw = new Handler(Looper.getMainLooper());
    private volatile List<Object> r = new ArrayList();

    public static r j() {
        if (j == null) {
            synchronized (r.class) {
                j = new r();
            }
        }
        return j;
    }

    public void ae(int i) {
        az azVarCw = cw(i);
        if (azVarCw == null) {
            return;
        }
        azVarCw.r(i);
    }

    public com.ss.android.socialbase.downloader.r.tj az(int i) {
        az azVarCw = cw(i);
        if (azVarCw == null) {
            return null;
        }
        return azVarCw.mi(i);
    }

    public az cw(int i) {
        return com.ss.android.socialbase.downloader.impls.vl.j(j(i) == 1 && !com.ss.android.socialbase.downloader.az.m.cw());
    }

    public boolean g(int i) {
        az azVarCw = cw(i);
        if (azVarCw == null) {
            return false;
        }
        return azVarCw.ae(i);
    }

    public boolean jy(int i) {
        az azVarCw = cw(i);
        if (azVarCw == null) {
            return false;
        }
        return azVarCw.vl(i);
    }

    public void m(int i) {
        az azVarCw = cw(i);
        if (azVarCw == null) {
            return;
        }
        azVarCw.cw(i);
    }

    public com.ss.android.socialbase.downloader.ae.cw oq(int i) {
        az azVarCw = cw(i);
        if (azVarCw == null) {
            return null;
        }
        return azVarCw.tl(i);
    }

    public h qv(int i) {
        az azVarCw = cw(i);
        if (azVarCw == null) {
            return null;
        }
        return azVarCw.i(i);
    }

    public void r(int i) {
        az azVarCw = cw(i);
        if (azVarCw == null) {
            return;
        }
        azVarCw.j(i);
    }

    public int tl(int i) {
        az azVarCw = cw(i);
        if (azVarCw == null) {
            return 0;
        }
        return azVarCw.m(i);
    }

    public boolean up(int i) {
        az azVarCw = cw(i);
        if (azVarCw == null) {
            return false;
        }
        return azVarCw.xt(i);
    }

    public wq vl(int i) {
        az azVarCw = cw(i);
        if (azVarCw == null) {
            return null;
        }
        return azVarCw.w(i);
    }

    public void ws(int i) {
        if (i == 0) {
            return;
        }
        xt(i, true);
        az azVarJ = com.ss.android.socialbase.downloader.impls.vl.j(true);
        if (azVarJ == null) {
            return;
        }
        azVarJ.startService();
    }

    public void xt() {
        synchronized (this.r) {
            Iterator<Object> it = this.r.iterator();
            while (it.hasNext()) {
                it.next();
            }
        }
    }

    public void cw(int i, boolean z) {
        if (!com.ss.android.socialbase.downloader.az.m.j()) {
            az azVarCw = cw(i);
            if (azVarCw != null) {
                azVarCw.j(i, z);
            }
            com.ss.android.socialbase.downloader.impls.vl.j(true).j(2, i);
            return;
        }
        if (com.ss.android.socialbase.downloader.az.j.j(8388608)) {
            az azVarJ = com.ss.android.socialbase.downloader.impls.vl.j(true);
            if (azVarJ != null) {
                azVarJ.j(i, z);
            }
            az azVarJ2 = com.ss.android.socialbase.downloader.impls.vl.j(false);
            if (azVarJ2 != null) {
                azVarJ2.j(i, z);
                return;
            }
            return;
        }
        az azVarJ3 = com.ss.android.socialbase.downloader.impls.vl.j(false);
        if (azVarJ3 != null) {
            azVarJ3.j(i, z);
        }
        az azVarJ4 = com.ss.android.socialbase.downloader.impls.vl.j(true);
        if (azVarJ4 != null) {
            azVarJ4.j(i, z);
        }
    }

    public void r(int i, boolean z) {
        az azVarCw = cw(i);
        if (azVarCw == null) {
            return;
        }
        azVarCw.xt(i, z);
    }

    public List<com.ss.android.socialbase.downloader.ae.cw> r(String str) {
        SparseArray<com.ss.android.socialbase.downloader.ae.cw> sparseArray = new SparseArray<>();
        az azVarJ = com.ss.android.socialbase.downloader.impls.vl.j(false);
        List<com.ss.android.socialbase.downloader.ae.cw> listUp = azVarJ != null ? azVarJ.up(str) : null;
        az azVarJ2 = com.ss.android.socialbase.downloader.impls.vl.j(true);
        return j(listUp, azVarJ2 != null ? azVarJ2.up(str) : null, sparseArray);
    }

    public void j(int i, boolean z) {
        xt(i, z);
        if (cw.hl() && !com.ss.android.socialbase.downloader.az.m.cw() && com.ss.android.socialbase.downloader.impls.vl.j(true).ae()) {
            com.ss.android.socialbase.downloader.impls.vl.j(true).cw(i, z);
        }
        if (cw.xt() || com.ss.android.socialbase.downloader.az.m.cw() || com.ss.android.socialbase.downloader.az.m.j()) {
            return;
        }
        try {
            Intent intent = new Intent(cw.nd(), (Class<?>) DownloadHandleService.class);
            intent.setAction("com.ss.android.downloader.action.PROCESS_NOTIFY");
            intent.putExtra("extra_download_id", i);
            cw.nd().startService(intent);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.j(th);
        }
    }

    public synchronized void xt(int i, boolean z) {
        this.xt.put(i, z ? Boolean.TRUE : Boolean.FALSE);
    }

    public synchronized int xt(int i) {
        if (this.xt.get(i) == null) {
            return -1;
        }
        return this.xt.get(i).booleanValue() ? 1 : 0;
    }

    private az xt(com.ss.android.socialbase.downloader.ae.r rVar) {
        com.ss.android.socialbase.downloader.ae.cw cwVarJ;
        List<com.ss.android.socialbase.downloader.ae.xt> listG;
        if (rVar == null || (cwVarJ = rVar.j()) == null) {
            return null;
        }
        boolean zXp = cwVarJ.xp();
        if (com.ss.android.socialbase.downloader.az.m.cw() || !com.ss.android.socialbase.downloader.az.m.j()) {
            zXp = true;
        }
        int iJ = j(cwVarJ.ae());
        if (iJ >= 0 && iJ != zXp) {
            try {
                if (iJ == 1) {
                    if (com.ss.android.socialbase.downloader.az.m.j()) {
                        com.ss.android.socialbase.downloader.impls.vl.j(true).j(cwVarJ.ae());
                        com.ss.android.socialbase.downloader.ae.cw cwVarTl = com.ss.android.socialbase.downloader.impls.vl.j(true).tl(cwVarJ.ae());
                        if (cwVarTl != null) {
                            com.ss.android.socialbase.downloader.impls.vl.j(false).xt(cwVarTl);
                        }
                        if (cwVarTl.kj() > 1 && (listG = com.ss.android.socialbase.downloader.impls.vl.j(true).g(cwVarJ.ae())) != null) {
                            com.ss.android.socialbase.downloader.impls.vl.j(false).j(cwVarJ.ae(), com.ss.android.socialbase.downloader.az.m.j(listG));
                        }
                    }
                } else if (com.ss.android.socialbase.downloader.az.m.j()) {
                    com.ss.android.socialbase.downloader.impls.vl.j(false).j(cwVarJ.ae());
                    List<com.ss.android.socialbase.downloader.ae.xt> listG2 = com.ss.android.socialbase.downloader.impls.vl.j(false).g(cwVarJ.ae());
                    if (listG2 != null) {
                        com.ss.android.socialbase.downloader.impls.vl.j(true).j(cwVarJ.ae(), com.ss.android.socialbase.downloader.az.m.j(listG2));
                    }
                } else {
                    rVar.j(true);
                    com.ss.android.socialbase.downloader.impls.vl.j(true).j(1, cwVarJ.ae());
                }
            } catch (Throwable unused) {
            }
        }
        j(cwVarJ.ae(), zXp);
        return com.ss.android.socialbase.downloader.impls.vl.j(zXp);
    }

    public void cw() {
        az azVarJ = com.ss.android.socialbase.downloader.impls.vl.j(false);
        if (azVarJ != null) {
            azVarJ.j();
        }
        az azVarJ2 = com.ss.android.socialbase.downloader.impls.vl.j(true);
        if (azVarJ2 != null) {
            azVarJ2.j();
        }
    }

    public int j(int i) {
        if (!cw.hl()) {
            return -1;
        }
        if (!com.ss.android.socialbase.downloader.az.m.cw() && com.ss.android.socialbase.downloader.impls.vl.j(true).ae()) {
            return com.ss.android.socialbase.downloader.impls.vl.j(true).jy(i);
        }
        return xt(i);
    }

    public List<com.ss.android.socialbase.downloader.ae.cw> cw(String str) {
        SparseArray<com.ss.android.socialbase.downloader.ae.cw> sparseArray = new SparseArray<>();
        az azVarJ = com.ss.android.socialbase.downloader.impls.vl.j(false);
        List<com.ss.android.socialbase.downloader.ae.cw> listR = azVarJ != null ? azVarJ.r(str) : null;
        az azVarJ2 = com.ss.android.socialbase.downloader.impls.vl.j(true);
        return j(listR, azVarJ2 != null ? azVarJ2.r(str) : null, sparseArray);
    }

    public int j(String str, String str2) {
        return cw.j(str, str2);
    }

    public List<com.ss.android.socialbase.downloader.ae.cw> j(String str) {
        List<com.ss.android.socialbase.downloader.ae.cw> listJ = com.ss.android.socialbase.downloader.impls.vl.j(false).j(str);
        List<com.ss.android.socialbase.downloader.ae.cw> listJ2 = com.ss.android.socialbase.downloader.impls.vl.j(true).j(str);
        if (listJ == null && listJ2 == null) {
            return null;
        }
        if (listJ == null || listJ2 == null) {
            return listJ != null ? listJ : listJ2;
        }
        ArrayList arrayList = new ArrayList(listJ);
        arrayList.addAll(listJ2);
        return arrayList;
    }

    private List<com.ss.android.socialbase.downloader.ae.cw> j(List<com.ss.android.socialbase.downloader.ae.cw> list, List<com.ss.android.socialbase.downloader.ae.cw> list2, SparseArray<com.ss.android.socialbase.downloader.ae.cw> sparseArray) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (com.ss.android.socialbase.downloader.ae.cw cwVar : list) {
                if (cwVar != null && sparseArray.get(cwVar.ae()) == null) {
                    sparseArray.put(cwVar.ae(), cwVar);
                }
            }
        }
        if (list2 != null) {
            for (com.ss.android.socialbase.downloader.ae.cw cwVar2 : list2) {
                if (cwVar2 != null && sparseArray.get(cwVar2.ae()) == null) {
                    sparseArray.put(cwVar2.ae(), cwVar2);
                }
            }
        }
        for (int i = 0; i < sparseArray.size(); i++) {
            arrayList.add(sparseArray.get(sparseArray.keyAt(i)));
        }
        return arrayList;
    }

    public com.ss.android.socialbase.downloader.ae.cw xt(String str, String str2) {
        int iJ = j(str, str2);
        az azVarCw = cw(iJ);
        if (azVarCw == null) {
            return null;
        }
        return azVarCw.tl(iJ);
    }

    public void j(List<String> list) {
        az azVarJ = com.ss.android.socialbase.downloader.impls.vl.j(false);
        if (azVarJ != null) {
            azVarJ.j(list);
        }
        az azVarJ2 = com.ss.android.socialbase.downloader.impls.vl.j(true);
        if (azVarJ2 != null) {
            azVarJ2.j(list);
        }
    }

    public List<com.ss.android.socialbase.downloader.ae.cw> xt(String str) {
        SparseArray<com.ss.android.socialbase.downloader.ae.cw> sparseArray = new SparseArray<>();
        az azVarJ = com.ss.android.socialbase.downloader.impls.vl.j(false);
        List<com.ss.android.socialbase.downloader.ae.cw> listCw = azVarJ != null ? azVarJ.cw(str) : null;
        az azVarJ2 = com.ss.android.socialbase.downloader.impls.vl.j(true);
        return j(listCw, azVarJ2 != null ? azVarJ2.cw(str) : null, sparseArray);
    }

    public void j(int i, a aVar, com.ss.android.socialbase.downloader.xt.tl tlVar, boolean z) {
        az azVarCw = cw(i);
        if (azVarCw == null) {
            return;
        }
        azVarCw.xt(i, aVar == null ? 0 : aVar.hashCode(), aVar, tlVar, z);
    }

    public void j(int i, a aVar, com.ss.android.socialbase.downloader.xt.tl tlVar, boolean z, boolean z2) {
        az azVarCw = cw(i);
        if (azVarCw == null) {
            return;
        }
        azVarCw.j(i, aVar.hashCode(), aVar, tlVar, z, z2);
    }

    public void xt(List<String> list) {
        az azVarJ = com.ss.android.socialbase.downloader.impls.vl.j(false);
        if (azVarJ != null) {
            azVarJ.xt(list);
        }
        az azVarJ2 = com.ss.android.socialbase.downloader.impls.vl.j(true);
        if (azVarJ2 != null) {
            azVarJ2.xt(list);
        }
    }

    public boolean j(com.ss.android.socialbase.downloader.ae.cw cwVar) {
        az azVarCw;
        if (cwVar == null || (azVarCw = cw(cwVar.ae())) == null) {
            return false;
        }
        return azVarCw.j(cwVar);
    }

    public void j(final com.ss.android.socialbase.downloader.ae.r rVar) {
        final az azVarXt = xt(rVar);
        if (azVarXt == null) {
            if (rVar != null) {
                com.ss.android.socialbase.downloader.tl.j.j(rVar.up(), rVar.j(), new com.ss.android.socialbase.downloader.up.j(1003, "tryDownload but getDownloadHandler failed"), rVar.j() != null ? rVar.j().i() : 0);
            }
        } else if (rVar.xt()) {
            this.cw.postDelayed(new Runnable() { // from class: com.ss.android.socialbase.downloader.downloader.r.1
                @Override // java.lang.Runnable
                public void run() {
                    azVarXt.j(rVar);
                }
            }, 500L);
        } else {
            azVarXt.j(rVar);
        }
    }

    public void xt(int i, a aVar, com.ss.android.socialbase.downloader.xt.tl tlVar, boolean z) {
        az azVarCw = cw(i);
        if (azVarCw == null) {
            return;
        }
        azVarCw.j(i, aVar.hashCode(), aVar, tlVar, z);
    }

    public void j(com.ss.android.socialbase.downloader.r.vl vlVar) {
        cw.j(vlVar);
    }
}
