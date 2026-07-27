package com.netease.nimlib.net.a.b.c;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f15727a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private JSONObject f15728b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Exception f15729c;

    public c(int i, JSONObject jSONObject, Exception exc) {
        this.f15727a = i;
        this.f15728b = jSONObject;
        this.f15729c = exc;
    }

    public int a() {
        return this.f15727a;
    }

    public JSONObject b() {
        return this.f15728b;
    }

    public String toString() {
        return "HttpResult{statusCode=" + this.f15727a + ", msg=" + this.f15728b + ", exception=" + this.f15729c + '}';
    }
}
