package com.bykv.vk.component.ttvideo.utils;

import com.bytedance.sdk.component.oq.oq;
import com.bytedance.sdk.component.oq.r.r;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class EngineThreadPool {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static ThreadPoolExecutor f8047a;

    public static ExecutorService a() {
        if (f8047a == null) {
            synchronized (EngineThreadPool.class) {
                if (f8047a == null) {
                    r rVar = new r(5, 5, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new oq("EngineThreadPool"));
                    f8047a = rVar;
                    rVar.allowCoreThreadTimeOut(true);
                }
            }
        }
        return f8047a;
    }

    public static void setExcutorInstance(ThreadPoolExecutor threadPoolExecutor) {
        synchronized (EngineThreadPool.class) {
            f8047a = threadPoolExecutor;
        }
    }
}
