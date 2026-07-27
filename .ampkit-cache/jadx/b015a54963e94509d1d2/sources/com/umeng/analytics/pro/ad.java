package com.umeng.analytics.pro;

import java.util.ArrayList;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class ad extends ab {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f18213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f18214b;

    public ad(String str, ArrayList<ac> arrayList) {
        super(str, arrayList);
        this.f18213a = "";
        this.f18214b = "";
    }

    @Override // com.umeng.analytics.pro.ab, com.umeng.analytics.pro.aj
    public JSONObject a(String str, JSONObject jSONObject) {
        JSONObject jSONObjectA = super.a(str, jSONObject);
        if (jSONObjectA != null) {
            try {
                jSONObjectA.put(com.umeng.ccg.a.y, this.f18213a);
                jSONObjectA.put(com.umeng.ccg.a.z, this.f18214b);
            } catch (Throwable unused) {
            }
        }
        return jSONObjectA;
    }

    @Override // com.umeng.analytics.pro.ab, com.umeng.analytics.pro.aj
    public void b(String str, JSONObject jSONObject) {
        super.b(str, jSONObject);
        if (jSONObject.has(com.umeng.ccg.a.z)) {
            d(jSONObject.optString(com.umeng.ccg.a.z));
        }
        if (jSONObject.has(com.umeng.ccg.a.y)) {
            c(jSONObject.optString(com.umeng.ccg.a.y));
        }
    }

    public void c(String str) {
        this.f18213a = str;
    }

    public String d() {
        return this.f18213a;
    }

    public String e() {
        return this.f18214b;
    }

    public void d(String str) {
        this.f18214b = str;
    }
}
