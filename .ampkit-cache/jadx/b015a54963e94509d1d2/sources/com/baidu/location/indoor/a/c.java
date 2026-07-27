package com.baidu.location.indoor.a;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class c implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f4423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f4424b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f4425c;
    private String d;

    public void a(int i) {
        this.f4423a = i;
    }

    public void a(String str) {
        this.d = str;
    }

    public void b(int i) {
        this.f4424b = i;
    }

    public void c(int i) {
        this.f4425c = i;
    }

    public String toString() {
        return "BaiduAoaLocationModel{dirAngle=" + this.f4423a + ", altAngle=" + this.f4424b + ", confidenceLevel=" + this.f4425c + ", macId='" + this.d + "'}";
    }
}
