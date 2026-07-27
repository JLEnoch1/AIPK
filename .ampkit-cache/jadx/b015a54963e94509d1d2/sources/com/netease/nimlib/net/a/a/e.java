package com.netease.nimlib.net.a.a;

import com.netease.nimlib.o.m;

/* JADX INFO: loaded from: classes4.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f15683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f15684b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f15685c;
    private String d;
    private long e;
    private boolean f;
    private f g;

    public e(String str, String str2, f fVar) {
        this(str, str2, fVar, 0L);
    }

    public void a(String str) {
        this.f15684b = str;
    }

    public String b() {
        return this.f15684b;
    }

    public String c() {
        return this.f15685c;
    }

    public String d() {
        return this.d;
    }

    public long e() {
        return this.e;
    }

    public void f() {
        this.f = true;
        f fVar = this.g;
        if (fVar != null) {
            fVar.onCancel(this);
        }
    }

    public boolean g() {
        return this.f;
    }

    public f h() {
        return this.g;
    }

    public String i() {
        return this.f15683a;
    }

    public e(String str, String str2, f fVar, long j) {
        this.f = false;
        this.f15684b = str;
        this.f15685c = str2;
        this.g = fVar;
        this.e = j;
        this.d = str2 + "@url#" + m.a(str);
    }

    public void b(long j) {
        this.e = j;
    }

    public void b(String str) {
        this.f15683a = str;
    }
}
