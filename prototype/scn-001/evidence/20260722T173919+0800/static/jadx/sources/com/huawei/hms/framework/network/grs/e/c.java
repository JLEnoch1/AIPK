package com.huawei.hms.framework.network.grs.e;

import android.content.Context;
import android.content.pm.PackageManager;
import com.huawei.hms.framework.common.ContextHolder;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.PLSharedPreferences;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f12245b = "c";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private PLSharedPreferences f12246a;

    public c(Context context, String str) {
        this.f12246a = null;
        String packageName = context.getPackageName();
        Logger.d(f12245b, "get pkgname from context is{%s}", packageName);
        this.f12246a = new PLSharedPreferences(context, str + packageName);
        a(context);
    }

    private void a(Context context) {
        String str = f12245b;
        Logger.i(str, "ContextHolder.getAppContext() from GRS is:" + ContextHolder.getAppContext());
        if (ContextHolder.getAppContext() != null) {
            context = ContextHolder.getAppContext();
        }
        try {
            String string = Long.toString(context.getPackageManager().getPackageInfo(context.getPackageName(), 16384).versionCode);
            String strA = a("version", "");
            if (string.equals(strA)) {
                return;
            }
            Logger.i(str, "app version changed! old version{%s} and new version{%s}", strA, string);
            b();
            b("version", string);
        } catch (PackageManager.NameNotFoundException unused) {
            Logger.w(f12245b, "get app version failed and catch NameNotFoundException");
        }
    }

    public String a(String str, String str2) {
        return this.f12246a.getString(str, str2);
    }

    public Map<String, ?> a() {
        return this.f12246a.getAll();
    }

    public void a(String str) {
        this.f12246a.remove(str);
    }

    public void b() {
        this.f12246a.clear();
    }

    public void b(String str, String str2) {
        this.f12246a.putString(str, str2);
    }
}
