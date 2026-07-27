package com.bytedance.sdk.openadsdk.core.p;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class ae {
    public boolean j = false;
    public boolean xt = false;
    public boolean cw = false;
    public boolean r = false;
    private boolean up = false;

    public static ae j(String str) {
        ae aeVar = new ae();
        if (TextUtils.isEmpty(str)) {
            return aeVar;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            aeVar.j = jSONObject.optBoolean("use_csj_main", false);
            aeVar.xt = jSONObject.optBoolean("use_layze_layout", false);
            aeVar.cw = jSONObject.optBoolean("create_ad_in_io", false);
            aeVar.r = jSONObject.optBoolean("opt_panel_view", false);
            boolean zOptBoolean = jSONObject.optBoolean("so_lock", false);
            aeVar.up = zOptBoolean;
            if (zOptBoolean) {
                com.bytedance.sdk.openadsdk.l.m.j().mkdirs();
            }
        } catch (Throwable unused) {
        }
        return aeVar;
    }

    @NonNull
    public String toString() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("use_csj_main", this.j);
            jSONObject.put("use_layze_layout", this.xt);
            jSONObject.put("create_ad_in_io", this.cw);
            jSONObject.put("opt_panel_view", this.r);
            jSONObject.put("so_lock", this.up);
            return jSONObject.toString();
        } catch (Throwable unused) {
            return "";
        }
    }
}
