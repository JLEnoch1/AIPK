package com.bytedance.sdk.component.adexpress.dynamic.cw;

import com.bytedance.sdk.component.utils.vl;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class r {
    public String cw;
    public List<j> j;
    public String r;
    public String xt;

    public static class j {
        public int j;
        public JSONObject xt;
    }

    public static r j(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        r rVar = new r();
        String strOptString = jSONObject.optString("custom_components");
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(strOptString);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    j jVar = new j();
                    jVar.j = jSONObjectOptJSONObject.optInt("id");
                    jVar.xt = new JSONObject(jSONObjectOptJSONObject.optString("componentLayout"));
                    arrayList.add(jVar);
                }
            }
        } catch (JSONException e) {
            vl.j(e);
        }
        rVar.j = arrayList;
        rVar.xt = jSONObject.optString("diff_data");
        rVar.cw = jSONObject.optString("style_diff");
        rVar.r = jSONObject.optString("tag_diff");
        return rVar;
    }
}
