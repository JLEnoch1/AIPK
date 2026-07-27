package com.qq.e.comm.constants;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class LoadAdParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LoginType f17689a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f17690b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f17691c;
    private String d;
    private Map<String, String> e;
    private JSONObject f;
    private final JSONObject g = new JSONObject();

    public Map getDevExtra() {
        return this.e;
    }

    public String getDevExtraJsonString() {
        try {
            Map<String, String> map = this.e;
            return (map == null || map.size() <= 0) ? "" : new JSONObject(this.e).toString();
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public JSONObject getExtraInfo() {
        return this.f;
    }

    public String getLoginAppId() {
        return this.f17690b;
    }

    public String getLoginOpenid() {
        return this.f17691c;
    }

    public LoginType getLoginType() {
        return this.f17689a;
    }

    public JSONObject getParams() {
        return this.g;
    }

    public String getUin() {
        return this.d;
    }

    public void setDevExtra(Map<String, String> map) {
        this.e = map;
    }

    public void setExtraInfo(JSONObject jSONObject) {
        this.f = jSONObject;
    }

    public void setLoginAppId(String str) {
        this.f17690b = str;
    }

    public void setLoginOpenid(String str) {
        this.f17691c = str;
    }

    public void setLoginType(LoginType loginType) {
        this.f17689a = loginType;
    }

    public void setUin(String str) {
        this.d = str;
    }

    public String toString() {
        return "LoadAdParams{, loginType=" + this.f17689a + ", loginAppId=" + this.f17690b + ", loginOpenid=" + this.f17691c + ", uin=" + this.d + ", passThroughInfo=" + this.e + ", extraInfo=" + this.f + '}';
    }
}
