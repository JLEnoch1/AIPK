package com.bytedance.sdk.openadsdk.core.kt;

import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.openadsdk.ats.ATS;
import com.bytedance.sdk.openadsdk.ats.ATSMethod;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@ATS(single = true, value = {NotificationCompat.CATEGORY_EVENT})
public class cw implements com.bytedance.sdk.component.r.cw {
    @Override // com.bytedance.sdk.component.r.cw
    @ATSMethod(1)
    public void j(String str, JSONObject jSONObject, Throwable th) {
        if (up.j(str, 1.0d)) {
            ws.j().j(str, jSONObject, th);
        }
    }

    @Override // com.bytedance.sdk.component.r.cw
    @ATSMethod(2)
    public void j(String str, JSONObject jSONObject) {
        ws.j().j(str, jSONObject);
    }
}
