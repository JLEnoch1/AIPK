package com.bytedance.sdk.openadsdk.core.tj;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class st {
    private String cw;
    private String j;
    private String m;
    private String r;
    private String up;
    private String xt;

    public st(String str, String str2, String str3, String str4) {
        this.j = str3;
        this.xt = str2;
        this.r = str;
        this.cw = str4;
    }

    public JSONObject cw() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("tk", this.j).put("vd", this.r).put("cr", this.cw).put(NotificationCompat.CATEGORY_ERROR, this.xt);
            if (!TextUtils.isEmpty(this.cw) && this.cw.equals("2")) {
                if (!TextUtils.isEmpty(this.up)) {
                    jSONObject.put("i6", this.up);
                }
                if (!TextUtils.isEmpty(this.m)) {
                    jSONObject.put("prov", this.m);
                }
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public void j(String str, String str2, String str3, String str4) {
        this.j = str3;
        this.xt = str2;
        this.r = str;
        this.cw = str4;
    }

    public String toString() {
        JSONObject jSONObjectCw = cw();
        return jSONObjectCw.length() > 0 ? jSONObjectCw.toString() : "";
    }

    public String xt() {
        return this.j;
    }

    public void xt(String str) {
        this.m = str;
    }

    public String j() {
        return this.xt;
    }

    public void j(String str) {
        this.up = str;
    }
}
