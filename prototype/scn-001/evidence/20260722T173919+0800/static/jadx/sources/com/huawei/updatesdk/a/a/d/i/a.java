package com.huawei.updatesdk.a.a.d.i;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static ConnectivityManager f12778a;

    public static int a(NetworkInfo networkInfo) {
        if (networkInfo == null || !networkInfo.isConnected()) {
            return 0;
        }
        int type = networkInfo.getType();
        if (1 == type || 13 == type) {
            return 1;
        }
        if (type != 0) {
            return 0;
        }
        switch (networkInfo.getSubtype()) {
        }
        return 0;
    }

    public static NetworkInfo a(Context context) {
        ConnectivityManager connectivityManagerB = b(context);
        if (connectivityManagerB != null) {
            return connectivityManagerB.getActiveNetworkInfo();
        }
        return null;
    }

    private static ConnectivityManager b(Context context) {
        if (f12778a == null) {
            f12778a = (ConnectivityManager) context.getApplicationContext().getSystemService("connectivity");
        }
        return f12778a;
    }

    public static int c(Context context) {
        return a(a(context));
    }

    public static boolean d(Context context) {
        ConnectivityManager connectivityManagerB;
        NetworkInfo activeNetworkInfo;
        return (context == null || (connectivityManagerB = b(context)) == null || (activeNetworkInfo = connectivityManagerB.getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnected()) ? false : true;
    }
}
