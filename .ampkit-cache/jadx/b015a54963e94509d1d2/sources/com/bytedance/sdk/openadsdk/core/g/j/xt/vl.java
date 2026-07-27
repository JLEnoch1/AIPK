package com.bytedance.sdk.openadsdk.core.g.j.xt;

import android.content.Context;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.xp;
import com.umeng.analytics.pro.f;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@com.bytedance.sdk.component.qv.xt.xt
public class vl implements com.bytedance.sdk.component.qv.j.j.cw {

    @com.bytedance.sdk.component.qv.xt.j(j = "convert_from_landing_page")
    private boolean cw;

    @com.bytedance.sdk.component.qv.xt.j(j = "material_meta")
    private n j;

    @com.bytedance.sdk.component.qv.xt.j(j = "source")
    private int m;

    @com.bytedance.sdk.component.qv.xt.j(j = "event_tag")
    private String r;

    @com.bytedance.sdk.component.qv.xt.j(j = "wc_miniapp_info")
    private JSONObject up;

    @com.bytedance.sdk.component.qv.xt.j(j = f.X)
    private Context xt;

    @Override // com.bytedance.sdk.component.qv.j.j.cw
    public boolean j(Map<String, Object> map, Map<String, Object> map2, com.bytedance.sdk.component.qv.j.j jVar) {
        if (!j()) {
            jVar.xt(map2);
            return true;
        }
        com.bytedance.sdk.openadsdk.core.g.j.j.j.tl tlVar = new com.bytedance.sdk.openadsdk.core.g.j.j.j.tl(xp.j(this.up), this.xt, this.cw, this.r, map2, jVar, this.m);
        tlVar.j(this.j);
        if (tlVar.j(new HashMap())) {
            jVar.j(map2);
        } else {
            jVar.xt(map2);
        }
        return true;
    }

    private boolean j() {
        return (this.j == null || this.xt == null || this.up == null) ? false : true;
    }
}
