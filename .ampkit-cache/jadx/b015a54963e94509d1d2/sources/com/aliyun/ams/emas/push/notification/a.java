package com.aliyun.ams.emas.push.notification;

import com.taobao.accs.utl.ALog;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class a {
    public static final String TAG = "MPS:CPushNotification";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static ArrayList<Integer> f3652a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<String, String> f3653b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f3654c;
    private String d;
    private String e;
    private String f;
    private String g;
    private String h;
    private String i;
    private int j;
    private int k;
    private int l = 0;
    private String m;
    private String n;
    private String o;
    private String p;
    private String q;
    private String r;

    static {
        f3652a.add(-2);
        f3652a.add(0);
        f3652a.add(1);
        f3652a.add(-1);
        f3652a.add(2);
    }

    public int a() {
        return this.j;
    }

    public String b() {
        return this.e;
    }

    public String c() {
        return this.f;
    }

    public String d() {
        return this.g;
    }

    public Map<String, String> e() {
        return this.f3653b;
    }

    public String f() {
        return this.f3654c;
    }

    public String g() {
        return this.d;
    }

    public String h() {
        return this.h;
    }

    public int i() {
        return this.k;
    }

    public int j() {
        return this.l;
    }

    public String k() {
        return this.m;
    }

    public String l() {
        return this.n;
    }

    public String m() {
        return this.i;
    }

    public String n() {
        return this.o;
    }

    public String o() {
        return this.p;
    }

    public String p() {
        return this.q;
    }

    public void a(int i) {
        this.j = i;
    }

    public void b(String str) {
        this.f = str;
    }

    public void c(String str) {
        this.g = str;
    }

    public void d(String str) {
        this.f3654c = str;
    }

    public void e(String str) {
        this.d = str;
    }

    public void f(String str) {
        this.h = str;
    }

    public void g(String str) {
        try {
            if (f3652a.contains(Integer.valueOf(Integer.parseInt(str)))) {
                this.l = Integer.parseInt(str);
            }
        } catch (NumberFormatException e) {
            ALog.e(TAG, "formar error:数字格式错误", e, new Object[0]);
        }
    }

    public void h(String str) {
        this.m = str;
    }

    public void i(String str) {
        this.n = str;
    }

    public void j(String str) {
        this.i = str;
    }

    public void k(String str) {
        this.o = str;
    }

    public void l(String str) {
        this.p = str;
    }

    public void m(String str) {
        this.q = str;
    }

    public void n(String str) {
        this.r = str;
    }

    public void a(String str) {
        this.e = str;
    }

    public void b(int i) {
        if (i < 0) {
            this.k = i * (-1);
        } else {
            this.k = i;
        }
    }

    public void a(Map<String, String> map) {
        this.f3653b = map;
    }
}
