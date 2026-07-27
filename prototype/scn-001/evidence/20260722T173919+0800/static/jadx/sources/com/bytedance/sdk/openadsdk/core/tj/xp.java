package com.bytedance.sdk.openadsdk.core.tj;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class xp {
    private String ae;
    private String cw;
    private String j;
    private int m;
    private String r;
    private String tl;
    private int up;
    private int xt;

    public String ae() {
        return this.ae;
    }

    public String cw() {
        return this.cw;
    }

    public JSONObject g() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("wc_skip_type", xt());
            jSONObject.put("wc_miniapp_link", j());
            jSONObject.put("adv_id", cw());
            jSONObject.put("site_id", r());
            jSONObject.put("wc_open_method", m());
            jSONObject.put("wc_miniapp_sdk", ae());
            jSONObject.put("wc_appid", tl());
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.xt("toString failed:" + th.getMessage());
        }
        return jSONObject;
    }

    public String j() {
        return this.j;
    }

    public int m() {
        return this.m;
    }

    public String r() {
        return this.r;
    }

    public String tl() {
        return this.tl;
    }

    public String toString() {
        return g().toString();
    }

    public int up() {
        return this.up;
    }

    public int xt() {
        return this.xt;
    }

    public void cw(String str) {
        this.r = str;
    }

    public void j(String str) {
        this.j = str;
    }

    public void r(String str) {
        this.ae = str;
    }

    public void up(String str) {
        this.tl = str;
    }

    public void xt(String str) {
        this.cw = str;
    }

    public void cw(int i) {
        this.m = i;
    }

    public void j(int i) {
        this.xt = i;
    }

    public void xt(int i) {
        this.up = i;
    }

    public static xp j(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        xp xpVar = new xp();
        try {
            xpVar.j(jSONObject.optInt("wc_skip_type"));
            xpVar.j(jSONObject.optString("wc_miniapp_link"));
            xpVar.xt(jSONObject.optString("adv_id"));
            xpVar.cw(jSONObject.optString("site_id"));
            xpVar.cw(jSONObject.optInt("wc_open_method"));
            xpVar.r(jSONObject.optString("wc_miniapp_sdk"));
            xpVar.up(jSONObject.optString("wc_appid"));
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.xt("parse WechatData failed:" + th.getMessage());
        }
        return xpVar;
    }
}
