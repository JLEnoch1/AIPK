package com.bytedance.msdk.core.up.xt;

import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    private int ae;
    private String cw;
    private int j;
    private int m;
    private String r;
    private int up;
    private int xt;

    public void cw(int i) {
        this.xt = i;
    }

    public String j() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(MediationConstant.KEY_REASON, this.j);
            jSONObject.put("fill_error_code", this.xt);
            jSONObject.put("fill_error_msg", this.cw);
            jSONObject.put("mediation_rit", this.r);
            jSONObject.put("load_sort", this.up);
            jSONObject.put("show_sort", this.m);
            jSONObject.put("has_shown", this.ae);
            return jSONObject.toString();
        } catch (JSONException e) {
            vl.j(e);
            return "{\"name\": \"json err\"}";
        }
    }

    public void r(int i) {
        this.up = i;
    }

    public void up(int i) {
        this.m = i;
    }

    public void xt(int i) {
        this.j = i;
    }

    public void xt(String str) {
        this.r = str;
    }

    public void j(int i) {
        this.ae = i;
    }

    public void j(String str) {
        this.cw = str;
    }
}
