package com.bytedance.sdk.openadsdk.core.tj;

import android.text.TextUtils;
import com.baidu.platform.comapi.map.MapBundleKey;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class v {
    public Map<String, j> j = new HashMap();

    private static class j {
        public String cw;
        public int j;
        public String r;
        public String xt;

        public j(JSONObject jSONObject) {
            try {
                this.j = jSONObject.optInt("type");
                this.xt = jSONObject.optString("url");
                this.cw = jSONObject.optString(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID);
                this.r = jSONObject.optString("ecom_live_params");
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.vl.j(e);
            }
        }

        public JSONObject j() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("type", this.j);
                jSONObject.put("url", this.xt);
                jSONObject.put(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID, this.cw);
                jSONObject.put("ecom_live_params", this.r);
                return jSONObject;
            } catch (JSONException e) {
                throw new RuntimeException(e);
            }
        }

        public boolean xt() {
            return 3 == this.j ? !TextUtils.isEmpty(this.r) : !TextUtils.isEmpty(this.xt);
        }
    }

    public v(JSONObject jSONObject) {
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("sub_convert_link");
            if (jSONObjectOptJSONObject != null) {
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    j jVar = new j(jSONObjectOptJSONObject.optJSONObject(next));
                    if (jVar.xt()) {
                        this.j.put(next, jVar);
                    }
                }
            }
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
    }

    public static String cw(n nVar, String str) {
        j jVar;
        v vVarJ = j(nVar);
        return (vVarJ == null || (jVar = vVarJ.j.get(str)) == null) ? "" : jVar.xt;
    }

    public static String r(n nVar, String str) {
        j jVar;
        v vVarJ = j(nVar);
        return (vVarJ == null || (jVar = vVarJ.j.get(str)) == null) ? "" : jVar.cw;
    }

    public static String up(n nVar, String str) {
        j jVar;
        v vVarJ = j(nVar);
        return (vVarJ == null || (jVar = vVarJ.j.get(str)) == null) ? "" : jVar.r;
    }

    public static int xt(n nVar, String str) {
        j jVar;
        v vVarJ = j(nVar);
        if (vVarJ == null || (jVar = vVarJ.j.get(str)) == null) {
            return 0;
        }
        return jVar.j;
    }

    public void j(JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            for (Map.Entry<String, j> entry : this.j.entrySet()) {
                jSONObject2.put(entry.getKey(), entry.getValue().j());
            }
            jSONObject.put("sub_convert_link", jSONObject2);
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
    }

    private static v j(n nVar) {
        if (nVar == null) {
            return null;
        }
        return nVar.ne();
    }

    public static boolean j(n nVar, String str) {
        v vVarJ = j(nVar);
        return (vVarJ == null || !vVarJ.j.containsKey(str) || TextUtils.isEmpty(cw(nVar, str))) ? false : true;
    }
}
