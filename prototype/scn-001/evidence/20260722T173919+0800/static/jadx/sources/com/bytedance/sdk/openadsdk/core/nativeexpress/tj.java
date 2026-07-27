package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class tj {
    private Map<String, j> j;

    public static tj cw(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        tj tjVar = new tj();
        try {
            JSONObject jSONObject = new JSONObject(str);
            HashMap map = new HashMap();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(next);
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() == 2) {
                    map.put(next, new j(jSONArrayOptJSONArray.optInt(0), jSONArrayOptJSONArray.optInt(1)));
                }
            }
            tjVar.j(map);
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
        return tjVar;
    }

    public void j(Map<String, j> map) {
        this.j = map;
    }

    @NonNull
    public String toString() {
        if (this.j == null) {
            return "";
        }
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, j> entry : this.j.entrySet()) {
            j value = entry.getValue();
            JSONArray jSONArray = new JSONArray();
            if (value != null) {
                jSONArray.put(value.j());
                jSONArray.put(value.xt());
                try {
                    jSONObject.put(entry.getKey(), jSONArray);
                } catch (JSONException e) {
                    com.bytedance.sdk.component.utils.vl.j(e);
                }
            }
        }
        return jSONObject.toString();
    }

    public int xt(String str) {
        int iJ = j(false);
        Map<String, j> map = this.j;
        if (map != null && map.containsKey(str)) {
            j jVar = this.j.get(str);
            iJ = jVar != null ? iJ + jVar.xt() : iJ + 5000;
        }
        return iJ + 5000;
    }

    public int j(String str) {
        int iJ = j(true);
        Map<String, j> map = this.j;
        if (map != null && map.containsKey(str)) {
            j jVar = this.j.get(str);
            iJ = jVar != null ? iJ + jVar.j() : iJ + 5000;
        }
        return iJ + 5000;
    }

    static class j {
        private int j;
        private int xt;

        public j(int i, int i2) {
            this.j = i;
            this.xt = i2;
        }

        public int j() {
            return this.j;
        }

        public int xt() {
            return this.xt;
        }

        public j() {
        }
    }

    private int j(boolean z) {
        float fEl;
        int iIg = 0;
        if (!com.bytedance.sdk.openadsdk.core.v.xt().yb()) {
            return 0;
        }
        double d = 0.0d;
        try {
            String strJ = com.bytedance.sdk.openadsdk.core.ch.j.j().j("DeviceRate", "bytebench_value");
            if (!TextUtils.isEmpty(strJ)) {
                double d2 = Double.parseDouble(strJ);
                if (d2 >= 0.0d) {
                    try {
                        if (d2 < com.bytedance.sdk.openadsdk.core.v.xt().hu()) {
                            iIg = 0 + com.bytedance.sdk.openadsdk.core.v.xt().ig();
                        }
                    } catch (NumberFormatException e) {
                        e = e;
                        d = d2;
                        com.bytedance.sdk.component.utils.vl.j(e);
                    }
                }
                d = d2;
            }
        } catch (NumberFormatException e2) {
            e = e2;
        }
        try {
            int i = Integer.parseInt(com.bytedance.sdk.openadsdk.core.ch.j.j().j("ugen_render", z ? "h5_render_success" : "native_render_success"));
            int i2 = Integer.parseInt(com.bytedance.sdk.openadsdk.core.ch.j.j().j("ugen_render", z ? "h5_render_fail" : "native_render_fail"));
            int i3 = i + i2;
            float f = i3 > 0 ? (i2 / i3) * 100.0f : 0.0f;
            com.bytedance.sdk.component.utils.vl.j("RenderTimeoutControl", "successCount: " + i + "failCount: " + i2 + " errorRate: " + f);
            if (z) {
                fEl = com.bytedance.sdk.openadsdk.core.v.xt().o();
            } else {
                fEl = com.bytedance.sdk.openadsdk.core.v.xt().el();
            }
            if (f >= fEl) {
                iIg += com.bytedance.sdk.openadsdk.core.v.xt().ig();
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("isH5", z);
            jSONObject.put("bytebenchScore", d);
            jSONObject.put("successCount", i);
            jSONObject.put("failCount", i2);
            jSONObject.put("errorRate", f);
            jSONObject.put("result", iIg);
            com.bytedance.sdk.openadsdk.core.kt.ws.j().up(jSONObject);
        } catch (NumberFormatException | JSONException e3) {
            com.bytedance.sdk.component.utils.vl.j(e3);
        }
        return iIg;
    }
}
