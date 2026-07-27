package com.bytedance.sdk.openadsdk.core.i.j;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.av.j;
import com.huawei.updatesdk.service.otaupdate.UpdateKey;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class ws extends com.bytedance.sdk.component.j.up<JSONObject, JSONObject> {
    public static void j(com.bytedance.sdk.component.j.i iVar) {
        iVar.j("getDownloadStatus", (com.bytedance.sdk.component.j.up<?, ?>) new ws());
    }

    @Override // com.bytedance.sdk.component.j.up
    public JSONObject j(JSONObject jSONObject, com.bytedance.sdk.component.j.m mVar) throws Exception {
        return j(jSONObject);
    }

    public static JSONObject j(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObject == null) {
            j(jSONObject2, 1, "params is null", 1, 1);
            return jSONObject2;
        }
        try {
            String strOptString = jSONObject.optString("ad_down_load_id");
            if (TextUtils.isEmpty(strOptString)) {
                j(jSONObject2, 1, "ad_down_load_id is null", 1, 1);
                return jSONObject2;
            }
            return j.C0308j.j(strOptString);
        } catch (Throwable unused) {
            return jSONObject2;
        }
    }

    private static void j(JSONObject jSONObject, int i, String str, int i2, int i3) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("code", i);
            jSONObject.put("codeMsg", str);
            jSONObject.put(UpdateKey.MARKET_DLD_STATUS, i2);
            jSONObject.put("downloadProcessRate", i3);
        } catch (Exception unused) {
        }
    }
}
