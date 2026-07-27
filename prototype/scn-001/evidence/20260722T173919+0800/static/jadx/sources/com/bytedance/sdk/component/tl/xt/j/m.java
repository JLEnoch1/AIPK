package com.bytedance.sdk.component.tl.xt.j;

import com.bytedance.sdk.component.tl.xt.j.xt.ae;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;

/* JADX INFO: loaded from: classes2.dex */
public class m implements up {
    private List<com.bytedance.sdk.component.tl.xt.j.xt.j> j = new ArrayList();

    public m(Queue<String> queue, com.bytedance.sdk.component.tl.j.up upVar) {
        if (com.bytedance.sdk.component.tl.xt.xt.j.j(upVar)) {
            this.j.add(new com.bytedance.sdk.component.tl.xt.j.xt.cw(upVar.ae(), queue, upVar));
        }
        if (com.bytedance.sdk.component.tl.xt.xt.j.up(upVar)) {
            this.j.add(new com.bytedance.sdk.component.tl.xt.j.xt.r(upVar.j() != null ? upVar.j() : upVar.tl(), queue, upVar));
        }
        if (com.bytedance.sdk.component.tl.xt.xt.j.xt(upVar)) {
            this.j.add(new com.bytedance.sdk.component.tl.xt.j.xt.up(upVar.tl(), queue, upVar));
        }
        if (com.bytedance.sdk.component.tl.xt.xt.j.cw(upVar)) {
            this.j.add(new com.bytedance.sdk.component.tl.xt.j.xt.m(upVar.tl(), queue, upVar));
        }
        if (com.bytedance.sdk.component.tl.xt.xt.j.r(upVar)) {
            this.j.add(new com.bytedance.sdk.component.tl.xt.j.xt.xt(upVar.g(), queue, upVar));
        }
        if (com.bytedance.sdk.component.tl.xt.xt.j.m(upVar)) {
            this.j.add(new ae(upVar.m(), queue, upVar));
        }
    }

    @Override // com.bytedance.sdk.component.tl.xt.j.up
    public List<com.bytedance.sdk.component.tl.j.xt> j(int i, com.bytedance.sdk.component.tl.j.xt xtVar, boolean z, String str) {
        return null;
    }

    @Override // com.bytedance.sdk.component.tl.xt.j.up
    public void j(com.bytedance.sdk.component.tl.j.xt xtVar) {
        Iterator<com.bytedance.sdk.component.tl.xt.j.xt.j> it = this.j.iterator();
        while (it.hasNext()) {
            it.next().xt(xtVar);
        }
    }

    @Override // com.bytedance.sdk.component.tl.xt.j.up
    public xt j(int i, List<com.bytedance.sdk.component.tl.j.xt> list, int i2) {
        Iterator<com.bytedance.sdk.component.tl.xt.j.xt.j> it = this.j.iterator();
        xt xtVarJ = null;
        while (it.hasNext()) {
            xtVarJ = it.next().j(i, list, i2);
            if (xtVarJ.j()) {
                break;
            }
        }
        return xtVarJ;
    }

    @Override // com.bytedance.sdk.component.tl.xt.j.up
    public List<com.bytedance.sdk.component.tl.j.xt> j(int i, com.bytedance.sdk.component.tl.j.xt xtVar, boolean z, List<String> list) {
        Iterator<com.bytedance.sdk.component.tl.xt.j.xt.j> it = this.j.iterator();
        while (it.hasNext()) {
            List<com.bytedance.sdk.component.tl.j.xt> listJ = it.next().j(i, xtVar, z, list, "get");
            if (listJ != null && listJ.size() != 0) {
                return listJ;
            }
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.tl.xt.j.up
    public boolean j(int i, String str, com.bytedance.sdk.component.tl.j.xt xtVar) {
        Iterator<com.bytedance.sdk.component.tl.xt.j.xt.j> it = this.j.iterator();
        while (it.hasNext()) {
            if (it.next().j(i, str, xtVar)) {
                return true;
            }
        }
        return false;
    }
}
