package defpackage;

import android.content.Context;
import android.os.Build;
import android.webkit.WebSettings;
import com.example.config.APPConfig;
import com.qq.e.ads.nativ.NativeUnifiedADAppInfoImpl;
import com.umeng.analytics.pro.bd;
import com.umeng.analytics.pro.f;
import com.umeng.ccg.a;
import defpackage.t54;
import io.flutter.plugin.common.MethodChannel;
import kotlin.Pair;
import kotlin.collections.b0;
import xyz.adscope.amps.report.AMPSReportConstants;

/* JADX INFO: loaded from: classes.dex */
public final class me implements ia2 {
    @Override // defpackage.ia2
    public void a(Context context, String str, Object obj, MethodChannel.Result result) {
        pn1.f(context, f.X);
        pn1.f(str, a.z);
        if (result != null) {
            Pair[] pairArr = new Pair[28];
            APPConfig aPPConfig = APPConfig.INSTANCE;
            pairArr[0] = k14.a("base_server_url", aPPConfig.getBuildConfig().getHost());
            pairArr[1] = k14.a("server_url", aPPConfig.getBuildConfig().getHost() + "/m");
            pairArr[2] = k14.a("debug", Boolean.valueOf(aPPConfig.getBuildConfig().getBaseInfo().isDebug()));
            pairArr[3] = k14.a("application_id", "cn.gov.zcy.gpcclient");
            pairArr[4] = k14.a("ali_push_app_key", Integer.valueOf(aPPConfig.getBuildConfig().getAndroid().getThirdSdkInfo().getAliAppKey()));
            pairArr[5] = k14.a("ali_push_app_secret", aPPConfig.getBuildConfig().getAndroid().getThirdSdkInfo().getAliAppSecret());
            pairArr[6] = k14.a("umeng_app_key", aPPConfig.getBuildConfig().getAndroid().getThirdSdkInfo().getUmengAppKey());
            pairArr[7] = k14.a("app_type", Integer.valueOf(aPPConfig.getBuildConfig().getBaseInfo().getAppType()));
            pairArr[8] = k14.a("authorization", aPPConfig.getBuildConfig().getBaseInfo().getAuthorization());
            pairArr[9] = k14.a(NativeUnifiedADAppInfoImpl.Keys.APP_NAME, aPPConfig.getBuildConfig().getBaseInfo().getAppName());
            t54.a aVar = t54.f26395a;
            pairArr[10] = k14.a("app_version", Integer.valueOf(aVar.g(aPPConfig.getBuildConfig().getBaseInfo().getVersion() == null ? AMPSReportConstants.LOG_VERSION : aPPConfig.getBuildConfig().getBaseInfo().getVersion())));
            pairArr[11] = k14.a("app_version_num", aPPConfig.getBuildConfig().getBaseInfo().getVersion());
            pairArr[12] = k14.a("channel", aVar.a(context));
            pairArr[13] = k14.a("ipAddress", ee2.b(context));
            pairArr[14] = k14.a("lat", 0);
            pairArr[15] = k14.a("lng", 0);
            pairArr[16] = k14.a("phoneModel", Build.BRAND + '_' + Build.MODEL);
            pairArr[17] = k14.a("carrier", ee2.e(context));
            pairArr[18] = k14.a("network", ee2.d(context).get("type"));
            pairArr[19] = k14.a("scr", bd3.b(context));
            pairArr[20] = k14.a("b", aVar.c(context));
            pairArr[21] = k14.a("deviceId", ii3.m(context));
            pairArr[22] = k14.a("app_log_biz", aPPConfig.getBuildConfig().getBaseInfo().getUtm_a());
            pairArr[23] = k14.a(bd.f18270a, aPPConfig.getBuildConfig().getBaseInfo().getEnv());
            pairArr[24] = k14.a("envTag", aPPConfig.getBuildConfig().getBaseInfo().getEnvTag());
            pairArr[25] = k14.a("uniqueChanelId", ii3.m(context));
            pairArr[26] = k14.a("appMarket", aVar.a(context));
            pairArr[27] = k14.a("deviceType", WebSettings.getDefaultUserAgent(context));
            result.success(new sb1().r(b0.k(pairArr)));
        }
    }
}
