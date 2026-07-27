package com.umeng.commonsdk.statistics.internal;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.ContainerUtils;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.umeng.analytics.pro.bt;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import com.umeng.commonsdk.utils.UMUtils;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Context f18786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f18787b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f18788c;

    /* JADX INFO: renamed from: com.umeng.commonsdk.statistics.internal.a$a, reason: collision with other inner class name */
    private static class C0653a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final a f18789a = new a();

        private C0653a() {
        }
    }

    public static a a(Context context) {
        if (f18786a == null && context != null) {
            f18786a = context.getApplicationContext();
        }
        return C0653a.f18789a;
    }

    private void f(String str) {
        try {
            this.f18787b = str.replaceAll("&=", " ").replaceAll("&&", " ").replaceAll("==", HXBridgeUtil.SPLIT_MARK) + HXBridgeUtil.SPLIT_MARK + AnalyticsConstants.SDK_TYPE + " " + HelperUtils.getUmengMD5(UMUtils.getAppkey(f18786a));
        } catch (Throwable th) {
            UMCrashManager.reportCrash(f18786a, th);
        }
    }

    private void g(String str) {
        try {
            String str2 = str.split("&&")[0];
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            String[] strArrSplit = str2.split("&=");
            StringBuilder sb = new StringBuilder();
            sb.append(bt.aO);
            for (String str3 : strArrSplit) {
                if (!TextUtils.isEmpty(str3)) {
                    String strSubstring = str3.substring(0, 2);
                    if (strSubstring.endsWith(ContainerUtils.KEY_VALUE_DELIMITER)) {
                        strSubstring = strSubstring.replace(ContainerUtils.KEY_VALUE_DELIMITER, "");
                    }
                    sb.append(strSubstring);
                }
            }
            this.f18788c = sb.toString();
        } catch (Throwable th) {
            UMCrashManager.reportCrash(f18786a, th);
        }
    }

    public boolean b(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("t");
    }

    public boolean c(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("z");
    }

    public boolean d(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("h");
    }

    public void e(String str) {
        String strSubstring = str.substring(0, str.indexOf(95));
        g(strSubstring);
        f(strSubstring);
    }

    private a() {
        this.f18787b = null;
        this.f18788c = null;
    }

    public String b() {
        return this.f18787b;
    }

    public boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith(bt.at);
    }

    public String a() {
        return this.f18788c;
    }
}
