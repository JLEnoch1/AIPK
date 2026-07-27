package com.bytedance.sdk.openadsdk.core.qv.cw.xt;

import com.bytedance.sdk.openadsdk.core.tj.n;
import com.huawei.hms.push.constant.RemoteMessageConst;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class j {
    public String cw;
    public n j;
    public JSONObject r;
    public String xt;

    public static j j() {
        return new j();
    }

    public j xt(String str) {
        this.cw = str;
        return this;
    }

    public static j j(JSONObject jSONObject) {
        String strOptString;
        String strOptString2;
        JSONObject jSONObjectOptJSONObject;
        n nVarJ = null;
        if (jSONObject == null) {
            return null;
        }
        try {
            strOptString = jSONObject.optString(RemoteMessageConst.Notification.TAG, null);
        } catch (Exception unused) {
            strOptString = null;
            strOptString2 = null;
        }
        try {
            strOptString2 = jSONObject.optString("label", null);
            try {
                jSONObjectOptJSONObject = jSONObject.optJSONObject("extra");
                try {
                    nVarJ = com.bytedance.sdk.openadsdk.core.j.j(jSONObject.optJSONObject("material_meta"));
                } catch (Exception unused2) {
                }
            } catch (Exception unused3) {
                jSONObjectOptJSONObject = null;
            }
        } catch (Exception unused4) {
            strOptString2 = null;
            jSONObjectOptJSONObject = strOptString2;
        }
        return j().j(strOptString).xt(strOptString2).xt(jSONObjectOptJSONObject).j(nVarJ);
    }

    public j xt(JSONObject jSONObject) {
        this.r = jSONObject;
        return this;
    }

    public JSONObject xt() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(RemoteMessageConst.Notification.TAG, this.xt);
            jSONObject.put("label", this.cw);
            JSONObject jSONObject2 = this.r;
            if (jSONObject2 != null) {
                jSONObject.put("extra", jSONObject2);
            }
            n nVar = this.j;
            if (nVar != null) {
                jSONObject.put("material_meta", nVar.tv());
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public j j(n nVar) {
        this.j = nVar;
        return this;
    }

    public j j(String str) {
        this.xt = str;
        return this;
    }
}
