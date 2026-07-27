package com.efs.sdk.base.core.config;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.efs.sdk.base.BuildConfig;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.efs.sdk.base.core.util.PackageUtil;
import com.efs.sdk.base.core.util.ProcessUtil;
import com.efs.sdk.base.core.util.c;
import com.efs.sdk.base.core.util.secure.EncodeUtil;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.taobao.accs.common.Constants;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.umcrash.UMCrash;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes3.dex */
public class GlobalInfoManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private GlobalInfo f8242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f8243b;

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final GlobalInfoManager f8244a = new GlobalInfoManager(0);
    }

    /* synthetic */ GlobalInfoManager(byte b2) {
        this();
    }

    private static String a(Context context) {
        Class<DeviceConfig> cls;
        Method method;
        if (context == null) {
            return null;
        }
        try {
            cls = DeviceConfig.class;
            String str = DeviceConfig.UNKNOW;
        } catch (ClassNotFoundException unused) {
            cls = null;
        }
        if (cls == null) {
            return null;
        }
        try {
            method = cls.getMethod("getSid", Context.class);
        } catch (NoSuchMethodException unused2) {
            method = null;
        }
        if (method == null) {
            return null;
        }
        try {
            Object objInvoke = method.invoke(null, context);
            if (objInvoke != null) {
                return objInvoke.toString();
            }
            return null;
        } catch (IllegalAccessException | InvocationTargetException unused3) {
            return null;
        }
    }

    public static GlobalInfoManager getInstance() {
        return a.f8244a;
    }

    public GlobalInfo getGlobalInfo() {
        try {
            String strA = a(this.f8243b);
            if (!TextUtils.isEmpty(strA)) {
                this.f8242a.a(UMCrash.KEY_CALLBACK_SESSION_ID, strA);
            }
        } catch (Throwable th) {
            Log.d("efs.info.manager", "refreshSessionId caused error: " + th.getMessage());
        }
        return this.f8242a;
    }

    public String getNetStatus() {
        return this.f8242a.b("net", NetworkUtil.NETWORK_CLASS_DISCONNECTED).toString();
    }

    public void initGlobalInfo() {
        Log.e("ballack", "initGlobalInfo called once.");
        GlobalInfo globalInfo = new GlobalInfo();
        this.f8242a = globalInfo;
        globalInfo.a("appid", ControllerCenter.getGlobalEnvStruct().getAppid());
        int iMyPid = ProcessUtil.myPid();
        this.f8242a.a(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID, Integer.valueOf(iMyPid));
        this.f8242a.a("ps", ProcessUtil.getProcessName(iMyPid));
        String strA = c.a(this.f8243b);
        this.f8242a.a("wid", strA);
        if (TextUtils.isEmpty(ControllerCenter.getGlobalEnvStruct().getUid())) {
            this.f8242a.a("uid", strA);
        } else {
            this.f8242a.a("uid", ControllerCenter.getGlobalEnvStruct().getUid());
        }
        GlobalInfo globalInfo2 = this.f8242a;
        com.efs.sdk.base.core.a.a.a();
        globalInfo2.a("stime", Long.valueOf(com.efs.sdk.base.core.a.a.b() - Process.getElapsedCpuTime()));
        this.f8242a.a("pkg", PackageUtil.getPackageName(this.f8243b));
        this.f8242a.a("ver", PackageUtil.getAppVersionName(this.f8243b));
        this.f8242a.a("vcode", PackageUtil.getAppVersionCode(this.f8243b));
        this.f8242a.a(HiAnalyticsConstant.BI_KEY_SDK_VER, BuildConfig.VERSION_NAME);
        this.f8242a.a("brand", Build.BRAND.toLowerCase());
        GlobalInfo globalInfo3 = this.f8242a;
        String str = Build.MODEL;
        globalInfo3.a(Constants.KEY_MODEL, str == null ? "unknown" : str.replace(" ", com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SERVER).replace(HXBridgeUtil.UNDERLINE_STR, com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SERVER).toLowerCase());
        this.f8242a.a("build_model", str);
        DisplayMetrics displayMetrics = this.f8243b.getResources().getDisplayMetrics();
        this.f8242a.a("dsp_w", Integer.valueOf(displayMetrics.widthPixels));
        this.f8242a.a("dsp_h", Integer.valueOf(displayMetrics.heightPixels));
        this.f8242a.a("fr", "android");
        this.f8242a.a("rom", Build.VERSION.RELEASE);
        this.f8242a.a("sdk", Integer.valueOf(Build.VERSION.SDK_INT));
        this.f8242a.a("lang", Locale.getDefault().getLanguage());
        this.f8242a.a("tzone", TimeZone.getDefault().getID());
        this.f8242a.a("net", NetworkUtil.getNetworkType(this.f8243b));
        try {
            String[] networkAccessMode = NetworkUtil.getNetworkAccessMode(this.f8243b);
            if ("Wi-Fi".equals(networkAccessMode[0])) {
                this.f8242a.a(UMCrash.KEY_HEADER_ACCESS, "wifi");
            } else if ("2G/3G".equals(networkAccessMode[0])) {
                this.f8242a.a(UMCrash.KEY_HEADER_ACCESS, "2G/3G");
            } else {
                this.f8242a.a(UMCrash.KEY_HEADER_ACCESS, "unknow");
            }
            if (!"".equals(networkAccessMode[1])) {
                this.f8242a.a(UMCrash.KEY_HEADER_ACCESS_SUBTYPE, networkAccessMode[1]);
            }
            this.f8242a.a(UMCrash.KEY_HEADER_NETWORK_TYPE, Integer.valueOf(NetworkUtil.getNetworkTypeUmeng(this.f8243b)));
        } catch (Throwable th) {
            th.printStackTrace();
        }
        try {
            this.f8242a.a("log_uid", EncodeUtil.base64DecodeToStr(ControllerCenter.getGlobalEnvStruct().getLogUid().getBytes()));
            this.f8242a.a("log_did", ControllerCenter.getGlobalEnvStruct().getLogDid());
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public void refreshNetStatus() {
        String networkType = NetworkUtil.getNetworkType(ControllerCenter.getGlobalEnvStruct().mAppContext);
        Log.w("efs.info.manager", "network change: ".concat(String.valueOf(networkType)));
        this.f8242a.a("net", networkType);
    }

    private GlobalInfoManager() {
        this.f8243b = ControllerCenter.getGlobalEnvStruct().mAppContext;
    }
}
