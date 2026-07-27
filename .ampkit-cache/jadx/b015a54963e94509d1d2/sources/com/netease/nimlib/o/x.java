package com.netease.nimlib.o;

import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class x {
    public static boolean a(String str) {
        try {
            System.loadLibrary(str);
            return true;
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("SystemUtil", "load library " + str + " failed", th);
            com.netease.nimlib.n.e.a(str, com.netease.nimlib.n.b.k.kLoad, th.toString(), "load library " + str + " failed");
            return false;
        }
    }

    public static boolean b(String str) {
        try {
            System.loadLibrary(str);
            return true;
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("SystemUtil", "load library " + str + " failed", th);
            com.netease.nimlib.n.e.a(str, com.netease.nimlib.n.b.k.kLoad, th.toString(), "load library " + str + " failed");
            throw th;
        }
    }

    public static String c(String str, String str2) {
        String str3;
        Throwable th;
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            str3 = (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, "");
            try {
                com.netease.nimlib.log.c.b.a.d("SystemUtil", "getPropertyBySystem, key = " + str + ",value = " + str3);
            } catch (Throwable th2) {
                th = th2;
                com.netease.nimlib.log.c.b.a.d("SystemUtil", "get property by SystemProperties err , key = " + str, th);
            }
        } catch (Throwable th3) {
            str3 = str2;
            th = th3;
        }
        return str3;
    }

    public static void a(Context context) {
        Process.killProcess(Process.myPid());
        System.exit(0);
    }

    public static String b(String str, String str2) {
        String line;
        Throwable th;
        try {
            line = new BufferedReader(new InputStreamReader(new ProcessBuilder("/system/bin/getprop", str).start().getInputStream())).readLine();
            try {
                com.netease.nimlib.log.c.b.a.d("SystemUtil", "getPropertyByProcess, key = " + str + ",value = " + line);
                if (line == null || TextUtils.isEmpty(line.trim())) {
                    com.netease.nimlib.log.c.b.a.f("SystemUtil", "get property empty , key = " + str);
                    return str2;
                }
            } catch (Throwable th2) {
                th = th2;
                com.netease.nimlib.log.c.b.a.d("SystemUtil", "get property err , key = " + str, th);
            }
        } catch (Throwable th3) {
            line = str2;
            th = th3;
        }
        return line;
    }

    public static String a(String str, String str2) {
        String strC = c(str, str2);
        return Objects.equals(strC, str2) ? b(str, str2) : strC;
    }
}
