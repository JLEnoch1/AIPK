package com.bytedance.sdk.component.tl.xt.j.xt;

import com.bytedance.sdk.component.tl.j.xt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: classes2.dex */
public abstract class j<T extends com.bytedance.sdk.component.tl.j.xt> extends com.bytedance.sdk.component.tl.xt.j.j {
    public com.bytedance.sdk.component.tl.j.up cw;
    public com.bytedance.sdk.component.tl.xt.r.xt.j j;
    private Queue<T> r = new ConcurrentLinkedQueue();
    private Queue<String> up;
    public String xt;

    public j(com.bytedance.sdk.component.tl.xt.r.xt.j jVar, Queue<String> queue, String str, com.bytedance.sdk.component.tl.j.up upVar) {
        this.j = jVar;
        this.up = queue;
        this.cw = upVar;
        this.xt = str;
    }

    public com.bytedance.sdk.component.tl.xt.j.xt j(int i, List<T> list, int i2) {
        com.bytedance.sdk.component.tl.xt.j.xt xtVar = new com.bytedance.sdk.component.tl.xt.j.xt();
        if (list == null || list.size() == 0 || list.get(0) == null || !j(list.get(0))) {
            xtVar.j(false);
            return xtVar;
        }
        xt(i, list, i2);
        xtVar.j(true);
        return xtVar;
    }

    public void xt(T t) {
        if (this.r == null || t == null || !j(t)) {
            return;
        }
        this.r.offer(t);
    }

    @Override // com.bytedance.sdk.component.tl.xt.j.j
    public List<com.bytedance.sdk.component.tl.j.xt> xt(int i, com.bytedance.sdk.component.tl.j.xt xtVar, boolean z, List<String> list, String str) {
        ArrayList arrayList = new ArrayList();
        this.r.size();
        do {
            T tPoll = this.r.poll();
            if (tPoll == null) {
                break;
            }
            arrayList.add(tPoll);
        } while (arrayList.size() != this.j.xt());
        return arrayList;
    }

    private void xt(int i, List<T> list, int i2) {
        com.bytedance.sdk.component.tl.j.xt xtVar;
        int size = this.r.size();
        if ((i == -1 || i == 200 || i == 509 || i == -3) && list != null && list.size() != 0 && size != 0) {
            HashMap map = new HashMap();
            for (T t : this.r) {
                if (t != null) {
                    map.put(t.cw(), t);
                }
            }
            for (T t2 : list) {
                if (t2 != null && (xtVar = (com.bytedance.sdk.component.tl.j.xt) map.get(t2.cw())) != null) {
                    this.r.remove(xtVar);
                }
            }
        }
        this.r.size();
    }

    @Override // com.bytedance.sdk.component.tl.xt.j.j
    public boolean j(String str) {
        return this.r.size() > 0;
    }

    @Override // com.bytedance.sdk.component.tl.xt.j.j
    public boolean xt(int i, String str, com.bytedance.sdk.component.tl.j.xt xtVar) {
        int size = this.r.size();
        int iJ = this.j.j();
        com.bytedance.sdk.component.tl.xt.cw.j.xt(i);
        return size >= iJ;
    }
}
