package com.bytedance.sdk.openadsdk.m.cw;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class cw implements r {
    private int ae;
    private int cw;
    private long j;
    private long m;
    private int r;
    private long up;
    private long xt;

    @Override // com.bytedance.sdk.openadsdk.m.cw.r
    public void a_(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("buffers_time", this.j);
            jSONObject.put("total_duration", this.xt);
            jSONObject.put("vbtt_skip_type", this.cw);
            jSONObject.put("skip_reason", this.r);
            jSONObject.put("video_cache_size", this.up);
            jSONObject.put("current", this.m);
            jSONObject.put("percent", this.ae);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.j(th);
        }
    }

    public void cw(long j) {
        this.j = j;
    }

    public void j(long j) {
        this.m = j;
    }

    public void r(long j) {
        this.xt = j;
    }

    public void xt(long j) {
        this.up = j;
    }

    public void cw(int i) {
        this.r = i;
    }

    public void j(int i) {
        this.ae = i;
    }

    public void xt(int i) {
        this.cw = i;
    }
}
