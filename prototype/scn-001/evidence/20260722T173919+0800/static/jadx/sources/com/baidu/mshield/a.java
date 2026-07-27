package com.baidu.mshield;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SharedPreferences f5524a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public SharedPreferences.Editor f5525b;

    public a(Context context) {
        try {
            SharedPreferences sharedPreferencesC = com.baidu.mshield.sharedpreferences.a.a(context).c("msgzpfc");
            this.f5524a = sharedPreferencesC;
            this.f5525b = sharedPreferencesC.edit();
        } catch (Throwable th) {
            com.baidu.mshield.b.c.a.c(th.getMessage());
        }
    }

    public boolean a() {
        return this.f5524a.getInt("cloud_sw", 0) == 1;
    }

    public int b() {
        return this.f5524a.getInt("wm_in_ma_cco", 3);
    }

    public void a(String str, int i) {
        this.f5525b.putInt("wm_in_cco" + str, i);
        this.f5525b.commit();
    }

    public int a(String str) {
        return this.f5524a.getInt("wm_in_cco" + str, 0);
    }
}
