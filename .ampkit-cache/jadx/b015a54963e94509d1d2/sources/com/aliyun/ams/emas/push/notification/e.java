package com.aliyun.ams.emas.push.notification;

import android.app.Notification;
import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected String f3655a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected String f3656b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected int f3657c = 0;
    protected String d;
    protected String e;

    public abstract Notification a(Context context);

    public String a() {
        return this.f3655a;
    }

    public String b() {
        return this.f3656b;
    }

    public int c() {
        return this.f3657c;
    }

    public String d() {
        return this.d;
    }

    public String e() {
        return this.e;
    }

    public void a(String str) {
        this.f3655a = str;
    }

    public void b(String str) {
        this.f3656b = str;
    }

    public void c(String str) {
        this.d = str;
    }

    public void d(String str) {
        this.e = str;
    }

    public void a(int i) {
        this.f3657c = i;
    }
}
