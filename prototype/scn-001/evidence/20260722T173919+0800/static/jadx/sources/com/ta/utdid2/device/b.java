package com.ta.utdid2.device;

import com.ta.a.c.f;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
class b {
    int d = -1;

    b() {
    }

    static b a(String str) {
        JSONObject jSONObject;
        b bVar = new b();
        try {
            JSONObject jSONObject2 = new JSONObject(str);
            if (jSONObject2.has("code")) {
                bVar.d = jSONObject2.getInt("code");
            }
            if (jSONObject2.has("data") && (jSONObject = jSONObject2.getJSONObject("data")) != null && jSONObject.has("utdid")) {
                String string = jSONObject.getString("utdid");
                if (d.m139c(string)) {
                    com.ta.a.b.e.a(string);
                }
            }
            f.m136a("BizResponse", "content", str);
        } catch (JSONException e) {
            f.m136a("", e.toString());
        }
        return bVar;
    }

    static boolean a(int i) {
        return i >= 0 && i != 10012;
    }
}
