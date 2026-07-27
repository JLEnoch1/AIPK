package com.baidu.sec.privacy.e;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.baidu.sec.privacy.f.e;

/* JADX INFO: loaded from: classes2.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile b f6131a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Context f6132b;

    public b(Context context) {
        f6132b = context;
    }

    public static b a(Context context) {
        if (f6131a == null) {
            synchronized (b.class) {
                f6131a = new b(context);
            }
        }
        return f6131a;
    }

    @SuppressLint({"MissingPermission"})
    public NetworkInfo a() {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) f6132b.getSystemService("connectivity");
            if (e.a(f6132b, new String[]{"android.permission.ACCESS_NETWORK_STATE"})) {
                return connectivityManager.getActiveNetworkInfo();
            }
            return null;
        } catch (Throwable th) {
            com.baidu.sec.privacy.f.c.a(th);
            return null;
        }
    }
}
