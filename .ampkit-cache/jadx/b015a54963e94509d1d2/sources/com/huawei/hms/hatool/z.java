package com.huawei.hms.hatool;

import android.util.Log;

/* JADX INFO: loaded from: classes4.dex */
public class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f12415a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12416b = 4;

    public static String a() {
        return "HiAnalyticsSDK_2.2.0.310" + i1.a();
    }

    public void a(int i) {
        Log.i("HiAnalyticsSDK", System.lineSeparator() + "======================================= " + System.lineSeparator() + a() + "" + System.lineSeparator() + "=======================================");
        this.f12416b = i;
        this.f12415a = true;
    }

    public void a(int i, String str, String str2) {
        if (i == 3) {
            Log.d(str, str2);
            return;
        }
        if (i == 5) {
            Log.w(str, str2);
        } else if (i != 6) {
            Log.i(str, str2);
        } else {
            Log.e(str, str2);
        }
    }

    public void b(int i, String str, String str2) {
        a(i, "HiAnalyticsSDK", str + "=> " + str2);
    }

    public boolean b(int i) {
        return this.f12415a && i >= this.f12416b;
    }
}
