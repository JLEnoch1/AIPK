package com.bytedance.sdk.component.adexpress.dynamic.r;

import com.bytedance.sdk.component.utils.vl;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class g {
    public static void j(String str, JSONObject jSONObject) {
        JSONObject jSONObjectQa = com.bytedance.sdk.component.adexpress.xt.qa(str);
        if (jSONObjectQa == null) {
            return;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        JSONObject jSONObjectOptJSONObject = jSONObjectQa.optJSONObject("values");
        if (jSONObjectOptJSONObject == null) {
            return;
        }
        j(jSONObjectOptJSONObject, jSONObject);
    }

    public static String xt(String str, String str2) {
        if (!com.bytedance.sdk.component.adexpress.r.j()) {
            return j.j(str);
        }
        if (str.indexOf(46) < 0) {
            str = str + ".png";
        }
        return str2 + "static/images/" + str;
    }

    public static JSONObject j(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        JSONObject jSONObjectQa = com.bytedance.sdk.component.adexpress.xt.qa(str);
        if (jSONObjectQa == null) {
            return null;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        return j(jSONObject2, jSONObjectQa.optJSONObject("themeValues"), jSONObject);
    }

    private static void j(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject2 == null) {
            jSONObject2 = new JSONObject();
        }
        if (jSONObject == null) {
            return;
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (!jSONObject2.has(next)) {
                try {
                    jSONObject2.put(next, jSONObject.opt(next));
                } catch (JSONException e) {
                    vl.j(e);
                }
            }
        }
    }

    public static JSONObject j(JSONObject... jSONObjectArr) {
        JSONObject jSONObject = new JSONObject();
        for (JSONObject jSONObject2 : jSONObjectArr) {
            if (jSONObject2 != null) {
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    try {
                        jSONObject.put(next, jSONObject2.opt(next));
                    } catch (JSONException e) {
                        vl.j(e);
                    }
                }
            }
        }
        return jSONObject;
    }

    public static String j(String str) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectQa = com.bytedance.sdk.component.adexpress.xt.qa(str);
        if (jSONObjectQa == null || (jSONObjectOptJSONObject = jSONObjectQa.optJSONObject("values")) == null) {
            return null;
        }
        return jSONObjectOptJSONObject.optString("data");
    }

    public static String j(String str, String str2) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectQa = com.bytedance.sdk.component.adexpress.xt.qa(str);
        if (jSONObjectQa == null || (jSONObjectOptJSONObject = jSONObjectQa.optJSONObject("values")) == null) {
            return null;
        }
        return jSONObjectOptJSONObject.optString(str2);
    }

    public static JSONObject j(JSONArray jSONArray) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONArray == null || jSONArray.length() <= 0 || (jSONObjectOptJSONObject = jSONArray.optJSONObject(0)) == null) {
            return null;
        }
        return jSONObjectOptJSONObject.optJSONObject("values");
    }
}
