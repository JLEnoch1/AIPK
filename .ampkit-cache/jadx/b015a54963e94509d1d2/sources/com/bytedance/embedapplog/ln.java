package com.bytedance.embedapplog;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.umeng.analytics.pro.bt;

/* JADX INFO: loaded from: classes2.dex */
public class ln {
    public static String j(Context context) {
        if (context == null) {
            return null;
        }
        SharedPreferences sharedPreferencesXt = com.bytedance.sdk.openadsdk.api.plugin.xt.xt(context, "applog_net_cache.dat", 0);
        if (System.currentTimeMillis() - sharedPreferencesXt.getLong("start_mills", 0L) < 900000) {
            String string = sharedPreferencesXt.getString(bt.Q, null);
            if (!TextUtils.isEmpty(string)) {
                return string;
            }
        }
        String strXt = xt(context);
        SharedPreferences.Editor editorEdit = sharedPreferencesXt.edit();
        if (!TextUtils.isEmpty(strXt)) {
            editorEdit.putString(bt.Q, strXt);
        }
        editorEdit.putLong("start_mills", System.currentTimeMillis());
        editorEdit.apply();
        return strXt;
    }

    private static String xt(Context context) {
        NetworkInfo activeNetworkInfo;
        try {
            activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        } catch (SecurityException e) {
            uc.xt(e);
            activeNetworkInfo = null;
        } catch (Throwable unused) {
            activeNetworkInfo = null;
        }
        if (activeNetworkInfo == null || !activeNetworkInfo.isAvailable()) {
            return null;
        }
        int type = activeNetworkInfo.getType();
        if (1 == type) {
            return "wifi";
        }
        if (type != 0) {
            return null;
        }
        switch (((TelephonyManager) context.getSystemService("phone")).getNetworkType()) {
        }
        return null;
    }
}
