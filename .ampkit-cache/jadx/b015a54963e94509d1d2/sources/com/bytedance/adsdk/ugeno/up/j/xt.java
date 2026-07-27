package com.bytedance.adsdk.ugeno.up.j;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class xt implements cw {
    private List<r> j = new CopyOnWriteArrayList();

    @Override // com.bytedance.adsdk.ugeno.up.j.cw
    public void j(r rVar) {
        this.j.add(rVar);
    }

    @Override // com.bytedance.adsdk.ugeno.up.j.cw
    public void j(String str) {
        if (this.j.isEmpty()) {
            return;
        }
        Iterator<r> it = this.j.iterator();
        while (it.hasNext()) {
            it.next().j(str);
        }
    }
}
