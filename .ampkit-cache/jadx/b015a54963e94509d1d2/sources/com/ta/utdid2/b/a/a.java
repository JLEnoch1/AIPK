package com.ta.utdid2.b.a;

import android.content.Context;
import android.content.SharedPreferences;
import com.ta.a.c.f;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SharedPreferences f17885a;

    public a(Context context, String str, String str2) {
        this.f17885a = null;
        if (context == null) {
            return;
        }
        this.f17885a = context.getSharedPreferences(str2, 0);
    }

    public int a() {
        SharedPreferences sharedPreferences = this.f17885a;
        int i = sharedPreferences != null ? sharedPreferences.getInt("type", 0) : 0;
        f.m136a("PersistentConfiguration", "getTypeFromSp type", Integer.valueOf(i));
        return i;
    }

    public String k() {
        SharedPreferences sharedPreferences = this.f17885a;
        String string = sharedPreferences != null ? sharedPreferences.getString("UTDID2", "") : "";
        f.m136a("PersistentConfiguration", "getUtdidFromSp utdid", string);
        return string;
    }

    public void a(String str, int i) {
        if (this.f17885a != null) {
            f.m136a("PersistentConfiguration", "writeUtdidToSp utdid", str);
            SharedPreferences.Editor editorEdit = this.f17885a.edit();
            editorEdit.putString("UTDID2", str);
            editorEdit.putInt("type", i);
            if (this.f17885a.getLong("t2", 0L) == 0) {
                editorEdit.putLong("t2", System.currentTimeMillis());
            }
            try {
                editorEdit.commit();
            } catch (Exception unused) {
            }
        }
    }
}
