package com.umeng.analytics.pro;

import com.umeng.commonsdk.service.UMGlobalContext;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class cw implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f18389a = "https://ulogs.umeng.com/push_cloud_activation";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f18390b = "https://preulogs.umeng.com/push_cloud_activation";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f18391c;
    private String d;

    public cw(String str, JSONObject jSONObject) {
        this.f18391c = str;
        this.d = jSONObject.toString();
    }

    @Override // java.lang.Runnable
    public void run() {
        JSONObject jSONObject = null;
        try {
            byte[] bArrA = ap.a(this.f18391c, this.d);
            if (bArrA != null) {
                JSONObject jSONObject2 = new JSONObject(new String(bArrA));
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put("config", jSONObject2);
                } catch (Throwable unused) {
                }
                jSONObject = jSONObject3;
            }
        } catch (Throwable unused2) {
        }
        ck.a(UMGlobalContext.getAppContext(), 102, cl.a(), jSONObject);
    }
}
