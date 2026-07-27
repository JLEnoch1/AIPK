package cn.gov.zcy.gpcclient;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.WebView;
import cn.gov.zcy.gpcclient.privacy.Privacy;
import cn.gov.zcy.gpcclient.ui.activity.ZcyMainActivity;
import com.alibaba.sdk.android.push.honor.HonorRegister;
import com.alibaba.sdk.android.push.huawei.HuaWeiRegister;
import com.alibaba.sdk.android.push.register.OppoRegister;
import com.alibaba.sdk.android.push.register.VivoRegister;
import com.baidu.mapapi.SDKInitializer;
import com.example.config.APPConfig;
import com.example.config.ConfigUtils;
import com.facebook.stetho.Stetho;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.netease.nimlib.sdk.util.NIMUtil;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import defpackage.bd3;
import defpackage.ce0;
import defpackage.d40;
import defpackage.ee2;
import defpackage.en0;
import defpackage.h43;
import defpackage.hz1;
import defpackage.id1;
import defpackage.ii3;
import defpackage.ke;
import defpackage.lg;
import defpackage.nh0;
import defpackage.oz1;
import defpackage.pn1;
import defpackage.r23;
import defpackage.t43;
import defpackage.t54;
import defpackage.ti3;
import defpackage.ws1;
import defpackage.x54;
import defpackage.y54;
import es.dmoral.toasty.a;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class GPCClientApp extends Application {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f2550c = new b(null);
    private static final h43<Object, GPCClientApp> d = nh0.f24570a.a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f2551a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f2552b;

    private static final class a implements Application.ActivityLifecycleCallbacks {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ArrayList<Activity> f2553a = new ArrayList<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f2554b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f2555c;

        private final void b(Context context) throws JSONException {
            oz1.a("LogHelper#GPCClientApp", "reportEnterApp...");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("logType", "0");
            jSONObject.put("uuid", ii3.m(context));
            jSONObject.put("uid", ii3.g(context));
            jSONObject.put("utmCnt_a", y54.f28303a.b());
            jSONObject.put("lver", context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName);
            jSONObject.put("bdata", "{\"channel\":\"" + t54.f26395a.a(context) + "\"}");
            jSONObject.put(RemoteMessageConst.Notification.PRIORITY, 0);
            jSONObject.put("ipAdder", ee2.b(context));
            jSONObject.put("lat", 0);
            jSONObject.put("lng", 0);
            jSONObject.put("phoneModel", Build.BRAND + '_' + Build.MODEL);
            jSONObject.put("carrier", ee2.e(context));
            jSONObject.put("network", ee2.d(context).get("type"));
            jSONObject.put("scr", bd3.b(context));
            jSONObject.put("os", "android_" + Build.VERSION.SDK_INT + '_' + Build.VERSION.RELEASE);
            jSONObject.put("createTime", System.currentTimeMillis());
            jSONObject.put("b", x54.b().f(context));
            jSONObject.put("umEventId", "0");
            hz1.n().E(context, jSONObject);
        }

        private final void c(Context context) throws JSONException {
            oz1.a("LogHelper#GPCClientApp", "reportExitApp...");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("logType", "4");
            jSONObject.put("uuid", ii3.m(context));
            jSONObject.put("uid", ii3.g(context));
            y54.a aVar = y54.f28303a;
            jSONObject.put("utmCnt", aVar.a());
            jSONObject.put(RemoteMessageConst.Notification.PRIORITY, 0);
            jSONObject.put("bdata", "{\"channel\":\"" + t54.f26395a.a(context) + "\"}");
            jSONObject.put("utmCnt_a", aVar.b());
            jSONObject.put("umEventId", "EVENT_EXIT_APP_UM");
            hz1.n().D(context, jSONObject);
        }

        public final ArrayList<Activity> a() {
            return this.f2553a;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            pn1.f(activity, "activity");
            this.f2553a.add(activity);
            d40.f20014a.b(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            pn1.f(activity, "activity");
            this.f2553a.remove(activity);
            int size = this.f2553a.size() - 1;
            if (size >= 0) {
                d40.f20014a.b(this.f2553a.get(size));
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            pn1.f(activity, "activity");
            this.f2555c = true;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) throws JSONException {
            pn1.f(activity, "activity");
            if (!this.f2554b) {
                b(activity);
                this.f2554b = true;
            }
            this.f2555c = false;
            d40.f20014a.b(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            pn1.f(activity, "activity");
            pn1.f(bundle, "outState");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            pn1.f(activity, "activity");
            d40.f20014a.b(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) throws JSONException {
            pn1.f(activity, "activity");
            if (this.f2555c) {
                Context applicationContext = GPCClientApp.f2550c.c().getApplicationContext();
                pn1.e(applicationContext, "instance.applicationContext");
                c(applicationContext);
                this.f2555c = false;
                this.f2554b = false;
            }
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ ws1<Object>[] f2556a = {t43.e(new MutablePropertyReference1Impl(b.class, "instance", "getInstance()Lcn/gov/zcy/gpcclient/GPCClientApp;", 0))};

        private b() {
        }

        public /* synthetic */ b(ce0 ce0Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final GPCClientApp c() {
            return (GPCClientApp) GPCClientApp.d.a(this, f2556a[0]);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void e(GPCClientApp gPCClientApp) {
            GPCClientApp.d.b(this, f2556a[0], gPCClientApp);
        }

        public final GPCClientApp d() {
            return c();
        }
    }

    private final void f() throws JSONException {
        Log.d("LogHelper#", "GPCClientApp  initLogSdk ...");
        StringBuilder sb = new StringBuilder();
        sb.append("GPCClientApp  渠道编码:");
        t54.a aVar = t54.f26395a;
        sb.append(aVar.a(this));
        Log.i("LogHelper#", sb.toString());
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("log_user_userid", ii3.g(this));
        jSONObject.put("log_app_type", y54.f28303a.b());
        jSONObject.put("log_app_os", AnalyticsConstants.SDK_TYPE);
        String str = getPackageManager().getPackageInfo(getPackageName(), 0).versionName;
        jSONObject.put("log_app_version", str);
        jSONObject.put("log_app_device_id", ii3.m(this));
        jSONObject.put("districtCode", ii3.e(this));
        APPConfig aPPConfig = APPConfig.INSTANCE;
        jSONObject.put("sdk_app_log_enable", aPPConfig.getBuildConfig().getBaseInfo().isDebug());
        jSONObject.put("log_app_channel", aVar.a(this));
        jSONObject.put("sdk_app_um_key", aPPConfig.getBuildConfig().getAndroid().getThirdSdkInfo().getUmengAppKey());
        jSONObject.put("log_server_url", aPPConfig.getBuildConfig().getLogHost().getRequestHostURL());
        jSONObject.put("log_config_server_url", aPPConfig.getBuildConfig().getLogHost().getConfigHostURL());
        jSONObject.put("lver", str);
        jSONObject.put("phoneModel", Build.BRAND + '_' + Build.MODEL);
        Log.d("LogHelper#", "GPCClientApp  initLogSdk  doInit ...");
        hz1.n().l(this, jSONObject);
    }

    private final void g() {
        String strB;
        if (Build.VERSION.SDK_INT < 28 || (strB = t54.f26395a.b(this)) == null || TextUtils.isEmpty(strB)) {
            return;
        }
        try {
            WebView.setDataDirectorySuffix(strB);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private final void i(String str) {
        Log.i("GPCClientApp===>", str + "初始化耗时:" + (System.currentTimeMillis() - this.f2552b));
        this.f2552b = System.currentTimeMillis();
    }

    public final void b() {
        a aVar = this.f2551a;
        ArrayList<Activity> arrayListA = aVar != null ? aVar.a() : null;
        if (arrayListA != null) {
            for (Activity activity : arrayListA) {
                if (!(activity instanceof ZcyMainActivity)) {
                    activity.finish();
                    activity.overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
                }
            }
        }
    }

    public final void c() {
        if (t54.f26395a.d(this)) {
            a aVar = this.f2551a;
            ArrayList<Activity> arrayListA = aVar != null ? aVar.a() : null;
            if (arrayListA != null) {
                Iterator<Activity> it = arrayListA.iterator();
                while (it.hasNext()) {
                    it.next().finish();
                }
                arrayListA.clear();
            }
        }
    }

    public final void d() {
        Activity activity = d40.f20014a.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public final long e() {
        return this.f2552b;
    }

    public final void h() throws JSONException {
        try {
            this.f2552b = System.currentTimeMillis();
            SharedPreferences.Editor editorEdit = ConfigUtils.INSTANCE.getApplication().getSharedPreferences("FlutterSharedPreferences", 0).edit();
            pn1.e(editorEdit, "sharedPreferences.edit()");
            editorEdit.putString("flutter.native_launch_start_time", String.valueOf(this.f2552b));
            editorEdit.commit();
        } catch (Exception unused) {
        }
        en0.b(this);
        i("EasyAndroid");
        d40.f20014a.a(this);
        i("ContextHolder");
        t54.a aVar = t54.f26395a;
        if (aVar.d(this)) {
            a aVar2 = new a();
            this.f2551a = aVar2;
            registerActivityLifecycleCallbacks(aVar2);
        } else {
            g();
        }
        i("registerActivityLifecycleCallbacks");
        new r23().a(this);
        i("PushInitialize");
        new lg().b(this);
        i("AsyncInitialize");
        Stetho.initializeWithDefaults(this);
        i("Stetho");
        a.C0669a.b().a();
        i("Toasty");
        ti3.f26507a.b(this);
        i("ShareManager");
        if (NIMUtil.isMainProcess(this)) {
            id1.a(this, true);
            OppoRegister.register(this, "fdbd95bb59c64cefac283b076edaa2e3", "36857ddfaa0b4ad18ee6ad3f39d1c3f6");
            HuaWeiRegister.register(this, "100553501");
            HonorRegister.register(this);
            VivoRegister.register(this);
        }
        if (aVar.d(this)) {
            f();
            i("LogSdk");
        }
        if (ke.f23322a.e()) {
            try {
                String str = SDKInitializer.SDK_BROADTCAST_ACTION_STRING_PERMISSION_CHECK_OK;
                System.out.println((Object) "com.baidu.mapapi.SDKInitializer != null");
                SDKInitializer.class.getDeclaredMethod("setAgreePrivacy", Context.class, Boolean.TYPE).invoke(null, this, Boolean.TRUE);
                SDKInitializer.class.getDeclaredMethod("initialize", Context.class).invoke(null, this);
            } catch (Exception unused2) {
                System.out.println((Object) "com.baidu.mapapi.SDKInitializer error");
            }
        }
    }

    @Override // android.app.Application
    public void onCreate() throws JSONException {
        super.onCreate();
        f2550c.e(this);
        ConfigUtils configUtils = ConfigUtils.INSTANCE;
        configUtils.setApplicationContext(this);
        configUtils.setHost("https://m.zcygov.cn");
        if (Privacy.f2557a.f(this)) {
            h();
        }
    }
}
