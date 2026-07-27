package com.baidu.mapsdkplatform.comapi.commonutils.c;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f5399a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5400b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f5401c;

    public a(int i, int i2, int i3) {
        this.f5399a = i;
        this.f5400b = i2;
        this.f5401c = i3;
    }

    public int a() {
        return this.f5401c;
    }

    public int b() {
        return this.f5400b;
    }

    public String toString() {
        return "DownloadThreadInfo{id=" + this.f5399a + ", start=" + this.f5400b + ", end=" + this.f5401c + '}';
    }

    public void a(int i) {
        this.f5401c = i;
    }
}
