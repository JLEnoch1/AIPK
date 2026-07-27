package com.bytedance.adsdk.xt.xt.xt.j;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class az implements com.bytedance.adsdk.xt.xt.xt.j {
    private Number j;

    public az(String str) {
        if (str.indexOf(46) < 0) {
            try {
                this.j = Integer.valueOf(str);
            } catch (NumberFormatException unused) {
                this.j = Long.valueOf(str);
            }
        } else {
            Float fValueOf = Float.valueOf(str);
            this.j = fValueOf;
            if (Float.isInfinite(fValueOf.floatValue())) {
                this.j = Double.valueOf(str);
            }
        }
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
        return this.j.toString();
    }

    @Override // com.bytedance.adsdk.xt.xt.xt.j
    public com.bytedance.adsdk.xt.xt.r.up j() {
        return com.bytedance.adsdk.xt.xt.r.m.NUMBER;
    }
}
