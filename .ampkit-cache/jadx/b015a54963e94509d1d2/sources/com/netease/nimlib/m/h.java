package com.netease.nimlib.m;

import android.os.SystemClock;
import androidx.annotation.NonNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f15415a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    private final g f15416b;

    public h(long j, @NonNull g gVar) {
        this.f15415a = j;
        this.f15416b = gVar;
    }

    @NonNull
    public g a() {
        return this.f15416b;
    }

    public long b() {
        return this.f15416b.a() + (this.f15416b.b() / 2) + (SystemClock.elapsedRealtime() - this.f15415a);
    }

    public JSONObject c() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("JSON_KEY_LOCAL_TIMESTAMP", this.f15415a);
            jSONObject.put("JSON_KEY_NTP_TIMESTAMP", this.f15416b.c().toString());
            return jSONObject;
        } catch (Exception e) {
            com.netease.nimlib.log.c.b.a.d("OriginTimestamp", String.format("toJson Exception %s %s", this, e), e);
            return null;
        }
    }

    public String toString() {
        return "OriginTimestamp{localTimestamp=" + this.f15415a + ", ntpTimestamp=" + this.f15416b + '}';
    }

    public long a(long j) {
        return this.f15416b.a() + (this.f15416b.b() / 2) + (j - this.f15415a);
    }

    public static h a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            long j = jSONObject.getLong("JSON_KEY_LOCAL_TIMESTAMP");
            g gVarA = g.a(jSONObject.getString("JSON_KEY_NTP_TIMESTAMP"));
            com.netease.nimlib.log.c.b.a.f("OriginTimestamp", String.format("fromJson NtpTimestamp null %s", str));
            if (gVarA == null) {
                return null;
            }
            return new h(j, gVarA);
        } catch (Exception e) {
            com.netease.nimlib.log.c.b.a.d("OriginTimestamp", String.format("fromJson Exception %s", e), e);
            return null;
        }
    }
}
