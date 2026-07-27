package com.bytedance.msdk.ae.xt;

import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class xt {
    private static volatile xt j;

    private xt() {
    }

    public static xt j() {
        if (j == null) {
            synchronized (xt.class) {
                if (j == null) {
                    j = new xt();
                }
            }
        }
        return j;
    }

    public void j(JSONArray jSONArray) {
        if (jSONArray == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.api.plugin.xt.xt(com.bytedance.msdk.core.xt.getContext(), "tt_sdk_test_tool_data_" + com.bytedance.msdk.core.j.qv().vl(), 0).edit().putString("rit_conf", jSONArray.toString()).apply();
    }

    public void j(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.api.plugin.xt.xt(com.bytedance.msdk.core.xt.getContext(), "tt_sdk_test_tool_data_" + com.bytedance.msdk.core.j.qv().vl(), 0).edit().putString("adn_init_conf", jSONObject.toString()).apply();
    }
}
