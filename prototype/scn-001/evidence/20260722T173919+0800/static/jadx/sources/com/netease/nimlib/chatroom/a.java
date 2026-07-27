package com.netease.nimlib.chatroom;

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
class a {
    static String a() {
        String strB = b();
        if (!TextUtils.isEmpty(strB) && a(strB)) {
            return strB;
        }
        String str = "nimanon_" + UUID.randomUUID().toString();
        b(str);
        return str;
    }

    private static String b() {
        return c("anonymous_account");
    }

    private static String c(String str) {
        return c().getString(str, null);
    }

    private static void b(String str) {
        a("anonymous_account", str);
    }

    private static SharedPreferences c() {
        return com.netease.nimlib.c.b().getSharedPreferences("NIMSDK_ROOM_CACHE_" + com.netease.nimlib.c.d(), 0);
    }

    static boolean a(String str) {
        return !TextUtils.isEmpty(str) && str.indexOf("nimanon_") == 0;
    }

    private static void a(String str, String str2) {
        SharedPreferences.Editor editorEdit = c().edit();
        editorEdit.putString(str, str2);
        editorEdit.apply();
    }
}
