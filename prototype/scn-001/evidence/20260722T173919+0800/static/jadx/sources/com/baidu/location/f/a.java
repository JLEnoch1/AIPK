package com.baidu.location.f;

import com.netease.nimlib.sdk.SDKOptions;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4276a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f4277b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4278c;
    public int d;
    public int e;
    public int f;
    public long g;
    public int h;
    public char i;
    public int j;
    public int k;
    public int l;
    public String m;
    public String n;
    public String o;
    public boolean p;

    public a() {
        this.f4276a = -1;
        this.f4277b = -1L;
        this.f4278c = -1;
        this.d = -1;
        this.e = Integer.MAX_VALUE;
        this.f = Integer.MAX_VALUE;
        this.g = 0L;
        this.h = -1;
        this.i = '0';
        this.j = Integer.MAX_VALUE;
        this.k = 0;
        this.l = 0;
        this.m = null;
        this.n = null;
        this.o = null;
        this.p = false;
        this.g = System.currentTimeMillis();
    }

    public a(int i, long j, int i2, int i3, int i4, char c2, int i5) {
        this.e = Integer.MAX_VALUE;
        this.f = Integer.MAX_VALUE;
        this.g = 0L;
        this.j = Integer.MAX_VALUE;
        this.k = 0;
        this.l = 0;
        this.m = null;
        this.n = null;
        this.o = null;
        this.p = false;
        this.f4276a = i;
        this.f4277b = j;
        this.f4278c = i2;
        this.d = i3;
        this.h = i4;
        this.i = c2;
        this.g = System.currentTimeMillis();
        this.j = i5;
    }

    public a(a aVar) {
        this(aVar.f4276a, aVar.f4277b, aVar.f4278c, aVar.d, aVar.h, aVar.i, aVar.j);
        this.g = aVar.g;
        this.m = aVar.m;
        this.k = aVar.k;
        this.o = aVar.o;
        this.l = aVar.l;
        this.n = aVar.n;
    }

    public boolean a() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.g;
        return jCurrentTimeMillis - j > 0 && jCurrentTimeMillis - j < SDKOptions.MIN_MSG_TYPING_EVENT_INTERVAL;
    }

    public boolean a(a aVar) {
        if (this.f4276a != aVar.f4276a || this.f4277b != aVar.f4277b || this.d != aVar.d || this.f4278c != aVar.f4278c) {
            return false;
        }
        String str = this.n;
        if (str == null || !str.equals(aVar.n)) {
            return this.n == null && aVar.n == null;
        }
        return true;
    }

    public boolean b() {
        return this.f4276a > -1 && this.f4277b > 0;
    }

    public boolean c() {
        return this.f4276a == -1 && this.f4277b == -1 && this.d == -1 && this.f4278c == -1;
    }

    public boolean d() {
        return this.f4276a > -1 && this.f4277b > -1 && this.d == -1 && this.f4278c == -1;
    }

    public boolean e() {
        return this.f4276a > -1 && this.f4277b > -1 && this.d > -1 && this.f4278c > -1;
    }
}
