package com.bytedance.sdk.openadsdk.core.dislike;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.v;
import com.umeng.analytics.pro.cj;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class r {
    private String cw;
    private boolean j;
    private com.bytedance.sdk.openadsdk.core.dislike.cw.cw r;
    private String xt;

    public static r j(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return j(new JSONObject(str));
        } catch (JSONException e) {
            vl.xt("OncallUploadConfig", "parse failed:".concat(String.valueOf(e)));
            return null;
        }
    }

    public String cw() {
        return this.xt;
    }

    public String r() {
        return this.cw;
    }

    public String toString() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt(cj.q, Boolean.valueOf(this.j));
            jSONObject.putOpt("upload_api", this.xt);
            jSONObject.putOpt("alert_text", this.cw);
            com.bytedance.sdk.openadsdk.core.dislike.cw.cw cwVar = this.r;
            if (cwVar != null) {
                jSONObject.putOpt("filter_word", cwVar.ae());
            }
        } catch (JSONException e) {
            vl.xt("OncallUploadConfig", e);
        }
        return jSONObject.toString();
    }

    public com.bytedance.sdk.openadsdk.core.dislike.cw.cw up() {
        return this.r;
    }

    public boolean xt() {
        return this.j;
    }

    public static r j(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        r rVar = new r();
        rVar.j = jSONObject.optBoolean(cj.q);
        rVar.xt = jSONObject.optString("upload_api");
        rVar.cw = jSONObject.optString("alert_text");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("filter_word");
        if (jSONObjectOptJSONObject != null) {
            com.bytedance.sdk.openadsdk.core.dislike.cw.cw cwVarJ = com.bytedance.sdk.openadsdk.core.dislike.cw.cw.j(jSONObjectOptJSONObject);
            if (cwVarJ != null) {
                if (TextUtils.isEmpty(cwVarJ.j())) {
                    cwVarJ.j("99:1");
                }
                if (TextUtils.isEmpty(cwVarJ.xt())) {
                    cwVarJ.xt("素材反馈");
                }
            }
            rVar.r = cwVarJ;
        }
        return rVar;
    }

    public static com.bytedance.sdk.openadsdk.core.dislike.cw.cw j() {
        r rVarY = v.xt().y();
        if (rVarY != null) {
            return rVarY.up();
        }
        return null;
    }
}
