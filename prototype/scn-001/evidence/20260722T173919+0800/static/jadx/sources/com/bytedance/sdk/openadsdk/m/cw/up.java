package com.bytedance.sdk.openadsdk.m.cw;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class up implements r {
    public int cw;
    public long j;
    public int r = 0;
    private int up;
    public long xt;

    @Override // com.bytedance.sdk.openadsdk.m.cw.r
    public void a_(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("total_duration", this.j);
            jSONObject.put("buffers_time", this.xt);
            jSONObject.put("break_reason", this.cw);
            jSONObject.put("video_backup", this.r);
            jSONObject.put("vbtt_skip_type", this.up);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.j(th);
        }
    }

    public void cw(int i) {
        this.r = i;
    }

    public void j(int i) {
        this.up = i;
    }

    public void xt(long j) {
        this.xt = j;
    }

    public void j(long j) {
        this.j = j;
    }

    public void xt(int i) {
        this.cw = i;
    }
}
