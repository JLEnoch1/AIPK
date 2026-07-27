package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes5.dex */
public class bt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile bt f19319a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f302a;

    private bt(Context context) {
        this.f302a = context;
    }

    public static bt a(Context context) {
        if (f19319a == null) {
            synchronized (bt.class) {
                if (f19319a == null) {
                    f19319a = new bt(context);
                }
            }
        }
        return f19319a;
    }

    public synchronized long a(String str, String str2, long j) {
        try {
        } catch (Throwable unused) {
            return j;
        }
        return this.f302a.getSharedPreferences(str, 4).getLong(str2, j);
    }

    public synchronized String a(String str, String str2, String str3) {
        try {
        } catch (Throwable unused) {
            return str3;
        }
        return this.f302a.getSharedPreferences(str, 4).getString(str2, str3);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized void m267a(String str, String str2, long j) {
        SharedPreferences.Editor editorEdit = this.f302a.getSharedPreferences(str, 4).edit();
        editorEdit.putLong(str2, j);
        editorEdit.commit();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized void m268a(String str, String str2, String str3) {
        SharedPreferences.Editor editorEdit = this.f302a.getSharedPreferences(str, 4).edit();
        editorEdit.putString(str2, str3);
        editorEdit.commit();
    }
}
