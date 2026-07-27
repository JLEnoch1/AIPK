package com.netease.nimlib.net.a.b.d;

import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f15739a = com.netease.nimlib.net.a.b.e.b.a(b.class);

    public static String a(String str, String str2, String str3, String str4) throws UnsupportedEncodingException {
        String str5;
        if (str4 != null) {
            str5 = str2 + HXBridgeUtil.SPLIT_MARK + str3 + "?uploadContext&version=1.0&context=" + str4;
        } else {
            str5 = str2 + HXBridgeUtil.SPLIT_MARK + str3 + "?uploadContext&version=1.0";
        }
        return str + HXBridgeUtil.SPLIT_MARK + str5;
    }

    public static String a(String str, String str2, String str3, String str4, long j, boolean z) throws UnsupportedEncodingException {
        String str5;
        if (str4 != null) {
            str5 = str2 + HXBridgeUtil.SPLIT_MARK + str3 + "?version=1.0&context=" + str4 + "&offset=" + j + "&complete=" + z;
        } else {
            str5 = str2 + HXBridgeUtil.SPLIT_MARK + str3 + "?version=1.0&offset=" + j + "&complete=" + z;
        }
        com.netease.nimlib.log.c.b.a.c(f15739a, "post data url server: " + str + ", query string: " + str5);
        return str + HXBridgeUtil.SPLIT_MARK + str5;
    }
}
