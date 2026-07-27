package com.netease.nimlib.d;

import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;

/* JADX INFO: loaded from: classes4.dex */
abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f15027a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f15028b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f15029c = true;
    boolean d = true;

    b() {
    }

    private String a(boolean z) {
        return z ? "1" : "0";
    }

    public boolean a() {
        return this.f15029c;
    }

    public boolean b() {
        return this.d;
    }

    abstract String c();

    public String d() {
        return a(this.f15027a) + Constants.ACCEPT_TIME_SEPARATOR_SP + a(this.f15028b) + Constants.ACCEPT_TIME_SEPARATOR_SP + a(this.f15029c) + Constants.ACCEPT_TIME_SEPARATOR_SP + a(this.d);
    }

    String e() {
        return "sdk_config_" + c();
    }

    public String toString() {
        return "sdk config=[" + d() + "]";
    }

    void a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            com.netease.nimlib.log.c.b.a.d(e(), "read sdk config from " + str2 + ", but get null");
            return;
        }
        String[] strArrSplit = str.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
        if (strArrSplit.length == 4) {
            this.f15027a = a(strArrSplit[0]);
            this.f15028b = a(strArrSplit[1]);
            this.f15029c = a(strArrSplit[2]);
            this.d = a(strArrSplit[3]);
            com.netease.nimlib.log.c.b.a.d(e(), "read sdk config from " + str2 + ", " + toString());
        }
    }

    private boolean a(String str) {
        return !"0".equals(str);
    }
}
