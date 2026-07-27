package com.bytedance.sdk.component.adexpress.r;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class up {
    public static void j(com.bytedance.sdk.component.oq.g gVar, int i) {
        if (gVar == null) {
            return;
        }
        com.bytedance.sdk.component.adexpress.j.j.cw cwVarCw = com.bytedance.sdk.component.adexpress.j.j.j.j().cw();
        ExecutorService executorServiceWs = cwVarCw != null ? cwVarCw.ws() : null;
        if (executorServiceWs == null) {
            com.bytedance.sdk.component.oq.ae.j(gVar, i);
        } else {
            gVar.setPriority(i);
            executorServiceWs.execute(gVar);
        }
    }

    public static void xt(com.bytedance.sdk.component.oq.g gVar, int i) {
        if (gVar == null) {
            return;
        }
        com.bytedance.sdk.component.adexpress.j.j.cw cwVarCw = com.bytedance.sdk.component.adexpress.j.j.j.j().cw();
        ExecutorService executorServiceJy = cwVarCw != null ? cwVarCw.jy() : null;
        if (executorServiceJy == null) {
            com.bytedance.sdk.component.oq.ae.j(gVar);
        } else {
            gVar.setPriority(i);
            executorServiceJy.execute(gVar);
        }
    }

    public static ScheduledFuture j(Runnable runnable, long j, TimeUnit timeUnit) {
        return com.bytedance.sdk.component.oq.ae.r().schedule(runnable, j, timeUnit);
    }
}
