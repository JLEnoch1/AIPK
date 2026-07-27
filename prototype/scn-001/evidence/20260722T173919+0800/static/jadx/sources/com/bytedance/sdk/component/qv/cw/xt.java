package com.bytedance.sdk.component.qv.cw;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public enum xt {
    INSTANCE;

    private Map<String, cw> xt = new HashMap();

    xt() {
    }

    public cw j(String str) {
        return this.xt.get(str);
    }

    public void j(JSONObject jSONObject) {
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                String next = itKeys.next();
                jSONObject2.putOpt(next, jSONObject.opt(next));
                cw cwVar = new cw(jSONObject2);
                this.xt.put(cwVar.xt(), cwVar);
            } catch (JSONException unused) {
            }
        }
    }
}
