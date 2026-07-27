package com.alibaba.sdk.android.push.common.global;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes.dex */
public class MpsGlobalSetter {
    public static synchronized void setDebug(boolean z) {
        b.g = z;
    }

    public static synchronized void setMessageIntentService(Class<?> cls) {
        if (cls != null) {
            b.f3507c = cls;
        }
    }

    public static synchronized void setNotificationId(int i) {
        b.f = i;
    }

    public static synchronized void setNotificationIntentRequestCode(int i) {
        b.e = i;
    }

    public static synchronized void setNotificationLargeIconBitmap(Bitmap bitmap) {
        b.f3506b = bitmap;
    }

    public static synchronized void setNotificationSmallIconId(int i) {
        b.d = i;
    }

    public static synchronized void setNotificationSoundPath(String str) {
        if (str != null) {
            if (str.length() > 0) {
                b.f3505a = str;
            }
        }
    }
}
