package com.beizi.ad.internal.a;

import com.beizi.ad.internal.h.o;

/* JADX INFO: loaded from: classes2.dex */
public class b extends com.beizi.ad.internal.b.a.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f6325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f6326b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f6327c;
    private String d;

    public String a() {
        return this.f6325a;
    }

    public long b() {
        return o.c(this.f6326b);
    }

    public long c() {
        return o.c(this.f6327c);
    }

    public String d() {
        return this.d;
    }

    public String toString() {
        return "{\"spaceId\":\"" + this.f6325a + "\",\"cacheTime\":\"" + this.f6326b + "\",\"expireTime\":\"" + this.f6327c + "\",\"requestId\":\"" + this.d + "\"}";
    }

    public void a(String str) {
        this.f6325a = str;
    }

    public void b(long j) {
        this.f6327c = String.valueOf(j);
    }

    public void a(long j) {
        this.f6326b = String.valueOf(j);
    }

    public void b(String str) {
        this.d = str;
    }
}
