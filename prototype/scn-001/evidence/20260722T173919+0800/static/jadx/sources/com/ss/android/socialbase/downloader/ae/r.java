package com.ss.android.socialbase.downloader.ae;

import android.util.SparseArray;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.vl;
import com.ss.android.socialbase.downloader.ae.cw;
import com.ss.android.socialbase.downloader.downloader.g;
import com.ss.android.socialbase.downloader.downloader.kt;
import com.ss.android.socialbase.downloader.downloader.oq;
import com.ss.android.socialbase.downloader.r.a;
import com.ss.android.socialbase.downloader.r.az;
import com.ss.android.socialbase.downloader.r.ch;
import com.ss.android.socialbase.downloader.r.h;
import com.ss.android.socialbase.downloader.r.l;
import com.ss.android.socialbase.downloader.r.mi;
import com.ss.android.socialbase.downloader.r.s;
import com.ss.android.socialbase.downloader.r.tj;
import com.ss.android.socialbase.downloader.r.wq;
import com.ss.android.socialbase.downloader.r.ws;
import com.ss.android.socialbase.downloader.xt.tl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class r {
    private final SparseArray<a> ae;
    private kt av;
    private mi az;
    private oq cw;
    private boolean f;
    private h g;
    private wq i;
    private cw j;
    private cw.j jy;
    private final List<ws> kt;
    private final SparseArray<a> m;
    private tj mi;
    private s oq;
    private az qv;
    private final Map<tl, a> r;
    private int tj;
    private final SparseArray<a> tl;
    private final SparseArray<tl> up;
    private l vl;
    private boolean w;
    private ch ws;
    private g xt;

    public r() {
        this.r = new ConcurrentHashMap();
        this.up = new SparseArray<>();
        this.w = false;
        this.kt = new ArrayList();
        this.f = true;
        this.jy = new cw.j();
        this.m = new SparseArray<>();
        this.ae = new SparseArray<>();
        this.tl = new SparseArray<>();
    }

    private void f() {
        if (this.j.sh() > 0) {
            j(new oq() { // from class: com.ss.android.socialbase.downloader.ae.r.1
                @Override // com.ss.android.socialbase.downloader.downloader.oq
                public int j(long j) {
                    return 1;
                }
            });
        }
    }

    public kt ae() {
        return this.av;
    }

    public r av(boolean z) {
        this.jy.az(z);
        return this;
    }

    public boolean az() {
        cw cwVar = this.j;
        if (cwVar != null) {
            return cwVar.oy();
        }
        return false;
    }

    public s cw() {
        return this.oq;
    }

    public mi g() {
        return this.az;
    }

    public r i(boolean z) {
        this.jy.av(z);
        return this;
    }

    public cw j() {
        return this.j;
    }

    public boolean jy() {
        return this.f;
    }

    public g kt() {
        return this.xt;
    }

    public oq m() {
        return this.cw;
    }

    public synchronized int mi() {
        a aVarCw = cw(tl.MAIN);
        if (aVarCw == null) {
            aVarCw = cw(tl.SUB);
        }
        if (aVarCw != null) {
            this.tj = aVarCw.hashCode();
        }
        return this.tj;
    }

    public h oq() {
        return this.g;
    }

    public wq qv() {
        return this.i;
    }

    public az r() {
        return this.qv;
    }

    @NonNull
    public List<ws> tj() {
        return this.kt;
    }

    public ch tl() {
        return this.ws;
    }

    public l up() {
        return this.vl;
    }

    public int vl() {
        return this.tj;
    }

    public void w() {
        com.ss.android.socialbase.downloader.m.j.xt("DownloadTask", "same task just tryDownloading, so add listener in last task instead of tryDownload");
        cw cwVar = this.j;
        if (cwVar != null && !cwVar.uc()) {
            this.j.j(true);
        }
        r(tl.MAIN);
        r(tl.SUB);
        com.ss.android.socialbase.downloader.tl.j.j(this.vl, this.j, new com.ss.android.socialbase.downloader.up.j(1003, "has another same task, add Listener to old task"), 0);
    }

    public tj ws() {
        return this.mi;
    }

    public boolean xt() {
        return this.w;
    }

    public r ae(boolean z) {
        this.jy.m(z);
        return this;
    }

    public int av() {
        this.j = this.jy.j();
        cw cwVarXt = com.ss.android.socialbase.downloader.downloader.cw.x().xt(this.j.ae());
        if (cwVarXt == null) {
            this.j.om();
            com.ss.android.socialbase.downloader.tl.j.j(this, (com.ss.android.socialbase.downloader.up.j) null, 0);
        } else {
            this.j.j(cwVarXt);
        }
        f();
        com.ss.android.socialbase.downloader.downloader.r.j().j(this);
        cw cwVar = this.j;
        if (cwVar == null) {
            return 0;
        }
        return cwVar.ae();
    }

    public r cw(int i, a aVar) {
        if (aVar != null) {
            synchronized (this.tl) {
                this.tl.put(i, aVar);
            }
            Map<tl, a> map = this.r;
            tl tlVar = tl.NOTIFICATION;
            map.put(tlVar, aVar);
            synchronized (this.up) {
                this.up.put(i, tlVar);
            }
        }
        return this;
    }

    public r g(String str) {
        this.jy.oq(str);
        return this;
    }

    public int i() {
        cw cwVar = this.j;
        if (cwVar == null) {
            return 0;
        }
        return cwVar.ae();
    }

    public void j(boolean z) {
        this.w = z;
    }

    public r jy(boolean z) {
        this.jy.qv(z);
        return this;
    }

    public r m(String str) {
        this.jy.ae(str);
        return this;
    }

    public r oq(boolean z) {
        this.jy.oq(z);
        return this;
    }

    public r qv(boolean z) {
        this.jy.jy(z);
        return this;
    }

    public r r(String str) {
        this.jy.up(str);
        return this;
    }

    public r tl(String str) {
        this.jy.g(str);
        return this;
    }

    public r up(String str) {
        this.jy.m(str);
        return this;
    }

    public r vl(boolean z) {
        this.jy.tl(z);
        return this;
    }

    public r ws(boolean z) {
        this.jy.vl(z);
        return this;
    }

    public r xt(int i, a aVar) {
        if (aVar != null) {
            synchronized (this.ae) {
                this.ae.put(i, aVar);
            }
            Map<tl, a> map = this.r;
            tl tlVar = tl.SUB;
            map.put(tlVar, aVar);
            synchronized (this.up) {
                this.up.put(i, tlVar);
            }
        }
        return this;
    }

    public r ae(String str) {
        this.jy.tl(str);
        return this;
    }

    public r az(boolean z) {
        this.jy.ws(z);
        return this;
    }

    public r g(boolean z) {
        this.jy.ae(z);
        return this;
    }

    public r j(oq oqVar) {
        this.cw = oqVar;
        return this;
    }

    public r m(boolean z) {
        this.jy.up(z);
        return this;
    }

    public r oq(String str) {
        this.jy.vl(str);
        return this;
    }

    public r qv(String str) {
        this.jy.r(str);
        return this;
    }

    public r r(int i) {
        this.jy.r(i);
        return this;
    }

    public r tl(boolean z) {
        this.jy.g(z);
        return this;
    }

    public r up(boolean z) {
        this.jy.cw(z);
        return this;
    }

    public r vl(String str) {
        this.jy.qv(str);
        return this;
    }

    public r j(g gVar) {
        this.xt = gVar;
        return this;
    }

    public ws m(int i) {
        synchronized (this.kt) {
            if (i >= this.kt.size()) {
                return null;
            }
            return this.kt.get(i);
        }
    }

    public r r(boolean z) {
        this.jy.r(z);
        return this;
    }

    public r up(int i) {
        this.jy.up(i);
        return this;
    }

    private void r(tl tlVar) {
        SparseArray<a> sparseArrayJ = j(tlVar);
        synchronized (sparseArrayJ) {
            for (int i = 0; i < sparseArrayJ.size(); i++) {
                a aVar = sparseArrayJ.get(sparseArrayJ.keyAt(i));
                if (aVar != null) {
                    com.ss.android.socialbase.downloader.downloader.r.j().xt(i(), aVar, tlVar, false);
                }
            }
        }
    }

    public r j(kt ktVar) {
        this.av = ktVar;
        return this;
    }

    public r j(a aVar) {
        return aVar == null ? this : j(aVar.hashCode(), aVar);
    }

    public r j(int i, a aVar) {
        if (aVar != null) {
            synchronized (this.m) {
                this.m.put(i, aVar);
            }
            Map<tl, a> map = this.r;
            tl tlVar = tl.MAIN;
            map.put(tlVar, aVar);
            synchronized (this.up) {
                this.up.put(i, tlVar);
            }
        }
        return this;
    }

    public r cw(String str) {
        this.jy.cw(str);
        return this;
    }

    public r xt(a aVar) {
        return aVar == null ? this : cw(aVar.hashCode(), aVar);
    }

    public r(cw cwVar) {
        this();
        this.j = cwVar;
    }

    public r cw(boolean z) {
        this.jy.xt(z);
        return this;
    }

    public r xt(String str) {
        this.jy.xt(str);
        return this;
    }

    public r cw(int i) {
        this.jy.cw(i);
        return this;
    }

    public r xt(boolean z) {
        this.jy.j(z);
        return this;
    }

    public a cw(tl tlVar) {
        return this.r.get(tlVar);
    }

    public r xt(int i) {
        this.jy.xt(i);
        return this;
    }

    private void cw(SparseArray sparseArray, SparseArray sparseArray2) {
        if (sparseArray == null || sparseArray2 == null) {
            return;
        }
        int size = sparseArray2.size();
        for (int i = 0; i < size; i++) {
            sparseArray.remove(sparseArray2.keyAt(i));
        }
    }

    public r xt(List<String> list) {
        this.jy.xt(list);
        return this;
    }

    public r j(h hVar) {
        this.g = hVar;
        return this;
    }

    public r xt(long j) {
        this.jy.xt(j);
        return this;
    }

    public r j(s sVar) {
        this.oq = sVar;
        return this;
    }

    public int xt(tl tlVar) {
        int size;
        SparseArray<a> sparseArrayJ = j(tlVar);
        if (sparseArrayJ == null) {
            return 0;
        }
        synchronized (sparseArrayJ) {
            size = sparseArrayJ.size();
        }
        return size;
    }

    public r cw(List<ws> list) {
        if (list != null && !list.isEmpty()) {
            Iterator<ws> it = list.iterator();
            while (it.hasNext()) {
                j(it.next());
            }
        }
        return this;
    }

    public r j(az azVar) {
        this.qv = azVar;
        return this;
    }

    public r j(l lVar) {
        this.vl = lVar;
        return this;
    }

    public r j(wq wqVar) {
        this.i = wqVar;
        return this;
    }

    public r j(ch chVar) {
        this.ws = chVar;
        return this;
    }

    public void xt(int i, a aVar, tl tlVar, boolean z) {
        Map<tl, a> map;
        if (aVar == null) {
            return;
        }
        if (z && (map = this.r) != null) {
            map.put(tlVar, aVar);
            synchronized (this.up) {
                this.up.put(i, tlVar);
            }
        }
        SparseArray<a> sparseArrayJ = j(tlVar);
        if (sparseArrayJ == null) {
            return;
        }
        synchronized (sparseArrayJ) {
            sparseArrayJ.put(i, aVar);
        }
    }

    public r j(mi miVar) {
        this.az = miVar;
        return this;
    }

    public r j(String str) {
        this.jy.j(str);
        return this;
    }

    public r j(List<up> list) {
        this.jy.j(list);
        return this;
    }

    public r j(int i) {
        this.jy.j(i);
        return this;
    }

    public r j(long j) {
        this.jy.j(j);
        return this;
    }

    public r j(com.ss.android.socialbase.downloader.xt.ae aeVar) {
        this.jy.j(aeVar);
        return this;
    }

    public r j(tj tjVar) {
        this.mi = tjVar;
        return this;
    }

    public r j(JSONObject jSONObject) {
        this.jy.j(jSONObject);
        return this;
    }

    public r j(int[] iArr) {
        this.jy.j(iArr);
        return this;
    }

    public void xt(h hVar) {
        this.g = hVar;
    }

    private void xt(SparseArray sparseArray, SparseArray sparseArray2) {
        if (sparseArray == null || sparseArray2 == null) {
            return;
        }
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            int iKeyAt = sparseArray.keyAt(i);
            sparseArray2.put(iKeyAt, sparseArray.get(iKeyAt));
        }
    }

    public SparseArray<a> j(tl tlVar) {
        if (tlVar == tl.MAIN) {
            return this.m;
        }
        if (tlVar == tl.SUB) {
            return this.ae;
        }
        if (tlVar == tl.NOTIFICATION) {
            return this.tl;
        }
        return null;
    }

    public a j(tl tlVar, int i) {
        SparseArray<a> sparseArrayJ = j(tlVar);
        if (sparseArrayJ == null || i < 0) {
            return null;
        }
        synchronized (sparseArrayJ) {
            if (i >= sparseArrayJ.size()) {
                return null;
            }
            return sparseArrayJ.get(sparseArrayJ.keyAt(i));
        }
    }

    public void j(int i, a aVar, tl tlVar, boolean z) {
        int iIndexOfValue;
        SparseArray<a> sparseArrayJ = j(tlVar);
        if (sparseArrayJ == null) {
            if (z && this.r.containsKey(tlVar)) {
                this.r.remove(tlVar);
                return;
            }
            return;
        }
        synchronized (sparseArrayJ) {
            if (z) {
                if (this.r.containsKey(tlVar)) {
                    aVar = this.r.get(tlVar);
                    this.r.remove(tlVar);
                }
                if (aVar != null && (iIndexOfValue = sparseArrayJ.indexOfValue(aVar)) >= 0 && iIndexOfValue < sparseArrayJ.size()) {
                    sparseArrayJ.removeAt(iIndexOfValue);
                }
            } else {
                sparseArrayJ.remove(i);
                synchronized (this.up) {
                    tl tlVar2 = this.up.get(i);
                    if (tlVar2 != null && this.r.containsKey(tlVar2)) {
                        this.r.remove(tlVar2);
                        this.up.remove(i);
                    }
                }
            }
        }
    }

    private void j(SparseArray<a> sparseArray, SparseArray<a> sparseArray2) {
        sparseArray.clear();
        for (int i = 0; i < sparseArray2.size(); i++) {
            int iKeyAt = sparseArray2.keyAt(i);
            a aVar = sparseArray2.get(iKeyAt);
            if (aVar != null) {
                sparseArray.put(iKeyAt, aVar);
            }
        }
    }

    public void j(SparseArray<a> sparseArray, tl tlVar) {
        if (sparseArray == null) {
            return;
        }
        try {
            if (tlVar == tl.MAIN) {
                synchronized (this.m) {
                    j(this.m, sparseArray);
                }
                return;
            } else if (tlVar == tl.SUB) {
                synchronized (this.ae) {
                    j(this.ae, sparseArray);
                }
                return;
            } else {
                if (tlVar == tl.NOTIFICATION) {
                    synchronized (this.tl) {
                        j(this.tl, sparseArray);
                    }
                    return;
                }
                return;
            }
        } catch (Throwable th) {
            vl.j(th);
        }
        vl.j(th);
    }

    public void j(r rVar) {
        for (Map.Entry<tl, a> entry : rVar.r.entrySet()) {
            if (entry != null && !this.r.containsKey(entry.getKey())) {
                this.r.put(entry.getKey(), entry.getValue());
            }
        }
        try {
            if (rVar.m.size() != 0) {
                synchronized (this.m) {
                    cw(this.m, rVar.m);
                    xt(rVar.m, this.m);
                }
            }
            if (rVar.ae.size() != 0) {
                synchronized (this.ae) {
                    cw(this.ae, rVar.ae);
                    xt(rVar.ae, this.ae);
                }
            }
            if (rVar.tl.size() != 0) {
                synchronized (this.tl) {
                    cw(this.tl, rVar.tl);
                    xt(rVar.tl, this.tl);
                }
            }
        } catch (Throwable th) {
            vl.j(th);
        }
    }

    public r j(ws wsVar) {
        synchronized (this.kt) {
            if (wsVar != null) {
                if (!this.kt.contains(wsVar)) {
                    this.kt.add(wsVar);
                    return this;
                }
            }
            return this;
        }
    }
}
