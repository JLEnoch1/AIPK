package com.baidu.liantian.g;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class y {
    public static String a(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 16384).versionName;
        } catch (Throwable unused) {
            e.a();
            return null;
        }
    }
}
