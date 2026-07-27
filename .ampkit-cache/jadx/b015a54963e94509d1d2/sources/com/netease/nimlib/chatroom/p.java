package com.netease.nimlib.chatroom;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static AtomicInteger f15012a = new AtomicInteger(1);

    public static short a() {
        short sAddAndGet = (short) f15012a.addAndGet(1);
        if (sAddAndGet >= 2) {
            return sAddAndGet;
        }
        f15012a.set(2);
        return (short) 2;
    }
}
