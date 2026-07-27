package com.bytedance.sdk.openadsdk.core.rn;

import com.umeng.analytics.pro.cj;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class az {
    public static boolean j() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObjectSt = com.bytedance.sdk.openadsdk.core.v.xt().st();
        if (jSONObjectSt == null) {
            return false;
        }
        return jCurrentTimeMillis >= jSONObjectSt.optLong(cj.r, 1707480000000L) && jCurrentTimeMillis <= jSONObjectSt.optLong(cj.s, 1707498000000L);
    }

    public static boolean xt() {
        JSONObject jSONObjectSt = com.bytedance.sdk.openadsdk.core.v.xt().st();
        return jSONObjectSt != null && j() && jSONObjectSt.optInt("force_drop", 0) == 1;
    }
}
