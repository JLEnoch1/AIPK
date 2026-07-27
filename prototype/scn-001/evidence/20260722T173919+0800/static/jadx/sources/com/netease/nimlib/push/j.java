package com.netease.nimlib.push;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static ArrayList<com.netease.nimlib.biz.f> f15968a;

    public static synchronized void a() {
        ArrayList<com.netease.nimlib.biz.f> arrayList = f15968a;
        boolean z = arrayList != null && arrayList.size() > 0;
        f15968a = null;
        if (z) {
            c();
        }
    }

    public static ArrayList<com.netease.nimlib.biz.f> b() {
        return f15968a;
    }

    private static synchronized void c(List<com.netease.nimlib.biz.f> list) {
        ArrayList<com.netease.nimlib.biz.f> arrayList = f15968a;
        if (arrayList == null) {
            return;
        }
        arrayList.removeAll(list);
        if (f15968a.size() == 0) {
            f15968a = null;
        }
    }

    public static synchronized void b(List<com.netease.nimlib.biz.f> list) {
        if (list == null) {
            return;
        }
        c(list);
        if (f15968a == null) {
            f15968a = new ArrayList<>();
        }
        f15968a.addAll(list);
        c();
    }

    public static synchronized void a(ArrayList<com.netease.nimlib.biz.f> arrayList) {
        f15968a = arrayList;
        c();
    }

    private static void c() {
        com.netease.nimlib.ipc.e.c();
    }

    public static synchronized void a(List<com.netease.nimlib.biz.f> list) {
        if (list == null) {
            return;
        }
        c(list);
        c();
    }
}
