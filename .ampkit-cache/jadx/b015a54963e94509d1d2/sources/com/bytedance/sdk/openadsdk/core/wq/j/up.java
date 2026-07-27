package com.bytedance.sdk.openadsdk.core.wq.j;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes3.dex */
public class up {
    private static Boolean j;

    private static boolean j() {
        if (j == null) {
            try {
                TTAdConstant.RitScenes ritScenes = TTAdConstant.RitScenes.CUSTOMIZE_SCENES;
                j = Boolean.TRUE;
            } catch (Throwable unused) {
                j = Boolean.FALSE;
            }
        }
        return j.booleanValue();
    }

    public static String j(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof String) {
            String str = (String) obj;
            return "game_more_kllkrtunities".equalsIgnoreCase(str) ? j(str) : str;
        }
        if (j()) {
            try {
                if (obj instanceof TTAdConstant.RitScenes) {
                    return ((TTAdConstant.RitScenes) obj).getScenesName();
                }
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    private static String j(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (str.contains("KLLK")) {
            return str.replace("KLLK", "OPPO");
        }
        return str.contains("kllk") ? str.replace("kllk", AgooConstants.MESSAGE_SYSTEM_SOURCE_OPPO) : "";
    }
}
