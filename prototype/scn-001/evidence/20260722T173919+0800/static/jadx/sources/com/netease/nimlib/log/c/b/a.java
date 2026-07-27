package com.netease.nimlib.log.c.b;

import android.text.TextUtils;
import anetwork.channel.util.RequestConstant;
import com.netease.nimlib.log.c.a;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static com.netease.nimlib.log.c.a f15389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f15390b;

    public static void N(String str) {
        c().a(Q("ui"), R(str));
    }

    public static void O(String str) {
        c().a(Q("core"), R(str));
    }

    public static void P(String str) {
        c().d(Q(RequestConstant.ENV_TEST), R(str));
    }

    protected static String Q(String str) {
        if (TextUtils.isEmpty(f15390b)) {
            return str;
        }
        return "[" + f15390b + "]" + str;
    }

    protected static String R(String str) {
        return str;
    }

    protected static void a(com.netease.nimlib.log.c.a aVar, String str, String str2, String str3, int i, int i2, int i3, boolean z, a.InterfaceC0554a interfaceC0554a) {
        f15389a = aVar;
        f15390b = str;
        aVar.a(str2, str3, i, i2, i3, z, interfaceC0554a);
    }

    public static void b() {
        com.netease.nimlib.log.c.a aVar = f15389a;
        if (aVar != null) {
            aVar.b();
        }
    }

    protected static com.netease.nimlib.log.c.a c() {
        com.netease.nimlib.log.c.a aVar = f15389a;
        return aVar == null ? com.netease.nimlib.log.c.a.a() : aVar;
    }

    public static void d(String str, String str2) {
        c().a(Q(str), R(str2));
    }

    public static void e(String str, String str2) {
        c().e(Q(str), R(str2));
    }

    public static void f(String str, String str2) {
        c().c(Q(str), R(str2));
    }

    protected static String g(String str, String str2) {
        return str + ": " + str2;
    }

    public static void d(String str, String str2, Throwable th) {
        c().c(Q(str), R(str2), th);
    }

    public static void e(String str, Throwable th) {
        c().e(Q(str), R(""), th);
    }

    public static void b(String str, String str2) {
        c().b(Q(str), R(str2));
    }

    public static void c(String str, String str2) {
        c().d(Q(str), R(str2));
    }

    public static void a(String str, String str2, Throwable th) {
        c().d(Q(str), R(str2), th);
    }

    public static void b(String str, String str2, Throwable th) {
        c().a(Q(str), R(str2), th);
    }

    public static void c(String str, String str2, Throwable th) {
        c().e(Q(str), R(str2), th);
    }
}
