package com.huawei.hms.availableupdate;

/* JADX INFO: loaded from: classes4.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f12182b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f12183c;
    public int d;
    public String e;

    public h(String str, int i, String str2, int i2, String str3) {
        this.f12182b = str;
        this.f12181a = i;
        this.f12183c = str2;
        this.d = i2;
        this.e = str3;
    }

    public boolean a() {
        String str;
        return this.f12181a > 0 && this.d > 0 && (str = this.f12183c) != null && !str.isEmpty();
    }
}
