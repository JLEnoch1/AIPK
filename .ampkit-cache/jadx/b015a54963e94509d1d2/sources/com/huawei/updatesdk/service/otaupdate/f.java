package com.huawei.updatesdk.service.otaupdate;

import android.text.TextUtils;
import com.huawei.hms.common.PackageConstants;

/* JADX INFO: loaded from: classes4.dex */
public class f {
    private static f d = new f();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f12894a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f12895b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f12896c = PackageConstants.SERVICES_PACKAGE_APPMARKET;

    private f() {
    }

    public static f e() {
        return d;
    }

    public String a() {
        return !TextUtils.isEmpty(this.f12894a) ? this.f12894a : this.f12895b;
    }

    public void a(String str) {
        this.f12895b = str;
    }

    public String b() {
        return this.f12894a;
    }

    public void b(String str) {
        this.f12894a = str;
    }

    public String c() {
        return this.f12896c;
    }

    public void c(String str) {
        this.f12896c = str;
    }

    public boolean d() {
        String str = this.f12894a;
        if (str != null) {
            return str.equals(this.f12895b);
        }
        return true;
    }
}
