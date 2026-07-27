package com.bytedance.sdk.openadsdk.xt;

import com.bytedance.sdk.component.utils.vl;
import java.io.File;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class j {
    private String cw;
    private long j;
    private long r;
    private long up;
    private String xt;

    public j(JSONObject jSONObject) {
        this.j = jSONObject.optLong("cid");
        this.xt = jSONObject.optString("url");
        this.cw = jSONObject.optString("file_hash");
        this.r = jSONObject.optLong("effective_time");
        this.up = jSONObject.optLong("expiration_time");
    }

    public long cw() {
        return this.r;
    }

    public String j() {
        return this.xt;
    }

    public boolean r() {
        return System.currentTimeMillis() >= this.up;
    }

    public JSONObject up() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("cid", this.j);
            jSONObject.put("url", this.xt);
            jSONObject.put("file_hash", this.cw);
            jSONObject.put("effective_time", this.r);
            jSONObject.put("expiration_time", this.up);
        } catch (Exception e) {
            vl.xt("BrandVideo", e.getMessage());
        }
        return jSONObject;
    }

    public String xt() {
        return this.cw;
    }

    public long j(String str) {
        File file = new File(str, this.cw);
        return file.exists() ? file.lastModified() : System.currentTimeMillis();
    }

    public boolean xt(String str) {
        File file = new File(str, this.cw);
        if (!file.exists()) {
            return false;
        }
        try {
            return file.delete();
        } catch (Exception unused) {
            return false;
        }
    }
}
