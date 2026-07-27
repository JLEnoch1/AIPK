package com.baidu.mshield.rp.d;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public JSONObject f5558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f5559b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5560c;

    public b(JSONObject jSONObject, String str, int i) {
        this.f5558a = jSONObject;
        this.f5559b = str;
        this.f5560c = i;
    }

    public int a() {
        return this.f5560c;
    }

    public JSONObject b() {
        return this.f5558a;
    }

    public String c() {
        return this.f5559b;
    }
}
