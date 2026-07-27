package com.bytedance.embedapplog;

/* JADX INFO: loaded from: classes2.dex */
abstract class kt {
    private boolean cw;
    final f j;
    private volatile boolean r;
    private int xt = 0;

    kt(f fVar) {
        this.j = fVar;
    }

    final long ae() {
        boolean zCw;
        long j;
        long j2 = j();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.r) {
            this.r = false;
            j2 = 0;
        }
        if (j2 > 1000 + jCurrentTimeMillis) {
            return j2 - jCurrentTimeMillis;
        }
        try {
            zCw = cw();
        } catch (Exception e) {
            uc.xt(e);
            zCw = false;
        }
        if (zCw) {
            this.xt = 0;
            j = j() - System.currentTimeMillis();
        } else {
            long[] jArrXt = xt();
            int i = this.xt;
            this.xt = i + 1;
            j = jArrXt[i % jArrXt.length];
        }
        uc.r(r() + " worked:" + zCw + " " + j, null);
        return j;
    }

    abstract boolean cw();

    abstract long j();

    boolean m() {
        return this.cw;
    }

    abstract String r();

    void tl() {
        uc.j("setImmediately, " + r());
        this.r = true;
    }

    void up() {
        this.cw = true;
    }

    abstract long[] xt();
}
