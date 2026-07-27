package com.bytedance.sdk.openadsdk.core.qv;

import com.bytedance.sdk.openadsdk.core.oq;
import com.bytedance.sdk.openadsdk.core.rn.j;

/* JADX INFO: loaded from: classes3.dex */
public class xt implements j.xt {

    private static class j {
        private static xt j = new xt();
    }

    public static xt cw() {
        return j.j;
    }

    @Override // com.bytedance.sdk.openadsdk.core.rn.j.xt
    public void j() {
        com.bytedance.sdk.openadsdk.l.ae.j(new com.bytedance.sdk.component.oq.g("dl_work") { // from class: com.bytedance.sdk.openadsdk.core.qv.xt.1
            @Override // java.lang.Runnable
            public void run() {
                oq.i().j(g.j());
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.rn.j.xt
    public void xt() {
    }

    private xt() {
        com.bytedance.sdk.openadsdk.core.rn.j jVarR = oq.i().r();
        if (jVarR != null) {
            jVarR.j(this);
        }
    }
}
