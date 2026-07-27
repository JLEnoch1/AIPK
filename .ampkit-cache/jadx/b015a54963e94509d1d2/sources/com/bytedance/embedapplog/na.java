package com.bytedance.embedapplog;

import android.text.TextUtils;
import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
final class na {
    final Long ae;
    final Boolean cw;
    final String j;
    final Integer m;
    final Long r;
    final Long up;
    final String xt;

    na(String str, String str2, Boolean bool, Long l, Long l2, Integer num, Long l3) {
        this.j = str;
        this.xt = str2;
        this.cw = bool;
        this.r = l;
        this.up = l2;
        this.m = num;
        this.ae = l3;
    }

    @NonNull
    Map<String, String> j() {
        HashMap map = new HashMap();
        wi.j(map, "id", this.j);
        wi.j(map, "req_id", this.xt);
        wi.j(map, "is_track_limited", String.valueOf(this.cw));
        wi.j(map, "take_ms", String.valueOf(this.r));
        wi.j(map, "time", String.valueOf(this.up));
        wi.j(map, "query_times", String.valueOf(this.m));
        wi.j(map, "hw_id_version_code", String.valueOf(this.ae));
        return map;
    }

    public String toString() {
        return xt().toString();
    }

    @NonNull
    JSONObject xt() {
        JSONObject jSONObject = new JSONObject();
        wi.j(jSONObject, "id", this.j);
        wi.j(jSONObject, "req_id", this.xt);
        wi.j(jSONObject, "is_track_limited", this.cw);
        wi.j(jSONObject, "take_ms", this.r);
        wi.j(jSONObject, "time", this.up);
        wi.j(jSONObject, "query_times", this.m);
        wi.j(jSONObject, "hw_id_version_code", this.ae);
        return jSONObject;
    }

    @Nullable
    @AnyThread
    static na j(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            return new na(jSONObject.optString("id", null), jSONObject.optString("req_id", null), jSONObject.has("is_track_limited") ? Boolean.valueOf(jSONObject.optBoolean("is_track_limited")) : null, jSONObject.has("take_ms") ? Long.valueOf(jSONObject.optLong("take_ms", -1L)) : null, jSONObject.has("time") ? Long.valueOf(jSONObject.optLong("time", -1L)) : null, jSONObject.has("query_times") ? Integer.valueOf(jSONObject.optInt("query_times", -1)) : null, jSONObject.has("hw_id_version_code") ? Long.valueOf(jSONObject.optLong("hw_id_version_code", -1L)) : null);
        } catch (JSONException e) {
            uc.j(e);
            return null;
        }
    }
}
