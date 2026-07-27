package cn.sharesdk.framework.utils;

import android.os.Build;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f2874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f2875b;

    public static boolean a() {
        return a("MIUI");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x009e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String b(String str) throws Throwable {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop " + str).getInputStream()), 1024);
            try {
                try {
                    String line = bufferedReader.readLine();
                    bufferedReader.close();
                    try {
                        bufferedReader.close();
                    } catch (IOException e) {
                        SSDKLog.b().d("CheckRomAll getProp finally catch " + e, new Object[0]);
                    }
                    return line;
                } catch (IOException e2) {
                    e = e2;
                    SSDKLog.b().d("CheckRomAll unable to read prop " + str + " ex " + e, new Object[0]);
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException e3) {
                            SSDKLog.b().d("CheckRomAll getProp finally catch " + e3, new Object[0]);
                        }
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                bufferedReader2 = bufferedReader;
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (IOException e4) {
                        SSDKLog.b().d("CheckRomAll getProp finally catch " + e4, new Object[0]);
                    }
                }
                throw th;
            }
        } catch (IOException e5) {
            e = e5;
            bufferedReader = null;
        } catch (Throwable th2) {
            th = th2;
            if (bufferedReader2 != null) {
            }
            throw th;
        }
    }

    public static boolean a(String str) throws Throwable {
        String str2 = f2874a;
        if (str2 != null) {
            return str2.equals(str);
        }
        String strB = b("ro.miui.ui.version.name");
        f2875b = strB;
        if (TextUtils.isEmpty(strB)) {
            String strB2 = b("ro.build.version.emui");
            f2875b = strB2;
            if (TextUtils.isEmpty(strB2)) {
                String strB3 = b("ro.build.version.opporom");
                f2875b = strB3;
                if (TextUtils.isEmpty(strB3)) {
                    String strB4 = b("ro.vivo.os.version");
                    f2875b = strB4;
                    if (TextUtils.isEmpty(strB4)) {
                        String strB5 = b("ro.smartisan.version");
                        f2875b = strB5;
                        if (TextUtils.isEmpty(strB5)) {
                            String str3 = Build.DISPLAY;
                            f2875b = str3;
                            if (str3.toUpperCase().contains("FLYME")) {
                                f2874a = "FLYME";
                            } else {
                                f2875b = "unknown";
                                f2874a = Build.MANUFACTURER.toUpperCase();
                            }
                        } else {
                            f2874a = "SMARTISAN";
                        }
                    } else {
                        f2874a = "VIVO";
                    }
                } else {
                    f2874a = "OPPO";
                }
            } else {
                f2874a = "EMUI";
            }
        } else {
            f2874a = "MIUI";
        }
        return f2874a.equals(str);
    }
}
