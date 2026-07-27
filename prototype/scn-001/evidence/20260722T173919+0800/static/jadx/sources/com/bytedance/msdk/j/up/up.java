package com.bytedance.msdk.j.up;

import android.text.TextUtils;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;

/* JADX INFO: loaded from: classes2.dex */
public class up {
    public static String j() {
        return "TTMediationSDK_";
    }

    public static String j(String str) {
        if (TextUtils.isEmpty(str)) {
            return j();
        }
        return "TTMediationSDK_" + str + HXBridgeUtil.UNDERLINE_STR;
    }

    public static String xt(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return j();
        }
        if (TextUtils.isEmpty(str2)) {
            return j(str);
        }
        return "TTMediationSDK_" + str + HXBridgeUtil.UNDERLINE_STR + str2 + HXBridgeUtil.UNDERLINE_STR;
    }

    public static String j(com.bytedance.msdk.core.oq.xt xtVar) {
        if (xtVar != null && !TextUtils.isEmpty(xtVar.rn())) {
            return "TTMediationSDK_" + xtVar.rn() + HXBridgeUtil.UNDERLINE_STR;
        }
        return j();
    }

    public static String j(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return j();
        }
        if (TextUtils.isEmpty(str2)) {
            return j(str);
        }
        return "TTMediationSDK_" + str + HXBridgeUtil.UNDERLINE_STR + str2 + HXBridgeUtil.UNDERLINE_STR;
    }
}
