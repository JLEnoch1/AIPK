package defpackage;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.WebSettings;
import cn.gov.zcy.gpcclient.GPCClientApp;
import com.example.config.APPConfig;
import com.umeng.analytics.pro.f;
import com.umeng.ccg.a;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import io.flutter.plugin.common.MethodChannel;
import kotlin.collections.b0;

/* JADX INFO: loaded from: classes.dex */
public final class zh0 implements ia2 {
    private final String b(Context context) {
        String strM = ii3.m(context);
        String strK = ii3.k(context);
        String strA = es3.f20589a.a(context);
        Log.i("ZCY-PUSH", "pushId:" + strK + " androidDeviceId:" + strA + " uuid:" + strM);
        if (!TextUtils.isEmpty(strK)) {
            strM = strK;
        }
        if (TextUtils.isEmpty(strA)) {
            strA = strM;
        }
        pn1.e(strA, "deviceId");
        return strA;
    }

    @Override // defpackage.ia2
    public void a(Context context, String str, Object obj, MethodChannel.Result result) {
        pn1.f(context, f.X);
        pn1.f(str, a.z);
        if (result != null) {
            APPConfig aPPConfig = APPConfig.INSTANCE;
            result.success(new sb1().r(b0.k(k14.a("appUseMemory", ai0.b(context)), k14.a("sysTotalMemory", ai0.h(context)), k14.a("sysTotalStorage", ai0.i(context)), k14.a("cacheDirStorage", ai0.f(context)), k14.a("appType", Integer.valueOf(aPPConfig.getBuildConfig().getBaseInfo().getAppType())), k14.a("appTypeName", aPPConfig.getBuildConfig().getBaseInfo().getDisplayName()), k14.a("deviceId", b(context)), k14.a("deviceType", WebSettings.getDefaultUserAgent(context)), k14.a("deviceModel", Build.BRAND + '_' + Build.MODEL), k14.a("os", AnalyticsConstants.SDK_TYPE), k14.a("osVersion", es3.f20589a.c()), k14.a("appVersion", aPPConfig.getBuildConfig().getBaseInfo().getVersion()), k14.a("appBundleId", context.getPackageName()), k14.a("appChannel", t54.f26395a.a(context)), k14.a("pushDeviceId", ii3.k(context)), k14.a("networkType", de2.d(context).get("type")), k14.a("mobileCarrier", de2.e(context)), k14.a("userId", ii3.i(context)), k14.a("appUseTime", Long.valueOf((System.currentTimeMillis() - GPCClientApp.f2550c.d().e()) / ((long) 1000))), k14.a("operatorId", ii3.g(context)), k14.a("MIUIVersion", kw.a()))));
        }
    }
}
