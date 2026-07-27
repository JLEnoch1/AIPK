package com.bytedance.sdk.openadsdk.core.g.j.j.j;

import com.bytedance.sdk.openadsdk.core.tj.n;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class up implements com.bytedance.sdk.openadsdk.core.g.j.j.j {
    private com.bytedance.sdk.component.qv.j.j cw;
    private n j;
    private Map<String, Object> r;
    private String up;
    private com.bytedance.sdk.openadsdk.core.g.j.j.j xt;

    public up(com.bytedance.sdk.openadsdk.core.g.j.j.j jVar, n nVar, com.bytedance.sdk.component.qv.j.j jVar2, Map<String, Object> map, String str) {
        this.j = nVar;
        this.xt = jVar;
        this.cw = jVar2;
        this.r = map;
        this.up = str;
    }

    @Override // com.bytedance.sdk.openadsdk.core.g.j.j.j
    public boolean j(final Map<String, Object> map) {
        int iJ = com.bytedance.sdk.openadsdk.core.live.xt.j().j(this.j, new com.bytedance.sdk.openadsdk.core.live.j.cw() { // from class: com.bytedance.sdk.openadsdk.core.g.j.j.j.up.1
            @Override // com.bytedance.sdk.openadsdk.core.live.j.cw
            public void j(int i) {
                if (up.this.xt != null && up.this.xt.j(map)) {
                    return;
                }
                up.this.cw.xt(up.this.r);
            }
        }, this.up);
        if (iJ == 1 || iJ == 2) {
            j();
            return true;
        }
        com.bytedance.sdk.openadsdk.core.g.j.j.j jVar = this.xt;
        return jVar != null && jVar.j(map);
    }

    private void j() {
        Map<String, Object> map;
        Map<String, Object> map2 = this.r;
        if (map2 != null) {
            Object obj = map2.get("click_chain");
            Object obj2 = this.r.get("handle_chain_data");
            if (obj == null || !(obj instanceof com.bytedance.sdk.openadsdk.core.xt.j.cw)) {
                return;
            }
            com.bytedance.sdk.openadsdk.core.xt.j.cw cwVar = (com.bytedance.sdk.openadsdk.core.xt.j.cw) obj;
            com.bytedance.sdk.openadsdk.core.xt.j.cw.j jVar = (com.bytedance.sdk.openadsdk.core.xt.j.cw.j) cwVar.j(com.bytedance.sdk.openadsdk.core.xt.j.cw.j.class);
            if (jVar != null) {
                if (obj2 != null && (obj2 instanceof Map)) {
                    map = (Map) obj2;
                } else {
                    map = new HashMap<>();
                }
                jVar.j(map, cwVar);
            }
        }
    }
}
