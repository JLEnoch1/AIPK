package com.bytedance.pangle.util.xt.xt;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    private List<cw> j = new ArrayList();

    public List<cw> j() {
        return this.j;
    }

    public void j(Set<String> set) {
        ArrayList arrayList = new ArrayList();
        for (cw cwVar : this.j) {
            if (!set.contains(cwVar.vl())) {
                arrayList.add(cwVar);
            }
        }
        this.j = arrayList;
    }

    public void j(List<cw> list) {
        this.j = list;
    }
}
