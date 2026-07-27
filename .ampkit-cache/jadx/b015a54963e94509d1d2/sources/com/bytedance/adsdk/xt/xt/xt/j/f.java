package com.bytedance.adsdk.xt.xt.xt.j;

import android.text.TextUtils;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class f implements com.bytedance.adsdk.xt.xt.xt.j {
    private final String j;

    public f(String str) {
        this.j = str;
    }

    @Override // com.bytedance.adsdk.xt.xt.xt.j
    public Object j(Map<String, JSONObject> map) {
        Object objJ;
        if (map == null || map.size() <= 0 || (objJ = j(this.j, map.get("default_key"))) == JSONObject.NULL) {
            return null;
        }
        return objJ;
    }

    public String toString() {
        return "VariableNode [literals=" + this.j + "]";
    }

    @Override // com.bytedance.adsdk.xt.xt.xt.j
    public String xt() {
        return this.j;
    }

    @Override // com.bytedance.adsdk.xt.xt.xt.j
    public com.bytedance.adsdk.xt.xt.r.up j() {
        return com.bytedance.adsdk.xt.xt.r.m.VARIABLE;
    }

    public Object j(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return j(str.split("\\."), 0, jSONObject);
    }

    private Object j(String[] strArr, int i, JSONObject jSONObject) {
        Object objOpt;
        if (strArr != null && strArr.length > 0 && i < strArr.length && jSONObject != null) {
            String str = strArr[i];
            int iIndexOf = str.indexOf("[");
            int iIndexOf2 = str.indexOf("]");
            if (iIndexOf >= 0 && iIndexOf2 >= 0 && iIndexOf <= iIndexOf2) {
                String strSubstring = str.substring(0, iIndexOf);
                try {
                    int i2 = Integer.parseInt(str.substring(iIndexOf + 1, iIndexOf2));
                    Object objOpt2 = jSONObject.opt(strSubstring);
                    objOpt = objOpt2 instanceof JSONArray ? ((JSONArray) objOpt2).opt(i2) : null;
                } catch (NumberFormatException e) {
                    com.bytedance.sdk.component.utils.vl.j(e);
                    return null;
                }
            } else {
                objOpt = jSONObject.opt(str);
            }
            if (i == strArr.length - 1) {
                return objOpt;
            }
            if (objOpt instanceof String) {
                try {
                    return j(strArr, i + 1, new JSONObject((String) objOpt));
                } catch (JSONException e2) {
                    com.bytedance.sdk.component.utils.vl.j(e2);
                    return objOpt;
                }
            }
            if (objOpt instanceof JSONObject) {
                return j(strArr, i + 1, (JSONObject) objOpt);
            }
        }
        return null;
    }
}
