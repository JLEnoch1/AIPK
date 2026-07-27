package com.bytedance.sdk.openadsdk.core.up.xt;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class r {
    public String j;
    public String xt;

    public r(String str, String str2) {
        this.j = str;
        this.xt = str2;
    }

    public static JSONObject j(List<r> list) {
        if (list == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        for (r rVar : list) {
            if (rVar != null) {
                jSONArray.put(j(rVar.j, rVar.xt));
            }
        }
        try {
            jSONObject.put("ads", jSONArray);
            return jSONObject;
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    public static JSONObject j(String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
            String upperCase = com.bytedance.sdk.component.utils.up.xt("id=" + str + "&timestamp=" + iCurrentTimeMillis + "&ext=" + str2).toUpperCase();
            jSONObject.put("id", str);
            jSONObject.put("timestamp", iCurrentTimeMillis);
            jSONObject.put("sign", upperCase);
            jSONObject.put("ext", str2);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public static List<r> j(n nVar) {
        if (nVar == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new r(nVar.fs(), nVar.os()));
        String strKg = nVar.kg();
        if (TextUtils.isEmpty(strKg)) {
            return arrayList;
        }
        try {
            JSONArray jSONArray = new JSONArray(strKg);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    arrayList.add(new r(jSONObjectOptJSONObject.optString(MediationConstant.EXTRA_ADID), jSONObjectOptJSONObject.optString("ext")));
                }
            }
            return arrayList;
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    public static n j(cw cwVar, n nVar) {
        Map<String, Boolean> map;
        Boolean bool;
        Boolean bool2;
        if (cwVar != null && (map = cwVar.xt) != null && nVar != null && (bool = map.get(nVar.fs())) != null && bool.booleanValue()) {
            String strKg = nVar.kg();
            if (TextUtils.isEmpty(strKg)) {
                return nVar;
            }
            try {
                JSONArray jSONArray = new JSONArray(strKg);
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null && ((bool2 = map.get(jSONObjectOptJSONObject.optString(MediationConstant.EXTRA_ADID))) == null || !bool2.booleanValue())) {
                        return null;
                    }
                }
                return nVar;
            } catch (JSONException e) {
                vl.j(e);
            }
        }
        return null;
    }
}
