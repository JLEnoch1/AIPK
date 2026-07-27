package com.bytedance.sdk.openadsdk.m.cw;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class vl extends j {
    private String j;
    private long xt;

    public vl(String str, long j) {
        this.j = str;
        this.xt = j;
    }

    @Override // com.bytedance.sdk.openadsdk.m.cw.r
    public void a_(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("preload_url", this.j);
            jSONObject.put("preload_size", this.xt);
            com.bykv.vk.openvk.component.video.api.cw.r rVarJ = j();
            if (rVarJ != null) {
                jSONObject.put("run_task_mills", rVarJ.j().optLong("run_task_mills"));
            }
            j(jSONObject);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.j(th);
        }
    }
}
