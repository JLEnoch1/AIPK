package com.bytedance.adsdk.xt.xt.xt.j;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class kt implements com.bytedance.adsdk.xt.xt.xt.j {
    private final String j;

    public kt(String str) {
        this.j = str;
    }

    @Override // com.bytedance.adsdk.xt.xt.xt.j
    public Object j(Map<String, JSONObject> map) {
        return this.j;
    }

    public String toString() {
        return xt();
    }

    @Override // com.bytedance.adsdk.xt.xt.xt.j
    public String xt() {
        return "'" + this.j + "'";
    }

    @Override // com.bytedance.adsdk.xt.xt.xt.j
    public com.bytedance.adsdk.xt.xt.r.up j() {
        return com.bytedance.adsdk.xt.xt.r.m.STRING;
    }
}
