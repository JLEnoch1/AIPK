package com.huawei.hms.hatool;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public final class f1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static f1 f12327b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f12328c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f12329a;

    public static f1 a() {
        if (f12327b == null) {
            b();
        }
        return f12327b;
    }

    public static synchronized void b() {
        if (f12327b == null) {
            f12327b = new f1();
        }
    }

    public void a(Context context) {
        synchronized (f12328c) {
            if (this.f12329a != null) {
                y.f("hmsSdk", "DataManager already initialized.");
                return;
            }
            this.f12329a = context;
            i.c().b().a(this.f12329a);
            i.c().b().g(context.getPackageName());
            x0.a().a(context);
        }
    }

    public void a(String str) {
        y.c("hmsSdk", "HiAnalyticsDataManager.setAppid(String appid) is execute.");
        Context context = this.f12329a;
        if (context == null) {
            y.e("hmsSdk", "sdk is not init");
        } else {
            i.c().b().f(q0.a("appID", str, "[a-zA-Z0-9_][a-zA-Z0-9. _-]{0,255}", context.getPackageName()));
        }
    }
}
