package com.baidu.liantian;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SharedPreferences f3942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public SharedPreferences.Editor f3943b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f3944c;

    public g(Context context) {
        try {
            this.f3944c = context;
            SharedPreferences sharedPreferences = context.getSharedPreferences("leroadcfg", 0);
            this.f3942a = sharedPreferences;
            this.f3943b = sharedPreferences.edit();
        } catch (Throwable unused) {
            com.baidu.liantian.g.e.a();
        }
    }

    public final String a() {
        return this.f3942a.getString("xytk", "");
    }

    public final int b() {
        return this.f3942a.getInt("td_a_c", 0);
    }
}
