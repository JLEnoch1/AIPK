package defpackage;

import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.vl;
import com.huawei.hms.common.PackageConstants;
import com.ss.android.socialbase.downloader.az.m;
import com.ss.android.socialbase.downloader.downloader.cw;
import com.ss.android.socialbase.downloader.jy.j;
import com.ss.android.socialbase.downloader.xt.up;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes5.dex */
public class oi5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f24845a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f24846b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f24847c = "";
    private static String d;
    private static String e;
    public static String f;
    private static String g;
    private static Boolean h;

    public static boolean a() {
        return i("SAMSUNG");
    }

    public static boolean b() {
        if (h == null) {
            h = Boolean.valueOf(sf5.a().equals("harmony"));
        }
        return h.booleanValue();
    }

    public static boolean c() {
        l();
        return "V12".equals(g);
    }

    public static String d(String str) throws Throwable {
        return (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, str);
    }

    public static boolean e() {
        return i("MIUI");
    }

    public static String f() {
        if (e == null) {
            i("");
        }
        return e;
    }

    public static boolean g() {
        String str = Build.BRAND;
        if (!TextUtils.isEmpty(str) && str.toLowerCase().startsWith(AgooConstants.MESSAGE_SYSTEM_SOURCE_HONOR)) {
            return true;
        }
        String str2 = Build.MANUFACTURER;
        return !TextUtils.isEmpty(str2) && str2.toLowerCase().startsWith(AgooConstants.MESSAGE_SYSTEM_SOURCE_HONOR);
    }

    public static boolean h() {
        return i("EMUI") || i("MAGICUI");
    }

    public static boolean i(String str) {
        t();
        String str2 = d;
        if (str2 != null) {
            return str2.equals(str);
        }
        String strO = o("ro.miui.ui.version.name");
        e = strO;
        if (TextUtils.isEmpty(strO)) {
            String strO2 = o("ro.build.version.emui");
            e = strO2;
            if (TextUtils.isEmpty(strO2)) {
                String strO3 = o("ro.build.version.magic");
                e = strO3;
                if (TextUtils.isEmpty(strO3)) {
                    String strO4 = o(f24846b);
                    e = strO4;
                    if (TextUtils.isEmpty(strO4)) {
                        String strO5 = o("ro.vivo.os.version");
                        e = strO5;
                        if (TextUtils.isEmpty(strO5)) {
                            String strO6 = o("ro.smartisan.version");
                            e = strO6;
                            if (TextUtils.isEmpty(strO6)) {
                                String strO7 = o("ro.gn.sv.version");
                                e = strO7;
                                if (TextUtils.isEmpty(strO7)) {
                                    String strO8 = o("ro.lenovo.lvp.version");
                                    e = strO8;
                                    if (!TextUtils.isEmpty(strO8)) {
                                        d = "LENOVO";
                                        f = "com.lenovo.leos.appstore";
                                    } else if (n().toUpperCase().contains("SAMSUNG")) {
                                        d = "SAMSUNG";
                                        f = "com.sec.android.app.samsungapps";
                                    } else if (n().toUpperCase().contains("ZTE")) {
                                        d = "ZTE";
                                        f = "zte.com.market";
                                    } else if (n().toUpperCase().contains("NUBIA")) {
                                        d = "NUBIA";
                                        f = "cn.nubia.neostore";
                                    } else if (s().toUpperCase().contains("FLYME")) {
                                        d = "FLYME";
                                        f = "com.meizu.mstore";
                                        e = s();
                                    } else if (n().toUpperCase().contains("ONEPLUS")) {
                                        d = "ONEPLUS";
                                        e = o("ro.rom.version");
                                        if (dr4.b(f24847c) >= 0) {
                                            f = f24847c;
                                        } else {
                                            f = "com.heytap.market";
                                        }
                                    } else {
                                        d = n().toUpperCase();
                                        f = "";
                                        e = "";
                                    }
                                } else {
                                    d = "QIONEE";
                                    f = "com.gionee.aora.market";
                                }
                            } else {
                                d = "SMARTISAN";
                                f = "com.smartisanos.appstore";
                            }
                        } else {
                            d = "VIVO";
                            f = "com.bbk.appstore";
                        }
                    } else {
                        d = f24845a;
                        if (dr4.b(f24847c) >= 0) {
                            f = f24847c;
                        } else {
                            f = "com.heytap.market";
                        }
                    }
                } else {
                    d = "MAGICUI";
                    f = "com.hihonor.appmarket";
                }
            } else {
                String str3 = g() ? "MAGICUI" : "EMUI";
                d = str3;
                if (TextUtils.equals(str3, "MAGICUI")) {
                    f = "com.hihonor.appmarket";
                } else {
                    f = PackageConstants.SERVICES_PACKAGE_APPMARKET;
                }
            }
        } else {
            d = "MIUI";
            f = "com.xiaomi.market";
            g = e;
        }
        return d.equals(str);
    }

    public static boolean j() {
        l();
        return "V10".equals(g);
    }

    public static boolean k() {
        return i("FLYME");
    }

    private static void l() {
        if (g == null) {
            try {
                g = o("ro.miui.ui.version.name");
            } catch (Exception e2) {
                vl.j(e2);
            }
            String str = g;
            if (str == null) {
                str = "";
            }
            g = str;
        }
    }

    public static String m() {
        if (f == null) {
            i("");
        }
        return f;
    }

    @NonNull
    public static String n() {
        String str = Build.MANUFACTURER;
        return str == null ? "" : str.trim();
    }

    public static String o(String str) {
        if (j.xt().optBoolean("enable_reflect_system_properties", true)) {
            try {
                return d(str);
            } catch (Throwable th) {
                vl.j(th);
            }
        }
        return v(str);
    }

    public static boolean p() {
        return i("VIVO");
    }

    public static String q() {
        if (d == null) {
            i("");
        }
        return d;
    }

    public static boolean r() {
        t();
        return i(f24845a);
    }

    @NonNull
    public static String s() {
        String str = Build.DISPLAY;
        return str == null ? "" : str.trim();
    }

    private static void t() {
        if (TextUtils.isEmpty(f24845a)) {
            cw.gq();
            f24845a = up.xt;
            f24846b = "ro.build.version." + up.cw + "rom";
            f24847c = "com." + up.cw + ".market";
        }
    }

    public static boolean u() {
        l();
        return "V11".equals(g);
    }

    public static String v(String str) {
        BufferedReader bufferedReader;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop ".concat(String.valueOf(str))).getInputStream()), 1024);
        } catch (Throwable unused) {
            bufferedReader = null;
        }
        try {
            String line = bufferedReader.readLine();
            bufferedReader.close();
            m.j(bufferedReader);
            return line;
        } catch (Throwable unused2) {
            m.j(bufferedReader);
            return null;
        }
    }

    public static boolean w() {
        return i("MAGICUI");
    }
}
