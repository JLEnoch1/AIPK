package com.bytedance.sdk.openadsdk.core.tj;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class wq {
    public JSONObject j;

    public String j() {
        JSONObject jSONObject = this.j;
        JSONObject jSONObjectOptJSONObject = jSONObject == null ? null : jSONObject.optJSONObject("performance_js");
        return jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("url") : "";
    }

    public String toString() {
        JSONObject jSONObject = this.j;
        return jSONObject == null ? "" : jSONObject.toString();
    }

    public static wq j(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return j(new JSONObject(str));
        } catch (JSONException unused) {
            return null;
        }
    }

    public static wq j(JSONObject jSONObject) {
        wq wqVar = new wq();
        wqVar.j = jSONObject;
        return wqVar;
    }
}
