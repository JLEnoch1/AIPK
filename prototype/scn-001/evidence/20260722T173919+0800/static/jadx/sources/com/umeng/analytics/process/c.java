package com.umeng.analytics.process;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.umeng.commonsdk.service.UMGlobalContext;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static c f18600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ConcurrentHashMap<String, a> f18601b = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f18602c;

    private c() {
    }

    static c a(Context context) {
        if (f18600a == null) {
            synchronized (c.class) {
                if (f18600a == null) {
                    f18600a = new c();
                }
            }
        }
        c cVar = f18600a;
        cVar.f18602c = context;
        return cVar;
    }

    private a c(String str) {
        if (this.f18601b.get(str) != null) {
            return this.f18601b.get(str);
        }
        a aVarA = a.a(this.f18602c, str);
        this.f18601b.put(str, aVarA);
        return aVarA;
    }

    synchronized void b(String str) {
        c(str).b();
    }

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private AtomicInteger f18603a = new AtomicInteger();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private SQLiteOpenHelper f18604b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private SQLiteDatabase f18605c;

        private a() {
        }

        static a a(Context context, String str) {
            Context appContext = UMGlobalContext.getAppContext(context);
            a aVar = new a();
            aVar.f18604b = b.a(appContext, str);
            return aVar;
        }

        synchronized void b() {
            try {
                if (this.f18603a.decrementAndGet() == 0) {
                    this.f18605c.close();
                }
            } catch (Throwable unused) {
            }
        }

        synchronized SQLiteDatabase a() {
            if (this.f18603a.incrementAndGet() == 1) {
                this.f18605c = this.f18604b.getWritableDatabase();
            }
            return this.f18605c;
        }
    }

    synchronized SQLiteDatabase a(String str) {
        return c(str).a();
    }
}
