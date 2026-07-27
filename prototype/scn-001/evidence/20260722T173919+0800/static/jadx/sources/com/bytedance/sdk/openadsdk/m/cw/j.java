package com.bytedance.sdk.openadsdk.m.cw;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class j implements r {
    private com.bykv.vk.openvk.component.video.api.cw.r j;

    public void j(com.bykv.vk.openvk.component.video.api.cw.r rVar) {
        this.j = rVar;
    }

    public com.bykv.vk.openvk.component.video.api.cw.r j() {
        return this.j;
    }

    protected void j(JSONObject jSONObject) {
        try {
            com.bykv.vk.openvk.component.video.api.cw.r rVar = this.j;
            if (rVar == null || jSONObject == null) {
                return;
            }
            JSONObject jSONObjectJ = rVar.j();
            jSONObject.put("pitaya_cache_size", this.j.xt());
            jSONObject.put("pitaya_code", this.j.cw());
            jSONObject.put("pitaya_msg", this.j.r());
            jSONObject.put("ext_plugin_code", jSONObjectJ.optInt("ext_plugin_code"));
            jSONObject.put("package", jSONObjectJ.optJSONObject("package"));
        } catch (Exception unused) {
        }
    }
}
