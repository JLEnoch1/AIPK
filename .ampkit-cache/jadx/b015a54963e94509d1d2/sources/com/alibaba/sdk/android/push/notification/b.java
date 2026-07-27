package com.alibaba.sdk.android.push.notification;

import com.alibaba.sdk.android.ams.common.logger.AmsLogger;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static AmsLogger f3599a = AmsLogger.getLogger(com.aliyun.ams.emas.push.notification.a.TAG);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static ArrayList<Integer> f3600b = new ArrayList<>();
    private String B;
    private String C;
    private String D;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<String, String> f3601c;
    private String d;
    private String e;
    private String f;
    private String g;
    private String h;
    private String j;
    private String k;
    private String l;
    private String m;
    private String n;
    private boolean o;
    private int p;
    private int i = 0;
    private int q = 0;
    private int r = 0;
    private int s = 1;
    private int t = 0;
    private int u = 3;
    private int v = 0;
    private int w = 0;
    private int x = 0;
    private int y = 0;
    private int z = 0;
    private boolean A = false;

    static {
        f3600b.add(-2);
        f3600b.add(0);
        f3600b.add(1);
        f3600b.add(-1);
        f3600b.add(2);
    }

    public String a() {
        return this.g;
    }

    public void a(int i) {
        this.p = i;
    }

    public void a(String str) {
        this.g = str;
    }

    public void a(Map<String, String> map) {
        this.f3601c = map;
    }

    public void a(boolean z) {
        this.A = z;
    }

    public String b() {
        return this.d;
    }

    public void b(int i) {
        this.r = i;
    }

    public void b(String str) {
        this.d = str;
    }

    public String c() {
        return this.e;
    }

    public void c(int i) {
        this.s = i;
    }

    public void c(String str) {
        this.e = str;
    }

    public int d() {
        return this.p;
    }

    public void d(int i) {
        this.t = i;
    }

    public void d(String str) {
        this.f = str;
    }

    public void e(int i) {
        this.u = i;
    }

    public void e(String str) {
        try {
            if (f3600b.contains(Integer.valueOf(Integer.parseInt(str)))) {
                this.q = Integer.parseInt(str);
            }
        } catch (NumberFormatException e) {
            f3599a.e("formar error:数字格式错误", e);
        }
    }

    public boolean e() {
        return this.o;
    }

    public int f() {
        return this.r;
    }

    public void f(int i) {
        this.v = i;
    }

    public void f(String str) {
        this.n = str;
    }

    public int g() {
        return this.s;
    }

    public void g(int i) {
        this.w = i;
    }

    public void g(String str) {
        this.h = str;
    }

    public int h() {
        return this.t;
    }

    public void h(int i) {
        this.x = i;
    }

    public void h(String str) {
        this.j = str;
    }

    public int i() {
        return this.u;
    }

    public void i(int i) {
        this.y = i;
    }

    public void i(String str) {
        this.k = str;
    }

    public int j() {
        return this.v;
    }

    public void j(int i) {
        this.z = i;
    }

    public void j(String str) {
        this.l = str;
    }

    public int k() {
        return this.w;
    }

    public void k(int i) {
        this.i = i;
    }

    public void k(String str) {
        this.m = str;
    }

    public int l() {
        return this.x;
    }

    public void l(String str) {
        this.B = str;
    }

    public int m() {
        return this.y;
    }

    public void m(String str) {
        this.C = str;
    }

    public int n() {
        return this.z;
    }

    public void n(String str) {
        this.D = str;
    }

    public boolean o() {
        return this.A;
    }

    public int p() {
        return this.q;
    }

    public String q() {
        return this.n;
    }

    public String r() {
        return this.h;
    }

    public int s() {
        return this.i;
    }

    public String t() {
        return this.j;
    }

    public String u() {
        return this.k;
    }

    public String v() {
        return this.l;
    }

    public String w() {
        return this.m;
    }

    public String x() {
        return this.B;
    }

    public String y() {
        return this.C;
    }

    public String z() {
        return this.D;
    }
}
