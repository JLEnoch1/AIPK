package com.alibaba.sdk.android.error;

import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class SystemError extends ErrorCode {
    public static final String TYPE_SYSTEM = "ANDROID";

    public SystemError(String str, String str2, String str3, String[] strArr, boolean z) {
        super(str + HXBridgeUtil.UNDERLINE_STR + "ANDROID" + HXBridgeUtil.UNDERLINE_STR + str2, str3, null, strArr, z);
    }
}
