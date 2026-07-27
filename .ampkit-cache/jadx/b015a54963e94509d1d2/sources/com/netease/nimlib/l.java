package com.netease.nimlib;

import com.netease.nimlib.sdk.ModeCode;
import com.netease.nimlib.sdk.StatusCode;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static boolean f15298a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static String f15299b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static StatusCode f15300c = StatusCode.UNLOGIN;
    static ModeCode d = ModeCode.INIT;
    private static int e;
    private static int f;
    private static ArrayList<com.netease.nimlib.biz.f> g;

    public static boolean a() {
        return f15298a;
    }

    public static String b() {
        return f15299b;
    }

    public static synchronized StatusCode c() {
        return f15300c;
    }

    public static synchronized boolean d() {
        if (c.n()) {
            return com.netease.nimlib.v2.b.a().f() instanceof com.netease.nimlib.v2.a.c.b.c;
        }
        return c() == StatusCode.LOGINED;
    }

    public static ModeCode e() {
        return d;
    }

    public static int f() {
        return e;
    }

    public static int g() {
        return f;
    }

    public static ArrayList<com.netease.nimlib.biz.f> h() {
        return g;
    }

    public static void a(boolean z) {
        f15298a = z;
    }

    public static void b(int i) {
        f = i;
    }

    public static void a(String str) {
        f15299b = str;
    }

    public static synchronized void a(StatusCode statusCode) {
        com.netease.nimlib.log.c.b.a.c("SDKStateUI", "set status to " + statusCode);
        f15300c = statusCode;
    }

    public static synchronized void a(ModeCode modeCode) {
        d = modeCode;
        com.netease.nimlib.log.b.A("set sdk mode to " + modeCode);
    }

    public static void a(int i) {
        e = i;
    }

    public static void a(ArrayList<com.netease.nimlib.biz.f> arrayList) {
        g = arrayList;
    }
}
