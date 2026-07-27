package com.netease.nimlib;

import com.netease.nimlib.sdk.StatusCode;

/* JADX INFO: loaded from: classes4.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static boolean f15289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static StatusCode f15290b = StatusCode.UNLOGIN;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f15291c;
    private static int d;
    private static int e;

    public static boolean a() {
        return f15291c;
    }

    public static boolean b() {
        return f15289a;
    }

    public static synchronized StatusCode c() {
        return f15290b;
    }

    public static int d() {
        return d;
    }

    public static int e() {
        return e;
    }

    public static void a(boolean z) {
        f15291c = z;
    }

    public static void b(boolean z) {
        f15289a = z;
    }

    public static synchronized void a(StatusCode statusCode) {
        com.netease.nimlib.log.c.b.a.c("SDKStatePush", "set status to " + statusCode);
        f15290b = statusCode;
    }

    public static void b(int i) {
        e = i;
    }

    public static void a(int i) {
        d = i;
    }
}
