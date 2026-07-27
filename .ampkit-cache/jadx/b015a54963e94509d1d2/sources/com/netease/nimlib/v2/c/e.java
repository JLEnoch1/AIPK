package com.netease.nimlib.v2.c;

import com.netease.nimlib.o.m;

/* JADX INFO: loaded from: classes4.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f16939a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f16940b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f16941c;
    private String d;
    private long e;
    private boolean f;
    private f g;

    public e(String str, String str2, f fVar) {
        this(str, str2, fVar, 0L);
    }

    public String a() {
        return this.f16940b;
    }

    public String b() {
        return this.f16941c;
    }

    public String c() {
        return this.d;
    }

    public long d() {
        return this.e;
    }

    public void e() {
        this.f = true;
        f fVar = this.g;
        if (fVar != null) {
            fVar.c(this);
        }
    }

    public boolean f() {
        return this.f;
    }

    public f g() {
        return this.g;
    }

    public int h() {
        return this.f16939a;
    }

    public e(String str, String str2, f fVar, long j) {
        this.f = false;
        this.f16940b = str;
        this.f16941c = str2;
        this.g = fVar;
        this.e = j;
        this.d = str2 + "@url#" + m.a(str);
    }

    public void a(long j) {
        this.e = j;
    }

    public void a(int i) {
        this.f16939a = i;
    }
}
