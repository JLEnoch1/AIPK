package com.netease.nimlib.qchat;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static AtomicInteger f16528a = new AtomicInteger(1);

    public static short a() {
        short sAddAndGet = (short) f16528a.addAndGet(1);
        if (sAddAndGet >= 2) {
            return sAddAndGet;
        }
        f16528a.set(2);
        return (short) 2;
    }
}
