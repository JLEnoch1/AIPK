package com.netease.nimlib.m;

import java.io.Serializable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class g implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f15413a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f15414b;

    public g(long j, long j2) {
        this.f15413a = j;
        this.f15414b = j2;
    }

    public long a() {
        return this.f15413a;
    }

    public long b() {
        return this.f15414b;
    }

    public JSONObject c() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("JSON_KEY_TIME", this.f15413a);
            jSONObject.put("JSON_KEY_RTT", this.f15414b);
            return jSONObject;
        } catch (Exception e) {
            com.netease.nimlib.log.c.b.a.d("NtpTimestamp", String.format("toJson Exception %s %s", this, e), e);
            return null;
        }
    }

    public String toString() {
        return "NtpTimestamp{time=" + this.f15413a + ", rtt=" + this.f15414b + '}';
    }

    public static g a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            return new g(jSONObject.getLong("JSON_KEY_TIME"), jSONObject.getLong("JSON_KEY_RTT"));
        } catch (Exception e) {
            com.netease.nimlib.log.c.b.a.d("NtpTimestamp", String.format("fromJson Exception %s", e), e);
            return null;
        }
    }
}
