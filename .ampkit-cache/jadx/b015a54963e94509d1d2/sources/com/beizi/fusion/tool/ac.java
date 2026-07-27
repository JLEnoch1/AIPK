package com.beizi.fusion.tool;

import android.os.Build;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes2.dex */
public class ac {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f7338a;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static ac f7339a = new ac();
    }

    private enum b {
        REALME("ColorOS", "ro.build.version.oplusrom"),
        OPPO("ColorOS", "ro.build.version.oplusrom"),
        MIUI("MIUI", "ro.miui.ui.version.name"),
        HYPER("HyperOS", "ro.mi.os.version.incremental"),
        REDMI("MIUI", "ro.miui.ui.version.name"),
        HARMONY("HarmonyOS", "hw_sc.build.platform.version"),
        MAGICUI("MagicUI", "ro.build.version.magic"),
        EMUI("EMUI", "ro.build.version.emui"),
        MEIZU("Flyme", "ro.build.display.id"),
        ONEPLUS("HydrogenOS", "ro.rom.version"),
        VIVO("Funtouch", "ro.vivo.os.version"),
        NUBIA("ro.build.nubia.rom.name", "ro.build.nubia.rom.code");

        private final String m;
        private final String n;

        b(String str, String str2) {
            this.m = str;
            this.n = str2;
        }
    }

    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f7343a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f7344b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f7345c;

        private c(String str, String str2, String str3) {
            this.f7343a = str;
            this.f7344b = str2;
            this.f7345c = str3;
        }
    }

    public static ac a() {
        return a.f7339a;
    }

    private void c(String str) {
        try {
            if (Integer.valueOf(com.beizi.ad.internal.h.p.a("ro.miui.ui.version.code", "0")).intValue() >= 816) {
                a(str, b.HYPER);
                return;
            }
        } catch (NumberFormatException unused) {
        }
        a(str, b.MIUI);
    }

    private String d(String str) {
        return !TextUtils.isEmpty(str) ? str.replaceAll(" ", "").toUpperCase() : "";
    }

    private String e(String str) {
        return com.beizi.ad.internal.h.p.a(str, "");
    }

    public void b() {
        b bVarValueOf;
        if (this.f7338a != null) {
        }
        String strD = d(Build.BRAND);
        if (TextUtils.isEmpty(strD)) {
            return;
        }
        try {
            bVarValueOf = b.valueOf(strD);
        } catch (Throwable unused) {
            bVarValueOf = null;
        }
        if (bVarValueOf != null) {
            a(strD, bVarValueOf);
            return;
        }
        strD.hashCode();
        switch (strD) {
            case "XIAOMI":
                c(strD);
                break;
            case "HONOR":
                b(strD);
                break;
            case "HUAWEI":
                a(strD);
                break;
        }
    }

    private ac() {
        if (a.f7339a != null) {
            throw new RuntimeException("Singleton ...");
        }
    }

    private void a(String str, b bVar) {
        if (TextUtils.isEmpty(bVar.m)) {
            return;
        }
        this.f7338a = new c(str, bVar.m.contains(".") ? e(bVar.m) : bVar.m, e(bVar.n));
    }

    private boolean d() {
        try {
            Class<?> cls = Class.forName("com.huawei.system.BuildEx");
            return !TextUtils.isEmpty((String) cls.getMethod("getOsBrand", new Class[0]).invoke(cls, new Object[0]));
        } catch (Exception unused) {
            return false;
        }
    }

    public String c() {
        c cVar = this.f7338a;
        return cVar != null ? cVar.f7345c : "";
    }

    private void a(String str) {
        if (d()) {
            a(str, b.HARMONY);
        } else {
            a(str, b.EMUI);
        }
    }

    private void b(String str) {
        if (d()) {
            a(str, b.HARMONY);
            return;
        }
        b bVar = b.MAGICUI;
        if (!TextUtils.isEmpty(e(bVar.n))) {
            a(str, bVar);
        } else {
            a(str, b.EMUI);
        }
    }
}
