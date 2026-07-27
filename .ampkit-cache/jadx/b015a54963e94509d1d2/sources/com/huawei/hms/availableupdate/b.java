package com.huawei.hms.availableupdate;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f12157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12158b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f12159c;
    public int d;

    public void a(Context context, String str) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.huawei.hms.update.DOWNLOAD_RECORD" + str, 0);
        this.f12157a = sharedPreferences.getString("mUri", "");
        this.f12158b = sharedPreferences.getInt("mSize", 0);
        this.f12159c = sharedPreferences.getString("mHash", "");
        this.d = sharedPreferences.getInt("mReceived", 0);
    }

    public final void b(Context context, String str) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("com.huawei.hms.update.DOWNLOAD_RECORD" + str, 0).edit();
        editorEdit.putString("mUri", this.f12157a);
        editorEdit.putInt("mSize", this.f12158b);
        editorEdit.putString("mHash", this.f12159c);
        editorEdit.putInt("mReceived", this.d);
        editorEdit.commit();
    }

    public void a(String str, int i, String str2) {
        this.f12157a = str;
        this.f12158b = i;
        this.f12159c = str2;
        this.d = 0;
    }

    public int b() {
        return this.f12158b;
    }

    public boolean b(String str, int i, String str2) {
        String str3;
        String str4;
        return str != null && str2 != null && (str3 = this.f12157a) != null && str3.equals(str) && this.f12158b == i && (str4 = this.f12159c) != null && str4.equals(str2) && this.d <= this.f12158b;
    }

    public void a(Context context, int i, String str) {
        this.d = i;
        b(context, str);
    }

    public int a() {
        return this.d;
    }
}
