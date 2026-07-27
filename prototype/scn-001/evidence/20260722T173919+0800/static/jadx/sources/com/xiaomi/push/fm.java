package com.xiaomi.push;

import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class fm implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f19487a = "wcc-ml-test10.bj";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f19488b = ae.f19265a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f19489c;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private int f549a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private fp f550a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private boolean f551a = fl.f534a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private boolean f552b = true;
    private String d;
    private String e;
    private String f;

    public fm(Map<String, Integer> map, int i, String str, fp fpVar) {
        a(map, i, str, fpVar);
    }

    public static final String a() {
        String str = f19489c;
        return str != null ? str : ab.m217a() ? "sandbox.xmpush.xiaomi.com" : ab.b() ? f19488b : "app.chat.xiaomi.net";
    }

    public static final void a(String str) {
        f19489c = str;
    }

    private void a(Map<String, Integer> map, int i, String str, fp fpVar) {
        this.f549a = i;
        this.d = str;
        this.f550a = fpVar;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public int m463a() {
        return this.f549a;
    }

    public void a(boolean z) {
        this.f551a = z;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m464a() {
        return this.f551a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public byte[] mo465a() {
        return null;
    }

    public String b() {
        return this.f;
    }

    public void b(String str) {
        this.f = str;
    }

    public String c() {
        if (this.e == null) {
            this.e = a();
        }
        return this.e;
    }

    public void c(String str) {
        this.e = str;
    }
}
