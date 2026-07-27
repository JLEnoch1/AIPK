package com.xiaomi.push;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes5.dex */
class q implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ p f19697a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ String f971a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f19698b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f19699c;

    q(p pVar, String str, String str2, String str3) {
        this.f19697a = pVar;
        this.f971a = str;
        this.f19698b = str2;
        this.f19699c = str3;
    }

    @Override // java.lang.Runnable
    public void run() {
        SharedPreferences.Editor editorEdit = this.f19697a.f964a.getSharedPreferences(this.f971a, 4).edit();
        editorEdit.putString(this.f19698b, this.f19699c);
        editorEdit.commit();
    }
}
