package com.bytedance.embedapplog;

import android.telephony.TelephonyManager;

/* JADX INFO: loaded from: classes2.dex */
public class xp {
    public static String j(TelephonyManager telephonyManager) {
        if (uc.xt) {
            uc.j("SensitiveUtils gDI c", null);
        }
        return telephonyManager.getDeviceId();
    }
}
