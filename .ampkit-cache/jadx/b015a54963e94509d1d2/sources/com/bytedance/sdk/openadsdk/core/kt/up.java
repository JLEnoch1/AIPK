package com.bytedance.sdk.openadsdk.core.kt;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.v;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class up {
    public static boolean j(String str, double d) {
        JSONObject jSONObjectKc = v.xt().kc();
        if (jSONObjectKc != null && !TextUtils.isEmpty(str)) {
            try {
                double dOptDouble = jSONObjectKc.optDouble(str, d);
                if (dOptDouble >= 1.0d || dOptDouble < 0.0d || com.bytedance.sdk.openadsdk.core.jy.xt.j.contains(str)) {
                    return true;
                }
                return com.bytedance.sdk.openadsdk.core.m.xt.j((float) dOptDouble, false);
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.vl.cw("sample throwable:" + th.getMessage());
            }
        }
        return true;
    }
}
