package com.netease.nimlib.ipc.cp.b;

import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import com.netease.nimlib.database.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class c implements b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f15238c = com.netease.nimlib.database.c.c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f15239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f15240b;

    protected c(Context context, String str) {
        this.f15239a = context;
        this.f15240b = str;
    }

    private static long d(String str, long j) {
        Cursor cursorB = null;
        try {
            try {
                cursorB = b().b(String.format("SELECT long_value FROM %s where key='%s'", f15238c, com.netease.nimlib.database.a.c.a(str)));
                if (cursorB != null && cursorB.moveToNext()) {
                    j = cursorB.getLong(0);
                }
            } catch (Exception e) {
                e.printStackTrace();
                if (cursorB != null && !cursorB.isClosed()) {
                }
            }
            return j;
        } finally {
            if (cursorB != null && !cursorB.isClosed()) {
                cursorB.close();
            }
        }
    }

    @Override // com.netease.nimlib.ipc.cp.b.b
    public String a(String str, String str2) {
        return a().getString(str, str2);
    }

    @Override // com.netease.nimlib.ipc.cp.b.b
    public boolean a(String str) {
        return true;
    }

    @Override // com.netease.nimlib.ipc.cp.b.b
    public void b(String str, boolean z) {
        a().edit().putBoolean(str, z).apply();
    }

    @Override // com.netease.nimlib.ipc.cp.b.b
    public int c(String str, String str2) {
        a().edit().putString(str, str2).apply();
        return 1;
    }

    private static boolean c(String str, long j) {
        String str2 = String.format("INSERT OR REPLACE INTO %s (%s) VALUES ('%s', '%s')", f15238c, "key, long_value", com.netease.nimlib.database.a.c.a(str), Long.valueOf(j));
        b().f();
        try {
            b().a(str2);
            b().h();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        } finally {
            b().g();
        }
    }

    @Override // com.netease.nimlib.ipc.cp.b.b
    public boolean a(String str, boolean z) {
        return a().getBoolean(str, z);
    }

    @Override // com.netease.nimlib.ipc.cp.b.b
    public void b(String str, int i) {
        a().edit().putInt(str, i).apply();
    }

    @Override // com.netease.nimlib.ipc.cp.b.b
    public int a(String str, int i) {
        return a().getInt(str, i);
    }

    @Override // com.netease.nimlib.ipc.cp.b.b
    public void b(String str, float f) {
        a().edit().putFloat(str, f).apply();
    }

    @Override // com.netease.nimlib.ipc.cp.b.b
    public float a(String str, float f) {
        return a().getFloat(str, f);
    }

    @Override // com.netease.nimlib.ipc.cp.b.b
    public void b(String str, long j) {
        if (c(str, j)) {
            a().edit().remove(str).apply();
        }
    }

    @Override // com.netease.nimlib.ipc.cp.b.b
    public long a(String str, long j) {
        long j2 = a().getLong(str, -1L);
        if (j2 == -1) {
            return d(str, -1L);
        }
        b(str, j2);
        return j2;
    }

    @Override // com.netease.nimlib.ipc.cp.b.b
    public void b(String str) {
        a().edit().remove(str).apply();
    }

    private static com.netease.nimlib.database.b b() {
        return f.a().f();
    }

    private SharedPreferences a() {
        return this.f15239a.getSharedPreferences(this.f15240b, 0);
    }
}
