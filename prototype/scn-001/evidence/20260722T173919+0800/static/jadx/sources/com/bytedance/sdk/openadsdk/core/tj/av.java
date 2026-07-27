package com.bytedance.sdk.openadsdk.core.tj;

import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class av {
    public double cw;
    public double j;
    public double r;
    public double xt;

    public av(double d, double d2, double d3, double d4) {
        this.j = d;
        this.xt = d2;
        this.cw = d3;
        this.r = d4;
    }

    public static av xt(av avVar, av avVar2) {
        if (avVar == null) {
            return avVar2;
        }
        if (avVar2 == null) {
            return null;
        }
        double d = avVar.j;
        double d2 = avVar.xt;
        double d3 = avVar.cw + d;
        double d4 = avVar.r + d2;
        double d5 = avVar2.j;
        double d6 = avVar2.xt;
        double d7 = avVar2.cw + d5;
        double d8 = avVar2.r + d6;
        double dMin = Math.min(d, d5);
        double dMin2 = Math.min(d2, d6);
        return new av(dMin, dMin2, Math.abs(Math.max(d3, d7) - dMin), Math.abs(Math.max(d4, d8) - dMin2));
    }

    public boolean j(double d, double d2) {
        double d3 = this.cw;
        if (d3 <= 0.0d) {
            return false;
        }
        double d4 = this.r;
        if (d4 <= 0.0d) {
            return false;
        }
        double d5 = this.j;
        if (d <= d5 || d >= d5 + d3) {
            return false;
        }
        double d6 = this.xt;
        return d2 > d6 && d2 < d6 + d4;
    }

    public static av j(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("point");
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("size");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() != 2 || jSONArrayOptJSONArray2 == null || jSONArrayOptJSONArray2.length() != 2) {
            return null;
        }
        return new av(jSONArrayOptJSONArray.optDouble(0), jSONArrayOptJSONArray.optDouble(1), jSONArrayOptJSONArray2.optInt(0), jSONArrayOptJSONArray2.optInt(1));
    }

    public static JSONObject j(av avVar) {
        if (avVar == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(0, avVar.j);
            jSONArray.put(1, avVar.xt);
            jSONObject.put("point", jSONArray);
            JSONArray jSONArray2 = new JSONArray();
            jSONArray2.put(0, avVar.cw);
            jSONArray2.put(1, avVar.r);
            jSONObject.put("size", jSONArray2);
            return jSONObject;
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.vl.j("xeasy", "json:" + e.getMessage());
            return null;
        }
    }

    public static double j(av avVar, av avVar2) {
        if (avVar == null || avVar2 == null) {
            return 0.0d;
        }
        double d = avVar.j;
        double d2 = avVar.xt;
        double d3 = avVar.cw + d;
        double d4 = avVar.r + d2;
        double d5 = avVar2.j;
        double d6 = avVar2.xt;
        double d7 = avVar2.cw + d5;
        double d8 = avVar2.r + d6;
        double dMax = Math.max(d, d5);
        double dMax2 = Math.max(d2, d6);
        double dMin = (Math.min(d3, d7) - dMax) * (Math.min(d4, d8) - dMax2);
        if (d2 >= d8 || d3 <= d5 || d4 <= d6 || d >= d7) {
            return 0.0d;
        }
        return dMin;
    }
}
