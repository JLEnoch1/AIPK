package com.bytedance.sdk.openadsdk.core.tj;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class i {
    private static volatile String j;
    private String ae;
    private String cw;
    private boolean g;
    private int m;
    private int r;
    private String tl;
    private JSONObject up;
    private String xt;

    public i() {
        this.ae = "";
        this.tl = "";
    }

    public static void j(String str) {
        j = str;
    }

    private String r(String str) {
        if (this.up != null && !TextUtils.isEmpty(str) && this.xt != null) {
            String strOptString = this.up.optString(str);
            if (!TextUtils.isEmpty(strOptString)) {
                return this.xt + (this.xt.contains("?") ? "&" : "?") + strOptString;
            }
        }
        return this.xt;
    }

    public String ae() {
        return this.tl;
    }

    public int cw() {
        return this.m;
    }

    public String m() {
        return this.ae;
    }

    public int up() {
        return this.r;
    }

    public String xt() {
        return r(j);
    }

    public void cw(String str) {
        this.cw = str;
    }

    public void j(JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("deeplink_url", xt());
            jSONObject2.put("fallback_url", r());
            jSONObject2.put("fallback_type", up());
            jSONObject2.put("addon_params", this.up);
            jSONObject2.put("fallback_landing", this.m);
            jSONObject2.put("fallback_landing_ugen_url", this.ae);
            jSONObject2.put("fallback_landing_ugen_md5", this.tl);
            jSONObject.put("deep_link", jSONObject2);
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
    }

    public void xt(String str) {
        this.xt = str;
    }

    public i(JSONObject jSONObject) {
        this.ae = "";
        this.tl = "";
        if (jSONObject == null) {
            return;
        }
        xt(jSONObject.optString("deeplink_url"));
        cw(jSONObject.optString("fallback_url"));
        j(jSONObject.optInt("fallback_type"));
        this.up = jSONObject.optJSONObject("addon_params");
        this.m = jSONObject.optInt("fallback_landing");
        this.ae = jSONObject.optString("fallback_landing_ugen_url");
        this.tl = jSONObject.optString("fallback_landing_ugen_md5");
    }

    public String r() {
        return this.cw;
    }

    public boolean j() {
        return this.g;
    }

    public void j(boolean z) {
        this.g = z;
    }

    public void j(int i) {
        this.r = i;
    }

    public void j(i iVar) {
        if (iVar == null) {
            return;
        }
        if (!TextUtils.isEmpty(iVar.xt())) {
            xt(iVar.xt());
        }
        if (!TextUtils.isEmpty(iVar.r())) {
            cw(iVar.r());
        }
        if (iVar.up() != 0) {
            j(iVar.up());
        }
    }
}
