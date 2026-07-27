package com.bytedance.embedapplog;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;

/* JADX INFO: loaded from: classes2.dex */
public class qa {
    private static volatile String j;

    public static String j(Context context, rn rnVar) {
        AdvertisingIdClient.Info advertisingIdInfo;
        if (TextUtils.isEmpty(j)) {
            synchronized (qa.class) {
                if (!TextUtils.isEmpty(j)) {
                    return j;
                }
                try {
                    advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(context);
                } catch (Throwable th) {
                    if (!(th instanceof ClassNotFoundException) && !(th instanceof NoClassDefFoundError)) {
                        com.bytedance.sdk.component.utils.vl.j(th);
                    }
                }
                String id = advertisingIdInfo != null ? advertisingIdInfo.getId() : null;
                if (TextUtils.isEmpty(id)) {
                    id = rnVar.r().getString("google_aid", null);
                } else if (!TextUtils.equals(rnVar.r().getString("google_aid", null), id)) {
                    j(context, id, rnVar);
                }
                j = id;
            }
        }
        return j;
    }

    private static void j(Context context, String str, rn rnVar) {
        if (TextUtils.isEmpty(str) || context == null) {
            return;
        }
        rnVar.r().edit().putString("google_aid", str).apply();
    }
}
