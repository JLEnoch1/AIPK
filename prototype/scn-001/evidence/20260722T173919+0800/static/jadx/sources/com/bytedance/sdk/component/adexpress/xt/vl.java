package com.bytedance.sdk.component.adexpress.xt;

import com.bytedance.sdk.component.adexpress.xt.oq;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class vl implements oq.j {
    private g cw;
    az j;
    private AtomicBoolean r = new AtomicBoolean(false);
    private List<oq> xt;

    public vl(List<oq> list, g gVar) {
        this.xt = list;
        this.cw = gVar;
    }

    @Override // com.bytedance.sdk.component.adexpress.xt.oq.j
    public boolean cw() {
        return this.r.get();
    }

    @Override // com.bytedance.sdk.component.adexpress.xt.oq.j
    public void j() {
        this.cw.m();
        Iterator<oq> it = this.xt.iterator();
        while (it.hasNext() && !it.next().j(this)) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.xt.oq.j
    public boolean xt(oq oqVar) {
        int iIndexOf = this.xt.indexOf(oqVar);
        return iIndexOf < this.xt.size() - 1 && iIndexOf >= 0;
    }

    @Override // com.bytedance.sdk.component.adexpress.xt.oq.j
    public az xt() {
        return this.j;
    }

    @Override // com.bytedance.sdk.component.adexpress.xt.oq.j
    public void j(oq oqVar) {
        int iIndexOf = this.xt.indexOf(oqVar);
        if (iIndexOf < 0) {
            return;
        }
        do {
            iIndexOf++;
            if (iIndexOf >= this.xt.size()) {
                return;
            }
        } while (!this.xt.get(iIndexOf).j(this));
    }

    @Override // com.bytedance.sdk.component.adexpress.xt.oq.j
    public void j(az azVar) {
        this.j = azVar;
    }

    @Override // com.bytedance.sdk.component.adexpress.xt.oq.j
    public void j(boolean z) {
        this.r.getAndSet(z);
    }
}
