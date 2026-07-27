package com.ss.android.socialbase.downloader.qv;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes5.dex */
class xt implements cw, r, up {
    private j ae;
    private j g;
    private final int j;
    private j m;
    private volatile boolean oq;
    private int qv;
    private j tl;
    private j up;
    private final int xt;
    private final Object cw = new Object();
    private final Object r = new Object();

    xt(int i, int i2) {
        i = i < 64 ? 64 : i;
        i2 = i2 < 8192 ? 8192 : i2;
        this.j = i;
        this.xt = i2;
    }

    public void cw() {
        this.oq = true;
        synchronized (this.cw) {
            this.cw.notifyAll();
        }
        synchronized (this.r) {
            this.r.notifyAll();
        }
    }

    @Override // com.ss.android.socialbase.downloader.qv.r
    @NonNull
    public j j() throws av, InterruptedException {
        j jVar;
        j jVar2 = this.g;
        if (jVar2 != null) {
            this.g = jVar2.r;
            jVar2.r = null;
            return jVar2;
        }
        synchronized (this.r) {
            jVar = this.ae;
            while (jVar == null) {
                if (this.oq) {
                    throw new av("read");
                }
                this.r.wait();
                jVar = this.ae;
            }
            this.g = jVar.r;
            this.tl = null;
            this.ae = null;
            jVar.r = null;
        }
        return jVar;
    }

    @Override // com.ss.android.socialbase.downloader.qv.cw
    @NonNull
    public j xt() throws av, InterruptedException {
        synchronized (this.cw) {
            if (this.oq) {
                throw new av("obtain");
            }
            j jVar = this.up;
            if (jVar == null) {
                int i = this.qv;
                if (i < this.j) {
                    this.qv = i + 1;
                    return new j(this.xt);
                }
                do {
                    this.cw.wait();
                    if (this.oq) {
                        throw new av("obtain");
                    }
                    jVar = this.up;
                } while (jVar == null);
            }
            this.up = jVar.r;
            if (jVar == this.m) {
                this.m = null;
            }
            jVar.r = null;
            return jVar;
        }
    }

    @Override // com.ss.android.socialbase.downloader.qv.cw
    public void j(@NonNull j jVar) {
        synchronized (this.cw) {
            j jVar2 = this.m;
            if (jVar2 == null) {
                this.m = jVar;
                this.up = jVar;
            } else {
                jVar2.r = jVar;
                this.m = jVar;
            }
            this.cw.notify();
        }
    }

    @Override // com.ss.android.socialbase.downloader.qv.up
    public void xt(@NonNull j jVar) {
        synchronized (this.r) {
            j jVar2 = this.tl;
            if (jVar2 == null) {
                this.tl = jVar;
                this.ae = jVar;
                this.r.notify();
            } else {
                jVar2.r = jVar;
                this.tl = jVar;
            }
        }
    }
}
