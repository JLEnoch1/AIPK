package com.xiaomi.push;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class cn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f19345a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private long f332a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String f333a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f19346b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f19347c;

    public cn() {
        this(0, 0L, 0L, null);
    }

    public cn(int i, long j, long j2, Exception exc) {
        this.f19345a = i;
        this.f332a = j;
        this.f19347c = j2;
        this.f19346b = System.currentTimeMillis();
        if (exc != null) {
            this.f333a = exc.getClass().getSimpleName();
        }
    }

    public int a() {
        return this.f19345a;
    }

    public cn a(JSONObject jSONObject) {
        this.f332a = jSONObject.getLong("cost");
        this.f19347c = jSONObject.getLong("size");
        this.f19346b = jSONObject.getLong("ts");
        this.f19345a = jSONObject.getInt("wt");
        this.f333a = jSONObject.optString("expt");
        return this;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public JSONObject m297a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("cost", this.f332a);
        jSONObject.put("size", this.f19347c);
        jSONObject.put("ts", this.f19346b);
        jSONObject.put("wt", this.f19345a);
        jSONObject.put("expt", this.f333a);
        return jSONObject;
    }
}
