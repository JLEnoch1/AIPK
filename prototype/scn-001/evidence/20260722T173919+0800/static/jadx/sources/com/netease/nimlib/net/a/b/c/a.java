package com.netease.nimlib.net.a.b.c;

import android.util.Base64;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object f15724a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f15725b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15726c;
    private String d;
    private Exception e;
    private String f;
    private String g;

    public a(Object obj, String str, int i, String str2, String str3, String str4, Exception exc) {
        this.f15724a = obj;
        this.f15725b = str;
        this.f15726c = i;
        this.f = str2;
        this.g = new String(Base64.decode(str3, 0));
        this.d = str4;
        this.e = exc;
    }

    public Object a() {
        return this.f15724a;
    }

    public int b() {
        return this.f15726c;
    }

    public String c() {
        return this.d;
    }

    public Exception d() {
        return this.e;
    }
}
