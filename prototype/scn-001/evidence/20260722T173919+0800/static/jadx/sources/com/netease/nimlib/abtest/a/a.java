package com.netease.nimlib.abtest.a;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f14199a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f14200b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f14201c;
    private int d;
    private int e;
    private int f;
    private int g;

    public String a() {
        return this.f14200b;
    }

    public void b(String str) {
        try {
            int iIndexOf = str.charAt(0) == '[' ? str.indexOf(93) + 1 : str.indexOf(58);
            if (iIndexOf < 0 || iIndexOf >= str.length()) {
                this.f14201c = str;
            } else {
                this.f14201c = str.substring(0, iIndexOf);
                this.d = com.netease.nimlib.o.b.a(str.substring(iIndexOf + 1));
            }
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("ABRealReachability", "telnetAddress is invalid, telnetAddress=" + str, th);
        }
    }

    public int c() {
        return this.d;
    }

    public int d() {
        return this.e;
    }

    public int e() {
        return this.f;
    }

    public int f() {
        return this.g;
    }

    public boolean g() {
        return this.f14199a;
    }

    public String toString() {
        return "ABRealReachability{isOpen=" + this.f14199a + ", pingHost='" + this.f14200b + "', telnetHost='" + this.f14201c + "', telnetPort=" + this.d + ", autoCheckMin=" + this.e + ", pingTimeOut=" + this.f + ", telnetTimeOut=" + this.g + '}';
    }

    public void a(String str) {
        this.f14200b = str;
    }

    public void c(int i) {
        this.g = i;
    }

    public void a(int i) {
        this.e = i;
    }

    public void a(boolean z) {
        this.f14199a = z;
    }

    public String b() {
        return this.f14201c;
    }

    public void b(int i) {
        this.f = i;
    }
}
