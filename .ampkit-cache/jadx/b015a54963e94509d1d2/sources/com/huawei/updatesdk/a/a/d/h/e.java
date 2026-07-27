package com.huawei.updatesdk.a.a.d.h;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes4.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f12777a = "";

    public static boolean a() {
        if ("KidWatch".equals(f12777a)) {
            return true;
        }
        String strA = c.a("ro.vendor.market.type", "");
        f12777a = strA;
        com.huawei.updatesdk.a.a.a.b("WearDeviceUtil", "Children watch property value is " + strA);
        if (TextUtils.isEmpty(strA)) {
            return false;
        }
        return "KidWatch".equals(strA);
    }
}
