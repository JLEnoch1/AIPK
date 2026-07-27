package com.bytedance.sdk.component.j;

import android.text.TextUtils;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class az {
    private final Map<String, Object> j = new ConcurrentHashMap();

    private az() {
    }

    public static az j() {
        return new az();
    }

    public String xt() {
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map.Entry<String, Object> entry : this.j.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
            return jSONObject.toString();
        } catch (JSONException unused) {
            return "";
        }
    }

    public az j(String str, Object obj) {
        if (!TextUtils.isEmpty(str) && obj != null) {
            this.j.put(str, obj);
        }
        return this;
    }
}
