package com.bytedance.sdk.openadsdk.core.up.xt;

import com.baidu.mapapi.SDKInitializer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class cw {
    public int j;
    public Map<String, Boolean> xt;

    public static cw j(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        int iOptInt = jSONObject.optInt(SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("result");
        if (jSONObjectOptJSONObject == null) {
            return null;
        }
        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
        HashMap map = new HashMap();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            map.put(next, Boolean.valueOf(jSONObjectOptJSONObject.optBoolean(next)));
        }
        cw cwVar = new cw();
        cwVar.xt = map;
        cwVar.j = iOptInt;
        return cwVar;
    }
}
