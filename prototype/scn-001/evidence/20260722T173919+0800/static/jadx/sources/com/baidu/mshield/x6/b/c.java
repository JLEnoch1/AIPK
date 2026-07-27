package com.baidu.mshield.x6.b;

import android.content.Context;
import android.content.SharedPreferences;
import com.baidu.mshield.ac.F;
import com.baidu.mshield.x6.f.f;

/* JADX INFO: loaded from: classes2.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SharedPreferences f5662a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public SharedPreferences.Editor f5663b;

    public c(Context context) {
        try {
            SharedPreferences platformSharedSharedPreferences = F.getInstance().getPlatformSharedSharedPreferences(context);
            this.f5662a = platformSharedSharedPreferences;
            this.f5663b = platformSharedSharedPreferences.edit();
        } catch (Throwable th) {
            f.b(th);
        }
    }

    public void a(String str) {
        this.f5663b.putString("xytk", str);
        this.f5663b.commit();
    }

    public String b() {
        return this.f5662a.getString("xytk", "");
    }

    public String c() {
        return this.f5662a.getString("xytk2", "");
    }

    public void d(String str) {
        this.f5663b.putString("xytkrt", str);
        this.f5663b.commit();
    }

    public String e() {
        return this.f5662a.getString("xytk_m", "");
    }

    public String f() {
        return this.f5662a.getString("xytkrt", "");
    }

    public void b(String str) {
        this.f5663b.putString("xytk2", str);
        this.f5663b.commit();
    }

    public void c(String str) {
        this.f5663b.putString("xytkrt2", str);
        this.f5663b.commit();
    }

    public String a() {
        return this.f5662a.getString("wmcudd", "");
    }

    public String d() {
        return this.f5662a.getString("xytkrt2", "");
    }
}
