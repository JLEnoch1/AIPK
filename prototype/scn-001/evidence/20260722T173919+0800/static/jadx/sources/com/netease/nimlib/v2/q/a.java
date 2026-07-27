package com.netease.nimlib.v2.q;

import android.content.SharedPreferences;
import com.netease.nimlib.c;
import com.netease.nimlib.net.a.b.c.d;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f17526a;

    public a(String str) {
        this.f17526a = str;
    }

    public String a(String str, Long l) {
        return a().getString(str + "_tokens_" + l, null);
    }

    public void b(String str) {
        SharedPreferences.Editor editorEdit = a().edit();
        editorEdit.remove("fc/" + str);
        editorEdit.apply();
    }

    public d c(String str) {
        String string = a().getString("bo/" + str, null);
        if (string == null) {
            return null;
        }
        return d.h(string);
    }

    public void d(String str) {
        SharedPreferences.Editor editorEdit = a().edit();
        editorEdit.remove("bo/" + str);
        editorEdit.apply();
    }

    public void a(String str, Long l, String str2) {
        SharedPreferences.Editor editorEdit = a().edit();
        editorEdit.putString(str + "_tokens_" + l, str2);
        editorEdit.apply();
    }

    public String a(String str) {
        return a().getString("fc/" + str, null);
    }

    public void a(String str, String str2) {
        SharedPreferences.Editor editorEdit = a().edit();
        editorEdit.putString("fc/" + str, str2);
        editorEdit.apply();
    }

    public void a(String str, d dVar) {
        SharedPreferences.Editor editorEdit = a().edit();
        editorEdit.putString("bo/" + str, d.a(dVar));
        editorEdit.apply();
    }

    private SharedPreferences a() {
        return c.b().getSharedPreferences("NOS_Upload_Tk_" + this.f17526a, 0);
    }
}
