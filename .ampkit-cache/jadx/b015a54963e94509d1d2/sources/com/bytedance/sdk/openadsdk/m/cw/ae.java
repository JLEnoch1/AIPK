package com.bytedance.sdk.openadsdk.m.cw;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class ae implements r {
    private int cw = 0;
    private long j;
    private long xt;

    @Override // com.bytedance.sdk.openadsdk.m.cw.r
    public void a_(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("total_duration", this.j);
            jSONObject.put("buffers_time", this.xt);
            jSONObject.put("video_backup", this.cw);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.j(th);
        }
    }

    public void j(long j) {
        this.j = j;
    }

    public void xt(long j) {
        this.xt = j;
    }

    public void j(int i) {
        this.cw = i;
    }
}
