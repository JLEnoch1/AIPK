package com.bytedance.msdk.cw.cw.xt;

import com.bytedance.msdk.cw.cw.xt.j;
import com.bytedance.msdk.tl.p;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class up implements j.InterfaceC0243j {
    private com.bytedance.msdk.cw.m.j.xt cw;
    private List<j> j = new CopyOnWriteArrayList();
    private com.bytedance.msdk.cw.m.xt.xt xt;

    public up(List<j> list) {
        if (p.j(list)) {
            return;
        }
        this.j.addAll(list);
    }

    @Override // com.bytedance.msdk.cw.cw.xt.j.InterfaceC0243j
    public com.bytedance.msdk.cw.m.j.xt xt() {
        return this.cw;
    }

    public void j(com.bytedance.msdk.cw.m.j.xt xtVar, com.bytedance.msdk.cw.m.xt.xt xtVar2) {
        this.cw = xtVar;
        this.xt = xtVar2;
        if (p.j(this.j)) {
            return;
        }
        com.bytedance.msdk.j.up.m.j(new Runnable() { // from class: com.bytedance.msdk.cw.cw.xt.up.1
            @Override // java.lang.Runnable
            public void run() {
                ((j) up.this.j.get(0)).j(up.this);
            }
        });
    }

    @Override // com.bytedance.msdk.cw.cw.xt.j.InterfaceC0243j
    public com.bytedance.msdk.cw.m.xt.xt j() {
        return this.xt;
    }

    @Override // com.bytedance.msdk.cw.cw.xt.j.InterfaceC0243j
    public void j(j jVar) {
        int iIndexOf;
        if (p.j(this.j) || jVar == null || (iIndexOf = this.j.indexOf(jVar)) == -1 || iIndexOf >= this.j.size() - 1) {
            return;
        }
        this.j.get(iIndexOf + 1).j(this);
    }
}
