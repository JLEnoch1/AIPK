package com.alibaba.sdk.android.ams.common.a;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.preference.PreferenceManager;
import com.alibaba.sdk.android.ams.common.logger.AmsLogger;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static volatile Context f3298a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static volatile Application f3299b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static volatile boolean f3300c = false;
    static volatile String d;
    static volatile String e;
    static volatile String f;

    public static Context a() {
        return f3298a;
    }

    public static String a(String str) {
        Bundle bundle;
        try {
            ApplicationInfo applicationInfo = f3298a.getPackageManager().getApplicationInfo(f3298a.getPackageName(), 128);
            if (applicationInfo == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey(str)) {
                return null;
            }
            return String.valueOf(applicationInfo.metaData.get(str));
        } catch (PackageManager.NameNotFoundException unused) {
            AmsLogger.getImportantLogger().e("Meta data name " + str + " not found!");
            return null;
        }
    }

    public static boolean b() {
        return f3300c;
    }

    public static String c() {
        return d == null ? "mpush-api.aliyun.com" : d;
    }

    public static String d() {
        return e == null ? "msgacs.cn-zhangjiakou.aliyuncs.com" : e;
    }

    public static String e() {
        return f == null ? "jmacs.cn-zhangjiakou.aliyuncs.com" : f;
    }

    public static boolean f() {
        return c().equals("mpush-api.aliyun.com");
    }

    public static String g() {
        return "https://" + c() + "/config";
    }

    public static SharedPreferences h() {
        return PreferenceManager.getDefaultSharedPreferences(f3298a);
    }

    public static String i() {
        return f3298a.getPackageName();
    }
}
