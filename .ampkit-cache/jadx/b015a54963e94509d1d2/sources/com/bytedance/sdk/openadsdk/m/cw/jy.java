package com.bytedance.sdk.openadsdk.m.cw;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class jy extends j {
    private long cw;
    private String j;
    private long r;
    private long xt;

    @Override // com.bytedance.sdk.openadsdk.m.cw.r
    public void a_(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("preload_url", this.j);
            jSONObject.put("preload_size", this.xt);
            jSONObject.put("load_time", this.cw);
            jSONObject.put("local_cache", this.r);
            j(jSONObject);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.j(th);
        }
    }

    public void cw(long j) {
        this.r = j;
    }

    public void j(String str) {
        this.j = str;
    }

    public void xt(long j) {
        this.cw = j;
    }

    public void j(long j) {
        this.xt = j;
    }
}
