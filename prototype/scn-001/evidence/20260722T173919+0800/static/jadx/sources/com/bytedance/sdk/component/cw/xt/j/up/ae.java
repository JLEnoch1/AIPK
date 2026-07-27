package com.bytedance.sdk.component.cw.xt.j.up;

import android.os.SystemClock;
import com.bytedance.sdk.component.cw.xt.j.up.tl;
import java.io.Closeable;
import java.io.IOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class ae implements Closeable {
    static final ExecutorService j = new com.bytedance.sdk.component.oq.r.r(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), com.bytedance.sdk.component.cw.xt.j.cw.j("OkHttp Http2Connection", true));
    static final /* synthetic */ boolean mi = true;
    int ae;
    final oq av;
    final Socket az;
    final xt cw;
    private int f;
    final jy g;
    final cw i;
    final ws jy;
    private final ExecutorService kt;
    int m;
    long qv;
    private Map<Integer, vl> tj;
    boolean tl;
    final String up;
    final Set<Integer> w;
    boolean ws;
    final boolean xt;
    final Map<Integer, g> r = new LinkedHashMap();
    long oq = 0;
    ws vl = new ws();

    public static abstract class xt {
        public static final xt m = new xt() { // from class: com.bytedance.sdk.component.cw.xt.j.up.ae.xt.1
            @Override // com.bytedance.sdk.component.cw.xt.j.up.ae.xt
            public void j(g gVar) throws IOException {
                gVar.j(com.bytedance.sdk.component.cw.xt.j.up.xt.REFUSED_STREAM);
            }
        };

        public void j(ae aeVar) {
        }

        public abstract void j(g gVar) throws IOException;
    }

    ae(j jVar) {
        ws wsVar = new ws();
        this.jy = wsVar;
        this.ws = false;
        this.w = new LinkedHashSet();
        this.g = jVar.m;
        boolean z = jVar.ae;
        this.xt = z;
        this.cw = jVar.up;
        int i = z ? 1 : 2;
        this.ae = i;
        if (z) {
            this.ae = i + 2;
        }
        this.f = z ? 1 : 2;
        if (z) {
            this.vl.j(7, 16777216);
        }
        String str = jVar.xt;
        this.up = str;
        this.kt = new com.bytedance.sdk.component.oq.r.r(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), com.bytedance.sdk.component.cw.xt.j.cw.j(com.bytedance.sdk.component.cw.xt.j.cw.j("OkHttp %s Push Observer", str), true));
        wsVar.j(7, 65535);
        wsVar.j(5, 16384);
        this.qv = wsVar.r();
        this.az = jVar.j;
        this.av = new oq(jVar.r, z);
        this.i = new cw(new tl(jVar.cw, z));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        j(com.bytedance.sdk.component.cw.xt.j.up.xt.NO_ERROR, com.bytedance.sdk.component.cw.xt.j.up.xt.CANCEL);
    }

    synchronized vl cw(int i) {
        Map<Integer, vl> map = this.tj;
        if (map == null) {
            return null;
        }
        return map.remove(Integer.valueOf(i));
    }

    synchronized g j(int i) {
        return this.r.get(Integer.valueOf(i));
    }

    public synchronized boolean r() {
        return this.tl;
    }

    boolean r(int i) {
        return i != 0 && (i & 1) == 0;
    }

    synchronized g xt(int i) {
        g gVarRemove;
        gVarRemove = this.r.remove(Integer.valueOf(i));
        notifyAll();
        return gVarRemove;
    }

    public void cw() throws IOException {
        j(true);
    }

    public synchronized int j() {
        return this.jy.cw(Integer.MAX_VALUE);
    }

    void cw(final int i, final com.bytedance.sdk.component.cw.xt.j.up.xt xtVar) {
        this.kt.execute(new com.bytedance.sdk.component.cw.xt.j.xt("OkHttp %s Push Reset[%s]", new Object[]{this.up, Integer.valueOf(i)}) { // from class: com.bytedance.sdk.component.cw.xt.j.up.ae.7
            @Override // com.bytedance.sdk.component.cw.xt.j.xt
            public void cw() {
                synchronized (ae.this) {
                    ae.this.w.remove(Integer.valueOf(i));
                }
            }
        });
    }

    public g j(List<com.bytedance.sdk.component.cw.xt.j.up.cw> list, boolean z) throws IOException {
        return xt(0, list, z);
    }

    public static class j {
        boolean ae;
        com.bytedance.sdk.component.cw.j.up cw;
        Socket j;
        com.bytedance.sdk.component.cw.j.r r;
        String xt;
        xt up = xt.m;
        jy m = jy.j;

        public j(boolean z) {
            this.ae = z;
        }

        public j j(Socket socket, String str, com.bytedance.sdk.component.cw.j.up upVar, com.bytedance.sdk.component.cw.j.r rVar) {
            this.j = socket;
            this.xt = str;
            this.cw = upVar;
            this.r = rVar;
            return this;
        }

        public j j(xt xtVar) {
            this.up = xtVar;
            return this;
        }

        public ae j() {
            return new ae(this);
        }
    }

    private g xt(int i, List<com.bytedance.sdk.component.cw.xt.j.up.cw> list, boolean z) throws IOException {
        int i2;
        g gVar;
        boolean z2;
        boolean z3 = !z;
        synchronized (this.av) {
            synchronized (this) {
                if (!this.tl) {
                    i2 = this.ae;
                    this.ae = i2 + 2;
                    gVar = new g(i2, this, z3, false, list);
                    z2 = !z || this.qv == 0 || gVar.xt == 0;
                    if (gVar.xt()) {
                        this.r.put(Integer.valueOf(i2), gVar);
                    }
                } else {
                    throw new com.bytedance.sdk.component.cw.xt.j.up.j();
                }
            }
            if (i == 0) {
                this.av.j(z3, i2, i, list);
            } else if (!this.xt) {
                this.av.j(i, i2, list);
            } else {
                throw new IllegalArgumentException("client streams shouldn't have associated stream IDs");
            }
        }
        if (z2) {
            this.av.xt();
        }
        return gVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0030, code lost:
    
        r3 = java.lang.Math.min((int) java.lang.Math.min(r12, r3), r8.av.cw());
        r6 = r3;
        r8.qv -= r6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void j(int r9, boolean r10, com.bytedance.sdk.component.cw.j.cw r11, long r12) throws java.io.IOException {
        /*
            r8 = this;
            r0 = 0
            r1 = 0
            int r3 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r3 != 0) goto Ld
            com.bytedance.sdk.component.cw.xt.j.up.oq r12 = r8.av
            r12.j(r10, r9, r11, r0)
            return
        Ld:
            int r3 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r3 <= 0) goto L60
            monitor-enter(r8)
        L12:
            long r3 = r8.qv     // Catch: java.lang.Throwable -> L56 java.lang.InterruptedException -> L58
            int r5 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r5 > 0) goto L30
            java.util.Map<java.lang.Integer, com.bytedance.sdk.component.cw.xt.j.up.g> r3 = r8.r     // Catch: java.lang.Throwable -> L56 java.lang.InterruptedException -> L58
            java.lang.Integer r4 = java.lang.Integer.valueOf(r9)     // Catch: java.lang.Throwable -> L56 java.lang.InterruptedException -> L58
            boolean r3 = r3.containsKey(r4)     // Catch: java.lang.Throwable -> L56 java.lang.InterruptedException -> L58
            if (r3 == 0) goto L28
            r8.wait()     // Catch: java.lang.Throwable -> L56 java.lang.InterruptedException -> L58
            goto L12
        L28:
            java.io.IOException r9 = new java.io.IOException     // Catch: java.lang.Throwable -> L56 java.lang.InterruptedException -> L58
            java.lang.String r10 = "stream closed"
            r9.<init>(r10)     // Catch: java.lang.Throwable -> L56 java.lang.InterruptedException -> L58
            throw r9     // Catch: java.lang.Throwable -> L56 java.lang.InterruptedException -> L58
        L30:
            long r3 = java.lang.Math.min(r12, r3)     // Catch: java.lang.Throwable -> L56
            int r4 = (int) r3     // Catch: java.lang.Throwable -> L56
            com.bytedance.sdk.component.cw.xt.j.up.oq r3 = r8.av     // Catch: java.lang.Throwable -> L56
            int r3 = r3.cw()     // Catch: java.lang.Throwable -> L56
            int r3 = java.lang.Math.min(r4, r3)     // Catch: java.lang.Throwable -> L56
            long r4 = r8.qv     // Catch: java.lang.Throwable -> L56
            long r6 = (long) r3     // Catch: java.lang.Throwable -> L56
            long r4 = r4 - r6
            r8.qv = r4     // Catch: java.lang.Throwable -> L56
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L56
            long r12 = r12 - r6
            com.bytedance.sdk.component.cw.xt.j.up.oq r4 = r8.av
            if (r10 == 0) goto L51
            int r5 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r5 != 0) goto L51
            r5 = 1
            goto L52
        L51:
            r5 = 0
        L52:
            r4.j(r5, r9, r11, r3)
            goto Ld
        L56:
            r9 = move-exception
            goto L5e
        L58:
            java.io.InterruptedIOException r9 = new java.io.InterruptedIOException     // Catch: java.lang.Throwable -> L56
            r9.<init>()     // Catch: java.lang.Throwable -> L56
            throw r9     // Catch: java.lang.Throwable -> L56
        L5e:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L56
            throw r9
        L60:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.cw.xt.j.up.ae.j(int, boolean, com.bytedance.sdk.component.cw.j.cw, long):void");
    }

    class cw extends com.bytedance.sdk.component.cw.xt.j.xt implements tl.xt {
        final tl j;

        cw(tl tlVar) {
            super("OkHttp %s", ae.this.up);
            this.j = tlVar;
        }

        @Override // com.bytedance.sdk.component.cw.xt.j.xt
        protected void cw() throws Throwable {
            com.bytedance.sdk.component.cw.xt.j.up.xt xtVar;
            ae aeVar;
            com.bytedance.sdk.component.cw.xt.j.up.xt xtVar2 = com.bytedance.sdk.component.cw.xt.j.up.xt.INTERNAL_ERROR;
            try {
                try {
                    try {
                        this.j.j(this);
                        while (this.j.j(false, (tl.xt) this)) {
                        }
                        try {
                            ae.this.j(com.bytedance.sdk.component.cw.xt.j.up.xt.NO_ERROR, com.bytedance.sdk.component.cw.xt.j.up.xt.CANCEL);
                        } catch (IOException unused) {
                            xtVar = com.bytedance.sdk.component.cw.xt.j.up.xt.PROTOCOL_ERROR;
                            aeVar = ae.this;
                            aeVar.j(xtVar, xtVar);
                        } catch (NullPointerException unused2) {
                            xtVar = com.bytedance.sdk.component.cw.xt.j.up.xt.PROTOCOL_ERROR;
                            aeVar = ae.this;
                            aeVar.j(xtVar, xtVar);
                        }
                    } catch (Throwable th) {
                        th = th;
                        try {
                            ae.this.j(xtVar2, xtVar2);
                        } catch (Exception unused3) {
                        }
                        com.bytedance.sdk.component.cw.xt.j.cw.j(this.j);
                        throw th;
                    }
                } catch (IOException unused4) {
                } catch (NullPointerException unused5) {
                } catch (Throwable th2) {
                    th = th2;
                    ae.this.j(xtVar2, xtVar2);
                    com.bytedance.sdk.component.cw.xt.j.cw.j(this.j);
                    throw th;
                }
            } catch (Exception unused6) {
            }
            com.bytedance.sdk.component.cw.xt.j.cw.j(this.j);
        }

        @Override // com.bytedance.sdk.component.cw.xt.j.up.tl.xt
        public void j(boolean z, int i, com.bytedance.sdk.component.cw.j.up upVar, int i2) throws IOException {
            if (ae.this.r(i)) {
                ae.this.j(i, upVar, i2, z);
                return;
            }
            g gVarJ = ae.this.j(i);
            if (gVarJ == null) {
                ae.this.j(i, com.bytedance.sdk.component.cw.xt.j.up.xt.PROTOCOL_ERROR);
                upVar.tl(i2);
            } else {
                gVarJ.j(upVar, i2);
                if (z) {
                    gVarJ.g();
                }
            }
        }

        @Override // com.bytedance.sdk.component.cw.xt.j.up.tl.xt
        public void j(boolean z, int i, int i2, List<com.bytedance.sdk.component.cw.xt.j.up.cw> list) {
            if (ae.this.r(i)) {
                ae.this.j(i, list, z);
                return;
            }
            synchronized (ae.this) {
                g gVarJ = ae.this.j(i);
                if (gVarJ == null) {
                    ae aeVar = ae.this;
                    if (aeVar.tl) {
                        return;
                    }
                    if (i <= aeVar.m) {
                        return;
                    }
                    if (i % 2 == aeVar.ae % 2) {
                        return;
                    }
                    final g gVar = new g(i, ae.this, false, z, list);
                    ae aeVar2 = ae.this;
                    aeVar2.m = i;
                    aeVar2.r.put(Integer.valueOf(i), gVar);
                    try {
                        ae.j.execute(new com.bytedance.sdk.component.cw.xt.j.xt("OkHttp %s stream %d", new Object[]{ae.this.up, Integer.valueOf(i)}) { // from class: com.bytedance.sdk.component.cw.xt.j.up.ae.cw.1
                            @Override // com.bytedance.sdk.component.cw.xt.j.xt
                            public void cw() {
                                try {
                                    ae.this.cw.j(gVar);
                                } catch (IOException e) {
                                    com.bytedance.sdk.component.cw.xt.j.ae.up.xt().j(4, "Http2Connection.Listener failure for " + ae.this.up, e);
                                    try {
                                        gVar.j(com.bytedance.sdk.component.cw.xt.j.up.xt.PROTOCOL_ERROR);
                                    } catch (IOException unused) {
                                    }
                                }
                            }
                        });
                    } catch (Throwable unused) {
                    }
                    return;
                }
                gVarJ.j(list);
                if (z) {
                    gVarJ.g();
                }
            }
        }

        @Override // com.bytedance.sdk.component.cw.xt.j.up.tl.xt
        public void j(int i, com.bytedance.sdk.component.cw.xt.j.up.xt xtVar) {
            if (ae.this.r(i)) {
                ae.this.cw(i, xtVar);
                return;
            }
            g gVarXt = ae.this.xt(i);
            if (gVarXt != null) {
                gVarXt.cw(xtVar);
            }
        }

        @Override // com.bytedance.sdk.component.cw.xt.j.up.tl.xt
        public void j(boolean z, ws wsVar) {
            g[] gVarArr;
            long j;
            int i;
            synchronized (ae.this) {
                int iR = ae.this.jy.r();
                if (z) {
                    ae.this.jy.j();
                }
                ae.this.jy.j(wsVar);
                j(wsVar);
                int iR2 = ae.this.jy.r();
                gVarArr = null;
                if (iR2 == -1 || iR2 == iR) {
                    j = 0;
                } else {
                    j = iR2 - iR;
                    ae aeVar = ae.this;
                    if (!aeVar.ws) {
                        aeVar.j(j);
                        ae.this.ws = true;
                    }
                    if (!ae.this.r.isEmpty()) {
                        gVarArr = (g[]) ae.this.r.values().toArray(new g[ae.this.r.size()]);
                    }
                }
                try {
                    ae.j.execute(new com.bytedance.sdk.component.cw.xt.j.xt("OkHttp %s settings", ae.this.up) { // from class: com.bytedance.sdk.component.cw.xt.j.up.ae.cw.2
                        @Override // com.bytedance.sdk.component.cw.xt.j.xt
                        public void cw() {
                            ae aeVar2 = ae.this;
                            aeVar2.cw.j(aeVar2);
                        }
                    });
                } catch (Throwable unused) {
                }
            }
            if (gVarArr == null || j == 0) {
                return;
            }
            for (g gVar : gVarArr) {
                synchronized (gVar) {
                    gVar.j(j);
                }
            }
        }

        private void j(final ws wsVar) {
            try {
                ae.j.execute(new com.bytedance.sdk.component.cw.xt.j.xt("OkHttp %s ACK Settings", new Object[]{ae.this.up}) { // from class: com.bytedance.sdk.component.cw.xt.j.up.ae.cw.3
                    @Override // com.bytedance.sdk.component.cw.xt.j.xt
                    public void cw() {
                        try {
                            ae.this.av.j(wsVar);
                        } catch (IOException unused) {
                        }
                    }
                });
            } catch (Throwable unused) {
            }
        }

        @Override // com.bytedance.sdk.component.cw.xt.j.up.tl.xt
        public void j(boolean z, int i, int i2) {
            if (z) {
                vl vlVarCw = ae.this.cw(i);
                if (vlVarCw != null) {
                    vlVarCw.xt();
                    return;
                }
                return;
            }
            ae.this.j(true, i, i2, (vl) null);
        }

        @Override // com.bytedance.sdk.component.cw.xt.j.up.tl.xt
        public void j(int i, com.bytedance.sdk.component.cw.xt.j.up.xt xtVar, com.bytedance.sdk.component.cw.j.m mVar) {
            g[] gVarArr;
            synchronized (ae.this) {
                gVarArr = (g[]) ae.this.r.values().toArray(new g[ae.this.r.size()]);
                ae.this.tl = true;
            }
            for (g gVar : gVarArr) {
                if (gVar.j() > i && gVar.cw()) {
                    gVar.cw(com.bytedance.sdk.component.cw.xt.j.up.xt.REFUSED_STREAM);
                    ae.this.xt(gVar.j());
                }
            }
        }

        @Override // com.bytedance.sdk.component.cw.xt.j.up.tl.xt
        public void j(int i, long j) {
            if (i == 0) {
                synchronized (ae.this) {
                    ae aeVar = ae.this;
                    aeVar.qv += j;
                    aeVar.notifyAll();
                }
                return;
            }
            g gVarJ = ae.this.j(i);
            if (gVarJ != null) {
                synchronized (gVarJ) {
                    gVarJ.j(j);
                }
            }
        }

        @Override // com.bytedance.sdk.component.cw.xt.j.up.tl.xt
        public void j(int i, int i2, List<com.bytedance.sdk.component.cw.xt.j.up.cw> list) {
            ae.this.j(i2, list);
        }
    }

    void j(long j2) {
        this.qv += j2;
        if (j2 > 0) {
            notifyAll();
        }
    }

    void j(final int i, final com.bytedance.sdk.component.cw.xt.j.up.xt xtVar) {
        try {
            j.execute(new com.bytedance.sdk.component.cw.xt.j.xt("OkHttp %s stream %d", new Object[]{this.up, Integer.valueOf(i)}) { // from class: com.bytedance.sdk.component.cw.xt.j.up.ae.1
                @Override // com.bytedance.sdk.component.cw.xt.j.xt
                public void cw() {
                    try {
                        ae.this.xt(i, xtVar);
                    } catch (IOException unused) {
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }

    void j(final int i, final long j2) {
        try {
            j.execute(new com.bytedance.sdk.component.cw.xt.j.xt("OkHttp Window Update %s stream %d", new Object[]{this.up, Integer.valueOf(i)}) { // from class: com.bytedance.sdk.component.cw.xt.j.up.ae.2
                @Override // com.bytedance.sdk.component.cw.xt.j.xt
                public void cw() {
                    try {
                        ae.this.av.j(i, j2);
                    } catch (IOException unused) {
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }

    void j(final boolean z, final int i, final int i2, final vl vlVar) {
        try {
            j.execute(new com.bytedance.sdk.component.cw.xt.j.xt("OkHttp %s ping %08x%08x", new Object[]{this.up, Integer.valueOf(i), Integer.valueOf(i2)}) { // from class: com.bytedance.sdk.component.cw.xt.j.up.ae.3
                @Override // com.bytedance.sdk.component.cw.xt.j.xt
                public void cw() {
                    try {
                        ae.this.xt(z, i, i2, vlVar);
                    } catch (IOException unused) {
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }

    void xt(int i, com.bytedance.sdk.component.cw.xt.j.up.xt xtVar) throws IOException {
        this.av.j(i, xtVar);
    }

    public void j(com.bytedance.sdk.component.cw.xt.j.up.xt xtVar) throws IOException {
        synchronized (this.av) {
            synchronized (this) {
                if (this.tl) {
                    return;
                }
                this.tl = true;
                this.av.j(this.m, xtVar, com.bytedance.sdk.component.cw.xt.j.cw.j);
            }
        }
    }

    void xt(boolean z, int i, int i2, vl vlVar) throws IOException {
        synchronized (this.av) {
            if (vlVar != null) {
                vlVar.j();
                this.av.j(z, i, i2);
            } else {
                this.av.j(z, i, i2);
            }
        }
    }

    public void xt() throws IOException {
        this.av.xt();
    }

    void j(com.bytedance.sdk.component.cw.xt.j.up.xt xtVar, com.bytedance.sdk.component.cw.xt.j.up.xt xtVar2) throws IOException {
        g[] gVarArr;
        if (!mi && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        vl[] vlVarArr = null;
        try {
            j(xtVar);
            e = null;
        } catch (IOException e) {
            e = e;
        }
        synchronized (this) {
            if (this.r.isEmpty()) {
                gVarArr = null;
            } else {
                gVarArr = (g[]) this.r.values().toArray(new g[this.r.size()]);
                this.r.clear();
            }
            Map<Integer, vl> map = this.tj;
            if (map != null) {
                vl[] vlVarArr2 = (vl[]) map.values().toArray(new vl[this.tj.size()]);
                this.tj = null;
                vlVarArr = vlVarArr2;
            }
        }
        if (gVarArr != null) {
            for (g gVar : gVarArr) {
                try {
                    gVar.j(xtVar2);
                } catch (IOException e2) {
                    if (e != null) {
                        e = e2;
                    }
                }
            }
        }
        if (vlVarArr != null) {
            for (vl vlVar : vlVarArr) {
                vlVar.cw();
            }
        }
        try {
            this.av.close();
        } catch (IOException e3) {
            if (e == null) {
                e = e3;
            }
        }
        try {
            this.az.close();
        } catch (IOException e4) {
            e = e4;
        }
        if (e != null) {
            throw e;
        }
    }

    void j(boolean z) throws IOException {
        if (z) {
            this.av.j();
            this.av.xt(this.vl);
            if (this.vl.r() != 65535) {
                this.av.j(0, r5 - 65535);
            }
        }
        com.bytedance.sdk.component.oq.r.cw cwVar = new com.bytedance.sdk.component.oq.r.cw(this.i, "Http2Connection");
        cwVar.setName("csj_http2_connection" + SystemClock.uptimeMillis());
        cwVar.start();
    }

    void j(final int i, final List<com.bytedance.sdk.component.cw.xt.j.up.cw> list) {
        synchronized (this) {
            if (this.w.contains(Integer.valueOf(i))) {
                j(i, com.bytedance.sdk.component.cw.xt.j.up.xt.PROTOCOL_ERROR);
            } else {
                this.w.add(Integer.valueOf(i));
                this.kt.execute(new com.bytedance.sdk.component.cw.xt.j.xt("OkHttp %s Push Request[%s]", new Object[]{this.up, Integer.valueOf(i)}) { // from class: com.bytedance.sdk.component.cw.xt.j.up.ae.4
                    @Override // com.bytedance.sdk.component.cw.xt.j.xt
                    public void cw() {
                        if (ae.this.g.j(i, list)) {
                            try {
                                ae.this.av.j(i, com.bytedance.sdk.component.cw.xt.j.up.xt.CANCEL);
                                synchronized (ae.this) {
                                    ae.this.w.remove(Integer.valueOf(i));
                                }
                            } catch (IOException unused) {
                            }
                        }
                    }
                });
            }
        }
    }

    void j(final int i, final List<com.bytedance.sdk.component.cw.xt.j.up.cw> list, final boolean z) {
        this.kt.execute(new com.bytedance.sdk.component.cw.xt.j.xt("OkHttp %s Push Headers[%s]", new Object[]{this.up, Integer.valueOf(i)}) { // from class: com.bytedance.sdk.component.cw.xt.j.up.ae.5
            @Override // com.bytedance.sdk.component.cw.xt.j.xt
            public void cw() {
                boolean zJ = ae.this.g.j(i, list, z);
                if (zJ) {
                    try {
                        ae.this.av.j(i, com.bytedance.sdk.component.cw.xt.j.up.xt.CANCEL);
                    } catch (IOException unused) {
                        return;
                    }
                }
                if (!zJ && !z) {
                    return;
                }
                synchronized (ae.this) {
                    ae.this.w.remove(Integer.valueOf(i));
                }
            }
        });
    }

    void j(final int i, com.bytedance.sdk.component.cw.j.up upVar, final int i2, final boolean z) throws IOException {
        final com.bytedance.sdk.component.cw.j.cw cwVar = new com.bytedance.sdk.component.cw.j.cw();
        long j2 = i2;
        upVar.j(j2);
        upVar.j(cwVar, j2);
        if (cwVar.xt() == j2) {
            this.kt.execute(new com.bytedance.sdk.component.cw.xt.j.xt("OkHttp %s Push Data[%s]", new Object[]{this.up, Integer.valueOf(i)}) { // from class: com.bytedance.sdk.component.cw.xt.j.up.ae.6
                @Override // com.bytedance.sdk.component.cw.xt.j.xt
                public void cw() {
                    try {
                        boolean zJ = ae.this.g.j(i, cwVar, i2, z);
                        if (zJ) {
                            ae.this.av.j(i, com.bytedance.sdk.component.cw.xt.j.up.xt.CANCEL);
                        }
                        if (!zJ && !z) {
                            return;
                        }
                        synchronized (ae.this) {
                            ae.this.w.remove(Integer.valueOf(i));
                        }
                    } catch (IOException unused) {
                    }
                }
            });
            return;
        }
        throw new IOException(cwVar.xt() + " != " + i2);
    }
}
