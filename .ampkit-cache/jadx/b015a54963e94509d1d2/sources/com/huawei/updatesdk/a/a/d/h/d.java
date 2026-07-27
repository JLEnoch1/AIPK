package com.huawei.updatesdk.a.a.d.h;

/* JADX INFO: loaded from: classes4.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f12776a = -1;

    public static int a() {
        if (f12776a == -1) {
            f12776a = ("zh".equals(c.a("ro.product.locale.language", "")) && "CN".equals(c.a("ro.product.locale.region", ""))) ? 0 : 1;
        }
        return f12776a;
    }
}
