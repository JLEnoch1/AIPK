package com.netease.nimlib.o;

import android.content.SharedPreferences;
import android.os.Build;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public class v {
    public static String a() {
        return com.netease.nimlib.p.a.b();
    }

    public static String b() {
        return Build.VERSION.RELEASE;
    }

    public static String c() {
        String strA = com.netease.nimlib.push.g.a();
        return strA != null ? strA : "";
    }

    public static String d() {
        return Build.SERIAL;
    }

    public static String e() {
        String strC = c();
        if (strC != null && !strC.toLowerCase().equals("9774d56d682e549c") && !strC.equals("")) {
            return strC;
        }
        String strD = d();
        return strD == null ? f() : strD;
    }

    private static String f() {
        String string = null;
        try {
            SharedPreferences sharedPreferences = com.netease.nimlib.c.b().getSharedPreferences("OpenUdid", 0);
            string = sharedPreferences.getString("OpenUdid", "");
            if (!string.equals("")) {
                return string;
            }
            String string2 = UUID.randomUUID().toString();
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putString("OpenUdid", string2);
            editorEdit.commit();
            return string2;
        } catch (Exception unused) {
            return string;
        }
    }
}
