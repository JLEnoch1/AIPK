package com.netease.nimlib.mixpush;

import android.content.Context;
import android.os.Build;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public static final String a(boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("PRODUCT", Build.PRODUCT);
            jSONObject.put("DEVICE", Build.DEVICE);
            jSONObject.put("MANUFACTURER", com.netease.nimlib.p.a.a());
            jSONObject.put("BRAND", com.netease.nimlib.p.a.c());
            jSONObject.put("MODEL", com.netease.nimlib.p.a.b());
            Context contextB = com.netease.nimlib.c.b();
            if (contextB != null) {
                jSONObject.put("IS_SUPPORT_HONOR", com.netease.nimlib.mixpush.c.e.a(contextB, 11));
            }
            if (z) {
                jSONObject.put("GOOGLE_PLAY_SERVICE", com.netease.nimlib.mixpush.fcm.a.a());
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject.toString();
    }
}
