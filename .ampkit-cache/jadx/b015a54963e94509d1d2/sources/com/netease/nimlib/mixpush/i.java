package com.netease.nimlib.mixpush;

import java.util.HashSet;

/* JADX INFO: loaded from: classes4.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final HashSet<String> f15466a;

    static {
        HashSet<String> hashSet = new HashSet<>();
        f15466a = hashSet;
        hashSet.add("nim");
    }

    public static HashSet<String> a() {
        return f15466a;
    }
}
