package com.netease.nimlib.abtest.a;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f14205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f14206b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f14207c;

    public Integer a() {
        try {
            return Integer.valueOf(Integer.parseInt(this.f14206b));
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public Long b() {
        try {
            return Long.valueOf(Long.parseLong(this.f14206b));
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public Boolean c() {
        try {
            return Boolean.valueOf(Boolean.parseBoolean(this.f14206b));
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public String d() {
        return this.f14206b;
    }

    public String e() {
        return this.f14205a;
    }

    public String toString() {
        return a(this).toString();
    }

    public void a(String str) {
        this.f14205a = str;
    }

    public void b(String str) {
        this.f14206b = str;
    }

    public void c(String str) {
        this.f14207c = str;
    }

    public static JSONObject a(c cVar) {
        if (cVar == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            String str = cVar.f14205a;
            if (str != null) {
                jSONObject.put("key", str);
            }
            String str2 = cVar.f14206b;
            if (str2 != null) {
                jSONObject.put("value", str2);
            }
            String str3 = cVar.f14207c;
            if (str3 != null) {
                jSONObject.put("type", str3);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return jSONObject;
    }

    public static c a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            c cVar = new c();
            if (jSONObject.has("key")) {
                cVar.a(jSONObject.optString("key"));
            }
            if (jSONObject.has("value")) {
                cVar.b(jSONObject.optString("value"));
            }
            if (jSONObject.has("type")) {
                cVar.c(jSONObject.optString("type"));
            }
            return cVar;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }
}
