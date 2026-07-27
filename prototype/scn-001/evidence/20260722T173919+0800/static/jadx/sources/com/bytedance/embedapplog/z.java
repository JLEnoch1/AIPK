package com.bytedance.embedapplog;

import android.content.SharedPreferences;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
class z extends l {
    private final rn up;

    z(rn rnVar) {
        super(true, false, false);
        this.up = rnVar;
    }

    @Override // com.bytedance.embedapplog.l
    protected boolean j(JSONObject jSONObject) throws JSONException {
        SharedPreferences sharedPreferencesR = this.up.r();
        String string = sharedPreferencesR.getString("install_id", null);
        String string2 = sharedPreferencesR.getString("device_id", null);
        String string3 = sharedPreferencesR.getString("ssid", null);
        wq.j(jSONObject, "install_id", string);
        wq.j(jSONObject, "device_id", string2);
        wq.j(jSONObject, "ssid", string3);
        long j = 0;
        long j2 = sharedPreferencesR.getLong("register_time", 0L);
        if ((wq.xt(string) && wq.xt(string2)) || j2 == 0) {
            j = j2;
        } else {
            sharedPreferencesR.edit().putLong("register_time", 0L).apply();
        }
        jSONObject.put("register_time", j);
        return true;
    }
}
