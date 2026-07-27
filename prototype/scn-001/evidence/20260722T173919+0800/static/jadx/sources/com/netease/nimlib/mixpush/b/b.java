package com.netease.nimlib.mixpush.b;

/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f15426a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f15427b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f15428c;
    public String d;
    public String e;

    public b(int i, String str) {
        this.f15426a = i;
        this.e = str;
    }

    public String toString() {
        return "Registration{certification=" + this.e + ", appId='" + this.f15427b + "', appKey='" + this.f15428c + "', appSecret='" + this.d + "'}";
    }

    public b(int i, String str, String str2, String str3) {
        this.f15426a = i;
        this.f15427b = str;
        this.f15428c = str2;
        this.e = str3;
    }

    public b(int i, String str, String str2, String str3, String str4) {
        this.f15426a = i;
        this.f15427b = str;
        this.f15428c = str2;
        this.d = str3;
        this.e = str4;
    }
}
