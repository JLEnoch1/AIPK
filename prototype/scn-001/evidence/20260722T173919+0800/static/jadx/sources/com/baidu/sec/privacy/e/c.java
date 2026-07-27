package com.baidu.sec.privacy.e;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;

/* JADX INFO: loaded from: classes2.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile c f6133a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Context f6134b;

    public c(Context context) {
        f6134b = context;
    }

    public static c a(Context context) {
        if (f6133a == null) {
            synchronized (c.class) {
                f6133a = new c(context);
            }
        }
        return f6133a;
    }

    public PackageInfo a(String str, int i) throws PackageManager.NameNotFoundException {
        try {
            if (com.baidu.sec.privacy.d.a.b(19)) {
                return f6134b.getPackageManager().getPackageInfo(str, i);
            }
            return null;
        } catch (Throwable th) {
            com.baidu.sec.privacy.f.c.a(th);
            return null;
        }
    }
}
