package com.bytedance.sdk.openadsdk.core.tj;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class qb {
    private long cw;
    private int j;
    private int r;
    private int up;
    private int xt;

    public static qb j(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        qb qbVar = new qb();
        qbVar.j = jSONObject.optInt("auth_type");
        qbVar.xt = jSONObject.optInt("auth_time");
        qbVar.cw = jSONObject.optLong("auth_out_time");
        qbVar.r = jSONObject.optInt("video_open_deeplink");
        qbVar.up = jSONObject.optInt("reject_in");
        return qbVar;
    }

    public int cw() {
        return this.xt;
    }

    public int m() {
        return this.up;
    }

    public int r() {
        return this.r;
    }

    public long up() {
        return this.cw;
    }

    public int xt() {
        return this.j;
    }

    public JSONObject j() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("auth_type", this.j);
            jSONObject.put("auth_time", this.xt);
            jSONObject.put("auth_out_time", this.cw);
            jSONObject.put("video_open_deeplink", this.r);
            jSONObject.put("reject_in", this.up);
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
        return jSONObject;
    }
}
