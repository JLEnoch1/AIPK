package com.umeng.analytics.pro;

import android.text.TextUtils;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.umeng.analytics.pro.ca;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.service.UMGlobalContext;
import java.net.URL;

/* JADX INFO: loaded from: classes5.dex */
public class by {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f18322a = "resolve.umeng.com";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f18323b = 15000;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static cc f18324c = null;
    private static volatile int d = -1;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final by f18325a = new by();

        private a() {
        }
    }

    public static by a() {
        return a.f18325a;
    }

    private String c() {
        if (f18324c == null) {
            f18324c = cc.b();
        }
        ca caVar = new ca("https://resolve.umeng.com/resolve", ca.a.GET, null, f18324c);
        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> 发送domain下发请求。");
        return caVar.a(f18323b, "");
    }

    public synchronized boolean b() {
        if (d < 0) {
            String strImprintProperty = UMEnvelopeBuild.imprintProperty(UMGlobalContext.getAppContext(), "cj_domain", "0");
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> cj_domain读取值：" + strImprintProperty);
            if ("1".equalsIgnoreCase(strImprintProperty)) {
                d = 1;
            } else {
                d = 0;
            }
        }
        return d <= 0;
    }

    private by() {
    }

    public synchronized String a(String str) {
        String str2 = "";
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        c();
        String strC = cc.b().c();
        if (!TextUtils.isEmpty(strC)) {
            str2 = "https://" + strC + HXBridgeUtil.SPLIT_MARK + str;
        }
        return str2;
    }

    private static String c(String str) {
        try {
            return new URL(str).getHost();
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return "";
        }
        return "https://" + str + HXBridgeUtil.SPLIT_MARK + str2;
    }

    public static String b(String str) {
        try {
            String strC = c(str);
            return str.substring(str.indexOf(strC) + strC.length() + 1);
        } catch (Throwable unused) {
            return "";
        }
    }
}
