package com.alibaba.sdk.android.push.notification;

import android.app.Notification;
import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected String f3602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected String f3603b;
    protected String d;
    protected String e;
    protected String f;
    protected String h;
    protected String i;
    protected String j;
    protected String k;
    protected String l;
    protected String m;
    protected String n;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected int f3604c = 0;
    protected int g = 0;

    public abstract Notification a(Context context, PushData pushData, NotificationConfigure notificationConfigure);

    public String a() {
        return this.f3602a;
    }

    public void a(int i) {
        this.f3604c = i;
    }

    public void a(String str) {
        this.f3602a = str;
    }

    public abstract Notification b(Context context, PushData pushData, NotificationConfigure notificationConfigure);

    public String b() {
        return this.f3603b;
    }

    public void b(int i) {
        this.g = i;
    }

    public void b(String str) {
        this.f3603b = str;
    }

    public int c() {
        return this.f3604c;
    }

    public void c(String str) {
        this.d = str;
    }

    public String d() {
        return this.d;
    }

    public void d(String str) {
        this.f = str;
    }

    public String e() {
        return this.l;
    }

    public void e(String str) {
        this.h = str;
    }

    public String f() {
        return this.m;
    }

    public void f(String str) {
        this.i = str;
    }

    public String g() {
        return this.n;
    }

    public void g(String str) {
        this.j = str;
    }

    public void h(String str) {
        this.k = str;
    }

    public void i(String str) {
        this.e = str;
    }

    public void j(String str) {
        this.l = str;
    }

    public void k(String str) {
        this.m = str;
    }

    public void l(String str) {
        this.n = str;
    }
}
