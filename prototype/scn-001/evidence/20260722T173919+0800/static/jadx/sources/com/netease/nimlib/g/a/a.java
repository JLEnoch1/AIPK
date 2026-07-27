package com.netease.nimlib.g.a;

import android.text.TextUtils;
import com.netease.nimlib.push.packet.b.c;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SessionTypeEnum f15073a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f15074b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f15075c;

    public a() {
    }

    public void a(SessionTypeEnum sessionTypeEnum) {
        this.f15073a = sessionTypeEnum;
    }

    public JSONObject b() {
        JSONObject jSONObject = new JSONObject();
        try {
            SessionTypeEnum sessionTypeEnum = this.f15073a;
            if (sessionTypeEnum != null) {
                jSONObject.put("type", sessionTypeEnum.getValue());
            }
            if (!TextUtils.isEmpty(this.f15074b)) {
                jSONObject.put("target", this.f15074b);
            }
            jSONObject.put("timestamp", this.f15075c);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return jSONObject;
    }

    public a(SessionTypeEnum sessionTypeEnum, String str, Long l) {
        this.f15073a = sessionTypeEnum;
        this.f15074b = str;
        this.f15075c = l.longValue();
    }

    public void a(String str) {
        this.f15074b = str;
    }

    public void a(long j) {
        this.f15075c = j;
    }

    public c a() {
        SessionTypeEnum sessionTypeEnum;
        c cVar = new c();
        if (!TextUtils.isEmpty(this.f15074b) && (sessionTypeEnum = this.f15073a) != null) {
            cVar.a(1, SessionTypeEnum.Team == sessionTypeEnum ? 1 : 0);
            cVar.a(2, this.f15074b);
            cVar.a(3, this.f15075c);
        }
        return cVar;
    }

    public static a a(c cVar) {
        if (cVar == null) {
            return null;
        }
        a aVar = new a();
        if (cVar.g(1)) {
            aVar.a(SessionTypeEnum.typeOfValue(cVar.d(1)));
        }
        if (cVar.g(2)) {
            aVar.a(cVar.c(2));
        }
        aVar.a(cVar.e(3));
        return aVar;
    }

    public static a a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            if (!jSONObject.has("type") || !jSONObject.has("target") || !jSONObject.has("timestamp")) {
                return null;
            }
            int i = jSONObject.getInt("type");
            SessionTypeEnum sessionTypeEnum = SessionTypeEnum.P2P;
            if (sessionTypeEnum.getValue() != i) {
                sessionTypeEnum = SessionTypeEnum.Team;
                if (sessionTypeEnum.getValue() != i) {
                    return null;
                }
            }
            String strOptString = jSONObject.optString("target");
            if (TextUtils.isEmpty(strOptString)) {
                return null;
            }
            return new a(sessionTypeEnum, strOptString, Long.valueOf(jSONObject.optLong("timestamp")));
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }
}
