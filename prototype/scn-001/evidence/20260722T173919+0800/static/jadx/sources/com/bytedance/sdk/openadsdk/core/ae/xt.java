package com.bytedance.sdk.openadsdk.core.ae;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.vl;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class xt {
    private int cw;
    private int j;
    private boolean r;
    private int xt;

    public int cw() {
        return this.cw;
    }

    public int j() {
        return this.j;
    }

    public boolean r() {
        return this.r;
    }

    public String toString() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("expire_days", xt());
            jSONObject.put("log_level", j());
            jSONObject.put("max_size", cw());
            jSONObject.put("is_open", r());
        } catch (JSONException e) {
            vl.j(e);
        }
        return jSONObject.toString();
    }

    public int xt() {
        return this.xt;
    }

    public void cw(int i) {
        this.cw = i;
    }

    public void j(int i) {
        this.j = i;
    }

    public void xt(int i) {
        this.xt = i;
    }

    public static xt j(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return j(new JSONObject(str));
        } catch (JSONException e) {
            vl.xt("CLogConfig", "parse failed:".concat(String.valueOf(e)));
            return null;
        }
    }

    public static xt j(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        xt xtVar = new xt();
        xtVar.xt(jSONObject.optInt("expire_days"));
        xtVar.j(jSONObject.optInt("log_level"));
        xtVar.cw(jSONObject.optInt("max_size"));
        xtVar.j(jSONObject.optBoolean("is_open"));
        return xtVar;
    }

    public void j(boolean z) {
        this.r = z;
    }
}
