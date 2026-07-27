package xyz.adscope.common.analyse2.base.model.init;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.idl.face.platform.common.ConstantHelper;
import com.qq.e.ads.nativ.NativeUnifiedADAppInfoImpl;
import com.taobao.accs.common.Constants;
import com.umeng.analytics.pro.bd;
import com.umeng.analytics.pro.bt;
import org.json.JSONObject;
import xyz.adscope.common.analyse2.base.model.AnalyseBasicReceiveLog;
import xyz.adscope.common.v2.dev.DeviceObtainManager;
import xyz.adscope.common.v2.dev.IDeviceInterface;
import xyz.adscope.common.v2.dev.info.PackageUtil;
import xyz.adscope.common.v2.model.annotation.JsonParseNode;
import xyz.adscope.common.v2.tool.json.JsonUtil;
import xyz.adscope.common.v2.tool.str.SerialUtil;

/* JADX INFO: loaded from: classes6.dex */
public class AnalyseInitConfigModel extends AnalyseBasicReceiveLog {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f27916a;

    @JsonParseNode(key = "access_key")
    private final String accessKey;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private f f27917b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f27918c;

    @JsonParseNode(key = "config_version_md5")
    private String configVersionMd5;
    private e d;
    private d e;

    @JsonParseNode(key = "lastUpdateTime")
    private String lastUpdateTime;

    @JsonParseNode(key = "log_version")
    private final String logVersion;

    @JsonParseNode(key = "app_id")
    private String mAppID;

    @JsonParseNode(key = "custom_id")
    private String mBizID;

    @JsonParseNode(key = "hex_id")
    private String mHex;

    @JsonParseNode(key = "start_id")
    private String mStartID;

    @JsonParseNode(key = "sdk")
    private AnalyseSDKModel sdkModel;

    @JsonParseNode(key = "logStrategy")
    private AnalyseLogStrategyModel strategyModel;

    @JsonParseNode(key = bd.m)
    private AnalyseUserModel userModel;

    private static final class b extends xyz.adscope.common.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @JsonParseNode(key = "app_version")
        private String f27919a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @JsonParseNode(key = NativeUnifiedADAppInfoImpl.Keys.APP_NAME)
        private String f27920b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @JsonParseNode(key = "bundle_id")
        private String f27921c;

        @JsonParseNode(key = "install_time")
        private String d;

        @JsonParseNode(key = "update_time")
        private String e;

        private b(Context context) {
            this.f27920b = PackageUtil.getAppName(context);
            this.f27919a = PackageUtil.getAppVersionName(context);
            this.f27921c = context.getPackageName();
            this.d = PackageUtil.getAppInstallDate(context) + "";
            this.e = PackageUtil.getAppLastUpdateTime(context) + "";
        }
    }

    private static final class c extends xyz.adscope.common.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @JsonParseNode(key = "version")
        private String f27922a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @JsonParseNode(key = "custom_data")
        private String f27923b;

        private c(String str, String str2) {
            this.f27922a = str;
            this.f27923b = str2;
        }
    }

    private static class d extends xyz.adscope.common.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @JsonParseNode(key = bt.J)
        private String f27924a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @JsonParseNode(key = bt.ac)
        private String f27925b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @JsonParseNode(key = "said")
        private String f27926c;

        @JsonParseNode(key = "os")
        private String d;

        @JsonParseNode(key = bt.O)
        private String e;

        @JsonParseNode(key = "zone")
        private String f;

        @JsonParseNode(key = "lang")
        private String g;

        @JsonParseNode(key = "connection_type")
        private String h;

        @JsonParseNode(key = "carrier")
        private String i;

        @JsonParseNode(key = "osv")
        private String j;

        @JsonParseNode(key = "oaid")
        private String k;

        @JsonParseNode(key = Constants.KEY_MODEL)
        private String l;

        @JsonParseNode(key = "w")
        private String m;

        @JsonParseNode(key = "h")
        private String n;

        @JsonParseNode(key = "make")
        private String o;

        @JsonParseNode(key = "brand")
        private String p;

        @JsonParseNode(key = "update_mark")
        private String q;

        @JsonParseNode(key = "file_mark")
        private String r;

        @JsonParseNode(key = "hard_disk_size")
        private String s;

        @JsonParseNode(key = "user_agent")
        private String t;

        @JsonParseNode(key = "physical_memory")
        private String u;

        private d(IDeviceInterface iDeviceInterface, String str, String str2) {
            this.f27924a = iDeviceInterface.getDeviceName();
            this.f27925b = iDeviceInterface.getDeviceType() + "";
            this.f27926c = str2;
            this.d = iDeviceInterface.getOs() + "";
            this.e = iDeviceInterface.getCountryCode();
            this.f = iDeviceInterface.getTimeZone();
            this.g = iDeviceInterface.getLanguage();
            this.h = iDeviceInterface.getConnectType() + "";
            this.i = iDeviceInterface.getCarrier();
            this.j = iDeviceInterface.getAndroidRelease();
            this.k = str;
            this.l = iDeviceInterface.getModel();
            this.m = iDeviceInterface.getScreenWidthPX() + "";
            this.n = iDeviceInterface.getScreenHeightPX() + "";
            this.o = iDeviceInterface.getManufacturer();
            this.p = iDeviceInterface.getBrand();
            this.q = iDeviceInterface.getDeviceUpdateMark();
            this.r = iDeviceInterface.getFileMark();
            this.s = iDeviceInterface.getHardDisk();
            this.t = iDeviceInterface.getUserAgent();
            this.u = iDeviceInterface.getPhysicalMemory();
        }
    }

    private static final class e extends xyz.adscope.common.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @JsonParseNode(key = "version")
        private String f27927a;

        private e(String str) {
            this.f27927a = str;
        }
    }

    private static final class f extends xyz.adscope.common.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @JsonParseNode(key = "user_id")
        private String f27928a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @JsonParseNode(key = "user_custom_data")
        private String f27929b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @JsonParseNode(key = "lmt")
        private String f27930c;

        private f(String str, String str2, String str3) {
            this.f27928a = str;
            this.f27929b = str2;
            this.f27930c = str3;
        }
    }

    public AnalyseInitConfigModel(JSONObject jSONObject) {
        super(jSONObject);
        this.logVersion = "1.9.0";
        this.accessKey = "sdk";
    }

    public JSONObject a(Context context) {
        JSONObject jSONObjectA;
        synchronized (this) {
            if (TextUtils.isEmpty(this.mHex)) {
                this.mHex = SerialUtil.generateCRCHex(this.mStartID) + "";
            }
            if (this.f27916a == null) {
                AnalyseLogStrategyModel analyseLogStrategyModel = this.strategyModel;
                String strF = analyseLogStrategyModel != null ? analyseLogStrategyModel.f() : "";
                AnalyseLogStrategyModel analyseLogStrategyModel2 = this.strategyModel;
                this.f27916a = new c(strF, analyseLogStrategyModel2 != null ? analyseLogStrategyModel2.d() : "");
            }
            if (this.f27917b == null) {
                AnalyseUserModel analyseUserModel = this.userModel;
                String strE = analyseUserModel != null ? analyseUserModel.e() : "";
                AnalyseUserModel analyseUserModel2 = this.userModel;
                String strD = analyseUserModel2 != null ? analyseUserModel2.d() : "";
                AnalyseUserModel analyseUserModel3 = this.userModel;
                this.f27917b = new f(strE, strD, analyseUserModel3 != null ? analyseUserModel3.f() : "");
            }
            if (this.f27918c == null) {
                this.f27918c = new b(context);
            }
            if (this.d == null) {
                AnalyseSDKModel analyseSDKModel = this.sdkModel;
                this.d = new e(analyseSDKModel != null ? analyseSDKModel.b() : "");
            }
            if (this.e == null) {
                IDeviceInterface orCreateImplement = DeviceObtainManager.getInstance().getOrCreateImplement(context);
                AnalyseUserModel analyseUserModel4 = this.userModel;
                String strB = analyseUserModel4 != null ? analyseUserModel4.b() : "";
                AnalyseUserModel analyseUserModel5 = this.userModel;
                this.e = new d(orCreateImplement, strB, analyseUserModel5 != null ? analyseUserModel5.c() : "");
            }
            jSONObjectA = super.a();
            JsonUtil.putObject(jSONObjectA, ConstantHelper.LOG_DE, this.e.getAnalyseJsonObject());
            JsonUtil.putObject(jSONObjectA, "app", this.f27918c.getAnalyseJsonObject());
            JsonUtil.putObject(jSONObjectA, bd.m, this.f27917b.getAnalyseJsonObject());
            JsonUtil.putObject(jSONObjectA, "sdk", this.d.getAnalyseJsonObject());
            JsonUtil.putObject(jSONObjectA, "configuration", this.f27916a.getAnalyseJsonObject());
        }
        return jSONObjectA;
    }

    public String b() {
        return this.mStartID;
    }

    public AnalyseLogStrategyModel c() {
        return this.strategyModel;
    }
}
