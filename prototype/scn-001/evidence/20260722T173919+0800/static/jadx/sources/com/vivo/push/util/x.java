package com.vivo.push.util;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes5.dex */
public final class x implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f19169a = "SpCache";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f19170b = "com.vivo.push.cache";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SharedPreferences f19171c;

    @Override // com.vivo.push.util.d
    public final boolean a(Context context) {
        if (this.f19171c != null) {
            return true;
        }
        this.f19171c = context.getSharedPreferences(f19170b, 0);
        return true;
    }

    @Override // com.vivo.push.util.d
    public final void b(String str, String str2) {
        SharedPreferences.Editor editorEdit = this.f19171c.edit();
        if (editorEdit == null) {
            p.b(f19169a, "putString error by ".concat(String.valueOf(str)));
            return;
        }
        editorEdit.putString(str, str2);
        b.a(editorEdit);
        p.d(f19169a, "putString by ".concat(String.valueOf(str)));
    }

    @Override // com.vivo.push.util.d
    public final String a(String str, String str2) {
        String string = this.f19171c.getString(str, str2);
        p.d(f19169a, "getString " + str + " is " + string);
        return string;
    }

    public final void a() {
        SharedPreferences.Editor editorEdit = this.f19171c.edit();
        if (editorEdit != null) {
            editorEdit.clear();
            b.a(editorEdit);
        }
        p.d(f19169a, "system cache is cleared");
    }
}
