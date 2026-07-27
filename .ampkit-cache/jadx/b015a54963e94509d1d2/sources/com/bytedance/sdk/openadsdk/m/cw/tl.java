package com.bytedance.sdk.openadsdk.m.cw;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class tl implements r {
    private int cw;
    private long j;
    private Map<String, Object> r;
    private long xt;

    @Override // com.bytedance.sdk.openadsdk.m.cw.r
    public void a_(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        Map<String, Object> map = this.r;
        if (map != null) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                try {
                    jSONObject.put(entry.getKey(), entry.getValue());
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.vl.j(th);
                }
            }
        }
        try {
            jSONObject.put("buffers_time", this.j);
            jSONObject.put("total_duration", this.xt);
            jSONObject.put("vbtt_skip_type", this.cw);
        } catch (Throwable th2) {
            com.bytedance.sdk.component.utils.vl.j(th2);
        }
    }

    public void j(int i) {
        this.cw = i;
    }

    public void xt(long j) {
        this.xt = j;
    }

    public void j(long j) {
        this.j = j;
    }

    public void j(Map<String, Object> map) {
        this.r = map;
    }
}
