package com.netease.nimlib.v2.n;

import android.content.SharedPreferences;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.netease.nimlib.c;
import com.netease.nimlib.e;

/* JADX INFO: loaded from: classes4.dex */
public class b {
    public static void a(String str, boolean z) {
        SharedPreferences.Editor editorEdit = a(str).edit();
        editorEdit.putBoolean("sqlcipher_reset", z);
        editorEdit.apply();
    }

    public static long b() {
        return b("sync_conversation_cursor");
    }

    public static SharedPreferences c() {
        return a(e.b());
    }

    private static boolean b(String str, boolean z) {
        return c().getBoolean(str, z);
    }

    private static long b(String str) {
        return c().getLong(str, 0L);
    }

    public static boolean a() {
        return b("sqlcipher_reset", false);
    }

    public static void a(long j) {
        a("sync_conversation_cursor", j);
    }

    private static void a(String str, long j) {
        SharedPreferences.Editor editorEdit = c().edit();
        editorEdit.putLong(str, j);
        editorEdit.apply();
    }

    public static SharedPreferences a(String str) {
        return c.b().getSharedPreferences("V2NIMSDK_Config_" + c.d() + HXBridgeUtil.UNDERLINE_STR + str, 0);
    }
}
