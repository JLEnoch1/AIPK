package androidx.core.content;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import defpackage.e31;
import defpackage.k34;
import defpackage.pn1;

/* JADX INFO: loaded from: classes.dex */
public final class SharedPreferencesKt {
    @SuppressLint({"ApplySharedPref"})
    public static final void edit(SharedPreferences sharedPreferences, boolean z, e31<? super SharedPreferences.Editor, k34> e31Var) {
        pn1.f(sharedPreferences, "<this>");
        pn1.f(e31Var, com.umeng.ccg.a.z);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        pn1.e(editorEdit, "editor");
        e31Var.invoke(editorEdit);
        if (z) {
            editorEdit.commit();
        } else {
            editorEdit.apply();
        }
    }

    public static /* synthetic */ void edit$default(SharedPreferences sharedPreferences, boolean z, e31 e31Var, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        pn1.f(sharedPreferences, "<this>");
        pn1.f(e31Var, com.umeng.ccg.a.z);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        pn1.e(editorEdit, "editor");
        e31Var.invoke(editorEdit);
        if (z) {
            editorEdit.commit();
        } else {
            editorEdit.apply();
        }
    }
}
