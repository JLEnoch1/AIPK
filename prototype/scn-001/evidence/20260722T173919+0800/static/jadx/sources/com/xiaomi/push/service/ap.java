package com.xiaomi.push.service;

import android.app.Notification;
import android.content.ContentResolver;
import android.content.Context;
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
        To view partially-correct add '--show-bad-code' argument
    */
    static void a(android.content.Context r4, android.content.Intent r5) {
        /*
            r0 = -1
        L1:
            if (r0 >= 0) goto L6
            java.lang.String r1 = com.xiaomi.push.service.ap.f19749a
            goto La
        L6:
            java.lang.String[] r1 = com.xiaomi.push.service.ap.f1040a
            r1 = r1[r0]
        La:
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            if (r2 != 0) goto L35
            r5.setPackage(r1)
            android.content.pm.PackageManager r2 = r4.getPackageManager()     // Catch: java.lang.Exception -> L20
            r3 = 65536(0x10000, float:9.1835E-41)
            android.content.pm.ResolveInfo r2 = r2.resolveActivity(r5, r3)     // Catch: java.lang.Exception -> L20
            if (r2 == 0) goto L35
            goto L3d
        L20:
            r1 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "not found xm browser:"
            r2.append(r3)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            com.xiaomi.channel.commonutils.logger.b.m148a(r1)
        L35:
            int r0 = r0 + 1
            java.lang.String[] r1 = com.xiaomi.push.service.ap.f1040a
            int r1 = r1.length
            if (r0 < r1) goto L1
            r1 = 0
        L3d:
            r5.setPackage(r1)
            com.xiaomi.push.service.ap.f19749a = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.ap.a(android.content.Context, android.content.Intent):void");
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
