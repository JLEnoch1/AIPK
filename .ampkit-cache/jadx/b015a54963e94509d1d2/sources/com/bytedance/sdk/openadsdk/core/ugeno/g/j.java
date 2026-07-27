package com.bytedance.sdk.openadsdk.core.ugeno.g;

import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class j {
    private JSONObject cw;
    private JSONArray j;
    private JSONObject r;
    private JSONObject up;
    private JSONObject xt;

    public JSONObject cw() {
        return this.cw;
    }

    public JSONArray j() {
        return this.j;
    }

    public JSONObject r() {
        return this.r;
    }

    public JSONObject up() {
        return this.up;
    }

    public JSONObject xt() {
        return this.xt;
    }

    public void cw(JSONObject jSONObject) {
        this.r = jSONObject;
    }

    public void j(JSONArray jSONArray) {
        this.j = jSONArray;
    }

    public void r(JSONObject jSONObject) {
        this.up = jSONObject;
    }

    public void xt(JSONObject jSONObject) {
        this.cw = jSONObject;
    }

    public void j(JSONObject jSONObject) {
        this.xt = jSONObject;
    }
}
