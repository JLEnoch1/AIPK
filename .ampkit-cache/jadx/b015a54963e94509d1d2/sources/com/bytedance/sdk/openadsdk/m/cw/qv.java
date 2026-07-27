package com.bytedance.sdk.openadsdk.m.cw;

import com.baidu.mapapi.SDKInitializer;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class qv extends j {
    private long cw;
    private String j;
    private String m;
    private int r;
    private String up;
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
            jSONObject.put(SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE, this.r);
            jSONObject.put("error_message", this.up);
            jSONObject.put("error_message_server", this.m);
            j(jSONObject);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.j(th);
        }
    }

    public void cw(String str) {
        this.m = str;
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

    public void xt(String str) {
        this.up = str;
    }

    public void j(int i) {
        this.r = i;
    }
}
