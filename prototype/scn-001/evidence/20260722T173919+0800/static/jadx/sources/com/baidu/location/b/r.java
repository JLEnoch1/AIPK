package com.baidu.location.b;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes.dex */
public class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Object f4134a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static r f4135b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SharedPreferences f4136c;
    private SharedPreferences d = null;

    public r() {
        this.f4136c = null;
        if (com.baidu.location.f.getServiceContext() != null) {
            this.f4136c = a(com.baidu.location.f.getServiceContext());
        }
    }

    public static SharedPreferences a(Context context) {
        if (context == null) {
            return null;
        }
        try {
            return context.getSharedPreferences("MapCoreServicePreIA", 0);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static r a() {
        r rVar;
        synchronized (f4134a) {
            if (f4135b == null) {
                f4135b = new r();
            }
            rVar = f4135b;
        }
        return rVar;
    }

    public synchronized long a(String str, long j) {
        SharedPreferences sharedPreferences = this.f4136c;
        if (sharedPreferences != null) {
            try {
                j = sharedPreferences.getLong(str, j);
            } catch (Exception unused) {
            }
        }
        return j;
    }

    public synchronized String a(String str, String str2) {
        SharedPreferences sharedPreferences = this.f4136c;
        if (sharedPreferences != null) {
            try {
                str2 = sharedPreferences.getString(str, str2);
            } catch (Exception unused) {
            }
        }
        return str2;
    }

    public SharedPreferences b(Context context) {
        if (this.d == null && context != null) {
            try {
                this.d = context.getSharedPreferences("MapCoreServicePregck", 0);
            } catch (Exception e) {
                e.printStackTrace();
                this.d = null;
            }
        }
        return this.d;
    }

    public synchronized void b(String str, long j) {
        SharedPreferences sharedPreferences = this.f4136c;
        if (sharedPreferences != null) {
            try {
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putLong(str, j);
                editorEdit.commit();
            } catch (Exception unused) {
            }
        }
    }

    public synchronized void b(String str, String str2) {
        SharedPreferences sharedPreferences = this.f4136c;
        if (sharedPreferences != null) {
            try {
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putString(str, str2);
                editorEdit.commit();
            } catch (Exception unused) {
            }
        }
    }
}
