package com.umeng.powersdk;

import android.app.Activity;
import android.os.BatteryManager;
import com.efs.sdk.base.core.config.GlobalInfoManager;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f18934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f18935b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f18936c;
    WeakReference<Activity> d;
    boolean e;
    int f;
    boolean g;

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final c f18944a = new c(0);
    }

    private c() {
        this.f18934a = 1;
        this.f18935b = 0;
        this.f18936c = 0;
        this.e = true;
    }

    /* synthetic */ c(byte b2) {
        this();
    }

    final JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            BatteryManager batteryManager = (BatteryManager) PowerManager.getApplicationContext().getSystemService("batterymanager");
            if (batteryManager != null) {
                float longProperty = batteryManager.getLongProperty(2);
                if (longProperty >= 10000.0f || longProperty <= -10000.0f) {
                    longProperty /= 1000.0f;
                }
                jSONObject.put("ci", Math.abs(longProperty));
            }
        } catch (Throwable unused) {
        }
        try {
            com.umeng.powersdk.a aVarA = b.a(PowerManager.getApplicationContext()).a();
            jSONObject.put("le", aVarA.f18929a);
            jSONObject.put("vo", aVarA.f18930b);
            jSONObject.put("te", aVarA.f18931c);
            jSONObject.put("st", aVarA.d);
            jSONObject.put("ch", aVarA.e);
            jSONObject.put("ts", aVarA.f);
            try {
                long jLongValue = ((Long) GlobalInfoManager.getInstance().getGlobalInfo().getGlobalInfoMap().get("stime")).longValue();
                if (jLongValue > 0) {
                    jSONObject.put("ptime", System.currentTimeMillis() - jLongValue);
                }
            } catch (Throwable unused2) {
            }
            WeakReference<Activity> weakReference = this.d;
            if (weakReference != null) {
                jSONObject.put("c_act", weakReference.get().getClass().getName());
            }
        } catch (Throwable unused3) {
        }
        return jSONObject;
    }
}
