package com.bytedance.sdk.openadsdk.core.tj;

import com.qq.e.ads.nativ.NativeUnifiedADAppInfoImpl;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class up {
    private String ae;
    private String cw;
    private String j;
    private int m;
    private int r;
    private int up;
    private String xt;

    public int ae() {
        return this.m;
    }

    public String cw() {
        return this.xt;
    }

    public String j() {
        return this.ae;
    }

    public int m() {
        return this.up;
    }

    public String r() {
        return this.cw;
    }

    public JSONObject tl() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(NativeUnifiedADAppInfoImpl.Keys.APP_NAME, cw());
            jSONObject.put("app_size", ae());
            jSONObject.put("comment_num", m());
            jSONObject.put("download_url", xt());
            jSONObject.put("package_name", r());
            jSONObject.put("score", up());
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.vl.cw(e.toString());
        }
        return jSONObject;
    }

    public int up() {
        return this.r;
    }

    public String xt() {
        return this.j;
    }

    public void cw(String str) {
        this.xt = str;
    }

    public void j(String str) {
        this.ae = str;
    }

    public void r(String str) {
        this.cw = str;
    }

    public void xt(String str) {
        this.j = str;
    }

    public void cw(int i) {
        this.m = i;
    }

    public void j(int i) {
        this.r = i;
    }

    public void xt(int i) {
        this.up = i;
    }
}
