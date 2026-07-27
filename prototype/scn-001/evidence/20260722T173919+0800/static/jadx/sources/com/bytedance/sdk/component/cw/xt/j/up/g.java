package com.bytedance.sdk.component.cw.xt.j.up;

import android.support.v4.media.session.PlaybackStateCompat;
import com.bytedance.sdk.component.cw.j.kt;
import com.bytedance.sdk.component.cw.j.mi;
import com.bytedance.sdk.component.cw.j.w;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class g {
    static final /* synthetic */ boolean g = true;
    final int cw;
    private final xt jy;
    private final List<com.bytedance.sdk.component.cw.xt.j.up.cw> oq;
    private List<com.bytedance.sdk.component.cw.xt.j.up.cw> qv;
    final ae r;
    final j up;
    private boolean vl;
    long xt;
    long j = 0;
    final cw m = new cw();
    final cw ae = new cw();
    com.bytedance.sdk.component.cw.xt.j.up.xt tl = null;

    class cw extends com.bytedance.sdk.component.cw.j.j {
        cw() {
        }

        @Override // com.bytedance.sdk.component.cw.j.j
        protected void m_() {
            g.this.xt(com.bytedance.sdk.component.cw.xt.j.up.xt.CANCEL);
        }

        public void tl() throws IOException {
            if (xt()) {
                throw xt((IOException) null);
            }
        }

        @Override // com.bytedance.sdk.component.cw.j.j
        protected IOException xt(IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }
    }

    g(int i, ae aeVar, boolean z, boolean z2, List<com.bytedance.sdk.component.cw.xt.j.up.cw> list) {
        if (aeVar == null) {
            throw new NullPointerException("connection == null");
        }
        if (list == null) {
            throw new NullPointerException("requestHeaders == null");
        }
        this.cw = i;
        this.r = aeVar;
        this.xt = aeVar.jy.r();
        xt xtVar = new xt(aeVar.vl.r());
        this.jy = xtVar;
        j jVar = new j();
        this.up = jVar;
        xtVar.xt = z2;
        jVar.xt = z;
        this.oq = list;
    }

    public mi ae() {
        return this.jy;
    }

    public boolean cw() {
        return this.r.xt == ((this.cw & 1) == 1);
    }

    void g() {
        boolean zXt;
        if (!g && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        synchronized (this) {
            this.jy.xt = true;
            zXt = xt();
            notifyAll();
        }
        if (zXt) {
            return;
        }
        this.r.xt(this.cw);
    }

    public int j() {
        return this.cw;
    }

    public kt m() {
        return this.ae;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    void oq() throws java.io.IOException {
        /*
            r2 = this;
            boolean r0 = com.bytedance.sdk.component.cw.xt.j.up.g.g
            if (r0 != 0) goto L11
            boolean r0 = java.lang.Thread.holdsLock(r2)
            if (r0 != 0) goto Lb
            goto L11
        Lb:
            java.lang.AssertionError r0 = new java.lang.AssertionError
            r0.<init>()
            throw r0
        L11:
            monitor-enter(r2)
            com.bytedance.sdk.component.cw.xt.j.up.g$xt r0 = r2.jy     // Catch: java.lang.Throwable -> L40
            boolean r1 = r0.xt     // Catch: java.lang.Throwable -> L40
            if (r1 != 0) goto L28
            boolean r0 = r0.j     // Catch: java.lang.Throwable -> L40
            if (r0 == 0) goto L28
            com.bytedance.sdk.component.cw.xt.j.up.g$j r0 = r2.up     // Catch: java.lang.Throwable -> L40
            boolean r1 = r0.xt     // Catch: java.lang.Throwable -> L40
            if (r1 != 0) goto L26
            boolean r0 = r0.j     // Catch: java.lang.Throwable -> L40
            if (r0 == 0) goto L28
        L26:
            r0 = 1
            goto L29
        L28:
            r0 = 0
        L29:
            boolean r1 = r2.xt()     // Catch: java.lang.Throwable -> L40
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L40
            if (r0 == 0) goto L36
            com.bytedance.sdk.component.cw.xt.j.up.xt r0 = com.bytedance.sdk.component.cw.xt.j.up.xt.CANCEL
            r2.j(r0)
            return
        L36:
            if (r1 != 0) goto L3f
            com.bytedance.sdk.component.cw.xt.j.up.ae r0 = r2.r
            int r1 = r2.cw
            r0.xt(r1)
        L3f:
            return
        L40:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L40
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.cw.xt.j.up.g.oq():void");
    }

    void qv() throws IOException {
        j jVar = this.up;
        if (jVar.j) {
            throw new IOException("stream closed");
        }
        if (jVar.xt) {
            throw new IOException("stream finished");
        }
        if (this.tl != null) {
            throw new az(this.tl);
        }
    }

    public synchronized List<com.bytedance.sdk.component.cw.xt.j.up.cw> r() throws IOException {
        List<com.bytedance.sdk.component.cw.xt.j.up.cw> list;
        if (!cw()) {
            throw new IllegalStateException("servers cannot read response headers");
        }
        this.m.j();
        while (this.qv == null && this.tl == null) {
            try {
                vl();
            } catch (Throwable th) {
                this.m.tl();
                throw th;
            }
        }
        this.m.tl();
        list = this.qv;
        if (list == null) {
            throw new az(this.tl);
        }
        this.qv = null;
        return list;
    }

    public w tl() {
        synchronized (this) {
            if (!this.vl && !cw()) {
                throw new IllegalStateException("reply before requesting the sink");
            }
        }
        return this.up;
    }

    public kt up() {
        return this.m;
    }

    void vl() throws InterruptedIOException {
        try {
            wait();
        } catch (InterruptedException unused) {
            throw new InterruptedIOException();
        }
    }

    public synchronized boolean xt() {
        if (this.tl != null) {
            return false;
        }
        xt xtVar = this.jy;
        if (xtVar.xt || xtVar.j) {
            j jVar = this.up;
            if (jVar.xt || jVar.j) {
                if (this.vl) {
                    return false;
                }
            }
        }
        return true;
    }

    public void j(com.bytedance.sdk.component.cw.xt.j.up.xt xtVar) throws IOException {
        if (r(xtVar)) {
            this.r.xt(this.cw, xtVar);
        }
    }

    synchronized void cw(com.bytedance.sdk.component.cw.xt.j.up.xt xtVar) {
        if (this.tl == null) {
            this.tl = xtVar;
            notifyAll();
        }
    }

    void j(List<com.bytedance.sdk.component.cw.xt.j.up.cw> list) {
        boolean zXt;
        if (!g && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        synchronized (this) {
            zXt = true;
            this.vl = true;
            if (this.qv == null) {
                this.qv = list;
                zXt = xt();
                notifyAll();
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(this.qv);
                arrayList.add(null);
                arrayList.addAll(list);
                this.qv = arrayList;
            }
        }
        if (zXt) {
            return;
        }
        this.r.xt(this.cw);
    }

    public void xt(com.bytedance.sdk.component.cw.xt.j.up.xt xtVar) {
        if (r(xtVar)) {
            this.r.j(this.cw, xtVar);
        }
    }

    private boolean r(com.bytedance.sdk.component.cw.xt.j.up.xt xtVar) {
        if (!g && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        synchronized (this) {
            if (this.tl != null) {
                return false;
            }
            if (this.jy.xt && this.up.xt) {
                return false;
            }
            this.tl = xtVar;
            notifyAll();
            this.r.xt(this.cw);
            return true;
        }
    }

    final class j implements w {
        static final /* synthetic */ boolean cw = true;
        boolean j;
        private final com.bytedance.sdk.component.cw.j.cw up = new com.bytedance.sdk.component.cw.j.cw();
        boolean xt;

        j() {
        }

        private void j(boolean z) throws IOException {
            g gVar;
            long jMin;
            g gVar2;
            synchronized (g.this) {
                g.this.ae.j();
                while (true) {
                    try {
                        gVar = g.this;
                        if (gVar.xt > 0 || this.xt || this.j || gVar.tl != null) {
                            break;
                        } else {
                            gVar.vl();
                        }
                    } finally {
                    }
                }
                gVar.ae.tl();
                g.this.qv();
                jMin = Math.min(g.this.xt, this.up.xt());
                gVar2 = g.this;
                gVar2.xt -= jMin;
            }
            gVar2.ae.j();
            try {
                g gVar3 = g.this;
                gVar3.r.j(gVar3.cw, z && jMin == this.up.xt(), this.up, jMin);
            } finally {
            }
        }

        @Override // com.bytedance.sdk.component.cw.j.w
        public void a_(com.bytedance.sdk.component.cw.j.cw cwVar, long j) throws IOException {
            if (!cw && Thread.holdsLock(g.this)) {
                throw new AssertionError();
            }
            this.up.a_(cwVar, j);
            while (this.up.xt() >= PlaybackStateCompat.ACTION_PREPARE) {
                j(false);
            }
        }

        @Override // com.bytedance.sdk.component.cw.j.w, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!cw && Thread.holdsLock(g.this)) {
                throw new AssertionError();
            }
            synchronized (g.this) {
                if (this.j) {
                    return;
                }
                if (!g.this.up.xt) {
                    if (this.up.xt() > 0) {
                        while (this.up.xt() > 0) {
                            j(true);
                        }
                    } else {
                        g gVar = g.this;
                        gVar.r.j(gVar.cw, true, (com.bytedance.sdk.component.cw.j.cw) null, 0L);
                    }
                }
                synchronized (g.this) {
                    this.j = true;
                }
                g.this.r.xt();
                g.this.oq();
            }
        }

        @Override // com.bytedance.sdk.component.cw.j.w, java.io.Flushable
        public void flush() throws IOException {
            if (!cw && Thread.holdsLock(g.this)) {
                throw new AssertionError();
            }
            synchronized (g.this) {
                g.this.qv();
            }
            while (this.up.xt() > 0) {
                j(false);
                g.this.r.xt();
            }
        }

        @Override // com.bytedance.sdk.component.cw.j.w
        public kt j() {
            return g.this.ae;
        }
    }

    void j(com.bytedance.sdk.component.cw.j.up upVar, int i) throws IOException {
        if (!g && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        this.jy.j(upVar, i);
    }

    private final class xt implements mi {
        static final /* synthetic */ boolean cw = true;
        private final long ae;
        boolean j;
        boolean xt;
        private final com.bytedance.sdk.component.cw.j.cw up = new com.bytedance.sdk.component.cw.j.cw();
        private final com.bytedance.sdk.component.cw.j.cw m = new com.bytedance.sdk.component.cw.j.cw();

        xt(long j) {
            this.ae = j;
        }

        private void cw() throws IOException {
            if (this.j) {
                throw new IOException("stream closed");
            }
            if (g.this.tl != null) {
                throw new az(g.this.tl);
            }
        }

        private void xt() throws IOException {
            g.this.m.j();
            while (this.m.xt() == 0 && !this.xt && !this.j) {
                try {
                    g gVar = g.this;
                    if (gVar.tl != null) {
                        break;
                    } else {
                        gVar.vl();
                    }
                } finally {
                    g.this.m.tl();
                }
            }
        }

        @Override // com.bytedance.sdk.component.cw.j.mi, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            synchronized (g.this) {
                this.j = true;
                this.m.w();
                g.this.notifyAll();
            }
            g.this.oq();
        }

        @Override // com.bytedance.sdk.component.cw.j.mi
        public long j(com.bytedance.sdk.component.cw.j.cw cwVar, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j)));
            }
            synchronized (g.this) {
                xt();
                cw();
                if (this.m.xt() == 0) {
                    return -1L;
                }
                com.bytedance.sdk.component.cw.j.cw cwVar2 = this.m;
                long j2 = cwVar2.j(cwVar, Math.min(j, cwVar2.xt()));
                g gVar = g.this;
                long j3 = gVar.j + j2;
                gVar.j = j3;
                if (j3 >= gVar.r.vl.r() / 2) {
                    g gVar2 = g.this;
                    gVar2.r.j(gVar2.cw, gVar2.j);
                    g.this.j = 0L;
                }
                synchronized (g.this.r) {
                    ae aeVar = g.this.r;
                    long j4 = aeVar.oq + j2;
                    aeVar.oq = j4;
                    if (j4 >= aeVar.vl.r() / 2) {
                        ae aeVar2 = g.this.r;
                        aeVar2.j(0, aeVar2.oq);
                        g.this.r.oq = 0L;
                    }
                }
                return j2;
            }
        }

        void j(com.bytedance.sdk.component.cw.j.up upVar, long j) throws IOException {
            boolean z;
            boolean z2;
            boolean z3;
            if (!cw && Thread.holdsLock(g.this)) {
                throw new AssertionError();
            }
            while (j > 0) {
                synchronized (g.this) {
                    z = this.xt;
                    z2 = true;
                    z3 = this.m.xt() + j > this.ae;
                }
                if (z3) {
                    upVar.tl(j);
                    g.this.xt(com.bytedance.sdk.component.cw.xt.j.up.xt.FLOW_CONTROL_ERROR);
                    return;
                }
                if (z) {
                    upVar.tl(j);
                    return;
                }
                long j2 = upVar.j(this.up, j);
                if (j2 != -1) {
                    j -= j2;
                    synchronized (g.this) {
                        if (this.m.xt() != 0) {
                            z2 = false;
                        }
                        this.m.j(this.up);
                        if (z2) {
                            g.this.notifyAll();
                        }
                    }
                } else {
                    throw new EOFException();
                }
            }
        }

        @Override // com.bytedance.sdk.component.cw.j.mi
        public kt j() {
            return g.this.m;
        }
    }

    void j(long j2) {
        this.xt += j2;
        if (j2 > 0) {
            notifyAll();
        }
    }
}
