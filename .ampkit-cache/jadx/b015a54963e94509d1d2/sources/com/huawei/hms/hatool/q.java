package com.huawei.hms.hatool;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class q implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f12384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f12385b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f12386c;
    public String d;
    public String e;
    public String f;

    @Override // com.huawei.hms.hatool.s
    public JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", this.f12384a);
        jSONObject.put("eventtime", this.d);
        jSONObject.put(NotificationCompat.CATEGORY_EVENT, this.f12385b);
        jSONObject.put("event_session_name", this.e);
        jSONObject.put("first_session_event", this.f);
        if (TextUtils.isEmpty(this.f12386c)) {
            return null;
        }
        jSONObject.put("properties", new JSONObject(this.f12386c));
        return jSONObject;
    }

    public void a(String str) {
        this.f12386c = str;
    }

    public void a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.f12385b = jSONObject.optString(NotificationCompat.CATEGORY_EVENT);
        this.f12386c = jSONObject.optString("properties");
        this.f12386c = d.a(this.f12386c, d0.f().a());
        this.f12384a = jSONObject.optString("type");
        this.d = jSONObject.optString("eventtime");
        this.e = jSONObject.optString("event_session_name");
        this.f = jSONObject.optString("first_session_event");
    }

    public String b() {
        return this.d;
    }

    public void b(String str) {
        this.f12385b = str;
    }

    public String c() {
        return this.f12384a;
    }

    public void c(String str) {
        this.d = str;
    }

    public JSONObject d() throws JSONException {
        JSONObject jSONObjectA = a();
        jSONObjectA.put("properties", d.b(this.f12386c, d0.f().a()));
        return jSONObjectA;
    }

    public void d(String str) {
        this.f12384a = str;
    }

    public void e(String str) {
        this.f = str;
    }

    public void f(String str) {
        this.e = str;
    }
}
