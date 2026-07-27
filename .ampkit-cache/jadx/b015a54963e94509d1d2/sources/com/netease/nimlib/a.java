package com.netease.nimlib;

import android.content.Context;
import android.text.TextUtils;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f14195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f14196b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f14197c;
    private static String d;

    public static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return f14195a;
        }
        return d + HXBridgeUtil.SPLIT_MARK + str;
    }

    public static void a(Context context, String str) {
        if (context == null || str == null) {
            return;
        }
        String str2 = f14197c;
        if (str2 == null || !str2.equals(str)) {
            try {
                String str3 = context.getApplicationInfo().dataDir;
                d = str3;
                if (TextUtils.isEmpty(str3)) {
                    d = "/data/data/" + context.getPackageName();
                }
                if (context.getCacheDir() == null) {
                    f14196b = "/data/data/" + context.getPackageName() + "/cache";
                    File file = new File(f14196b);
                    if (!file.exists()) {
                        file.mkdir();
                    }
                } else {
                    f14196b = context.getCacheDir().getAbsolutePath();
                }
            } catch (Exception e) {
                com.netease.nimlib.n.e.a(com.netease.nimlib.n.b.i.kCreateDirectory, f14196b, "AppDirs#init failed,exception = " + e);
                e.printStackTrace();
            }
            f14195a = d + HXBridgeUtil.SPLIT_MARK + str;
            f14196b += HXBridgeUtil.SPLIT_MARK + str;
            f14197c = str;
            com.netease.nimlib.log.c.b.a.c("AppDir", "DATA " + f14195a);
            com.netease.nimlib.log.c.b.a.c("AppDir", "CACHE " + f14196b);
        }
    }
}
