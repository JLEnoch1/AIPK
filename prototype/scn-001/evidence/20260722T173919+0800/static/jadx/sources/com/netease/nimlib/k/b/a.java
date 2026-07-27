package com.netease.nimlib.k.b;

import com.netease.nimlib.push.packet.b.c;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.netease.nimlib.k.a.a f15295a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f15296b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f15297c;
    private Long d;
    private Long e;
    private Long f;
    private Long g;
    private Long h;

    public com.netease.nimlib.k.a.a a() {
        return this.f15295a;
    }

    public String b() {
        return this.f15296b;
    }

    public String c() {
        return this.f15297c;
    }

    public Long d() {
        return this.d;
    }

    public Long e() {
        return this.e;
    }

    public Long f() {
        return this.f;
    }

    public void a(Long l) {
        this.f = l;
    }

    public static a a(c cVar) {
        if (cVar == null) {
            return null;
        }
        a aVar = new a();
        aVar.f15295a = com.netease.nimlib.k.a.a.a(cVar.d(1));
        aVar.f15296b = cVar.c(2);
        aVar.f15297c = cVar.c(3);
        if (cVar.g(100)) {
            aVar.d = Long.valueOf(cVar.e(100));
        }
        if (cVar.g(101)) {
            aVar.e = Long.valueOf(cVar.e(101));
        }
        if (cVar.g(102)) {
            aVar.f = Long.valueOf(cVar.e(102));
        }
        if (cVar.g(103)) {
            aVar.g = Long.valueOf(cVar.e(104));
        }
        if (cVar.g(105)) {
            aVar.h = Long.valueOf(cVar.e(105));
        }
        return aVar;
    }
}
