package com.bytedance.sdk.openadsdk.core.qv.r;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class tl {
    private JSONObject cw;
    private String j;
    private JSONObject r;
    private String xt;

    public static tl j() {
        return new tl();
    }

    public String cw() {
        return this.xt;
    }

    public JSONObject r() {
        return this.cw;
    }

    public JSONObject up() {
        return this.r;
    }

    public tl xt(String str) {
        this.xt = str;
        return this;
    }

    public tl j(JSONObject jSONObject) {
        this.r = jSONObject;
        return this;
    }

    public tl xt(JSONObject jSONObject) {
        this.cw = jSONObject;
        return this;
    }

    public tl j(String str) {
        this.j = str;
        return this;
    }

    public String xt() {
        return this.j;
    }
}
