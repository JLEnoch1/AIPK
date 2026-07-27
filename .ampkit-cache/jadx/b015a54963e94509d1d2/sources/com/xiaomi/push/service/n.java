package com.xiaomi.push.service;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static n f19831a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f1107a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private List<String> f1108a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<String> f19832b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<String> f19833c = new ArrayList();

    private n(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f1107a = applicationContext;
        if (applicationContext == null) {
            this.f1107a = context;
        }
        SharedPreferences sharedPreferences = this.f1107a.getSharedPreferences("mipush_app_info", 0);
        for (String str : sharedPreferences.getString("unregistered_pkg_names", "").split(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
            if (TextUtils.isEmpty(str)) {
                this.f1108a.add(str);
            }
        }
        for (String str2 : sharedPreferences.getString("disable_push_pkg_names", "").split(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
            if (!TextUtils.isEmpty(str2)) {
                this.f19832b.add(str2);
            }
        }
        for (String str3 : sharedPreferences.getString("disable_push_pkg_names_cache", "").split(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
            if (!TextUtils.isEmpty(str3)) {
                this.f19833c.add(str3);
            }
        }
    }

    public static n a(Context context) {
        if (f19831a == null) {
            f19831a = new n(context);
        }
        return f19831a;
    }

    public void a(String str) {
        synchronized (this.f1108a) {
            if (!this.f1108a.contains(str)) {
                this.f1108a.add(str);
                this.f1107a.getSharedPreferences("mipush_app_info", 0).edit().putString("unregistered_pkg_names", com.xiaomi.push.bm.a(this.f1108a, Constants.ACCEPT_TIME_SEPARATOR_SP)).commit();
            }
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m771a(String str) {
        boolean zContains;
        synchronized (this.f1108a) {
            zContains = this.f1108a.contains(str);
        }
        return zContains;
    }

    public void b(String str) {
        synchronized (this.f19832b) {
            if (!this.f19832b.contains(str)) {
                this.f19832b.add(str);
                this.f1107a.getSharedPreferences("mipush_app_info", 0).edit().putString("disable_push_pkg_names", com.xiaomi.push.bm.a(this.f19832b, Constants.ACCEPT_TIME_SEPARATOR_SP)).commit();
            }
        }
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m772b(String str) {
        boolean zContains;
        synchronized (this.f19832b) {
            zContains = this.f19832b.contains(str);
        }
        return zContains;
    }

    public void c(String str) {
        synchronized (this.f19833c) {
            if (!this.f19833c.contains(str)) {
                this.f19833c.add(str);
                this.f1107a.getSharedPreferences("mipush_app_info", 0).edit().putString("disable_push_pkg_names_cache", com.xiaomi.push.bm.a(this.f19833c, Constants.ACCEPT_TIME_SEPARATOR_SP)).commit();
            }
        }
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public boolean m773c(String str) {
        boolean zContains;
        synchronized (this.f19833c) {
            zContains = this.f19833c.contains(str);
        }
        return zContains;
    }

    public void d(String str) {
        synchronized (this.f1108a) {
            if (this.f1108a.contains(str)) {
                this.f1108a.remove(str);
                this.f1107a.getSharedPreferences("mipush_app_info", 0).edit().putString("unregistered_pkg_names", com.xiaomi.push.bm.a(this.f1108a, Constants.ACCEPT_TIME_SEPARATOR_SP)).commit();
            }
        }
    }

    public void e(String str) {
        synchronized (this.f19832b) {
            if (this.f19832b.contains(str)) {
                this.f19832b.remove(str);
                this.f1107a.getSharedPreferences("mipush_app_info", 0).edit().putString("disable_push_pkg_names", com.xiaomi.push.bm.a(this.f19832b, Constants.ACCEPT_TIME_SEPARATOR_SP)).commit();
            }
        }
    }

    public void f(String str) {
        synchronized (this.f19833c) {
            if (this.f19833c.contains(str)) {
                this.f19833c.remove(str);
                this.f1107a.getSharedPreferences("mipush_app_info", 0).edit().putString("disable_push_pkg_names_cache", com.xiaomi.push.bm.a(this.f19833c, Constants.ACCEPT_TIME_SEPARATOR_SP)).commit();
            }
        }
    }
}
