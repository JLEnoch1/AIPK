package com.bytedance.sdk.openadsdk.core.tj;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class gx {
    private String cw;
    private int j;
    private String r;
    private int xt;

    public static gx j(String str) {
        try {
            return j(new JSONObject(str));
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.vl.xt("LiveSdkConfig", "parse failed:".concat(String.valueOf(e)));
            return new gx();
        }
    }

    public String cw() {
        return this.cw;
    }

    public String r() {
        return this.r;
    }

    public String toString() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("ad_live_status", j());
            jSONObject.put("app_id", xt());
            jSONObject.put("partner", cw());
            jSONObject.put("secure_key", r());
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
        return jSONObject.toString();
    }

    public boolean up() {
        return this.j == 1;
    }

    public int xt() {
        return this.xt;
    }

    public void cw(String str) {
        this.r = str;
    }

    public void xt(int i) {
        this.xt = i;
    }

    public void xt(String str) {
        this.cw = str;
    }

    public static gx j(JSONObject jSONObject) {
        gx gxVar = new gx();
        gxVar.j(jSONObject.optInt("ad_live_status"));
        gxVar.xt(jSONObject.optInt("app_id"));
        gxVar.xt(jSONObject.optString("partner"));
        gxVar.cw(jSONObject.optString("secure_key"));
        return gxVar;
    }

    public int j() {
        return this.j;
    }

    public void j(int i) {
        this.j = i;
    }
}
