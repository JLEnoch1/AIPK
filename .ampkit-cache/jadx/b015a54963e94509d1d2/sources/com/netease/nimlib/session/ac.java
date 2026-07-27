package com.netease.nimlib.session;

import androidx.annotation.NonNull;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.Serializable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class ac implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f16678a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f16679b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f16680c;
    private long d;

    @NonNull
    public static ac a(String str) {
        ac acVar = new ac();
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("statistics");
            if (jSONObjectOptJSONObject == null) {
                return acVar;
            }
            if (jSONObjectOptJSONObject.has("apiCallingTime")) {
                acVar.a(jSONObjectOptJSONObject.optLong("apiCallingTime"));
            }
            if (jSONObjectOptJSONObject.has(RemoteMessageConst.SEND_TIME)) {
                acVar.b(jSONObjectOptJSONObject.optLong(RemoteMessageConst.SEND_TIME));
            }
            if (jSONObjectOptJSONObject.has("attachUploadDuration")) {
                acVar.c(jSONObjectOptJSONObject.optLong("attachUploadDuration"));
            }
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.f("TimeConsumingStatisticsImpl", String.format("failed to init from clientExt %s. %s", str, th));
        }
        return acVar;
    }

    public long b() {
        return this.f16679b;
    }

    public long c() {
        return this.d;
    }

    @NonNull
    public JSONObject d() {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            long j = this.f16678a;
            if (j > 0) {
                jSONObject2.put("apiCallingTime", j);
            }
            long j2 = this.f16679b;
            if (j2 > 0) {
                jSONObject2.put(RemoteMessageConst.SEND_TIME, j2);
            }
            long j3 = this.d;
            if (j3 > 0) {
                jSONObject2.put("attachUploadDuration", j3);
            }
            jSONObject.put("statistics", jSONObject2);
        } catch (JSONException e) {
            com.netease.nimlib.log.c.b.a.f("TimeConsumingStatisticsImpl", "failed to parse to json " + e);
        }
        return jSONObject;
    }

    public String toString() {
        return "TimeConsumingStatisticsImpl{sendTagApiCallingTime=" + this.f16678a + ", sendTagSendTime=" + this.f16679b + ", sendTagAttachUploadStartTime=" + this.f16680c + ", sendTagAttachUploadDuration=" + this.d + '}';
    }

    public void b(long j) {
        this.f16679b = j;
    }

    public void c(long j) {
        this.d = j;
    }

    public long a() {
        return this.f16678a;
    }

    public void a(long j) {
        this.f16678a = j;
    }
}
