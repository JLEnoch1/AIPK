package com.bytedance.sdk.openadsdk.core.ws;

import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;

/* JADX INFO: loaded from: classes3.dex */
public abstract class xt {
    private static volatile boolean j;
    private static volatile long xt;
    private final Queue<j> cw = new LinkedList();
    private Handler r;

    private static class j {
        private final long j;
        private final String xt;

        private j(long j, String str) {
            this.j = j;
            this.xt = str;
        }
    }

    protected xt() {
    }

    private synchronized boolean xt(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iXt = xt();
        long jCw = cw();
        if (this.cw.size() <= 0 || this.cw.size() < iXt) {
            this.cw.offer(new j(jCurrentTimeMillis, str));
        } else {
            long jAbs = Math.abs(jCurrentTimeMillis - this.cw.peek().j);
            if (jAbs <= jCw) {
                xt(jCw - jAbs);
                return true;
            }
            this.cw.poll();
            this.cw.offer(new j(jCurrentTimeMillis, str));
        }
        return false;
    }

    protected abstract long cw();

    public boolean r() {
        return j;
    }

    public synchronized String up() {
        String str;
        HashMap map = new HashMap();
        for (j jVar : this.cw) {
            if (map.containsKey(jVar.xt)) {
                map.put(jVar.xt, Integer.valueOf(((Integer) map.get(jVar.xt)).intValue() + 1));
            } else {
                map.put(jVar.xt, 1);
            }
        }
        str = "";
        int i = Integer.MIN_VALUE;
        for (String str2 : map.keySet()) {
            int iIntValue = ((Integer) map.get(str2)).intValue();
            if (i < iIntValue) {
                str = str2;
                i = iIntValue;
            }
        }
        return str;
    }

    protected abstract int xt();

    public synchronized boolean j(String str) {
        if (xt(str)) {
            j(true);
            j(xt);
        } else {
            j(false);
        }
        return j;
    }

    private void j(long j2) {
        if (this.r == null) {
            this.r = new Handler(Looper.getMainLooper());
        }
        this.r.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.ws.xt.1
            @Override // java.lang.Runnable
            public void run() {
                xt.this.j(false);
            }
        }, j2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void j(boolean z) {
        j = z;
    }

    private synchronized void xt(long j2) {
        xt = j2;
    }
}
