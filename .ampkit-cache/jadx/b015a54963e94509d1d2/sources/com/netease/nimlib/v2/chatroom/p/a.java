package com.netease.nimlib.v2.chatroom.p;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f17081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SharedPreferences f17082b;

    public a(Context context, String str) {
        this.f17081a = str;
        this.f17082b = context.getSharedPreferences("V2Chatroom_Config_" + str, 0);
    }

    public void a(long j) {
        a("k_app_gray_invalid_time", j);
    }

    public boolean b() {
        return a("k_mix_store_enable", false);
    }

    public SharedPreferences c() {
        return this.f17082b;
    }

    public long a() {
        return a("k_app_gray_invalid_time");
    }

    public void b(boolean z) {
        b("k_abtest_interval_flag", z);
    }

    private void b(String str, boolean z) {
        SharedPreferences.Editor editorEdit = c().edit();
        editorEdit.putBoolean(str, z);
        editorEdit.apply();
    }

    public void a(boolean z) {
        b("k_mix_store_enable", z);
    }

    private boolean a(String str, boolean z) {
        return c().getBoolean(str, z);
    }

    private void a(String str, long j) {
        SharedPreferences.Editor editorEdit = c().edit();
        editorEdit.putLong(str, j);
        editorEdit.apply();
    }

    private long a(String str) {
        return c().getLong(str, 0L);
    }
}
