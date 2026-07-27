package com.bytedance.sdk.openadsdk.core.rn;

import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes3.dex */
public class rn {
    private static final Set<Integer> j = new CopyOnWriteArraySet();
    private static final com.bytedance.sdk.component.utils.v xt = new com.bytedance.sdk.component.utils.v() { // from class: com.bytedance.sdk.openadsdk.core.rn.rn.1
        @Override // com.bytedance.sdk.component.utils.v
        public boolean j(int i) {
            if (com.bytedance.sdk.openadsdk.core.v.xt().uh()) {
                return rn.j.contains(Integer.valueOf(i));
            }
            return true;
        }
    };

    public static com.bytedance.sdk.component.widget.xt.j j(com.bytedance.sdk.openadsdk.core.tj.n nVar) {
        if (nVar == null) {
            return null;
        }
        com.bytedance.sdk.component.widget.xt.j jVar = new com.bytedance.sdk.component.widget.xt.j();
        jVar.j(nVar.ae());
        jVar.j(nVar.os());
        jVar.xt(nVar.fs());
        return jVar;
    }

    public static void xt(int i) {
        j.remove(Integer.valueOf(i));
        xt.xt(i);
    }

    public static void j() {
        if (com.bytedance.sdk.openadsdk.core.v.xt().uh()) {
            com.bytedance.sdk.component.utils.f.j(xt);
        } else {
            j.clear();
        }
    }

    public static void j(int i) {
        if (com.bytedance.sdk.openadsdk.core.v.xt().uh()) {
            j.add(Integer.valueOf(i));
        }
        xt.cw(i);
    }
}
