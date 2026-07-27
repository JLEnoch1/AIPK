package com.beizi.fusion;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.RequiresPermission;
import com.beizi.fusion.tool.ae;
import com.beizi.fusion.tool.x;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class BeiZis {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static BeiZiCustomController f7184a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f7185b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f7186c = "1.0.25";
    private static boolean d = true;
    private static boolean e = false;
    private static boolean f = false;

    @RequiresPermission("android.permission.INTERNET")
    public static void asyncInit(Context context, String str) {
        d = false;
        com.beizi.fusion.c.b.a().a(context, str, null, null);
    }

    @RequiresPermission("android.permission.INTERNET")
    public static void asyncInitWithDomain(Context context, String str, String str2) {
        d = false;
        if (TextUtils.isEmpty(str2)) {
            com.beizi.fusion.c.b.a().a(context, str, null, null);
        } else {
            com.beizi.fusion.c.b.a().a(str2).a(context, str, null, null);
        }
    }

    public static void closeShakeAd() {
        f = true;
    }

    public static String getBidToken(String str) {
        return com.beizi.fusion.c.b.a().b(str);
    }

    public static BeiZiCustomController getCustomController() {
        return f7184a;
    }

    public static String getOaidVersion() {
        return f7186c;
    }

    public static String getSdkVersion() {
        return "5.2.1.20";
    }

    public static boolean getTransferProtocol() {
        return e;
    }

    @RequiresPermission("android.permission.INTERNET")
    public static void init(Context context, String str) {
        com.beizi.fusion.c.b.a().a(context, str, null, null);
    }

    @RequiresPermission("android.permission.INTERNET")
    public static void initWithDomain(Context context, String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            com.beizi.fusion.c.b.a().a(context, str, null, null);
        } else {
            com.beizi.fusion.c.b.a().a(str2).a(context, str, null, null);
        }
    }

    public static boolean isCloseShakeAd() {
        return f;
    }

    public static boolean isIsSyncInit() {
        return d;
    }

    public static boolean isLimitPersonalAds() {
        return f7185b;
    }

    public static void setAnyCustomExt(Map<String, Object> map) {
        com.beizi.fusion.c.b.a().a(map);
    }

    public static void setLimitPersonalAds(boolean z) {
        f7185b = z;
    }

    public static void setOaidVersion(String str) {
        f7186c = str;
    }

    public static void setSupportPersonalized(boolean z) {
        ae.a(z);
    }

    public static void setTransferProtocol(boolean z) {
        e = z;
    }

    public static void setUserAgent(String str) {
        x.a().a(str);
    }

    @RequiresPermission("android.permission.INTERNET")
    public static void init(Context context, String str, BeiZiCustomController beiZiCustomController) {
        f7184a = beiZiCustomController;
        com.beizi.fusion.c.b.a().a(context, str, null, null);
    }

    @RequiresPermission("android.permission.INTERNET")
    public static void asyncInit(Context context, String str, BeiZiInitCallBack beiZiInitCallBack) {
        d = false;
        com.beizi.fusion.c.b.a().a(beiZiInitCallBack);
        com.beizi.fusion.c.b.a().a(context, str, null, null);
    }

    @RequiresPermission("android.permission.INTERNET")
    public static void init(Context context, String str, BeiZiCustomController beiZiCustomController, String str2) {
        f7184a = beiZiCustomController;
        com.beizi.fusion.c.b.a().a(context, str, str2, null);
    }

    @RequiresPermission("android.permission.INTERNET")
    public static void asyncInitWithDomain(Context context, String str, String str2, BeiZiInitCallBack beiZiInitCallBack) {
        d = false;
        com.beizi.fusion.c.b.a().a(beiZiInitCallBack);
        if (!TextUtils.isEmpty(str2)) {
            com.beizi.fusion.c.b.a().a(str2).a(context, str, null, null);
        } else {
            com.beizi.fusion.c.b.a().a(context, str, null, null);
        }
    }

    @RequiresPermission("android.permission.INTERNET")
    public static void asyncInit(Context context, String str, BeiZiCustomController beiZiCustomController) {
        f7184a = beiZiCustomController;
        d = false;
        com.beizi.fusion.c.b.a().a(context, str, null, null);
    }

    @RequiresPermission("android.permission.INTERNET")
    public static void init(Context context, String str, BeiZiCustomController beiZiCustomController, String str2, String str3) {
        f7184a = beiZiCustomController;
        com.beizi.fusion.c.b.a().a(context, str, str2, str3);
    }

    @RequiresPermission("android.permission.INTERNET")
    public static void asyncInit(Context context, String str, BeiZiCustomController beiZiCustomController, BeiZiInitCallBack beiZiInitCallBack) {
        f7184a = beiZiCustomController;
        d = false;
        com.beizi.fusion.c.b.a().a(beiZiInitCallBack);
        com.beizi.fusion.c.b.a().a(context, str, null, null);
    }

    @RequiresPermission("android.permission.INTERNET")
    public static void asyncInit(Context context, String str, BeiZiCustomController beiZiCustomController, String str2) {
        f7184a = beiZiCustomController;
        d = false;
        com.beizi.fusion.c.b.a().a(context, str, str2, null);
    }

    @RequiresPermission("android.permission.INTERNET")
    public static void asyncInit(Context context, String str, BeiZiCustomController beiZiCustomController, String str2, BeiZiInitCallBack beiZiInitCallBack) {
        f7184a = beiZiCustomController;
        d = false;
        com.beizi.fusion.c.b.a().a(beiZiInitCallBack);
        com.beizi.fusion.c.b.a().a(context, str, str2, null);
    }

    @RequiresPermission("android.permission.INTERNET")
    public static void asyncInit(Context context, String str, BeiZiCustomController beiZiCustomController, String str2, String str3) {
        f7184a = beiZiCustomController;
        d = false;
        com.beizi.fusion.c.b.a().a(context, str, str2, str3);
    }

    @RequiresPermission("android.permission.INTERNET")
    public static void asyncInit(Context context, String str, BeiZiCustomController beiZiCustomController, String str2, String str3, BeiZiInitCallBack beiZiInitCallBack) {
        f7184a = beiZiCustomController;
        d = false;
        com.beizi.fusion.c.b.a().a(beiZiInitCallBack);
        com.beizi.fusion.c.b.a().a(context, str, str2, str3);
    }
}
