package com.bytedance.sdk.openadsdk.core.tj;

import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class rr {
    private String ae;
    private String cw;
    private String j;
    private int m;
    private String r;
    private String tl;
    private JSONObject up;
    private String xt;

    public int ae() {
        return this.m;
    }

    public String cw() {
        return this.cw;
    }

    public JSONObject g() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", this.j);
            jSONObject.put(FileAttachment.KEY_MD5, this.xt);
            jSONObject.put("url", this.cw);
            jSONObject.put("data", this.r);
            jSONObject.put("material_type", this.m);
            jSONObject.put("custom_components", this.up);
            jSONObject.put("express_gesture_priority", this.ae);
            jSONObject.put("rule_id", this.tl);
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
        return jSONObject;
    }

    public String j() {
        return this.j;
    }

    public String m() {
        return this.ae;
    }

    public String r() {
        return this.r;
    }

    public String tl() {
        return this.tl;
    }

    public JSONObject up() {
        return this.up;
    }

    public String xt() {
        return this.xt;
    }

    public static rr j(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        rr rrVar = new rr();
        rrVar.j = jSONObject.optString("id");
        rrVar.r = jSONObject.optString("data");
        rrVar.cw = jSONObject.optString("url");
        rrVar.xt = jSONObject.optString(FileAttachment.KEY_MD5);
        rrVar.ae = jSONObject.optString("express_gesture_priority");
        rrVar.m = jSONObject.optInt("material_type");
        rrVar.up = jSONObject.optJSONObject("custom_components");
        rrVar.tl = jSONObject.optString("rule_id");
        return rrVar;
    }
}
