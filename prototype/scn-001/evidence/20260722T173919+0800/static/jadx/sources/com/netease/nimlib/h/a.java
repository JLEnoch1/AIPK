package com.netease.nimlib.h;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.netease.nim.highavailable.HighAvailableEnvironmentSettings;
import com.netease.nim.highavailable.HighAvailableExceptionCallback;
import com.netease.nim.highavailable.HighAvailableLogCallback;
import com.netease.nim.highavailable.HighAvailableObject;
import com.netease.nim.highavailable.HighAvailableVoidCallback;
import com.netease.nimlib.c;
import com.netease.nimlib.ipc.e;
import com.netease.nimlib.j;
import com.netease.nimlib.n.r;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile boolean f15079a = false;

    public static synchronized void a(final HighAvailableVoidCallback highAvailableVoidCallback) {
        if (f15079a) {
            highAvailableVoidCallback.onCallBack();
            return;
        }
        HighAvailableObject.setContext(c.b());
        if (!HighAvailableObject.isLoadLibSuccess()) {
            highAvailableVoidCallback.onCallBack();
            return;
        }
        String strB = com.netease.nimlib.o.b.c.b(com.netease.nimlib.o.b.b.TYPE_LOG);
        HighAvailableObject.startHighAvailableEnvironment(new HighAvailableEnvironmentSettings(1, "im_g1", strB + "high_available", strB + "high_available"), new HighAvailableLogCallback() { // from class: com.netease.nimlib.h.a.1
            @Override // com.netease.nim.highavailable.HighAvailableLogCallback
            public void onLog(String str) {
                com.netease.nimlib.log.b.K(str);
            }
        }, new HighAvailableVoidCallback() { // from class: com.netease.nimlib.h.a.2
            @Override // com.netease.nim.highavailable.HighAvailableVoidCallback
            public void onCallBack() {
                boolean unused = a.f15079a = true;
                com.netease.nimlib.log.c.b.a.c("HighAvailableObjectManager", "startHighAvailableEnvironment onCallBack,SDKCache.getAppKey() = " + c.d());
                HighAvailableVoidCallback highAvailableVoidCallback2 = highAvailableVoidCallback;
                if (highAvailableVoidCallback2 != null) {
                    highAvailableVoidCallback2.onCallBack();
                }
            }
        }, new HighAvailableExceptionCallback() { // from class: com.netease.nimlib.h.a.3
            @Override // com.netease.nim.highavailable.HighAvailableExceptionCallback
            public void onExceptionDataReport(String str) {
                com.netease.nimlib.log.b.G("onExceptionDataReport json = " + str);
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                try {
                    if (j.b()) {
                        r.a().a(new JSONObject(str));
                    } else {
                        JSONObject jSONObject = new JSONObject();
                        JSONObject jSONObject2 = new JSONObject(str);
                        jSONObject.put("eventKey", "exceptions");
                        jSONObject.put(NotificationCompat.CATEGORY_EVENT, jSONObject2);
                        e.b(jSONObject.toString());
                    }
                } catch (Throwable th) {
                    com.netease.nimlib.log.c.b.a.d("HighAvailableObjectManager", "onExceptionDataReport error", th);
                }
            }
        });
    }
}
