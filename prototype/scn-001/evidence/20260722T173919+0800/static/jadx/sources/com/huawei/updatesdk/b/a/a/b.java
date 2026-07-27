package com.huawei.updatesdk.b.a.a;

import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.huawei.updatesdk.a.a.d.d;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static b f12794b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, a> f12795a = new HashMap();

    private b() {
    }

    public static synchronized b a() {
        if (f12794b == null) {
            f12794b = new b();
        }
        return f12794b;
    }

    public String a(PackageInfo packageInfo) throws Throwable {
        if (packageInfo == null || packageInfo.packageName == null || TextUtils.isEmpty(packageInfo.applicationInfo.sourceDir)) {
            return null;
        }
        a aVar = this.f12795a.get(packageInfo.packageName);
        if (aVar != null && aVar.b() == packageInfo.lastUpdateTime && aVar.c() == packageInfo.versionCode) {
            return aVar.a();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(packageInfo.lastUpdateTime);
        sb.append(packageInfo.versionCode);
        sb.append(packageInfo.packageName);
        String str = "packagekey" + packageInfo.packageName;
        String str2 = "fileshakey" + packageInfo.packageName;
        boolean z = !TextUtils.equals(sb.toString(), com.huawei.updatesdk.b.b.a.d().c(str));
        if (z) {
            com.huawei.updatesdk.b.b.a.d().a(str, sb.toString());
        }
        String strC = com.huawei.updatesdk.b.b.a.d().c(str2);
        if (TextUtils.isEmpty(strC) || z) {
            strC = d.a(packageInfo.applicationInfo.sourceDir, "SHA-256");
            com.huawei.updatesdk.b.b.a.d().a(str2, strC);
        }
        a aVar2 = new a();
        aVar2.a(strC);
        aVar2.a(packageInfo.lastUpdateTime);
        aVar2.a(packageInfo.versionCode);
        this.f12795a.put(packageInfo.packageName, aVar2);
        return strC;
    }
}
