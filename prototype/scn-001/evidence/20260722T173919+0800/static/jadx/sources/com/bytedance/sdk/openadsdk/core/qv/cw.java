package com.bytedance.sdk.openadsdk.core.qv;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class cw {
    private JSONObject j;

    public cw(JSONObject jSONObject) {
        this.j = jSONObject;
    }

    public int ae() {
        JSONObject jSONObject = this.j;
        if (jSONObject == null) {
            return 1;
        }
        return jSONObject.optInt("max_interface", 1);
    }

    public boolean cw() {
        JSONObject jSONObject = this.j;
        return jSONObject != null && jSONObject.optInt("enable_install_interface", 0) == 1;
    }

    public boolean j() {
        JSONObject jSONObject = this.j;
        return jSONObject == null || jSONObject.optInt("enable_install_notification", 1) == 1;
    }

    public int m() {
        JSONObject jSONObject = this.j;
        if (jSONObject == null) {
            return 1;
        }
        return jSONObject.optInt("max_notification", 1);
    }

    public long r() {
        JSONObject jSONObject = this.j;
        if (jSONObject == null) {
            return 300L;
        }
        return jSONObject.optLong("uninstall_delay", 300L);
    }

    public long up() {
        JSONObject jSONObject = this.j;
        if (jSONObject == null) {
            return 1800L;
        }
        return jSONObject.optLong("notification_internal", 1800L);
    }

    public boolean xt() {
        JSONObject jSONObject = this.j;
        return jSONObject == null || jSONObject.optInt("enable_active_notification", 1) == 1;
    }
}
