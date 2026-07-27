package com.baidu.sec.privacy.b;

import android.content.Context;
import com.baidu.sec.privacy.c;

/* JADX INFO: loaded from: classes2.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Context f6112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f6113b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static com.baidu.sec.privacy.a f6114c;
    public static c d;
    public static boolean e;

    public static void a(Context context, String str, com.baidu.sec.privacy.a aVar) {
        f6114c = aVar;
        a(context, str);
    }

    public static com.baidu.sec.privacy.a b() {
        return f6114c;
    }

    public static c c() {
        return d;
    }

    public static boolean d() {
        return e;
    }

    public static void a(Context context, String str) {
        if (f6113b) {
            return;
        }
        try {
            e = false;
            a(context, str, false, null);
        } catch (Throwable th) {
            com.baidu.sec.privacy.f.c.a(th);
        }
    }

    public static void a(Context context, String str, boolean z, c cVar) {
        if (f6113b) {
            return;
        }
        try {
            f6113b = true;
            f6112a = context.getApplicationContext();
            d = cVar;
            e = z;
            com.baidu.sec.privacy.d.b.a(str, z, cVar);
            com.baidu.sec.privacy.d.a.b(str);
        } catch (Throwable th) {
            com.baidu.sec.privacy.f.c.a(th);
        }
    }

    public static a a(Context context) {
        return com.baidu.sec.privacy.e.a.a(context);
    }

    public static Context a() {
        return f6112a;
    }

    public static void a(boolean z) {
        try {
            com.baidu.sec.privacy.f.c.a(z);
        } catch (Throwable th) {
            com.baidu.sec.privacy.f.c.a(th);
        }
    }
}
