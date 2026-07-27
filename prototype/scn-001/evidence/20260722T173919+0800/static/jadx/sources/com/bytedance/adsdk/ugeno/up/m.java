package com.bytedance.adsdk.ugeno.up;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class m {
    private j j;
    private List<j> xt;

    public static class j {
        private String cw = "global";
        private String j;
        private Map<String, Object> m;
        private String r;
        private Map<String, String> up;
        private String xt;

        public Map<String, String> cw() {
            return this.up;
        }

        public String j() {
            return this.cw;
        }

        public String r() {
            return this.j;
        }

        public String toString() {
            return "Action{scheme='" + this.cw + "', name='" + this.r + "', params=" + this.up + ", host='" + this.xt + "', origin='" + this.j + "', extra=" + this.m + '}';
        }

        public String up() {
            return this.xt;
        }

        public String xt() {
            return this.r;
        }

        public void cw(String str) {
            this.j = str;
        }

        public void j(String str) {
            this.cw = str;
        }

        public void r(String str) {
            this.xt = str;
        }

        public void xt(String str) {
            this.r = str;
        }

        public void j(Map<String, String> map) {
            this.up = map;
        }
    }

    public j j() {
        return this.j;
    }

    public List<j> xt() {
        return this.xt;
    }

    public static m j(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null) {
            return null;
        }
        m mVar = new m();
        String strOptString = jSONObject.optString("on");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("handlers");
        mVar.j = vl.j(strOptString, jSONObject2);
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            j jVarJ = vl.j(jSONArrayOptJSONArray.optString(i), jSONObject2);
            if (jVarJ != null) {
                arrayList.add(jVarJ);
            }
        }
        mVar.xt = arrayList;
        return mVar;
    }
}
