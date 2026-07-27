package com.netease.nimlib.j.a;

import android.content.Context;
import android.text.TextUtils;
import com.netease.nimlib.c;
import com.netease.nimlib.database.e;
import com.netease.nimlib.o.l;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f15264a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f15265b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15266c;
    private String d;
    private int e;

    public b(String str) {
        JSONObject jSONObjectA = l.a(str);
        if (jSONObjectA == null) {
            return;
        }
        this.f15264a = jSONObjectA.optInt("terminal");
        this.f15265b = jSONObjectA.optString("sdk_version");
        this.f15266c = jSONObjectA.optInt("db_version");
        this.d = jSONObjectA.optString("app_version");
        this.e = jSONObjectA.optInt("message_count");
    }

    public boolean a() {
        return this.f15264a == 0 || TextUtils.isEmpty(this.f15265b) || this.f15266c == 0 || this.e == 0;
    }

    public String b() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("terminal", this.f15264a);
            jSONObject.put("sdk_version", this.f15265b);
            jSONObject.put("db_version", this.f15266c);
            if (!TextUtils.isEmpty(this.d)) {
                jSONObject.put("app_version", this.d);
            }
            jSONObject.put("message_count", this.e);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject.toString();
    }

    public int c() {
        return this.e;
    }

    public String toString() {
        return b();
    }

    public b(int i) {
        this.f15264a = 1;
        this.f15265b = "10.2.6-beta";
        this.f15266c = e.a();
        this.e = i;
        Context contextB = c.b();
        try {
            this.d = contextB.getPackageManager().getPackageInfo(contextB.getPackageName(), 0).versionName;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
