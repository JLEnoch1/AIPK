package com.bytedance.sdk.openadsdk.core.g.j.xt;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@com.bytedance.sdk.component.qv.xt.xt
public class i implements com.bytedance.sdk.component.qv.j.j.cw {

    @com.bytedance.sdk.component.qv.xt.j(j = "reward_dialog_callback")
    private com.bytedance.sdk.openadsdk.core.component.reward.cw.oq j;

    @Override // com.bytedance.sdk.component.qv.j.j.cw
    public boolean j(Map<String, Object> map, Map<String, Object> map2, com.bytedance.sdk.component.qv.j.j jVar) {
        com.bytedance.sdk.openadsdk.core.component.reward.cw.oq oqVar = this.j;
        if (oqVar == null) {
            jVar.xt(map2);
            return true;
        }
        oqVar.xt();
        jVar.j(map2);
        return true;
    }
}
