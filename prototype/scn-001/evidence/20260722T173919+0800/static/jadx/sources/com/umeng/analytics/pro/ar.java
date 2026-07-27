package com.umeng.analytics.pro;

import com.umeng.commonsdk.service.UMGlobalContext;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class ar implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f18237a = "https://ucc.umeng.com/v2/inn/fetch";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f18238b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f18239c;
    private String d;

    public ar(String str, JSONObject jSONObject, String str2) {
        this.f18238b = str;
        this.f18239c = jSONObject.toString();
        this.d = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        JSONObject jSONObject = null;
        try {
            byte[] bArrA = ap.a(this.f18238b, this.f18239c);
            if (bArrA != null) {
                JSONObject jSONObject2 = new JSONObject(new String(bArrA));
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put("sourceIucc", this.d);
                    jSONObject3.put("config", jSONObject2);
                } catch (Throwable unused) {
                }
                jSONObject = jSONObject3;
            }
        } catch (Throwable unused2) {
        }
        com.umeng.ccg.c.a(UMGlobalContext.getAppContext(), 102, com.umeng.ccg.d.a(), jSONObject);
    }
}
