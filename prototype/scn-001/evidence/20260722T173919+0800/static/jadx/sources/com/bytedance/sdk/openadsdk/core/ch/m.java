package com.bytedance.sdk.openadsdk.core.ch;

import androidx.annotation.NonNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class m {
    private JSONObject j;

    public m(JSONObject jSONObject) {
        this.j = jSONObject;
    }

    public int j() {
        JSONObject jSONObject = this.j;
        if (jSONObject != null) {
            return jSONObject.optInt("code", -1);
        }
        return -1;
    }

    @NonNull
    public String toString() {
        JSONObject jSONObject = this.j;
        return jSONObject != null ? jSONObject.toString() : "pitaya error is null";
    }
}
