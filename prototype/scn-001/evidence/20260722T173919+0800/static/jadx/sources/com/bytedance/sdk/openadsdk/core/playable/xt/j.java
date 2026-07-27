package com.bytedance.sdk.openadsdk.core.playable.xt;

import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes3.dex */
public class j {
    private static boolean cw(Context context) {
        return Settings.Global.getInt(context.getContentResolver(), "force_fsg_nav_bar", 0) != 0;
    }

    public static boolean j(Context context) {
        try {
            String lowerCase = Build.MANUFACTURER.toLowerCase();
            if (!lowerCase.contains(AgooConstants.MESSAGE_SYSTEM_SOURCE_HUAWEI) && !lowerCase.contains(AgooConstants.MESSAGE_SYSTEM_SOURCE_HONOR)) {
                if (lowerCase.contains(AgooConstants.MESSAGE_SYSTEM_SOURCE_VIVO)) {
                    return r(context);
                }
                if (lowerCase.contains(AgooConstants.MESSAGE_SYSTEM_SOURCE_OPPO)) {
                    return up(context);
                }
                if (!lowerCase.contains("xiaomi") && !lowerCase.contains("redmi")) {
                    if (lowerCase.contains("samsung")) {
                        return false;
                    }
                    return m(context);
                }
                return cw(context);
            }
            return xt(context);
        } catch (Throwable unused) {
            return false;
        }
    }

    private static boolean m(Context context) {
        return Settings.Global.getInt(context.getContentResolver(), "navigationbar_is_min", 0) != 0;
    }

    private static boolean r(Context context) {
        return Settings.Secure.getInt(context.getContentResolver(), "navigation_gesture_on", 0) != 0;
    }

    private static boolean up(Context context) {
        return Settings.Secure.getInt(context.getContentResolver(), "hide_navigationbar_enable", 0) != 0;
    }

    private static boolean xt(Context context) {
        return Settings.Global.getInt(context.getContentResolver(), "navigationbar_is_min", 0) != 0;
    }

    public static boolean j() {
        String lowerCase = Build.MANUFACTURER.toLowerCase();
        return lowerCase.contains(AgooConstants.MESSAGE_SYSTEM_SOURCE_HUAWEI) || lowerCase.contains(AgooConstants.MESSAGE_SYSTEM_SOURCE_HONOR) || lowerCase.contains(AgooConstants.MESSAGE_SYSTEM_SOURCE_VIVO) || lowerCase.contains("xiaomi") || lowerCase.contains("redmi") || lowerCase.contains(AgooConstants.MESSAGE_SYSTEM_SOURCE_OPPO);
    }
}
