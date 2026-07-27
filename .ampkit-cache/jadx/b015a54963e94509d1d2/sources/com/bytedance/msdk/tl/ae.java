package com.bytedance.msdk.tl;

import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class ae {
    public static JSONObject j() {
        Map<String, com.bytedance.msdk.j.j.r> mapXt = com.bytedance.msdk.m.xt.xt.j().xt();
        if (mapXt == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, com.bytedance.msdk.j.j.r> entry : mapXt.entrySet()) {
            if (entry.getKey() != null) {
                String[] strArrSplit = entry.getKey().split("\\.");
                if (strArrSplit.length >= 5) {
                    try {
                        jSONObject.put(strArrSplit[4] + "Adapter", entry.getValue().j());
                    } catch (JSONException e) {
                        com.bytedance.sdk.component.utils.vl.j(e);
                    }
                }
            }
        }
        return jSONObject;
    }
}
