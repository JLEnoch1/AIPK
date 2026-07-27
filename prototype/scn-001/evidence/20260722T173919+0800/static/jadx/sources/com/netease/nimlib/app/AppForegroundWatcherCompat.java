package com.netease.nimlib.app;

import android.content.Context;
import com.netease.nimlib.a.b;

/* JADX INFO: loaded from: classes4.dex */
@b
public class AppForegroundWatcherCompat {

    public interface a {
        void a();

        void b();
    }

    public static void a(Context context) {
        if (d()) {
            com.netease.nimlib.app.a.a(context);
        }
    }

    public static void b(a aVar) {
        if (d()) {
            com.netease.nimlib.app.a.b(aVar);
        }
    }

    public static long c() {
        return com.netease.nimlib.app.a.d();
    }

    private static boolean d() {
        return true;
    }

    @b
    public static boolean isBackground() {
        if (d()) {
            return com.netease.nimlib.app.a.b();
        }
        return false;
    }

    public static void a(a aVar) {
        if (d()) {
            com.netease.nimlib.app.a.a(aVar);
        }
    }

    public static long b() {
        return com.netease.nimlib.app.a.c();
    }

    public static boolean a() {
        if (d()) {
            return com.netease.nimlib.app.a.a();
        }
        return false;
    }
}
