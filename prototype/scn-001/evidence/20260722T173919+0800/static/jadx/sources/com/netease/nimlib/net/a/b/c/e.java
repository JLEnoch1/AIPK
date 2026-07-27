package com.netease.nimlib.net.a.b.c;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f15733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f15734b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f15735c;
    private String d;
    private String e;
    private Map<String, String> f;

    public e() {
    }

    public String a() {
        return this.d;
    }

    public String b() {
        return this.e;
    }

    public Map<String, String> c() {
        return this.f;
    }

    public String d() {
        return this.f15733a;
    }

    public String e() {
        return this.f15734b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        return Objects.equals(this.f15733a, eVar.f15733a) && Objects.equals(this.f15734b, eVar.f15734b) && Objects.equals(this.f15735c, eVar.f15735c) && Objects.equals(this.d, eVar.d) && Objects.equals(this.e, eVar.e) && Objects.equals(this.f, eVar.f);
    }

    public String f() {
        return this.f15735c;
    }

    public int hashCode() {
        return Objects.hash(this.f15733a, this.f15734b, this.f15735c, this.d, this.e, this.f);
    }

    public e(String str, String str2, String str3, String str4, Map<String, String> map) {
        this.f15733a = str;
        this.f15734b = str2;
        this.f15735c = str3;
        this.d = str4;
        this.f = map;
    }

    public void a(String str) {
        this.d = str;
    }

    public void b(String str) {
        this.e = str;
    }
}
