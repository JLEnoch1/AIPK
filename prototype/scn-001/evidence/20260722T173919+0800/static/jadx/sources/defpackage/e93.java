package defpackage;

import android.os.Build;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/* JADX INFO: loaded from: classes4.dex */
public class e93 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Integer f20418a;

    public static int a() {
        String strSubstring;
        String str = Build.DISPLAY;
        if (TextUtils.isEmpty(str) || !str.contains("Flyme") || (strSubstring = str.replaceAll("Flyme", "").replaceAll("OS", "").replaceAll(" ", "").substring(0, 1)) == null) {
            return 0;
        }
        return jq3.f(strSubstring);
    }

    public static int b() {
        Integer num = f20418a;
        if (num != null) {
            return num.intValue();
        }
        if (g()) {
            Integer num2 = 1;
            f20418a = num2;
            return num2.intValue();
        }
        if (f()) {
            Integer num3 = 2;
            f20418a = num3;
            return num3.intValue();
        }
        if (e()) {
            Integer num4 = 3;
            f20418a = num4;
            return num4.intValue();
        }
        Integer num5 = 4;
        f20418a = num5;
        return num5.intValue();
    }

    public static int c() throws Throwable {
        String strD = d("ro.miui.ui.version.code");
        if (TextUtils.isEmpty(strD)) {
            return 0;
        }
        try {
            return Integer.parseInt(strD);
        } catch (Exception unused) {
            return 0;
        }
    }

    public static String d(String str) throws Throwable {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop " + str).getInputStream()), 1024);
            try {
                String line = bufferedReader.readLine();
                bufferedReader.close();
                try {
                    bufferedReader.close();
                } catch (IOException unused) {
                }
                return line;
            } catch (IOException unused2) {
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException unused3) {
                    }
                }
                return null;
            } catch (Throwable th) {
                th = th;
                bufferedReader2 = bufferedReader;
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (IOException unused4) {
                    }
                }
                throw th;
            }
        } catch (IOException unused5) {
            bufferedReader = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static boolean e() {
        return true;
    }

    private static boolean f() {
        return a() >= 4;
    }

    private static boolean g() throws Throwable {
        String strD = d("ro.miui.ui.version.code");
        if (TextUtils.isEmpty(strD)) {
            return false;
        }
        try {
            return Integer.parseInt(strD) >= 4;
        } catch (Exception unused) {
            return false;
        }
    }
}
