package com.bytedance.sdk.openadsdk.m.cw;

import com.baidu.mapapi.SDKInitializer;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class az implements r {
    private int ae;
    private int cw;
    private long g;
    private long j;
    private JSONArray m;
    private int oq;
    private boolean qv;
    private int r;
    private long tl;
    private String up;
    private long xt;

    @Override // com.bytedance.sdk.openadsdk.m.cw.r
    public void a_(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("buffers_time", this.j);
            jSONObject.put("total_duration", this.xt);
            jSONObject.put(SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE, this.cw);
            jSONObject.put("extra_error_code", this.r);
            jSONObject.put("error_message", this.up);
            jSONObject.put("event_list", this.m);
            jSONObject.put("vbtt_skip_type", this.ae);
            jSONObject.put("video_cache_size", this.tl);
            jSONObject.put("current", this.g);
            jSONObject.put("percent", this.oq);
            jSONObject.put("has_endcard_skip", this.qv);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.j(th);
        }
    }

    public void cw(long j) {
        this.j = j;
    }

    public void j(boolean z) {
        this.qv = z;
    }

    public void r(long j) {
        this.xt = j;
    }

    public void xt(long j) {
        this.tl = j;
    }

    public void cw(int i) {
        this.cw = i;
    }

    public void j(long j) {
        this.g = j;
    }

    public void r(int i) {
        this.r = i;
    }

    public void xt(int i) {
        this.ae = i;
    }

    public void j(int i) {
        this.oq = i;
    }

    public void j(JSONArray jSONArray) {
        this.m = jSONArray;
    }

    public void j(String str) {
        this.up = str;
    }
}
