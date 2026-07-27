package com.bytedance.sdk.component.tl.xt.ae;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.bytedance.sdk.component.tl.j.up;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    private static int cw = 3000;
    private static volatile j r;
    private volatile HandlerThread j;
    private Looper up;
    private volatile Handler xt = null;

    private j(up upVar) {
        this.j = null;
        this.up = null;
        if (upVar != null && upVar.r() != null && upVar.r().az() != null) {
            this.up = upVar.r().az();
        } else {
            this.j = new HandlerThread("csj_ad_log", 10);
            this.j.start();
        }
    }

    public static j j(up upVar) {
        if (r == null) {
            synchronized (j.class) {
                if (r == null) {
                    r = new j(upVar);
                }
            }
        }
        return r;
    }

    public int xt() {
        if (cw <= 0) {
            cw = 3000;
        }
        return cw;
    }

    public Handler j() {
        if (this.up != null) {
            if (this.xt == null) {
                synchronized (j.class) {
                    if (this.xt == null) {
                        this.xt = new Handler(this.up);
                    }
                }
            }
        } else if (this.j != null && this.j.isAlive()) {
            if (this.xt == null) {
                synchronized (j.class) {
                    if (this.xt == null) {
                        this.xt = new Handler(this.j.getLooper());
                    }
                }
            }
        } else {
            synchronized (j.class) {
                if (this.j == null || !this.j.isAlive()) {
                    this.j = new HandlerThread("csj_init_handle", -1);
                    this.j.start();
                    this.xt = new Handler(this.j.getLooper());
                }
            }
        }
        return this.xt;
    }
}
