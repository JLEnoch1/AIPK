package com.bytedance.sdk.component.m.j;

import com.bytedance.sdk.component.oq.r.r;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class cw {
    private static final TimeUnit j = TimeUnit.SECONDS;

    public static ExecutorService j() {
        r rVar = new r(1, 2, 30L, j, new LinkedBlockingQueue(), new j("default"));
        rVar.allowCoreThreadTimeOut(true);
        return rVar;
    }
}
