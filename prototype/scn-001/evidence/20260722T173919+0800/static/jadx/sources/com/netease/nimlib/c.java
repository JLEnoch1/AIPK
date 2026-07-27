package com.netease.nimlib;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.netease.nimlib.aop.annotation.CostTime;
import com.netease.nimlib.c;
import com.netease.nimlib.o.q;
import com.netease.nimlib.o.w;
import com.netease.nimlib.sdk.SDKOptions;
import com.netease.nimlib.sdk.ServerAddresses;
import com.netease.nimlib.sdk.auth.LoginInfo;
import com.netease.nimlib.sdk.sync.SyncConfig;
import com.netease.nimlib.sdk.util.NIMUtil;

/* JADX INFO: loaded from: classes4.dex */
public class c {
    private static volatile boolean j = true;
    private static c k = null;
    private static boolean l = false;
    private static boolean m = false;
    private static volatile boolean n = false;
    private static volatile boolean o = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f14860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SDKOptions f14861b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private i f14862c;
    private ServerAddresses d;
    private String e;
    private String f;
    private String g;
    private String h;
    private boolean i;

    private c() {
    }

    @CostTime
    public static void a(Context context, LoginInfo loginInfo, SDKOptions sDKOptions) {
        a(context, loginInfo, sDKOptions, false, NIMUtil.isMainProcess(context));
    }

    private static void b(Context context) {
        try {
            com.netease.nimlib.apm.a.a(new com.netease.nimlib.n.h());
        } catch (Throwable th) {
            th.printStackTrace();
            com.netease.nimlib.log.b.G("setEventModelFactory Exception = " + th);
        }
    }

    public static String c() {
        return u().e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void d(Context context) {
        com.netease.nimlib.abtest.c.a().a(context);
        com.netease.nimlib.biz.b.a(context);
    }

    public static String e() {
        return u().h;
    }

    @NonNull
    public static SDKOptions f() {
        return u().f14861b == null ? SDKOptions.DEFAULT : k.f14861b;
    }

    public static SDKOptions g() {
        if (k == null) {
            return null;
        }
        return f();
    }

    public static i h() {
        c cVar = k;
        return cVar == null ? i.c() : cVar.f14862c;
    }

    public static ServerAddresses i() {
        return u().d;
    }

    public static boolean j() {
        return u().i;
    }

    public static boolean k() {
        SDKOptions sDKOptions = k.f14861b;
        return sDKOptions != null && sDKOptions.disableAwake;
    }

    public static boolean l() {
        return j;
    }

    public static boolean m() {
        return l;
    }

    public static boolean n() {
        return m;
    }

    public static boolean o() {
        SyncConfig syncConfig = f().syncConfig;
        return syncConfig == null || syncConfig.isEnableSyncTeamMember();
    }

    public static boolean p() {
        SyncConfig syncConfig = f().syncConfig;
        return syncConfig == null || syncConfig.isEnableSyncSuperTeamMember();
    }

    public static boolean q() {
        SyncConfig syncConfig = f().syncConfig;
        return syncConfig == null || syncConfig.isEnableSyncTeamMemberUserInfo();
    }

    public static boolean r() {
        SyncConfig syncConfig = f().syncConfig;
        return syncConfig == null || syncConfig.isEnableSyncSuperTeamMemberUserInfo();
    }

    public static boolean s() {
        return k != null;
    }

    public static boolean t() {
        return s() && o;
    }

    private static c u() {
        c cVar = k;
        if (cVar != null) {
            return cVar;
        }
        throw new IllegalStateException("SDK not initialized, call NimClient.init() first!");
    }

    public static void a(Context context, LoginInfo loginInfo, SDKOptions sDKOptions, boolean z, boolean z2) {
        a(context, loginInfo, sDKOptions, z, z2, false);
    }

    private static void c(Context context) {
        Bundle bundle;
        Bundle bundle2;
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            if (!TextUtils.isEmpty(f().appKey) || (bundle2 = applicationInfo.metaData) == null) {
                k.g = f().appKey;
            } else {
                k.g = bundle2.getString("com.netease.nim.appKey");
            }
            if (!TextUtils.isEmpty(f().flutterSdkVersion) || (bundle = applicationInfo.metaData) == null) {
                k.h = f().flutterSdkVersion;
            } else {
                k.h = bundle.getString("com.netease.nim.flutterSdkVersion");
            }
            k.e = applicationInfo.packageName;
        } catch (Throwable th) {
            th.printStackTrace();
        }
        try {
            if (TextUtils.isEmpty(k.f)) {
                k.f = a(context);
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @CostTime
    public static void a(Context context, LoginInfo loginInfo, SDKOptions sDKOptions, boolean z, boolean z2, boolean z3) {
        ServerAddresses serverAddressesA;
        if (z2) {
            if (n) {
                com.netease.nimlib.log.c.b.a.c("SDKCache", "UI config again, ignore config()");
                return;
            }
            c cVar = new c();
            k = cVar;
            cVar.f14861b = sDKOptions;
            e.a(loginInfo);
        } else {
            if (o) {
                com.netease.nimlib.log.c.b.a.c("SDKCache", "PUSH config again, ignore config()");
                return;
            }
            c cVar2 = new c();
            k = cVar2;
            cVar2.f14861b = sDKOptions;
            d.a(loginInfo);
        }
        l = z3;
        m = z3 && !sDKOptions.disableV2Login;
        j = z;
        k.f14860a = context.getApplicationContext();
        if (k.f14860a == null) {
            NullPointerException nullPointerException = new NullPointerException("config context is null");
            nullPointerException.printStackTrace();
            com.netease.nimlib.log.c.b.a.d("SDKCache", "config context is null", nullPointerException);
        }
        k.f14862c = i.c();
        k.i = loginInfo == null && f().reducedIM;
        c cVar3 = k;
        if (cVar3.i) {
            cVar3.f14861b.improveSDKProcessPriority = false;
        }
        if (sDKOptions != null) {
            ServerAddresses serverAddresses = sDKOptions.serverConfig;
            if (serverAddresses != null) {
                a(serverAddresses);
            } else if (sDKOptions.useAssetServerAddressConfig && (serverAddressesA = com.netease.nimlib.d.a.a()) != null) {
                a(serverAddressesA);
                if (!TextUtils.isEmpty(com.netease.nimlib.d.a.b())) {
                    k.f14861b.appKey = com.netease.nimlib.d.a.b();
                }
            }
        }
        c(context);
        a(loginInfo);
    }

    public static String d() {
        return u().g;
    }

    public static Context b() {
        c cVar = k;
        if (cVar == null) {
            NullPointerException nullPointerException = new NullPointerException("getContext instance is null");
            nullPointerException.printStackTrace();
            Log.e("SDKCache", "getContext instance is null", nullPointerException);
            return null;
        }
        Context context = cVar.f14860a;
        if (context != null) {
            return context;
        }
        NullPointerException nullPointerException2 = new NullPointerException("getContext instance.context is null");
        nullPointerException2.printStackTrace();
        Log.e("SDKCache", "getContext instance.context is null", nullPointerException2);
        return null;
    }

    @CostTime
    public static void a() {
        if (n) {
            return;
        }
        synchronized (c.class) {
            if (n) {
                return;
            }
            n = true;
            if (k != null) {
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    j.a(2);
                    if (m) {
                        if (!o) {
                            c cVar = k;
                            a(cVar.f14860a, cVar.f14861b);
                        }
                    } else {
                        c cVar2 = k;
                        a(cVar2.f14860a, cVar2.f14861b);
                    }
                    e.a(k.f14860a);
                    return;
                }
                throw new IllegalStateException("SDK should be inited on main looper!");
            }
            throw new IllegalStateException("SDK should be config on Application#onCreate()!");
        }
    }

    @CostTime
    public static void a(String str) {
        if (o) {
            return;
        }
        synchronized (c.class) {
            if (o) {
                return;
            }
            o = true;
            if (k != null) {
                j.a(m ? 2 : 1);
                if (m) {
                    if (!n) {
                        c cVar = k;
                        a(cVar.f14860a, cVar.f14861b);
                    }
                } else {
                    c cVar2 = k;
                    a(cVar2.f14860a, cVar2.f14861b);
                }
                d.a(k.f14860a, str);
                return;
            }
            throw new IllegalStateException("SDK should be config on Application#onCreate()!");
        }
    }

    @CostTime
    private static void a(final Context context, SDKOptions sDKOptions) {
        q.a(context);
        com.netease.nimlib.o.b.c.a(context, sDKOptions == null ? null : sDKOptions.sdkStorageRootPath);
        f.a(sDKOptions != null && sDKOptions.useXLog);
        a.a(context, k.g);
        b(context);
        com.netease.nimlib.c.b.a.c().b().post(new Runnable() { // from class: gv4
            @Override // java.lang.Runnable
            public final void run() {
                c.d(context);
            }
        });
    }

    static void a(LoginInfo loginInfo) {
        if (loginInfo == null || TextUtils.isEmpty(loginInfo.getAppKey())) {
            return;
        }
        u().g = loginInfo.getAppKey();
    }

    @Nullable
    public static String a(Context context) {
        PackageManager packageManager = context.getPackageManager();
        try {
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128);
            try {
                return packageManager.getApplicationLabel(applicationInfo).toString();
            } catch (Throwable unused) {
                com.netease.nimlib.log.c.b.a.d("SDKCache", "failed to read app name from application label, to try other ways");
                int i = applicationInfo.labelRes;
                if (i > 0) {
                    try {
                        return context.getString(i);
                    } catch (Throwable unused2) {
                        return String.valueOf(applicationInfo.nonLocalizedLabel);
                    }
                }
                return String.valueOf(applicationInfo.nonLocalizedLabel);
            }
        } catch (Throwable unused3) {
            com.netease.nimlib.log.c.b.a.d("SDKCache", "read app name error, failed to get application info" + packageManager);
            return null;
        }
    }

    private static void a(ServerAddresses serverAddresses) {
        u().d = serverAddresses;
        com.netease.nimlib.net.a.b.d.a.f15736a = serverAddresses.nosSupportHttps;
        Log.i("SDKCache", "config server address " + w.a(serverAddresses));
    }
}
