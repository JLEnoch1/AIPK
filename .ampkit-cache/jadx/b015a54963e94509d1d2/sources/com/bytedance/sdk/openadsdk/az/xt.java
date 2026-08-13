package com.bytedance.sdk.openadsdk.az;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;

/* JADX INFO: loaded from: classes3.dex */
public class xt {
    private int r;
    private tl xt;
    private ScheduledExecutorService j = null;
    private long cw = 0;

    public xt(tl tlVar, int i) {
        this.xt = tlVar;
        this.r = i;
    }

    public void j(long j) {
        this.cw = j;
    }

    public boolean xt() {
        ScheduledExecutorService scheduledExecutorService = this.j;
        if (scheduledExecutorService != null) {
            return scheduledExecutorService.isShutdown();
        }
        return true;
    }

    public void j(int i) {
        ScheduledExecutorService scheduledExecutorServiceJ = com.bytedance.sdk.component.oq.cw.j(1, new com.bytedance.sdk.component.oq.oq("/CrashMonitor"));
        this.j = scheduledExecutorServiceJ;
        scheduledExecutorServiceJ.scheduleAtFixedRate(new Runnable() { // from class: com.bytedance.sdk.openadsdk.az.xt.1
            @Override // java.lang.Runnable
            public void run() throws JSONException {
                System.currentTimeMillis();
                if (System.currentTimeMillis() - xt.this.cw > xt.this.r) {
                    xt.this.j.shutdown();
                    if (xt.this.xt != null) {
                        xt.this.xt.xt(0, "自动检测卡死");
                    }
                }
            }
        }, 0L, i, TimeUnit.MILLISECONDS);
    }

    public void j() {
        ScheduledExecutorService scheduledExecutorService = this.j;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdown();
        }
    }
}
