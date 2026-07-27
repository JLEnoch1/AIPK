package com.netease.nimlib.push;

import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import com.netease.nimlib.push.net.lbs.IPVersion;
import com.netease.nimlib.session.y;

/* JADX INFO: loaded from: classes4.dex */
public class g {
    static {
        com.netease.nimlib.c.b().getSharedPreferences("NIMSDK_Config_" + com.netease.nimlib.c.d(), 0).edit().clear().commit();
    }

    public static String a() {
        return d("k_android_id");
    }

    public static int b() {
        return b("k_reliable_type", y.a().b());
    }

    public static String c() {
        return d("k_nosdl");
    }

    public static String d() {
        return d("k_link");
    }

    public static String e() {
        return d("k_default_link");
    }

    public static IPVersion f() {
        return IPVersion.value(b("k_chosen_ip_version", com.netease.nimlib.push.net.lbs.a.f16018a.getValue()));
    }

    static SharedPreferences g() {
        return com.netease.nimlib.c.b().getSharedPreferences("NIMSDK_Config_NEW_" + com.netease.nimlib.c.d(), 0);
    }

    public static void a(int i) {
        a("k_reliable_type", i);
    }

    public static void b(String str) {
        a("k_link", str);
    }

    public static void c(String str) {
        a("k_default_link", str);
    }

    private static String d(String str) {
        try {
            String string = g().getString(str, null);
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            return new String(Base64.decode(string, 2));
        } catch (Exception e) {
            com.netease.nimlib.log.c.b.a.d("Pre", "error base 64", e);
            return null;
        }
    }

    public static void a(String str) {
        a("k_nosdl", str);
    }

    private static int b(String str, int i) {
        return g().getInt(str, i);
    }

    public static void a(IPVersion iPVersion) {
        if (iPVersion == null) {
            iPVersion = com.netease.nimlib.push.net.lbs.a.f16018a;
        }
        a("k_chosen_ip_version", iPVersion.getValue());
    }

    private static void a(String str, String str2) {
        try {
            SharedPreferences.Editor editorEdit = g().edit();
            if (str2 == null) {
                str2 = "";
            }
            editorEdit.putString(str, Base64.encodeToString(str2.getBytes(), 2));
            editorEdit.apply();
        } catch (Exception e) {
            com.netease.nimlib.log.c.b.a.d("Pre", "error base 64", e);
        }
    }

    private static void a(String str, int i) {
        SharedPreferences.Editor editorEdit = g().edit();
        editorEdit.putInt(str, i);
        editorEdit.apply();
    }
}
