package com.baidu.location.b;

import android.location.Location;

/* JADX INFO: loaded from: classes.dex */
public class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static long f4151a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static com.baidu.location.f.a f4152b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Location f4153c;
    private static String d;
    private static String e;

    public static String a() {
        return d;
    }

    public static void a(long j) {
        f4151a = j;
    }

    public static void a(Location location) {
        f4153c = location;
    }

    public static void a(com.baidu.location.f.a aVar) {
        f4152b = aVar;
    }

    public static void a(String str) {
        d = str;
    }

    public static long b() {
        return f4151a;
    }

    public static void b(String str) {
        e = str;
    }

    public static com.baidu.location.f.a c() {
        return f4152b;
    }

    public static Location d() {
        return f4153c;
    }

    public static String e() {
        return e;
    }
}
