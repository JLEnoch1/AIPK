package com.bytedance.sdk.openadsdk.core.ugeno.component.interact;

import com.bytedance.sdk.openadsdk.core.kt.ws;
import com.bytedance.sdk.openadsdk.core.tj.n;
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
        To view partially-correct add '--show-bad-code' argument
    */
    public void j(boolean r4, java.util.Map<java.lang.String, java.lang.Object> r5) {
        /*
            r3 = this;
            com.bytedance.sdk.openadsdk.core.tj.n r0 = r3.j
            java.lang.String r0 = com.bytedance.sdk.openadsdk.core.tj.a.cw(r0)
            if (r5 == 0) goto L20
            java.lang.String r1 = "render_type"
            java.lang.Object r1 = r5.get(r1)
            boolean r2 = r1 instanceof java.lang.Integer
            if (r2 == 0) goto L20
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            r2 = 1
            if (r1 != r2) goto L1c
            goto L21
        L1c:
            if (r1 != 0) goto L20
            r2 = 2
            goto L21
        L20:
            r2 = -1
        L21:
            com.bytedance.sdk.openadsdk.core.tj.n r1 = r3.j
            com.bytedance.sdk.openadsdk.core.ugeno.component.interact.oq.j(r1, r4, r0, r2, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.ugeno.component.interact.cw.j(boolean, java.util.Map):void");
    }
}
