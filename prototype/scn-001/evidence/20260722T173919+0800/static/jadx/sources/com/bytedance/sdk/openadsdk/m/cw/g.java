package com.bytedance.sdk.openadsdk.m.cw;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class g implements r {
    private int cw;
    private long j;
    private int r;
    private long xt;

    @Override // com.bytedance.sdk.openadsdk.m.cw.r
    public void a_(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("video_start_duration", this.j);
            jSONObject.put("video_cache_size", this.xt);
            jSONObject.put("is_auto_play", this.cw);
            jSONObject.put("is_supplement_replay", this.r);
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
        this.r = i;
    }

    public void xt(int i) {
        this.cw = i;
    }
}
