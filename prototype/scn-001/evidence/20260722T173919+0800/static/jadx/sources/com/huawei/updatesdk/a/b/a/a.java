package com.huawei.updatesdk.a.b.a;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f12779b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static a f12780c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f12781a;

    public a(Context context) {
        this.f12781a = context.getApplicationContext();
    }

    public static void a(Context context) {
        synchronized (f12779b) {
            if (f12780c == null) {
                f12780c = new a(context);
            }
        }
    }

    public static a c() {
        a aVar;
        synchronized (f12779b) {
            aVar = f12780c;
        }
        return aVar;
    }

    public Context a() {
        return this.f12781a;
    }

    public String b() {
        Context context = this.f12781a;
        return (context == null || context.getFilesDir() == null) ? "" : this.f12781a.getFilesDir().getAbsolutePath();
    }
}
