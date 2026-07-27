package com.vivo.push.util;

import android.content.Context;

/* JADX INFO: loaded from: classes5.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f19161a = new n();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f19162b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f19163c;

    static {
        b();
    }

    public static boolean a() {
        return f19162b && f19163c;
    }

    private static void b() {
        f19162b = z.b("persist.sys.log.ctrl", "no").equals("yes");
    }

    public static int c(String str, String str2) {
        return f19161a.c(str, str2);
    }

    public static int d(String str, String str2) {
        return f19161a.d(str, str2);
    }

    public static int e(String str, String str2) {
        return f19161a.e(str, str2);
    }

    public static int b(String str, String str2) {
        return f19161a.b(str, str2);
    }

    public static void c(Context context, String str) {
        f19161a.c(context, str);
    }

    public static void a(boolean z) {
        b();
        f19163c = z;
    }

    public static int b(String str, String str2, Throwable th) {
        return f19161a.b(str, str2, th);
    }

    public static void b(Context context, String str) {
        f19161a.b(context, str);
    }

    public static int a(String str, String str2) {
        return f19161a.a(str, str2);
    }

    public static int a(String str, Throwable th) {
        return f19161a.a(str, th);
    }

    public static int a(String str, String str2, Throwable th) {
        return f19161a.a(str, str2, th);
    }

    public static String a(Throwable th) {
        return f19161a.a(th);
    }

    public static void a(Context context, String str) {
        f19161a.a(context, str);
    }
}
