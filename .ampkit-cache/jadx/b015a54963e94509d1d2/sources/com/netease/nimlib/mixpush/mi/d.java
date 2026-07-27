package com.netease.nimlib.mixpush.mi;

import java.util.HashSet;

/* JADX INFO: loaded from: classes4.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final HashSet<String> f15496a;

    static {
        HashSet<String> hashSet = new HashSet<>();
        f15496a = hashSet;
        hashSet.add("nim");
        hashSet.add("notify_foreground");
    }

    public static HashSet<String> a() {
        return f15496a;
    }
}
