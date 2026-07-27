package com.bytedance.sdk.openadsdk.core.g.j.j.j;

import android.content.Context;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.ugeno.oq;
import com.bytedance.sdk.openadsdk.core.xt.j.xt.cw;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class xt implements com.bytedance.sdk.openadsdk.core.g.j.j.j {
    private String cw;
    private Context j;
    private Map<String, Object> m;
    private com.bytedance.sdk.openadsdk.core.g.j.j.j r;
    private com.bytedance.sdk.component.qv.j.j up;
    private n xt;

    public xt(com.bytedance.sdk.openadsdk.core.g.j.j.j jVar, Context context, n nVar, String str, Map<String, Object> map, com.bytedance.sdk.component.qv.j.j jVar2) {
        this.r = jVar;
        this.j = context;
        this.xt = nVar;
        this.cw = str;
        this.up = jVar2;
        this.m = map;
    }

    @Override // com.bytedance.sdk.openadsdk.core.g.j.j.j
    public boolean j(final Map<String, Object> map) {
        if (!com.bytedance.sdk.openadsdk.core.xt.j.xt.cw.j(this.xt, false)) {
            com.bytedance.sdk.openadsdk.core.g.j.j.j jVar = this.r;
            return jVar != null && jVar.j(map);
        }
        if (oq.up(this.xt)) {
            com.bytedance.sdk.openadsdk.core.g.j.j.j jVar2 = this.r;
            return jVar2 != null && jVar2.j(map);
        }
        if (oq.r(this.xt)) {
            com.bytedance.sdk.openadsdk.core.g.j.j.j jVar3 = this.r;
            return jVar3 != null && jVar3.j(map);
        }
        new com.bytedance.sdk.openadsdk.core.xt.j.xt.cw(this.xt, this.j).j(this.cw).j(new cw.j() { // from class: com.bytedance.sdk.openadsdk.core.g.j.j.j.xt.1
            @Override // com.bytedance.sdk.openadsdk.core.xt.j.xt.cw.j
            public void j() {
                if (xt.this.r.j(map)) {
                    return;
                }
                xt.this.up.xt(xt.this.m);
            }
        });
        return true;
    }
}
