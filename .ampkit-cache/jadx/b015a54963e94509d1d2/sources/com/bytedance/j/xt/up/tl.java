package com.bytedance.j.xt.up;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes2.dex */
public final class tl {
    private SharedPreferences j;

    public tl(Context context) {
        this.j = com.bytedance.sdk.openadsdk.api.plugin.xt.xt(context, "npth", 0);
    }

    public void j(String str) {
        this.j.edit().putString("device_id", str).apply();
    }

    public String j() {
        String strUp = com.bytedance.j.xt.tl.j().up();
        return (TextUtils.isEmpty(strUp) || "0".equals(strUp)) ? this.j.getString("device_id", "0") : strUp;
    }
}
