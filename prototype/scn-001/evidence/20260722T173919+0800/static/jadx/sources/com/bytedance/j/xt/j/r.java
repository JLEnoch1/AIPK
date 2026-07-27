package com.bytedance.j.xt.j;

import com.bytedance.android.live.base.api.push.model.PushUIConfig;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class r implements Runnable {
    private final cw xt;
    private volatile boolean cw = false;
    private Runnable r = new Runnable() { // from class: com.bytedance.j.xt.j.r.1
        @Override // java.lang.Runnable
        public void run() {
            r.this.cw = false;
        }
    };
    private long j = j();

    r(cw cwVar) {
        this.xt = cwVar;
        com.bytedance.j.xt.up.m.j(2L);
        com.bytedance.j.xt.up.up.j().j(4500L, this.r);
        com.bytedance.j.xt.up.up.j().j(PushUIConfig.dismissTime, this, 40, PushUIConfig.dismissTime);
    }

    private boolean xt() {
        File file = new File("/data/anr/traces.txt");
        return file.exists() && file.canRead();
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        int i;
        if (this.cw) {
            return;
        }
        if (xt()) {
            i = 200;
            str = "/data/anr/traces.txt";
        } else {
            str = null;
            i = 100;
        }
        if (this.xt.j(i, str, 25)) {
            this.cw = true;
        }
    }

    private long j() {
        File file = new File("/data/anr/traces.txt");
        if (file.exists()) {
            return file.lastModified();
        }
        return 0L;
    }
}
