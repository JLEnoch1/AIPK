package com.beizi.ad.internal.d;

import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f6459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f6460b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f6461c;
    private int d;
    private String e;
    private String f;
    private HashMap<String, Object> g = new HashMap<>();
    private HashMap<String, String> h = new HashMap<>();

    public a(String str, String str2, int i, int i2, String str3, String str4) {
        this.f6459a = str;
        this.f6460b = str2;
        this.f6461c = i;
        this.d = i2;
        this.e = str3;
        this.f = str4;
    }

    public String a() {
        return this.f6459a;
    }

    public String b() {
        return this.f6460b;
    }

    public int c() {
        return this.f6461c;
    }

    public int d() {
        return this.d;
    }

    public String e() {
        return this.e;
    }

    public String f() {
        return this.f;
    }

    public HashMap<String, Object> g() {
        return this.g;
    }

    public void a(HashMap<String, Object> map) {
        this.g = map;
    }
}
