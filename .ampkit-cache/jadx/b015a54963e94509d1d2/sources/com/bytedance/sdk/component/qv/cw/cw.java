package com.bytedance.sdk.component.qv.cw;

import android.text.TextUtils;
import com.bytedance.sdk.component.qv.cw.j;
import com.umeng.analytics.pro.f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class cw {
    private boolean cw;
    private String j;
    private JSONObject m;
    private final Map<String, j> r = new HashMap();
    private j up;
    private String xt;

    public cw(JSONObject jSONObject) {
        this.cw = false;
        String next = jSONObject.keys().next();
        this.xt = next;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(next);
        this.j = jSONObjectOptJSONObject.optString("version");
        boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("lazyLoad");
        this.cw = zOptBoolean;
        if (zOptBoolean) {
            this.m = jSONObjectOptJSONObject;
        } else {
            j(jSONObjectOptJSONObject);
        }
    }

    private void j(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(f.ax);
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            j jVar = new j(jSONArrayOptJSONArray.optJSONObject(i));
            this.r.put(jVar.j(), jVar);
            if (jVar.j().equals(jSONObject.optString("main"))) {
                this.up = jVar;
            }
        }
    }

    public List<j> cw(j jVar, JSONObject jSONObject, Map<String, Object> map) {
        List<j.C0293j> listR = jVar.r();
        ArrayList arrayList = new ArrayList();
        for (j.C0293j c0293j : listR) {
            if (c0293j != null && j(c0293j.xt(), jSONObject, map)) {
                arrayList.add(j(c0293j.j()));
            }
        }
        return arrayList;
    }

    public String xt() {
        return this.xt;
    }

    public List<j> xt(j jVar, JSONObject jSONObject, Map<String, Object> map) {
        return j(jSONObject, map, jVar.m());
    }

    public j j(String str) {
        if (this.cw) {
            j(this.m);
        }
        return this.r.get(str);
    }

    public j j() {
        if (this.cw) {
            j(this.m);
        }
        return this.up;
    }

    public List<j> j(j jVar, JSONObject jSONObject, Map<String, Object> map) {
        return j(jSONObject, map, jVar.up());
    }

    private List<j> j(JSONObject jSONObject, Map<String, Object> map, List<j.C0293j> list) {
        j jVarJ;
        ArrayList arrayList = new ArrayList();
        if (list.isEmpty()) {
            return arrayList;
        }
        for (j.C0293j c0293j : list) {
            if (c0293j != null && (jVarJ = j(c0293j.j())) != null && j(c0293j.xt(), jSONObject, map)) {
                arrayList.add(jVarJ);
            }
        }
        return arrayList;
    }

    private static boolean j(String str, JSONObject jSONObject, Map<String, Object> map) {
        if (TextUtils.isEmpty(str) || map == null) {
            return true;
        }
        try {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                String key = entry.getKey();
                if (!TextUtils.isEmpty(key)) {
                    jSONObject.put(key, entry.getValue());
                }
            }
            if (str.startsWith("${") && str.endsWith("}")) {
                return Boolean.parseBoolean(com.bytedance.adsdk.xt.xt.j.j(str.substring(2, str.length() - 1)).j(jSONObject).toString());
            }
        } catch (Throwable unused) {
        }
        return false;
    }
}
