package com.ss.android.socialbase.downloader.g;

import android.net.TrafficStats;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
public class xt {
    private static long ae = -1;
    public static volatile boolean j = false;
    private static volatile xt tl = null;
    private static final String xt = "xt";
    private long m;
    private final vl cw = vl.j();
    private final AtomicInteger r = new AtomicInteger();
    private final j up = new j(com.ss.android.socialbase.downloader.ws.up.j());

    private class j extends Handler {
        public j(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 1) {
                return;
            }
            xt.this.m();
            sendEmptyMessageDelayed(1, 1000L);
        }

        public void j() {
            sendEmptyMessage(1);
        }

        public void xt() {
            removeMessages(1);
        }
    }

    private xt() {
    }

    public static xt j() {
        if (tl == null) {
            synchronized (xt.class) {
                if (tl == null) {
                    tl = new xt();
                }
            }
        }
        return tl;
    }

    public static long r() {
        return TrafficStats.getTotalRxBytes() - TrafficStats.getMobileRxBytes();
    }

    public static void up() {
        j = com.ss.android.socialbase.downloader.az.m.xt(com.ss.android.socialbase.downloader.downloader.cw.nd());
    }

    protected void ae() {
        m();
        ae = -1L;
    }

    public void cw() {
        try {
            com.ss.android.socialbase.downloader.m.j.cw(xt, "stopSampling: mSamplingCounter = " + this.r);
            if (this.r.decrementAndGet() == 0) {
                this.up.xt();
                ae();
            }
        } catch (Throwable unused) {
        }
    }

    protected void m() {
        try {
            up();
            long jR = j ? r() : TrafficStats.getMobileRxBytes();
            long j2 = ae;
            long j3 = jR - j2;
            if (j2 >= 0) {
                synchronized (this) {
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    this.cw.j(j3, jUptimeMillis - this.m);
                    this.m = jUptimeMillis;
                }
            }
            ae = jR;
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
    }

    public void xt() {
        try {
            com.ss.android.socialbase.downloader.m.j.cw(xt, "startSampling: mSamplingCounter = " + this.r);
            if (this.r.getAndIncrement() == 0) {
                this.up.j();
                this.m = SystemClock.uptimeMillis();
            }
        } catch (Throwable unused) {
        }
    }
}
