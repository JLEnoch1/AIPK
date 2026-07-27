package defpackage;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;

/* JADX INFO: loaded from: classes5.dex */
public class qe5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f25534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f25535b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f25536c;
    public final long d;
    public final long e;
    public final int f;

    public qe5(Object obj, Object obj2) {
        String strValueOf;
        PackageManager packageManager = (PackageManager) obj;
        PackageInfo packageInfo = (PackageInfo) obj2;
        this.f25534a = packageInfo.packageName;
        this.f25536c = packageInfo.versionName;
        this.d = packageInfo.firstInstallTime;
        this.e = packageInfo.lastUpdateTime;
        this.f = a(packageInfo);
        try {
            strValueOf = String.valueOf(packageManager.getApplicationLabel(packageInfo.applicationInfo));
        } catch (Throwable unused) {
            strValueOf = "";
        }
        this.f25535b = strValueOf;
    }

    public final int a(PackageInfo packageInfo) {
        ApplicationInfo applicationInfo = packageInfo.applicationInfo;
        if (applicationInfo == null) {
            return -1;
        }
        int i = applicationInfo.flags;
        return ((i & 1) == 0 && (i & 128) == 0) ? 1 : 0;
    }
}
