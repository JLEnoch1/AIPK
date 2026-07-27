package com.ss.android.socialbase.downloader.oq;

import android.os.Process;
import com.bytedance.sdk.component.utils.vl;
import com.ss.android.socialbase.downloader.az.m;
import com.ss.android.socialbase.downloader.qv.av;
import java.io.InputStream;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes5.dex */
public class j implements xt {
    private com.ss.android.socialbase.downloader.qv.j ae;
    private int av;
    private volatile Future az;
    private final int cw;
    private com.ss.android.socialbase.downloader.qv.j g;
    private final InputStream j;
    private volatile boolean jy;
    private com.ss.android.socialbase.downloader.qv.j m;
    private com.ss.android.socialbase.downloader.qv.j oq;
    private com.ss.android.socialbase.downloader.qv.j qv;
    private com.ss.android.socialbase.downloader.qv.j tl;
    private volatile boolean vl;
    private volatile Throwable ws;
    private final int xt;
    private final Object r = new Object();
    private final Object up = new Object();
    private final Runnable i = new Runnable() { // from class: com.ss.android.socialbase.downloader.oq.j.1
        @Override // java.lang.Runnable
        public void run() {
            com.ss.android.socialbase.downloader.qv.j jVarR;
            Process.setThreadPriority(10);
            do {
                try {
                    jVarR = j.this.r();
                    jVarR.cw = j.this.j.read(jVarR.j);
                    j.this.cw(jVarR);
                } catch (Throwable th) {
                    try {
                        j.this.ws = th;
                        vl.j(th);
                        synchronized (j.this.up) {
                            j.this.jy = true;
                            j.this.up.notify();
                            m.j(j.this.j);
                            return;
                        }
                    } catch (Throwable th2) {
                        synchronized (j.this.up) {
                            j.this.jy = true;
                            j.this.up.notify();
                            m.j(j.this.j);
                            throw th2;
                        }
                    }
                }
            } while (jVarR.cw != -1);
            synchronized (j.this.up) {
                j.this.jy = true;
                j.this.up.notify();
            }
            m.j(j.this.j);
        }
    };

    public j(InputStream inputStream, int i, int i2) throws Throwable {
        this.j = inputStream;
        this.xt = i;
        if (i2 <= 0) {
            i2 = 1;
        } else if (i2 > 64) {
            i2 = 64;
        }
        this.cw = i2;
        cw();
    }

    private void m() throws com.ss.android.socialbase.downloader.up.j {
        Throwable th = this.ws;
        if (th != null) {
            if (th instanceof av) {
                throw new com.ss.android.socialbase.downloader.up.j(1068, "async reader closed!");
            }
            m.j(th, "async_read");
        }
        throw new com.ss.android.socialbase.downloader.up.j(1069, "async reader terminated!");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.ss.android.socialbase.downloader.qv.j r() throws av, InterruptedException {
        int i;
        com.ss.android.socialbase.downloader.qv.j jVar = this.tl;
        if (jVar != null) {
            if (this.vl) {
                throw new av("");
            }
            this.tl = jVar.r;
            jVar.r = null;
            return jVar;
        }
        synchronized (this.r) {
            if (this.vl) {
                throw new av("");
            }
            com.ss.android.socialbase.downloader.qv.j jVar2 = this.m;
            if (jVar2 == null && (i = this.av) < this.cw) {
                this.av = i + 1;
                return new com.ss.android.socialbase.downloader.qv.j(this.xt);
            }
            while (jVar2 == null) {
                this.r.wait();
                if (this.vl) {
                    throw new av("");
                }
                jVar2 = this.m;
            }
            this.tl = jVar2.r;
            this.ae = null;
            this.m = null;
            jVar2.r = null;
            return jVar2;
        }
    }

    private com.ss.android.socialbase.downloader.qv.j up() throws com.ss.android.socialbase.downloader.up.j, InterruptedException {
        com.ss.android.socialbase.downloader.qv.j jVar;
        com.ss.android.socialbase.downloader.qv.j jVar2 = this.qv;
        if (jVar2 != null) {
            this.qv = jVar2.r;
            jVar2.r = null;
            return jVar2;
        }
        synchronized (this.up) {
            jVar = this.g;
            if (jVar == null) {
                do {
                    if (this.jy) {
                        m();
                    }
                    this.up.wait();
                    jVar = this.g;
                } while (jVar == null);
            }
            this.qv = jVar.r;
            this.oq = null;
            this.g = null;
            jVar.r = null;
        }
        return jVar;
    }

    private void cw() throws Throwable {
        this.az = com.ss.android.socialbase.downloader.downloader.cw.av().submit(this.i);
    }

    @Override // com.ss.android.socialbase.downloader.oq.xt
    public void xt() {
        synchronized (this.r) {
            this.vl = true;
            this.r.notify();
        }
        Future future = this.az;
        if (future != null) {
            try {
                future.cancel(true);
            } catch (Throwable unused) {
            }
            this.az = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cw(com.ss.android.socialbase.downloader.qv.j jVar) {
        synchronized (this.up) {
            com.ss.android.socialbase.downloader.qv.j jVar2 = this.oq;
            if (jVar2 == null) {
                this.oq = jVar;
                this.g = jVar;
                this.up.notify();
            } else {
                jVar2.r = jVar;
                this.oq = jVar;
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.oq.xt
    public com.ss.android.socialbase.downloader.qv.j j() throws com.ss.android.socialbase.downloader.up.j, InterruptedException {
        return up();
    }

    @Override // com.ss.android.socialbase.downloader.oq.xt
    public void j(com.ss.android.socialbase.downloader.qv.j jVar) {
        xt(jVar);
    }

    private void xt(com.ss.android.socialbase.downloader.qv.j jVar) {
        synchronized (this.r) {
            com.ss.android.socialbase.downloader.qv.j jVar2 = this.ae;
            if (jVar2 == null) {
                this.ae = jVar;
                this.m = jVar;
                this.r.notify();
            } else {
                jVar2.r = jVar;
                this.ae = jVar;
            }
        }
    }
}
