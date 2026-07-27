package com.xiaomi.push.service;

import android.app.Notification;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.text.TextUtils;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;

/* JADX INFO: loaded from: classes5.dex */
public class ap {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final String[] f1040a = {"com.mi.globalbrowser", "com.android.browser"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f19749a = null;

    public static int a(ContentResolver contentResolver) {
        try {
            return Settings.Global.getInt(contentResolver, "user_aggregate", 0);
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m148a("get user aggregate failed, " + e);
            return 0;
        }
    }

    static int a(Context context, String str) {
        return com.xiaomi.push.g.b(context, str);
    }

    public static String a(Notification notification) {
        Object objA;
        try {
            Bundle bundle = notification.extras;
            string = bundle != null ? bundle.getString(HiAnalyticsConstant.BI_KEY_TARGET_PACKAGE) : null;
            return (!TextUtils.isEmpty(string) || (objA = com.xiaomi.push.bh.a(notification, "extraNotification")) == null) ? string : (String) com.xiaomi.push.bh.a(objA, "getTargetPkg", new Object[0]);
        } catch (Exception unused) {
            return string;
        }
    }

    static void a(Notification notification, String str) {
        try {
            Bundle bundle = notification.extras;
            if (bundle != null) {
                bundle.putString(HiAnalyticsConstant.BI_KEY_TARGET_PACKAGE, str);
            }
            Object objA = com.xiaomi.push.bh.a(notification, "extraNotification");
            if (objA != null) {
                com.xiaomi.push.bh.a(objA, "setTargetPkg", str);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static void a(Context context, Intent intent) {
        String str;
        int i = -1;
        while (true) {
            str = i < 0 ? f19749a : f1040a[i];
            if (!TextUtils.isEmpty(str)) {
                intent.setPackage(str);
                try {
                } catch (Exception e) {
                    com.xiaomi.channel.commonutils.logger.b.m148a("not found xm browser:" + e);
                }
                if (context.getPackageManager().resolveActivity(intent, 65536) != null) {
                    break;
                }
                i++;
                if (i >= f1040a.length) {
                    str = null;
                    break;
                }
            }
        }
        intent.setPackage(str);
        f19749a = str;
    }

    public static boolean a(Notification.Builder builder, boolean z) {
        if (Build.VERSION.SDK_INT >= 26) {
            builder.setGroupAlertBehavior(z ? 2 : 1);
            return true;
        }
        com.xiaomi.channel.commonutils.logger.b.b("not support setGroupAlertBehavior");
        return false;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m736a(ContentResolver contentResolver) {
        int iA = a(contentResolver);
        return iA == 1 || iA == 2;
    }
}
