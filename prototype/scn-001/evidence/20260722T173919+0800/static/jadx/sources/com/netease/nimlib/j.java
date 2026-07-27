package com.netease.nimlib;

/* JADX INFO: loaded from: classes4.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f15260a;

    public static boolean a() {
        return (f15260a & 1) != 0;
    }

    public static boolean b() {
        return (f15260a & 2) != 0;
    }

    public static void a(int i) {
        f15260a = i | f15260a;
    }
}
