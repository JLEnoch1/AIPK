package com.alibaba.sdk.android.error;

import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class SdkError extends ErrorCode {
    public static final String TYPE_SDK = "SDK";

    public SdkError(String str, String str2, String str3, String[] strArr, boolean z) {
        super(str + HXBridgeUtil.UNDERLINE_STR + "SDK" + HXBridgeUtil.UNDERLINE_STR + str2, str3, null, strArr, z);
    }
}
