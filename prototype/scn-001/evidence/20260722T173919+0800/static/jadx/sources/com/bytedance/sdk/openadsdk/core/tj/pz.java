package com.bytedance.sdk.openadsdk.core.tj;

import android.os.Build;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class pz {
    public static int cw = 1;
    public static int j;
    public static int xt;

    public static void j(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("app_common_config");
        if (jSONObjectOptJSONObject2 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("ugen_image_load_config")) == null) {
            return;
        }
        j = jSONObjectOptJSONObject.optInt("api", 0);
        xt = jSONObjectOptJSONObject.optInt("size_limit", 0);
        cw = jSONObjectOptJSONObject.optInt("zip_level", 1);
    }

    public static int j(int i, int i2) {
        if (j <= 0 || Build.VERSION.SDK_INT > j || i == 0 || i2 == 0) {
            return 1;
        }
        int i3 = xt;
        if (i >= i3 || i2 >= i3) {
            return Math.max(1, cw);
        }
        return 1;
    }
}
