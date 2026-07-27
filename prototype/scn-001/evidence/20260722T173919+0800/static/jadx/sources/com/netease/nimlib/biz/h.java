package com.netease.nimlib.biz;

import com.netease.nimlib.sdk.ResponseCode;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static AtomicInteger f14851a = new AtomicInteger(1);

    public static short a(boolean z) {
        int iAddAndGet = f14851a.addAndGet(1);
        return (!z || iAddAndGet < 1000) ? (z || (iAddAndGet >= 1000 && iAddAndGet <= 32767)) ? (short) iAddAndGet : a(iAddAndGet, ResponseCode.RES_EXCEPTION, false) : a(iAddAndGet, (short) 2, true);
    }

    private static short a(int i, short s, boolean z) {
        return f14851a.compareAndSet(i, s) ? s : a(z);
    }
}
