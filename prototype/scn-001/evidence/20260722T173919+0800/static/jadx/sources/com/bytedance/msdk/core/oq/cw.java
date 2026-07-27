package com.bytedance.msdk.core.oq;

import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class cw {
    private double ae;
    private String cw;
    private String j;
    private double m;
    private int r;
    private String up;
    private String xt;

    public cw(String str, String str2, String str3, int i, String str4, double d, double d2) {
        this.j = str;
        this.xt = str2;
        this.cw = str3;
        this.r = i;
        this.up = str4;
        this.m = d;
        this.ae = d2;
    }

    public int cw() {
        return this.r;
    }

    public String j() {
        return this.xt;
    }

    public double m() {
        return this.ae;
    }

    public String r() {
        return this.up;
    }

    public double up() {
        return this.m;
    }

    public String xt() {
        return this.cw;
    }

    public static cw j(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str) || jSONObject == null) {
            return null;
        }
        return new cw(str, jSONObject.optString("label_name"), jSONObject.optString("timestamp"), jSONObject.optInt("label_id"), jSONObject.optString("label_version"), jSONObject.optDouble("upper_bound"), jSONObject.optDouble("lower_bound"));
    }
}
