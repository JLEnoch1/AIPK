package com.bytedance.sdk.component.tl.xt.j;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: classes2.dex */
public class cw implements up {
    private final Queue<String> cw;
    private final up j;
    private com.bytedance.sdk.component.tl.j.up r;
    private com.bytedance.sdk.component.tl.xt.xt.cw.cw up;
    private final r xt;

    public cw(com.bytedance.sdk.component.tl.j.up upVar, com.bytedance.sdk.component.tl.xt.xt.cw.cw cwVar) {
        ConcurrentLinkedQueue concurrentLinkedQueue = new ConcurrentLinkedQueue();
        this.cw = concurrentLinkedQueue;
        this.r = upVar;
        this.up = cwVar;
        this.j = new m(concurrentLinkedQueue, upVar);
        this.xt = new r(this.r);
    }

    @Override // com.bytedance.sdk.component.tl.xt.j.up
    public List<com.bytedance.sdk.component.tl.j.xt> j(int i, com.bytedance.sdk.component.tl.j.xt xtVar, boolean z, List<String> list) {
        return null;
    }

    @Override // com.bytedance.sdk.component.tl.xt.j.up
    public synchronized void j(com.bytedance.sdk.component.tl.j.xt xtVar) {
        if (!com.bytedance.sdk.component.tl.xt.cw.j.g(xtVar, this.r) || !this.up.r()) {
            this.j.j(xtVar);
        }
        if (xtVar != null) {
            this.xt.j(xtVar);
        }
    }

    @Override // com.bytedance.sdk.component.tl.xt.j.up
    public synchronized xt j(int i, List<com.bytedance.sdk.component.tl.j.xt> list, int i2) {
        xt xtVarJ;
        try {
            Iterator<com.bytedance.sdk.component.tl.j.xt> it = list.iterator();
            while (it.hasNext()) {
                this.cw.remove(it.next().cw());
            }
        } catch (Throwable th) {
            xt xtVar = new xt();
            xtVar.j(false);
            xtVar.j("sending exception:" + th.getMessage());
            com.bytedance.sdk.component.tl.xt.cw.cw.cw(th.getMessage(), this.r);
        }
        try {
            this.j.j(i, list, i2);
        } catch (Throwable th2) {
            xt xtVar2 = new xt();
            xtVar2.j(false);
            xtVar2.j("mem exception:" + th2.getMessage());
            com.bytedance.sdk.component.tl.xt.cw.cw.cw(th2.getMessage(), this.r);
        }
        try {
            xtVarJ = this.xt.j(i, list, i2);
        } catch (Exception e) {
            xt xtVar3 = new xt();
            xtVar3.j(false);
            xtVar3.j("db exception:" + e.getMessage());
            com.bytedance.sdk.component.tl.xt.cw.cw.cw(e.getMessage(), this.r);
            xtVarJ = xtVar3;
        }
        return xtVarJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.sdk.component.tl.xt.j.up
    public synchronized List<com.bytedance.sdk.component.tl.j.xt> j(int i, com.bytedance.sdk.component.tl.j.xt xtVar, boolean z, String str) {
        List list;
        boolean z2;
        List<com.bytedance.sdk.component.tl.j.xt> listJ = this.j.j(i, xtVar, z, (List<String>) null);
        if (listJ != null && listJ.size() != 0) {
            int size = listJ.size();
            list = listJ;
            if (com.bytedance.sdk.component.tl.xt.cw.j.j(i)) {
                List<com.bytedance.sdk.component.tl.j.xt> listJ2 = this.xt.j((com.bytedance.sdk.component.tl.j.xt) listJ.get(0), size, i, z);
                list = listJ;
                if (listJ2 != null) {
                    list = listJ;
                    if (listJ2.size() != 0) {
                        listJ2.size();
                        HashMap map = new HashMap();
                        for (com.bytedance.sdk.component.tl.j.xt xtVar2 : listJ2) {
                            map.put(xtVar2.cw(), xtVar2);
                        }
                        ArrayList arrayList = new ArrayList(this.cw);
                        arrayList.size();
                        for (com.bytedance.sdk.component.tl.j.xt xtVar3 : listJ2) {
                            Iterator it = arrayList.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    z2 = false;
                                    break;
                                }
                                if (TextUtils.equals(xtVar3.cw(), (String) it.next())) {
                                    z2 = true;
                                    break;
                                }
                            }
                            if (z2) {
                                map.remove(xtVar3.cw());
                            }
                        }
                        for (com.bytedance.sdk.component.tl.j.xt xtVar4 : listJ) {
                            map.put(xtVar4.cw(), xtVar4);
                        }
                        listJ.clear();
                        Set setKeySet = map.keySet();
                        map.size();
                        Iterator it2 = setKeySet.iterator();
                        while (it2.hasNext()) {
                            listJ.add(map.get((String) it2.next()));
                        }
                        listJ2.clear();
                        list = listJ;
                    }
                }
            }
        } else {
            ArrayList<String> arrayList2 = new ArrayList(this.cw);
            int size2 = arrayList2.size();
            List<com.bytedance.sdk.component.tl.j.xt> listJ3 = this.xt.j(i, xtVar, z, arrayList2);
            if (listJ3 != null && listJ3.size() != 0) {
                listJ3.size();
                HashMap map2 = new HashMap();
                for (com.bytedance.sdk.component.tl.j.xt xtVar5 : listJ3) {
                    map2.put(xtVar5.cw(), xtVar5);
                }
                if (size2 != 0) {
                    for (String str2 : arrayList2) {
                        if (map2.get(str2) != null) {
                            map2.remove(str2);
                        }
                    }
                }
                listJ3.clear();
                Set setKeySet2 = map2.keySet();
                map2.size();
                Iterator it3 = setKeySet2.iterator();
                while (it3.hasNext()) {
                    listJ3.add(map2.get((String) it3.next()));
                }
            }
            list = listJ3;
        }
        if (list != null && !list.isEmpty()) {
            list.size();
            Iterator it4 = list.iterator();
            while (it4.hasNext()) {
                this.cw.offer(((com.bytedance.sdk.component.tl.j.xt) it4.next()).cw());
            }
            return list;
        }
        return new ArrayList();
    }

    @Override // com.bytedance.sdk.component.tl.xt.j.up
    public synchronized boolean j(int i, String str, com.bytedance.sdk.component.tl.j.xt xtVar) {
        if (this.j.j(i, str, xtVar)) {
            com.bytedance.sdk.component.tl.xt.cw.cw.xt("_opt", "cacheManager check result : memory meet ".concat(String.valueOf(str)), this.r);
            return true;
        }
        if (!com.bytedance.sdk.component.tl.xt.cw.j.j(i) || !this.xt.j(i, str, xtVar)) {
            return false;
        }
        com.bytedance.sdk.component.tl.xt.cw.cw.xt("_opt", "cacheManager check result : db meet ".concat(String.valueOf(str)), this.r);
        return true;
    }
}
