package com.bytedance.sdk.openadsdk.core.tj;

import android.text.TextUtils;
import com.qq.e.ads.nativ.NativeUnifiedADAppInfoImpl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class r {
    private String ae;
    private String cw;
    private String g;
    private String j;
    private JSONObject jy;
    private String m;
    private String oq;
    private JSONArray qv;
    private List<j> r;
    private float tl;
    private String up;
    private String vl;
    private String xt;

    private static class j {
        private final String j;
        private final String xt;

        public j(JSONObject jSONObject) {
            this.j = jSONObject.optString("permission_name");
            this.xt = jSONObject.optString("permission_desc");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public JSONObject j() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("permission_desc", this.xt);
            } catch (JSONException e) {
                com.bytedance.sdk.component.utils.vl.j(e);
            }
            try {
                jSONObject.put("permission_name", this.j);
            } catch (JSONException e2) {
                com.bytedance.sdk.component.utils.vl.j(e2);
            }
            return jSONObject;
        }
    }

    public r(JSONObject jSONObject) {
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("package");
            this.j = jSONObjectOptJSONObject.optString(NativeUnifiedADAppInfoImpl.Keys.APP_NAME);
            this.xt = jSONObjectOptJSONObject.optString(NativeUnifiedADAppInfoImpl.Keys.VERSION_NAME);
            this.cw = jSONObjectOptJSONObject.optString("developer_name");
            this.r = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("permissions");
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    this.r.add(new j(jSONArrayOptJSONArray.optJSONObject(i)));
                }
            }
            this.up = jSONObjectOptJSONObject.optString("policy_url");
            String strOptString = jSONObjectOptJSONObject.optString("package");
            this.m = strOptString;
            if (TextUtils.isEmpty(strOptString)) {
                this.m = jSONObjectOptJSONObject.optString("package_name");
            }
            this.ae = jSONObjectOptJSONObject.optString("icon_url");
            this.g = jSONObjectOptJSONObject.optString("desc_url");
            this.oq = jSONObjectOptJSONObject.optString("reg_number");
            this.vl = jSONObjectOptJSONObject.optString("reg_url");
            this.jy = jSONObjectOptJSONObject.optJSONObject("reg_info");
        } catch (Throwable unused) {
        }
    }

    public String cw() {
        return this.ae;
    }

    public String j() {
        return this.j;
    }

    public String m() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(NativeUnifiedADAppInfoImpl.Keys.APP_NAME, this.j);
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
        try {
            jSONObject.put("app_version", this.xt);
        } catch (JSONException e2) {
            com.bytedance.sdk.component.utils.vl.j(e2);
        }
        try {
            jSONObject.put("developer_name", this.cw);
        } catch (JSONException e3) {
            com.bytedance.sdk.component.utils.vl.j(e3);
        }
        try {
            jSONObject.put("package_name", this.m);
        } catch (JSONException e4) {
            com.bytedance.sdk.component.utils.vl.j(e4);
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<j> it = this.r.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().j());
        }
        try {
            jSONObject.put("permissions", jSONArray);
        } catch (JSONException e5) {
            com.bytedance.sdk.component.utils.vl.j(e5);
        }
        try {
            jSONObject.put("privacy_policy_url", this.up);
        } catch (JSONException e6) {
            com.bytedance.sdk.component.utils.vl.j(e6);
        }
        try {
            jSONObject.put("score", this.tl);
        } catch (JSONException e7) {
            com.bytedance.sdk.component.utils.vl.j(e7);
        }
        try {
            jSONObject.put("creative_tags", this.qv);
        } catch (JSONException e8) {
            com.bytedance.sdk.component.utils.vl.j(e8);
        }
        try {
            jSONObject.put("desc_url", this.g);
        } catch (JSONException e9) {
            com.bytedance.sdk.component.utils.vl.j(e9);
        }
        try {
            jSONObject.put("reg_number", this.oq);
        } catch (JSONException e10) {
            com.bytedance.sdk.component.utils.vl.j(e10);
        }
        try {
            jSONObject.put("icon_url", this.ae);
        } catch (JSONException e11) {
            com.bytedance.sdk.component.utils.vl.j(e11);
        }
        try {
            jSONObject.put("reg_url", this.vl);
        } catch (JSONException e12) {
            com.bytedance.sdk.component.utils.vl.j(e12);
        }
        try {
            jSONObject.put("reg_info", this.jy);
        } catch (JSONException e13) {
            com.bytedance.sdk.component.utils.vl.j(e13);
        }
        return jSONObject.toString();
    }

    public String r() {
        return this.g;
    }

    public boolean up() {
        List<j> list;
        return (TextUtils.isEmpty(this.j) || TextUtils.isEmpty(this.xt) || TextUtils.isEmpty(xt()) || (list = this.r) == null || list.size() == 0 || TextUtils.isEmpty(this.up) || TextUtils.isEmpty(this.g)) ? false : true;
    }

    public String xt() {
        return this.cw;
    }

    public void j(float f) {
        this.tl = f;
    }

    public void j(JSONArray jSONArray) {
        this.qv = jSONArray;
    }
}
