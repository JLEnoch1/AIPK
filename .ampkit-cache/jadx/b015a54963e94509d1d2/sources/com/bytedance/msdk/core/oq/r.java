package com.bytedance.msdk.core.oq;

import com.bytedance.sdk.component.utils.vl;
import com.litepal_n.util.Const;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class r {
    private JSONObject ae;
    private int cw;
    private double j;
    private String m;
    private String r;
    private int up;
    private double xt;

    private r(double d, double d2, int i, String str, int i2, String str2, JSONObject jSONObject) {
        this.j = d;
        this.xt = d2;
        this.cw = i;
        this.r = str;
        this.up = i2;
        this.m = str2;
        this.ae = jSONObject;
    }

    public static void j(JSONObject jSONObject, Map<String, r> map) {
        JSONArray jSONArrayOptJSONArray;
        String strOptString;
        if (jSONObject == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray("prime_rits")) == null) {
            return;
        }
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            try {
                strOptString = jSONArrayOptJSONArray.optString(i);
            } catch (Exception e) {
                e = e;
            }
            try {
                map.put(strOptString, new r(jSONObject.optDouble(Const.Config.CASES_UPPER, 0.0d), jSONObject.optDouble(Const.Config.CASES_LOWER, 0.0d), jSONObject.optInt("type"), strOptString, jSONObject.optInt("js_mode"), jSONObject.optString("rule_id"), jSONObject.optJSONObject("refresh_time")));
            } catch (Exception e2) {
                e = e2;
                vl.j(e);
            }
        }
    }

    public int cw() {
        return this.up;
    }

    public int getType() {
        return this.cw;
    }

    public String r() {
        return this.m;
    }

    public boolean up() {
        return this.j <= 0.0d && this.xt <= 0.0d;
    }

    public double xt() {
        return this.xt;
    }

    public double j() {
        return this.j;
    }

    public int j(String str) {
        JSONObject jSONObject = this.ae;
        if (jSONObject != null) {
            return jSONObject.optInt(str);
        }
        return 0;
    }
}
