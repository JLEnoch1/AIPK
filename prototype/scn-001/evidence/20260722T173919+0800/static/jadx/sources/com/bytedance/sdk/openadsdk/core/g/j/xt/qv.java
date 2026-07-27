package com.bytedance.sdk.openadsdk.core.g.j.xt;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.umeng.analytics.pro.f;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@com.bytedance.sdk.component.qv.xt.xt
public class qv implements com.bytedance.sdk.component.qv.j.j.cw {

    @com.bytedance.sdk.component.qv.xt.j(j = "handle_chain_data")
    private Map<String, Object> ae;

    @com.bytedance.sdk.component.qv.xt.j(j = "event_tag")
    private String cw;

    @com.bytedance.sdk.component.qv.xt.j(j = "material_meta")
    private n j;

    @com.bytedance.sdk.component.qv.xt.j(j = "view")
    private View m;

    @com.bytedance.sdk.component.qv.xt.j(j = "dpa_tag")
    private String r;

    @com.bytedance.sdk.component.qv.xt.j(j = "live_saas_interaction_type")
    private int up = -1;

    @com.bytedance.sdk.component.qv.xt.j(j = f.X)
    private Context xt;

    @Override // com.bytedance.sdk.component.qv.j.j.cw
    public boolean j(Map<String, Object> map, Map<String, Object> map2, com.bytedance.sdk.component.qv.j.j jVar) {
        if (!j()) {
            jVar.xt(map2);
            return true;
        }
        com.bytedance.sdk.openadsdk.core.g.j.j.j.m mVar = new com.bytedance.sdk.openadsdk.core.g.j.j.j.m(this.j, this.xt, this.cw, this.r);
        int i = this.up;
        if (i != -1) {
            mVar.xt(i);
        }
        mVar.j(this.m);
        mVar.xt(this.ae);
        if (new com.bytedance.sdk.openadsdk.core.g.j.j.j.xt(new com.bytedance.sdk.openadsdk.core.g.j.j.j.up(mVar, this.j, jVar, map2, this.cw), this.xt, this.j, this.cw, map2, jVar).j(new HashMap())) {
            jVar.j(map2);
            return false;
        }
        jVar.xt(map2);
        return false;
    }

    private boolean j() {
        return (this.j == null || this.xt == null) ? false : true;
    }
}
