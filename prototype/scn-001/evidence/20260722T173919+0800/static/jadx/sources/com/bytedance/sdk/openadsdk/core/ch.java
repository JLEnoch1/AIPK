package com.bytedance.sdk.openadsdk.core;

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class ch {
    private long cw;
    private String j;
    private Map<String, Long> r = new HashMap();
    private long xt;

    private ch(String str, long j) {
        this.j = str;
        this.xt = j;
        this.cw = j;
    }

    public static ch j(String str) {
        return new ch(str, SystemClock.elapsedRealtime());
    }

    public long xt(String str) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = jElapsedRealtime - this.cw;
        this.cw = jElapsedRealtime;
        this.r.put(str, Long.valueOf(j));
        return j;
    }

    public long j() {
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.xt;
        this.r.put(this.j, Long.valueOf(jElapsedRealtime));
        return jElapsedRealtime;
    }

    public void j(String str, long j) {
        this.r.put(str, Long.valueOf(j));
    }

    public void j(JSONObject jSONObject, long j) {
        if (jSONObject == null) {
            return;
        }
        for (Map.Entry<String, Long> entry : this.r.entrySet()) {
            String key = entry.getKey();
            Long value = entry.getValue();
            if (!TextUtils.isEmpty(key) && value.longValue() > j) {
                try {
                    jSONObject.put(key, value);
                } catch (JSONException unused) {
                }
            }
        }
    }

    public long xt() {
        return SystemClock.elapsedRealtime() - this.xt;
    }

    public JSONObject j(long j) {
        JSONObject jSONObject = new JSONObject();
        j(jSONObject, j);
        return jSONObject;
    }
}
