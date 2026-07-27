package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile int f19689a = 0;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static Map<String, o> f962a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f19690b = -1;

    public static int a() {
        if (f19689a == 0) {
            try {
                int i = 1;
                if (!((TextUtils.isEmpty(m672a("ro.miui.ui.version.code")) && TextUtils.isEmpty(m672a("ro.miui.ui.version.name"))) ? false : true)) {
                    i = 2;
                }
                f19689a = i;
            } catch (Throwable th) {
                com.xiaomi.channel.commonutils.logger.b.a("get isMIUI failed", th);
                f19689a = 0;
            }
            com.xiaomi.channel.commonutils.logger.b.b("isMIUI's value is: " + f19689a);
        }
        return f19689a;
    }

    public static int a(Context context) {
        String strM672a = m672a("ro.miui.ui.version.code");
        if (TextUtils.isEmpty(strM672a) || !TextUtils.isDigitsOnly(strM672a)) {
            return 0;
        }
        return Integer.parseInt(strM672a);
    }

    public static o a(String str) {
        o oVarB = b(str);
        return oVarB == null ? o.Global : oVarB;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static String m671a() {
        int iA = t.a();
        return (!m674a() || iA <= 0) ? "" : iA < 2 ? "alpha" : iA < 3 ? "development" : "stable";
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static String m672a(String str) {
        try {
            try {
                return (String) bh.a("android.os.SystemProperties", "get", str, "");
            } catch (Exception e) {
                com.xiaomi.channel.commonutils.logger.b.d("fail to get property. " + e);
                return null;
            }
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private static void m673a() {
        if (f962a != null) {
            return;
        }
        HashMap map = new HashMap();
        f962a = map;
        map.put("CN", o.China);
        Map<String, o> map2 = f962a;
        o oVar = o.Europe;
        map2.put("FI", oVar);
        f962a.put("SE", oVar);
        f962a.put("NO", oVar);
        f962a.put("FO", oVar);
        f962a.put("EE", oVar);
        f962a.put("LV", oVar);
        f962a.put("LT", oVar);
        f962a.put("BY", oVar);
        f962a.put("MD", oVar);
        f962a.put("UA", oVar);
        f962a.put("PL", oVar);
        f962a.put("CZ", oVar);
        f962a.put("SK", oVar);
        f962a.put("HU", oVar);
        f962a.put("DE", oVar);
        f962a.put("AT", oVar);
        f962a.put("CH", oVar);
        f962a.put("LI", oVar);
        f962a.put("GB", oVar);
        f962a.put("IE", oVar);
        f962a.put("NL", oVar);
        f962a.put("BE", oVar);
        f962a.put("LU", oVar);
        f962a.put("FR", oVar);
        f962a.put("RO", oVar);
        f962a.put("BG", oVar);
        f962a.put("RS", oVar);
        f962a.put("MK", oVar);
        f962a.put("AL", oVar);
        f962a.put("GR", oVar);
        f962a.put("SI", oVar);
        f962a.put("HR", oVar);
        f962a.put("IT", oVar);
        f962a.put("SM", oVar);
        f962a.put("MT", oVar);
        f962a.put("ES", oVar);
        f962a.put("PT", oVar);
        f962a.put("AD", oVar);
        f962a.put("CY", oVar);
        f962a.put("DK", oVar);
        f962a.put("RU", o.Russia);
        f962a.put("IN", o.India);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m674a() {
        return a() == 1;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m675a(Context context) {
        return context != null && m676a(context.getPackageName());
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m676a(String str) {
        return "com.xiaomi.xmsf".equals(str);
    }

    private static o b(String str) {
        m673a();
        return f962a.get(str.toUpperCase());
    }

    public static String b() {
        String strA = s.a("ro.miui.region", "");
        if (TextUtils.isEmpty(strA)) {
            strA = s.a("persist.sys.oppo.region", "");
        }
        if (TextUtils.isEmpty(strA)) {
            strA = s.a("ro.oppo.regionmark", "");
        }
        if (TextUtils.isEmpty(strA)) {
            strA = s.a("ro.hw.country", "");
        }
        if (TextUtils.isEmpty(strA)) {
            strA = s.a("ro.csc.countryiso_code", "");
        }
        if (TextUtils.isEmpty(strA)) {
            strA = s.a("ro.product.country.region", "");
        }
        if (TextUtils.isEmpty(strA)) {
            strA = s.a("gsm.vivo.countrycode", "");
        }
        if (TextUtils.isEmpty(strA)) {
            strA = s.a("persist.sys.oem.region", "");
        }
        if (TextUtils.isEmpty(strA)) {
            strA = s.a("ro.product.locale.region", "");
        }
        if (TextUtils.isEmpty(strA)) {
            strA = s.a("persist.sys.country", "");
        }
        if (!TextUtils.isEmpty(strA)) {
            com.xiaomi.channel.commonutils.logger.b.m148a("get region from system, region = " + strA);
        }
        if (!TextUtils.isEmpty(strA)) {
            return strA;
        }
        String country = Locale.getDefault().getCountry();
        com.xiaomi.channel.commonutils.logger.b.m148a("locale.default.country = " + country);
        return country;
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public static boolean m677b() {
        return a() == 2;
    }

    public static boolean c() {
        if (f19690b < 0) {
            Object objA = bh.a("miui.external.SdkHelper", "isMiuiSystem", new Object[0]);
            f19690b = 0;
            if (objA != null && (objA instanceof Boolean) && !((Boolean) Boolean.class.cast(objA)).booleanValue()) {
                f19690b = 1;
            }
        }
        return f19690b > 0;
    }

    public static boolean d() {
        return !o.China.name().equalsIgnoreCase(a(b()).name());
    }
}
