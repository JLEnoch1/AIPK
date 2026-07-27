package com.bytedance.sdk.component.r;

import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.openadsdk.ats.ATSApi;
import com.bytedance.sdk.openadsdk.ats.ATSMethod;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@ATSApi(NotificationCompat.CATEGORY_EVENT)
public interface cw {
    @ATSMethod(2)
    void j(String str, JSONObject jSONObject);

    @ATSMethod(1)
    void j(String str, JSONObject jSONObject, Throwable th);
}
