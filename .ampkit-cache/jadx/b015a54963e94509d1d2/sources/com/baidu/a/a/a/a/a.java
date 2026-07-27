package com.baidu.a.a.a.a;

import android.content.Context;
import com.baidu.b.c;
import com.baidu.b.f;
import com.baidu.b.g;
import com.baidu.b.h;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile a f3659a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f3660b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private h f3661c;
    private g d;
    private c e;
    private h.a f;
    private h.a g;
    private long h;

    private a(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f3660b = applicationContext;
        this.e = new c();
        this.f3661c = new h(applicationContext, new com.baidu.b.e.a(applicationContext), this.e);
        this.d = new g(applicationContext, this.e);
    }

    private h.a a() {
        h.a aVar = this.g;
        if (aVar != null) {
            return aVar;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (Math.abs(jCurrentTimeMillis - this.h) > 3600000) {
            this.g = b();
            this.h = jCurrentTimeMillis;
        }
        h.a aVar2 = this.g;
        if (aVar2 != null) {
            return aVar2;
        }
        if (this.f == null) {
            this.g = d(null);
        }
        return this.g;
    }

    public static String a(Context context) {
        String strB;
        synchronized (a.class) {
            strB = b(context).a().b();
        }
        return strB;
    }

    public static void a(String str) {
        h.b(str);
    }

    static a b(Context context) {
        a aVar;
        synchronized (f.class) {
            if (f3659a == null) {
                f3659a = new a(context);
            }
            aVar = f3659a;
        }
        return aVar;
    }

    private h.a b() {
        return b((String) null);
    }

    private h.a b(String str) {
        h.a aVarA = this.f3661c.a();
        return aVarA == null ? c(str) : aVarA;
    }

    private h.a c(String str) {
        f fVarA = this.d.a(str);
        if (fVarA != null) {
            return this.f3661c.a(fVarA);
        }
        return null;
    }

    private h.a d(String str) {
        return this.f3661c.c(str);
    }
}
