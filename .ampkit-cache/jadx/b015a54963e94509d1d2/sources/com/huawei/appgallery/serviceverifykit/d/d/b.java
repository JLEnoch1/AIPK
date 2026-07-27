package com.huawei.appgallery.serviceverifykit.d.d;

import android.util.Log;

/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f12028b = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f12029a;

    private b() {
        try {
            Class.forName("com.huawei.appgallery.log.LogAdaptor");
            this.f12029a = true;
        } catch (ClassNotFoundException unused) {
            this.f12029a = false;
        }
    }

    public void a(String str, String str2) {
        if (this.f12029a) {
            a.f12027a.e(str, str2);
        } else {
            Log.e(str, str2);
        }
    }

    public void a(String str, String str2, Throwable th) {
        if (this.f12029a) {
            a.f12027a.e(str, str2, th);
        } else {
            Log.e(str, str2, th);
        }
    }

    public void b(String str, String str2) {
        if (this.f12029a) {
            a.f12027a.i(str, str2);
        } else {
            Log.i(str, str2);
        }
    }

    public void c(String str, String str2) {
        if (this.f12029a) {
            a.f12027a.w(str, str2);
        } else {
            Log.w(str, str2);
        }
    }
}
