package com.bytedance.j.xt.tl;

import android.os.Build;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Locale;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes2.dex */
public class cw {
    private static boolean j = false;

    public static boolean cw() {
        if (!j) {
            try {
                Class.forName("miui.os.Build");
                com.bytedance.j.xt.ae.xt.j = true;
                j = true;
                return true;
            } catch (Exception unused) {
                j = true;
            }
        }
        return com.bytedance.j.xt.ae.xt.j;
    }

    public static boolean j(String str) {
        if (TextUtils.isEmpty(str)) {
            str = j();
        }
        if (TextUtils.isEmpty(str) || !str.toLowerCase(Locale.getDefault()).startsWith("emotionui")) {
            return xt();
        }
        return true;
    }

    public static boolean r() {
        return Build.DISPLAY.contains("Flyme") || Build.USER.equals("flyme");
    }

    private static String xt(String str) {
        BufferedReader bufferedReader;
        String line = null;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop ".concat(String.valueOf(str))).getInputStream()), 1024);
        } catch (Throwable unused) {
            bufferedReader = null;
        }
        try {
            line = bufferedReader.readLine();
            bufferedReader.close();
            m.j(bufferedReader);
            return line;
        } catch (Throwable unused2) {
            m.j(bufferedReader);
            return line;
        }
    }

    public static String j() {
        return xt("ro.build.version.emui");
    }

    public static boolean xt() {
        try {
            String str = Build.BRAND;
            if (TextUtils.isEmpty(str) || !str.toLowerCase(Locale.getDefault()).startsWith(AgooConstants.MESSAGE_SYSTEM_SOURCE_HUAWEI)) {
                String str2 = Build.MANUFACTURER;
                if (TextUtils.isEmpty(str2)) {
                    return false;
                }
                if (!str2.toLowerCase(Locale.getDefault()).startsWith(AgooConstants.MESSAGE_SYSTEM_SOURCE_HUAWEI)) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
