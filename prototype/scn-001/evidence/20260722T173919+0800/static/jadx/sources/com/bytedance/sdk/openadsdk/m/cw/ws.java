package com.bytedance.sdk.openadsdk.m.cw;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class ws implements r {
    public long cw;
    public long j;
    public int xt;

    @Override // com.bytedance.sdk.openadsdk.m.cw.r
    public void a_(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("buffers_time", this.j);
            jSONObject.put("buffers_count", this.xt);
            jSONObject.put("total_duration", this.cw);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.j(th);
        }
    }

    public void j(long j) {
        this.j = j;
    }

    public void xt(long j) {
        this.cw = j;
    }

    public void j(int i) {
        this.xt = i;
    }
}
