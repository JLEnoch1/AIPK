package com.ss.android.socialbase.downloader.impls;

import android.text.TextUtils;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class qv implements com.ss.android.socialbase.downloader.downloader.vl {
    private final SparseArray<com.ss.android.socialbase.downloader.ae.cw> j = new SparseArray<>();
    private final SparseArray<List<com.ss.android.socialbase.downloader.ae.xt>> xt = new SparseArray<>();
    private final SparseArray<Map<Long, com.ss.android.socialbase.downloader.qv.g>> cw = new SparseArray<>();

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public com.ss.android.socialbase.downloader.ae.cw ae(int i) {
        com.ss.android.socialbase.downloader.ae.cw cwVarXt = xt(i);
        if (cwVarXt != null) {
            cwVarXt.r(2);
        }
        return cwVarXt;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public synchronized List<com.ss.android.socialbase.downloader.ae.cw> cw(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (this.j.size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.j.size(); i++) {
            com.ss.android.socialbase.downloader.ae.cw cwVar = this.j.get(this.j.keyAt(i));
            if (cwVar != null && !TextUtils.isEmpty(cwVar.xw()) && cwVar.xw().equals(str) && cwVar.i() == -3) {
                arrayList.add(cwVar);
            }
        }
        return arrayList;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public com.ss.android.socialbase.downloader.ae.cw g(int i) {
        com.ss.android.socialbase.downloader.ae.cw cwVarXt = xt(i);
        if (cwVarXt != null) {
            cwVarXt.r(1);
        }
        return cwVarXt;
    }

    public SparseArray<com.ss.android.socialbase.downloader.ae.cw> j() {
        return this.j;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public void j(int i, int i2, int i3, int i4) {
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public synchronized void jy(int i) {
        this.cw.remove(i);
    }

    public SparseArray<List<com.ss.android.socialbase.downloader.ae.xt>> m() {
        return this.xt;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public com.ss.android.socialbase.downloader.ae.cw oq(int i) {
        com.ss.android.socialbase.downloader.ae.cw cwVarXt = xt(i);
        if (cwVarXt != null) {
            cwVarXt.r(-7);
        }
        return cwVarXt;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public synchronized List<com.ss.android.socialbase.downloader.ae.cw> r(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (this.j.size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.j.size(); i++) {
            com.ss.android.socialbase.downloader.ae.cw cwVar = this.j.get(this.j.keyAt(i));
            if (cwVar != null && !TextUtils.isEmpty(cwVar.xw()) && cwVar.xw().equals(str) && com.ss.android.socialbase.downloader.xt.m.m(cwVar.i())) {
                arrayList.add(cwVar);
            }
        }
        return arrayList;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public boolean r() {
        return false;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public com.ss.android.socialbase.downloader.ae.cw tl(int i) {
        com.ss.android.socialbase.downloader.ae.cw cwVarXt = xt(i);
        if (cwVarXt != null) {
            cwVarXt.r(5);
            cwVarXt.g(false);
        }
        return cwVarXt;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public boolean up() {
        return false;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public synchronized boolean up(int i) {
        this.j.remove(i);
        return true;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public synchronized Map<Long, com.ss.android.socialbase.downloader.qv.g> vl(int i) {
        return this.cw.get(i);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public synchronized List<com.ss.android.socialbase.downloader.qv.g> ws(int i) {
        Map<Long, com.ss.android.socialbase.downloader.qv.g> map = this.cw.get(i);
        if (map != null && !map.isEmpty()) {
            return new ArrayList(map.values());
        }
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public synchronized com.ss.android.socialbase.downloader.ae.cw xt(int i) {
        com.ss.android.socialbase.downloader.ae.cw cwVar;
        try {
            cwVar = this.j.get(i);
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.vl.j(e);
            cwVar = null;
        }
        return cwVar;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public void xt(int i, List<com.ss.android.socialbase.downloader.ae.xt> list) {
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public void xt(com.ss.android.socialbase.downloader.ae.xt xtVar) {
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public synchronized List<com.ss.android.socialbase.downloader.ae.cw> j(String str) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        try {
            int size = this.j.size();
            for (int i = 0; i < size; i++) {
                com.ss.android.socialbase.downloader.ae.cw cwVarValueAt = this.j.valueAt(i);
                if (str != null && str.equals(cwVarValueAt.oq())) {
                    arrayList.add(cwVarValueAt);
                }
            }
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
        return arrayList;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public boolean m(int i) {
        up(i);
        r(i);
        jy(i);
        return true;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public synchronized List<com.ss.android.socialbase.downloader.ae.cw> xt(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (this.j.size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.j.size(); i++) {
            com.ss.android.socialbase.downloader.ae.cw cwVar = this.j.get(this.j.keyAt(i));
            if (cwVar != null && !TextUtils.isEmpty(cwVar.xw()) && cwVar.xw().equals(str) && com.ss.android.socialbase.downloader.xt.m.ae(cwVar.i())) {
                arrayList.add(cwVar);
            }
        }
        return arrayList;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public void j(com.ss.android.socialbase.downloader.ae.xt xtVar) {
        int iQv = xtVar.qv();
        List<com.ss.android.socialbase.downloader.ae.xt> arrayList = this.xt.get(iQv);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.xt.put(iQv, arrayList);
        }
        arrayList.add(xtVar);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public synchronized List<com.ss.android.socialbase.downloader.ae.xt> cw(int i) {
        return this.xt.get(i);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public synchronized void j(int i, int i2, long j) {
        List<com.ss.android.socialbase.downloader.ae.xt> listCw = cw(i);
        if (listCw == null) {
            return;
        }
        for (com.ss.android.socialbase.downloader.ae.xt xtVar : listCw) {
            if (xtVar != null && xtVar.mi() == i2) {
                xtVar.xt(j);
                return;
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public synchronized void r(int i) {
        this.xt.remove(i);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public synchronized void cw() {
        this.j.clear();
        this.xt.clear();
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public com.ss.android.socialbase.downloader.ae.cw r(int i, long j) {
        com.ss.android.socialbase.downloader.ae.cw cwVarXt = xt(i);
        if (cwVarXt != null) {
            cwVarXt.j(j, false);
            cwVarXt.r(-2);
        }
        return cwVarXt;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public synchronized List<com.ss.android.socialbase.downloader.ae.cw> xt() {
        if (this.j.size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList(this.j.size());
        for (int i = 0; i < this.j.size(); i++) {
            com.ss.android.socialbase.downloader.ae.cw cwVarValueAt = this.j.valueAt(i);
            if (cwVarValueAt != null) {
                arrayList.add(cwVarValueAt);
            }
        }
        return arrayList;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public com.ss.android.socialbase.downloader.ae.cw cw(int i, long j) {
        com.ss.android.socialbase.downloader.ae.cw cwVarXt = xt(i);
        if (cwVarXt != null) {
            cwVarXt.j(j, false);
            cwVarXt.r(-3);
            cwVarXt.g(false);
            cwVarXt.oq(false);
        }
        return cwVarXt;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x002b, code lost:
    
        if (r0.ae() == null) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x002d, code lost:
    
        r3 = r0.ae().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0039, code lost:
    
        if (r3.hasNext() == false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003b, code lost:
    
        r5 = r3.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0041, code lost:
    
        if (r5 == null) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0047, code lost:
    
        if (r5.mi() != r4) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0049, code lost:
    
        r5.xt(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x004d, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x004f, code lost:
    
        return;
     */
    @Override // com.ss.android.socialbase.downloader.downloader.vl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized void j(int r3, int r4, int r5, long r6) {
        /*
            r2 = this;
            monitor-enter(r2)
            java.util.List r3 = r2.cw(r3)     // Catch: java.lang.Throwable -> L52
            if (r3 != 0) goto L9
            monitor-exit(r2)
            return
        L9:
            java.util.Iterator r3 = r3.iterator()     // Catch: java.lang.Throwable -> L52
        Ld:
            boolean r0 = r3.hasNext()     // Catch: java.lang.Throwable -> L52
            if (r0 == 0) goto L50
            java.lang.Object r0 = r3.next()     // Catch: java.lang.Throwable -> L52
            com.ss.android.socialbase.downloader.ae.xt r0 = (com.ss.android.socialbase.downloader.ae.xt) r0     // Catch: java.lang.Throwable -> L52
            if (r0 == 0) goto Ld
            int r1 = r0.mi()     // Catch: java.lang.Throwable -> L52
            if (r1 != r5) goto Ld
            boolean r1 = r0.m()     // Catch: java.lang.Throwable -> L52
            if (r1 != 0) goto Ld
            java.util.List r3 = r0.ae()     // Catch: java.lang.Throwable -> L52
            if (r3 == 0) goto L50
            java.util.List r3 = r0.ae()     // Catch: java.lang.Throwable -> L52
            java.util.Iterator r3 = r3.iterator()     // Catch: java.lang.Throwable -> L52
        L35:
            boolean r5 = r3.hasNext()     // Catch: java.lang.Throwable -> L52
            if (r5 == 0) goto L4e
            java.lang.Object r5 = r3.next()     // Catch: java.lang.Throwable -> L52
            com.ss.android.socialbase.downloader.ae.xt r5 = (com.ss.android.socialbase.downloader.ae.xt) r5     // Catch: java.lang.Throwable -> L52
            if (r5 == 0) goto L35
            int r0 = r5.mi()     // Catch: java.lang.Throwable -> L52
            if (r0 != r4) goto L35
            r5.xt(r6)     // Catch: java.lang.Throwable -> L52
            monitor-exit(r2)
            return
        L4e:
            monitor-exit(r2)
            return
        L50:
            monitor-exit(r2)
            return
        L52:
            r3 = move-exception
            monitor-exit(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.downloader.impls.qv.j(int, int, int, long):void");
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public com.ss.android.socialbase.downloader.ae.cw xt(int i, long j) {
        com.ss.android.socialbase.downloader.ae.cw cwVarXt = xt(i);
        if (cwVarXt != null) {
            cwVarXt.j(j, false);
            cwVarXt.r(-1);
            cwVarXt.g(false);
        }
        return cwVarXt;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public void xt(com.ss.android.socialbase.downloader.ae.cw cwVar) {
        j(cwVar);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public synchronized com.ss.android.socialbase.downloader.ae.cw j(int i, int i2) {
        com.ss.android.socialbase.downloader.ae.cw cwVarXt;
        cwVarXt = xt(i);
        if (cwVarXt != null) {
            cwVarXt.up(i2);
        }
        return cwVarXt;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public synchronized boolean j(com.ss.android.socialbase.downloader.ae.cw cwVar) {
        boolean z = true;
        if (cwVar == null) {
            return true;
        }
        if (this.j.get(cwVar.ae()) == null) {
            z = false;
        }
        this.j.put(cwVar.ae(), cwVar);
        return z;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public com.ss.android.socialbase.downloader.ae.cw j(int i, long j, String str, String str2) {
        com.ss.android.socialbase.downloader.ae.cw cwVarXt = xt(i);
        if (cwVarXt != null) {
            cwVarXt.ae(j);
            cwVarXt.up(str);
            if (TextUtils.isEmpty(cwVarXt.tl()) && !TextUtils.isEmpty(str2)) {
                cwVarXt.m(str2);
            }
            cwVarXt.r(3);
        }
        return cwVarXt;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public com.ss.android.socialbase.downloader.ae.cw j(int i, long j) {
        com.ss.android.socialbase.downloader.ae.cw cwVarXt = xt(i);
        if (cwVarXt != null) {
            cwVarXt.j(j, false);
            if (cwVarXt.i() != -3 && cwVarXt.i() != -2 && !com.ss.android.socialbase.downloader.xt.m.ae(cwVarXt.i()) && cwVarXt.i() != -4) {
                cwVarXt.r(4);
            }
        }
        return cwVarXt;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public synchronized void j(int i, List<com.ss.android.socialbase.downloader.ae.xt> list) {
        if (list == null) {
            return;
        }
        r(i);
        for (com.ss.android.socialbase.downloader.ae.xt xtVar : list) {
            if (xtVar != null) {
                j(xtVar);
                if (xtVar.m()) {
                    Iterator<com.ss.android.socialbase.downloader.ae.xt> it = xtVar.ae().iterator();
                    while (it.hasNext()) {
                        j(it.next());
                    }
                }
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public synchronized boolean j(int i, Map<Long, com.ss.android.socialbase.downloader.qv.g> map) {
        this.cw.put(i, map);
        return false;
    }
}
