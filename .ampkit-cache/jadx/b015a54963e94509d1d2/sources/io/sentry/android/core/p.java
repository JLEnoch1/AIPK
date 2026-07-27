package io.sentry.android.core;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.provider.Settings;
import android.util.DisplayMetrics;
import com.umeng.analytics.pro.bt;
import defpackage.g8;
import defpackage.iq;
import defpackage.mf1;
import defpackage.xt1;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.core.p;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final g8<String> f22500a = new g8<>(new g8.a() { // from class: g40
        @Override // g8.a
        public final Object a(Context context) {
            return p.v(context);
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final xt1<Boolean> f22501b = new xt1<>(new xt1.a() { // from class: h40
        @Override // xt1.a
        public final Object a() {
            return p.w();
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SuppressLint({"NewApi"})
    private static final g8<PackageInfo> f22502c = new g8<>(new g8.a() { // from class: i40
        @Override // g8.a
        public final Object a(Context context) {
            return p.x(context);
        }
    });
    private static final g8<PackageInfo> d = new g8<>(new g8.a() { // from class: j40
        @Override // g8.a
        public final Object a(Context context) {
            return p.y(context);
        }
    });
    private static final g8<String> e = new g8<>(new g8.a() { // from class: k40
        @Override // g8.a
        public final Object a(Context context) {
            return p.z(context);
        }
    });

    @SuppressLint({"NewApi"})
    private static final g8<ApplicationInfo> f = new g8<>(new g8.a() { // from class: l40
        @Override // g8.a
        public final Object a(Context context) {
            return p.A(context);
        }
    });
    private static final g8<ApplicationInfo> g = new g8<>(new g8.a() { // from class: m40
        @Override // g8.a
        public final Object a(Context context) {
            return p.B(context);
        }
    });

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f22503a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f22504b;

        public a(boolean z, String str) {
            this.f22503a = z;
            this.f22504b = str;
        }

        public Map<String, String> a() {
            HashMap map = new HashMap();
            map.put("isSideLoaded", String.valueOf(this.f22503a));
            String str = this.f22504b;
            if (str != null) {
                map.put("installerStore", str);
            }
            return map;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ApplicationInfo A(Context context) {
        try {
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), PackageManager.ApplicationInfoFlags.of(128L));
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ApplicationInfo B(Context context) {
        try {
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
        } catch (Throwable unused) {
            return null;
        }
    }

    static a C(Context context, mf1 mf1Var, iq iqVar) {
        String str;
        try {
            PackageInfo packageInfoR = r(context, iqVar);
            PackageManager packageManager = context.getPackageManager();
            if (packageInfoR != null && packageManager != null) {
                str = packageInfoR.packageName;
                try {
                    String installerPackageName = packageManager.getInstallerPackageName(str);
                    return new a(installerPackageName == null, installerPackageName);
                } catch (IllegalArgumentException unused) {
                    mf1Var.c(SentryLevel.DEBUG, "%s package isn't installed.", str);
                    return null;
                }
            }
        } catch (IllegalArgumentException unused2) {
            str = null;
        }
        return null;
    }

    static void D(PackageInfo packageInfo, iq iqVar, io.sentry.protocol.a aVar) {
        aVar.m(packageInfo.packageName);
        aVar.p(packageInfo.versionName);
        aVar.l(s(packageInfo, iqVar));
        HashMap map = new HashMap();
        String[] strArr = packageInfo.requestedPermissions;
        int[] iArr = packageInfo.requestedPermissionsFlags;
        if (strArr != null && strArr.length > 0 && iArr != null && iArr.length > 0) {
            for (int i = 0; i < strArr.length; i++) {
                String str = strArr[i];
                map.put(str.substring(str.lastIndexOf(46) + 1), (iArr[i] & 2) == 2 ? "granted" : "not_granted");
            }
        }
        aVar.r(map);
    }

    public static Context h(Context context) {
        Context applicationContext = context.getApplicationContext();
        return applicationContext != null ? applicationContext : context;
    }

    @SuppressLint({"NewApi"})
    static ApplicationInfo i(Context context, iq iqVar) {
        return iqVar.d() >= 33 ? f.a(context) : g.a(context);
    }

    static String j(Context context) {
        return e.a(context);
    }

    @SuppressLint({"NewApi"})
    static String[] k(iq iqVar) {
        return iqVar.d() >= 21 ? Build.SUPPORTED_ABIS : new String[]{Build.CPU_ABI, Build.CPU_ABI2};
    }

    static String l(Context context) {
        return f22500a.a(context);
    }

    static DisplayMetrics m(Context context, mf1 mf1Var) {
        try {
            return context.getResources().getDisplayMetrics();
        } catch (Throwable th) {
            mf1Var.b(SentryLevel.ERROR, "Error getting DisplayMetrics.", th);
            return null;
        }
    }

    static String n(mf1 mf1Var) {
        try {
            return Build.MODEL.split(" ", -1)[0];
        } catch (Throwable th) {
            mf1Var.b(SentryLevel.ERROR, "Error getting device family.", th);
            return null;
        }
    }

    static String o(mf1 mf1Var) {
        String property = System.getProperty("os.version");
        File file = new File("/proc/version");
        if (!file.canRead()) {
            return property;
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
            try {
                String line = bufferedReader.readLine();
                bufferedReader.close();
                return line;
            } finally {
            }
        } catch (IOException e2) {
            mf1Var.b(SentryLevel.ERROR, "Exception while attempting to read kernel information", e2);
            return property;
        }
    }

    static ActivityManager.MemoryInfo p(Context context, mf1 mf1Var) {
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            if (activityManager != null) {
                activityManager.getMemoryInfo(memoryInfo);
                return memoryInfo;
            }
            mf1Var.c(SentryLevel.INFO, "Error getting MemoryInfo.", new Object[0]);
            return null;
        } catch (Throwable th) {
            mf1Var.b(SentryLevel.ERROR, "Error getting MemoryInfo.", th);
            return null;
        }
    }

    @SuppressLint({"NewApi"})
    static PackageInfo q(Context context, int i, mf1 mf1Var, iq iqVar) {
        try {
            return iqVar.d() >= 33 ? context.getPackageManager().getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(i)) : context.getPackageManager().getPackageInfo(context.getPackageName(), i);
        } catch (Throwable th) {
            mf1Var.b(SentryLevel.ERROR, "Error getting package info.", th);
            return null;
        }
    }

    static PackageInfo r(Context context, iq iqVar) {
        return iqVar.d() >= 33 ? f22502c.a(context) : d.a(context);
    }

    static Intent registerReceiver(Context context, SentryOptions sentryOptions, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        return registerReceiver(context, new iq(sentryOptions.getLogger()), broadcastReceiver, intentFilter);
    }

    @SuppressLint({"NewApi"})
    static String s(PackageInfo packageInfo, iq iqVar) {
        return iqVar.d() >= 28 ? Long.toString(packageInfo.getLongVersionCode()) : t(packageInfo);
    }

    private static String t(PackageInfo packageInfo) {
        return Integer.toString(packageInfo.versionCode);
    }

    @ApiStatus.Internal
    public static boolean u() {
        return f22501b.a().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String v(Context context) {
        return Settings.Global.getString(context.getContentResolver(), bt.J);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean w() {
        try {
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            return Boolean.valueOf(runningAppProcessInfo.importance == 100);
        } catch (Throwable unused) {
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ PackageInfo x(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(0L));
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ PackageInfo y(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String z(Context context) {
        try {
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            int i = applicationInfo.labelRes;
            if (i != 0) {
                return context.getString(i);
            }
            CharSequence charSequence = applicationInfo.nonLocalizedLabel;
            return charSequence != null ? charSequence.toString() : context.getPackageManager().getApplicationLabel(applicationInfo).toString();
        } catch (Throwable unused) {
            return null;
        }
    }

    @SuppressLint({"NewApi", "UnspecifiedRegisterReceiverFlag"})
    static Intent registerReceiver(Context context, iq iqVar, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        return iqVar.d() >= 33 ? context.registerReceiver(broadcastReceiver, intentFilter, 4) : context.registerReceiver(broadcastReceiver, intentFilter);
    }
}
