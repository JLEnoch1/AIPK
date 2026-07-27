package com.bytedance.sdk.openadsdk.upie.j;

import android.text.TextUtils;
import com.bytedance.adsdk.xt.qv;
import com.bytedance.sdk.component.utils.vl;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class j {
    public static String j(String str, JSONObject jSONObject) {
        com.bytedance.adsdk.xt.xt.j jVarJ;
        if (!TextUtils.isEmpty(str) && jSONObject != null) {
            try {
                if (!str.startsWith("${") || !str.endsWith("}") || (jVarJ = com.bytedance.adsdk.xt.xt.j.j(str.substring(2, str.length() - 1))) == null) {
                    return str;
                }
                Object objJ = jVarJ.j(jSONObject);
                return objJ instanceof String ? (String) objJ : objJ instanceof com.bytedance.adsdk.xt.xt.j.j ? String.valueOf(qv.j((com.bytedance.adsdk.xt.xt.j.j) objJ)) : String.valueOf(objJ);
            } catch (Throwable th) {
                vl.j(th);
            }
        }
        return str;
    }
}
