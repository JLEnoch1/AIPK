package com.bytedance.j.cw.j.xt;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    private static volatile ThreadPoolExecutor cw;
    private static volatile j j;
    private static volatile ScheduledExecutorService r;
    private static volatile ThreadPoolExecutor xt;
    private static final ConcurrentHashMap<String, cw> up = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<String, cw> m = new ConcurrentHashMap<>();

    private j() {
        xt = up.j();
        cw = up.xt();
        r = up.cw();
    }

    public static j j() {
        if (j == null) {
            synchronized (j.class) {
                if (j == null) {
                    j = new j();
                }
            }
        }
        return j;
    }

    public void j(cw cwVar) {
        if (cwVar != null) {
            if (xt != null) {
                xt.execute(cwVar);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("param is not be null");
    }
}
