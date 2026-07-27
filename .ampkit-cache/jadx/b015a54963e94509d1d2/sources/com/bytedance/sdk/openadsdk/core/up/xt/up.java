package com.bytedance.sdk.openadsdk.core.up.xt;

import android.text.TextUtils;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class up {
    public int j;
    public Map<String, JSONObject> xt;

    public boolean j() {
        int i = this.j;
        return i > 20000 && i < 100000;
    }

    public static up j(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        int iOptInt = jSONObject.optInt("code");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("result");
        HashMap map = new HashMap();
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("id", "");
                    String strOptString2 = jSONObjectOptJSONObject.optString("req_id", "");
                    if (!TextUtils.isEmpty(j(strOptString, strOptString2))) {
                        map.put(j(strOptString, strOptString2), jSONObjectOptJSONObject);
                    }
                }
            }
        }
        up upVar = new up();
        upVar.xt = map;
        upVar.j = iOptInt;
        return upVar;
    }

    public static String j(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        return str2 + HXBridgeUtil.UNDERLINE_STR + str;
    }
}
