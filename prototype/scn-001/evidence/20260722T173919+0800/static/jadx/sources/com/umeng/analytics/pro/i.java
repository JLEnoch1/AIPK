package com.umeng.analytics.pro;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
class i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static SQLiteOpenHelper f18518b;
    private static Context d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AtomicInteger f18519a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SQLiteDatabase f18520c;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final i f18521a = new i();

        private a() {
        }
    }

    public static i a(Context context) {
        if (d == null && context != null) {
            Context applicationContext = context.getApplicationContext();
            d = applicationContext;
            f18518b = h.a(applicationContext);
        }
        return a.f18521a;
    }

    public synchronized void b() {
        try {
            if (this.f18519a.decrementAndGet() == 0) {
                this.f18520c.close();
            }
        } catch (Throwable unused) {
        }
    }

    private i() {
        this.f18519a = new AtomicInteger();
    }

    public synchronized SQLiteDatabase a() {
        if (this.f18519a.incrementAndGet() == 1) {
            this.f18520c = f18518b.getWritableDatabase();
        }
        return this.f18520c;
    }
}
