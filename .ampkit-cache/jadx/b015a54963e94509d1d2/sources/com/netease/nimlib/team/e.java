package com.netease.nimlib.team;

/* JADX INFO: loaded from: classes4.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f16804a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f16805b;

    public e(String str, String str2) {
        this.f16804a = str;
        this.f16805b = str2;
    }

    public String a() {
        return this.f16805b;
    }

    public String b() {
        return this.f16804a;
    }

    public boolean equals(Object obj) {
        String str;
        if (this == obj) {
            return true;
        }
        if (obj == null || (str = this.f16804a) == null || this.f16805b == null || !(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return str.equals(eVar.b()) && this.f16805b.equals(eVar.a());
    }

    public int hashCode() {
        String str = this.f16804a;
        if (str == null || this.f16805b == null) {
            return 0;
        }
        return str.hashCode() + this.f16805b.hashCode();
    }
}
