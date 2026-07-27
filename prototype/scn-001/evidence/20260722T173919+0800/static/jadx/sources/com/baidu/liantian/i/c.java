package com.baidu.liantian.i;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SharedPreferences.Editor f3984a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SharedPreferences f3985b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f3986c = 86400000;

    public c(Context context) {
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences("leroadcfg", 4);
            this.f3985b = sharedPreferences;
            this.f3984a = sharedPreferences.edit();
        } catch (Throwable unused) {
        }
    }

    public static String a(String str) {
        try {
            return new String(Base64.encode(a.a("MzAyMTIxMDJkaWN1ZGlhYg==".getBytes(), str.getBytes("UTF-8")), 10), "UTF-8");
        } catch (Throwable unused) {
            return "";
        }
    }

    private static String b(String str) {
        try {
            return new String(a.b("MzAyMTIxMDJkaWN1ZGlhYg==".getBytes(), Base64.decode(str, 10)), "UTF-8");
        } catch (Throwable unused) {
            return "";
        }
    }

    public final String a() {
        try {
            if (System.currentTimeMillis() - Long.valueOf(this.f3985b.getLong("dd_v_d_t", System.currentTimeMillis())).longValue() > this.f3986c) {
                return "";
            }
            String string = this.f3985b.getString("dd_v_d", "");
            return !TextUtils.isEmpty(string) ? b(string) : "";
        } catch (Throwable unused) {
            return "";
        }
    }
}
