package com.netease.nimlib.i;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static AtomicInteger f15203a = new AtomicInteger(0);

    public static int a() {
        return f15203a.incrementAndGet();
    }
}
