package com.umeng.crash;

import android.app.Application;
import android.content.Context;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes5.dex */
final class f {

    interface a {
        void a(String str, OutputStream outputStream) throws IOException;

        void a(String str, String str2);
    }

    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        a f18874a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f18875b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f18876c;
        boolean d;
        boolean e;
        boolean g;
        boolean h;
        boolean j;
        boolean l;
        boolean m;
        boolean q;
        boolean f = true;
        boolean i = true;
        boolean k = true;
        boolean n = true;
        boolean o = true;
        boolean p = true;

        b() {
        }
    }

    static synchronized int a(Context context, b bVar) {
        if (context == null) {
            return -1;
        }
        com.umeng.crash.a.a().f18859a = bVar;
        if ((bVar.f18875b || bVar.g || bVar.l) && (context instanceof Application)) {
            ((Application) context).registerActivityLifecycleCallbacks(e.a());
        }
        if (!bVar.f18875b) {
            return (!bVar.g || bVar.l) ? i.a().a(bVar) : 0;
        }
        d dVarA = d.a();
        dVarA.f18869a = bVar;
        dVarA.f18870b = Thread.getDefaultUncaughtExceptionHandler();
        try {
            Thread.setDefaultUncaughtExceptionHandler(dVarA);
        } catch (Throwable th) {
            UCrash.a().a("UCrash.Java", "setDefaultUncaughtExceptionHandler failed", th);
        }
        return (!bVar.g || bVar.l) ? i.a().a(bVar) : 0;
    }
}
