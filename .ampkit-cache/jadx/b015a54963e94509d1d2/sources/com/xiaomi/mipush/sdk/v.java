package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.util.Log;

/* JADX INFO: loaded from: classes5.dex */
final class v implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Context f19256a;

    v(Context context) {
        this.f19256a = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            PackageInfo packageInfo = this.f19256a.getPackageManager().getPackageInfo(this.f19256a.getPackageName(), 4612);
            u.c(this.f19256a);
            u.d(this.f19256a, packageInfo);
            u.c(this.f19256a, packageInfo);
        } catch (Throwable th) {
            Log.e("ManifestChecker", "", th);
        }
    }
}
