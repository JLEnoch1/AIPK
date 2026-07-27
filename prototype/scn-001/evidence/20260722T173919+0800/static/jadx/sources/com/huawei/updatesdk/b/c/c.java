package com.huawei.updatesdk.b.c;

import android.os.Build;
import android.text.TextUtils;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f12811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f12812b;

    public abstract String a();

    public abstract int b();

    abstract String c();

    abstract String d();

    public String e() {
        if (!TextUtils.isEmpty(this.f12812b)) {
            return this.f12812b;
        }
        String strC = c();
        this.f12812b = strC;
        if (TextUtils.isEmpty(strC)) {
            this.f12812b = Build.MANUFACTURER;
        }
        return this.f12812b;
    }

    public String f() {
        if (!TextUtils.isEmpty(this.f12811a)) {
            return this.f12811a;
        }
        String strD = d();
        this.f12811a = strD;
        if (TextUtils.isEmpty(strD)) {
            this.f12811a = Build.MODEL;
        }
        return this.f12811a;
    }

    public abstract List<String> g();
}
