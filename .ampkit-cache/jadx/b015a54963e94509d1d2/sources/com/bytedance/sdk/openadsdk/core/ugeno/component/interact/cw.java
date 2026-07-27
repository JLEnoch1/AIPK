package com.bytedance.sdk.openadsdk.core.ugeno.component.interact;

import com.bytedance.sdk.openadsdk.core.kt.ws;
import com.bytedance.sdk.openadsdk.core.tj.a;
import com.bytedance.sdk.openadsdk.core.tj.n;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class cw {
    n j;

    cw(n nVar) {
        this.j = nVar;
    }

    public void j(final int i, final boolean z) {
        ws.j().xt(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.component.interact.cw.1
            @Override // com.bytedance.sdk.openadsdk.vl.j.j
            public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("render_type", Integer.valueOf(i));
                jSONObject.putOpt("is_root_container", Boolean.valueOf(z));
                return com.bytedance.sdk.openadsdk.core.kt.j.xt.xt().tl(cw.this.j.os()).j("stats_easy_playable_render_start").xt(jSONObject.toString());
            }
        }, "stats_easy_playable_render_start");
    }

    public void xt(final int i) {
        ws.j().xt(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.component.interact.cw.3
            @Override // com.bytedance.sdk.openadsdk.vl.j.j
            public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("render_type", Integer.valueOf(i));
                return com.bytedance.sdk.openadsdk.core.kt.j.xt.xt().tl(cw.this.j.os()).j("stats_easy_playable_inject_view").xt(jSONObject.toString());
            }
        }, "stats_easy_playable_inject_view");
    }

    public void j(final int i) {
        ws.j().xt(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.component.interact.cw.2
            @Override // com.bytedance.sdk.openadsdk.vl.j.j
            public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("render_type", Integer.valueOf(i));
                return com.bytedance.sdk.openadsdk.core.kt.j.xt.xt().tl(cw.this.j.os()).j("stats_easy_playable_render_exec").xt(jSONObject.toString());
            }
        }, "stats_easy_playable_render_exec");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void j(boolean z, Map<String, Object> map) {
        int i;
        String strCw = a.cw(this.j);
        if (map != null) {
            Object obj = map.get("render_type");
            if (obj instanceof Integer) {
                int iIntValue = ((Integer) obj).intValue();
                i = iIntValue != 1 ? iIntValue == 0 ? 2 : -1 : 1;
            }
        }
        oq.j(this.j, z, strCw, i, map);
    }
}
