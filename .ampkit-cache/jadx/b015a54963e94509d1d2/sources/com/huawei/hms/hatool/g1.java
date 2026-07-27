package com.huawei.hms.hatool;

import android.content.Context;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class g1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static g1 f12330c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f12331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f12332b = new Object();

    public static g1 a() {
        if (f12330c == null) {
            b();
        }
        return f12330c;
    }

    public static synchronized void b() {
        if (f12330c == null) {
            f12330c = new g1();
        }
    }

    public final JSONObject a(Map<String, String> map) {
        JSONObject jSONObject = new JSONObject();
        if (map != null) {
            try {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            } catch (JSONException unused) {
                y.b("hmsSdk", "Exception occured when transferring bundle to json");
            }
        }
        return jSONObject;
    }

    public void a(Context context) {
        synchronized (this.f12332b) {
            if (this.f12331a != null) {
                return;
            }
            this.f12331a = context;
            h0.a().a(context);
        }
    }

    public void a(String str, int i) {
        h0.a().a(str, i);
    }

    public void a(String str, int i, String str2, LinkedHashMap<String, String> linkedHashMap) {
        h0.a().a(str, i, str2, a(linkedHashMap));
    }

    public void a(String str, Context context, String str2, String str3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("_constants", str3);
            h0.a().a(str, 0, str2, jSONObject);
        } catch (JSONException unused) {
            y.f("hmsSdk", "onEvent():JSON structure Exception!");
        }
    }
}
