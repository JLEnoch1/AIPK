package com.baidu.liantian.core;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class i {
    public static void a(Context context) {
        try {
            com.baidu.liantian.a.a aVarA = com.baidu.liantian.a.a.a(context);
            c cVarA = c.a(context);
            com.baidu.liantian.b.a();
            for (ApkInfo apkInfo : aVarA.a()) {
                int i = apkInfo.duration;
                if (i != 0 && apkInfo.startTime + ((long) (i * 60 * 1000)) < System.currentTimeMillis()) {
                    cVarA.a(apkInfo.packageName);
                }
            }
        } catch (Throwable unused) {
            com.baidu.liantian.g.e.a();
        }
    }
}
