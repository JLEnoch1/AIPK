package com.bytedance.sdk.openadsdk.core.live.up;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.tj.n;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class r {
    public static boolean j(String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                if (jSONObject != null) {
                    String strOptString = jSONObject.optString("name", null);
                    if (TextUtils.equals(strOptString, "ec_reward_gold") || TextUtils.equals(strOptString, "reward_gold") || TextUtils.equals(strOptString, "auth_reward_gold")) {
                        return false;
                    }
                }
            }
            return true;
        } catch (Throwable unused) {
            return true;
        }
    }

    public static boolean j(n nVar) {
        JSONObject jSONObjectUp;
        com.bytedance.sdk.openadsdk.core.ugeno.g.j jVarH = nVar.h();
        return (jVarH == null || (jSONObjectUp = jVarH.up()) == null || jSONObjectUp.optBoolean("landing_type", false)) ? false : true;
    }
}
