package com.bytedance.sdk.openadsdk.core.tj;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class mi {
    private static int cw;
    private static int j;
    private static JSONObject r;
    private static int xt;

    public static boolean cw() {
        return cw == 1;
    }

    public static boolean j() {
        return j == 1;
    }

    public static boolean xt() {
        return xt == 1;
    }

    public static void j(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("app_common_config")) == null) {
            return;
        }
        xt(jSONObjectOptJSONObject.optJSONObject("dex_strategy"));
    }

    private static void xt(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() <= 0) {
            return;
        }
        j = jSONObject.optInt("use_dex_load_gdt");
        xt = jSONObject.optInt("use_dex_load_ks");
        cw = jSONObject.optInt("use_dex_load_xiaomi");
        r = jSONObject;
    }

    public static void j(com.bytedance.sdk.component.r.j.xt xtVar) {
        JSONObject jSONObject;
        if (xtVar == null || (jSONObject = r) == null) {
            return;
        }
        xtVar.j("dex_strategy", jSONObject.toString());
    }

    public static void xt(com.bytedance.sdk.component.r.j.xt xtVar) {
        if (xtVar != null) {
            try {
                xt(new JSONObject(xtVar.xt("dex_strategy", "")));
            } catch (JSONException unused) {
            }
        }
    }
}
