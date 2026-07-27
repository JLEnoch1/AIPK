package com.efs.sdk.memleaksdk.monitor.internal;

import android.app.Application;
import android.content.SharedPreferences;
import com.efs.sdk.memleaksdk.monitor.UMonitor;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.umeng.commonsdk.utils.UMUtils;

/* JADX INFO: loaded from: classes3.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static SharedPreferences f8803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f8804b;

    public static void a(Application application) {
        f8803a = application.getSharedPreferences("u_monitor", 0);
        f8804b = UMUtils.getAppVersionName(UMonitor.getContext()) + HXBridgeUtil.UNDERLINE_STR;
    }

    public static void b() {
        SharedPreferences sharedPreferences = f8803a;
        if (sharedPreferences == null) {
            return;
        }
        sharedPreferences.edit().putInt(f8804b + "times", sharedPreferences.getInt(f8804b + "times", 0) + 1).apply();
    }

    public static long c() {
        SharedPreferences sharedPreferences = f8803a;
        if (sharedPreferences == null) {
            return 0L;
        }
        long j = sharedPreferences.getLong(f8804b + "first_analysis_time", 0L);
        if (j != 0) {
            return j;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        a(jCurrentTimeMillis);
        return jCurrentTimeMillis;
    }

    public static int a() {
        SharedPreferences sharedPreferences = f8803a;
        if (sharedPreferences == null) {
            return 0;
        }
        return sharedPreferences.getInt(f8804b + "times", 0);
    }

    public static void a(long j) {
        SharedPreferences sharedPreferences = f8803a;
        if (sharedPreferences == null) {
            return;
        }
        if (sharedPreferences.contains(f8804b + "first_analysis_time")) {
            return;
        }
        sharedPreferences.edit().putLong(f8804b + "first_analysis_time", j).apply();
    }
}
