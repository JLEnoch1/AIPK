package com.bytedance.sdk.component.cw.xt.j.xt;

import com.bytedance.sdk.component.cw.xt.av;
import com.bytedance.sdk.component.cw.xt.j.up.az;
import com.bytedance.sdk.component.cw.xt.j.xt.m;
import com.bytedance.sdk.component.cw.xt.kt;
import com.bytedance.sdk.component.cw.xt.la;
import com.bytedance.sdk.component.cw.xt.oq;
import com.bytedance.sdk.component.cw.xt.v;
import java.io.IOException;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class ae {
    static final /* synthetic */ boolean r = true;
    private final oq ae;
    private com.bytedance.sdk.component.cw.xt.j.cw.cw az;
    public final av cw;
    private final m g;
    public final com.bytedance.sdk.component.cw.xt.j j;
    private boolean jy;
    private la m;
    private int oq;
    private cw qv;
    private final Object tl;
    private m.j up;
    private boolean vl;
    private boolean ws;
    public final com.bytedance.sdk.component.cw.xt.up xt;

    public static final class j extends WeakReference<ae> {
        public final Object j;

        j(ae aeVar, Object obj) {
            super(aeVar);
            this.j = obj;
        }
    }

    public ae(oq oqVar, com.bytedance.sdk.component.cw.xt.j jVar, com.bytedance.sdk.component.cw.xt.up upVar, av avVar, Object obj) throws IOException {
        this.ae = oqVar;
        this.j = jVar;
        this.xt = upVar;
        this.cw = avVar;
        this.g = new m(jVar, tl(), upVar, avVar);
        this.tl = obj;
    }

    private Socket ae() {
        if (!r && !Thread.holdsLock(this.ae)) {
            throw new AssertionError();
        }
        cw cwVar = this.qv;
        if (cwVar == null || !cwVar.j) {
            return null;
        }
        return j(false, false, true);
    }

    private r tl() {
        return com.bytedance.sdk.component.cw.xt.j.j.j.j(this.ae);
    }

    public void cw() {
        Socket socketJ;
        synchronized (this.ae) {
            socketJ = j(false, true, false);
        }
        com.bytedance.sdk.component.cw.xt.j.cw.j(socketJ);
    }

    public com.bytedance.sdk.component.cw.xt.j.cw.cw j(v vVar, kt.j jVar, boolean z) {
        try {
            com.bytedance.sdk.component.cw.xt.j.cw.cw cwVarJ = j(jVar.xt(), jVar.cw(), jVar.r(), vVar.w(), z).j(vVar, jVar, this);
            synchronized (this.ae) {
                this.az = cwVarJ;
            }
            return cwVarJ;
        } catch (IOException e) {
            throw new up(e);
        }
    }

    public boolean m() {
        if (this.m != null) {
            return true;
        }
        m.j jVar = this.up;
        return (jVar != null && jVar.j()) || this.g.j();
    }

    public void r() {
        Socket socketJ;
        synchronized (this.ae) {
            socketJ = j(true, false, false);
        }
        com.bytedance.sdk.component.cw.xt.j.cw.j(socketJ);
    }

    public String toString() {
        cw cwVarXt = xt();
        return cwVarXt != null ? cwVarXt.toString() : this.j.toString();
    }

    public void up() {
        com.bytedance.sdk.component.cw.xt.j.cw.cw cwVar;
        cw cwVar2;
        synchronized (this.ae) {
            this.ws = true;
            cwVar = this.az;
            cwVar2 = this.qv;
        }
        if (cwVar != null) {
            cwVar.cw();
        } else if (cwVar2 != null) {
            cwVar2.xt();
        }
    }

    public synchronized cw xt() {
        return this.qv;
    }

    private void xt(cw cwVar) {
        int size = cwVar.r.size();
        for (int i = 0; i < size; i++) {
            if (cwVar.r.get(i).get() == this) {
                cwVar.r.remove(i);
                return;
            }
        }
        throw new IllegalStateException();
    }

    private cw j(int i, int i2, int i3, boolean z, boolean z2) throws IOException {
        while (true) {
            cw cwVarJ = j(i, i2, i3, z);
            synchronized (this.ae) {
                if (cwVarJ.xt == 0) {
                    return cwVarJ;
                }
                if (cwVarJ.j(z2)) {
                    return cwVarJ;
                }
                r();
            }
        }
    }

    private cw j(int i, int i2, int i3, boolean z) throws IOException {
        Socket socketAe;
        cw cwVar;
        Socket socketJ;
        la laVarXt;
        boolean z2;
        boolean z3;
        m.j jVar;
        synchronized (this.ae) {
            if (!this.jy) {
                if (this.az == null) {
                    if (!this.ws) {
                        socketAe = ae();
                        cwVar = this.qv;
                        socketJ = null;
                        if (cwVar == null) {
                            cwVar = null;
                        }
                        if (cwVar == null) {
                            com.bytedance.sdk.component.cw.xt.j.j.j.j(this.ae, this.j, this, null);
                            cw cwVar2 = this.qv;
                            if (cwVar2 != null) {
                                cwVar = cwVar2;
                                z2 = true;
                                laVarXt = null;
                            } else {
                                laVarXt = this.m;
                            }
                        } else {
                            laVarXt = null;
                        }
                        z2 = false;
                    } else {
                        throw new IOException("Canceled");
                    }
                } else {
                    throw new IllegalStateException("codec != null");
                }
            } else {
                throw new IllegalStateException("released");
            }
        }
        com.bytedance.sdk.component.cw.xt.j.cw.j(socketAe);
        if (cwVar != null) {
            return cwVar;
        }
        if (laVarXt != null || ((jVar = this.up) != null && jVar.j())) {
            z3 = false;
        } else {
            this.up = this.g.xt();
            z3 = true;
        }
        synchronized (this.ae) {
            if (this.ws) {
                throw new IOException("Canceled");
            }
            if (z3) {
                List<la> listCw = this.up.cw();
                int size = listCw.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size) {
                        break;
                    }
                    la laVar = listCw.get(i4);
                    com.bytedance.sdk.component.cw.xt.j.j.j.j(this.ae, this.j, this, laVar);
                    cw cwVar3 = this.qv;
                    if (cwVar3 != null) {
                        this.m = laVar;
                        cwVar = cwVar3;
                        z2 = true;
                        break;
                    }
                    i4++;
                }
            }
            if (!z2) {
                if (laVarXt == null) {
                    laVarXt = this.up.xt();
                }
                this.m = laVarXt;
                this.oq = 0;
                cwVar = new cw(this.ae, laVarXt);
                j(cwVar, false);
            }
        }
        if (z2) {
            return cwVar;
        }
        cwVar.j(i, i2, i3, z, this.xt, this.cw);
        tl().xt(cwVar.j());
        synchronized (this.ae) {
            this.vl = true;
            com.bytedance.sdk.component.cw.xt.j.j.j.xt(this.ae, cwVar);
            if (cwVar.up()) {
                socketJ = com.bytedance.sdk.component.cw.xt.j.j.j.j(this.ae, this.j, this);
                cwVar = this.qv;
            }
        }
        com.bytedance.sdk.component.cw.xt.j.cw.j(socketJ);
        return cwVar;
    }

    public void j(boolean z, com.bytedance.sdk.component.cw.xt.j.cw.cw cwVar, long j2, IOException iOException) {
        Socket socketJ;
        synchronized (this.ae) {
            if (cwVar != null) {
                if (cwVar == this.az) {
                    if (!z) {
                        this.qv.xt++;
                    }
                    socketJ = j(z, false, true);
                }
            }
            throw new IllegalStateException("expected " + this.az + " but was " + cwVar);
        }
        com.bytedance.sdk.component.cw.xt.j.cw.j(socketJ);
        if (iOException != null) {
            this.cw.j(this.xt, iOException);
        }
    }

    public com.bytedance.sdk.component.cw.xt.j.cw.cw j() {
        com.bytedance.sdk.component.cw.xt.j.cw.cw cwVar;
        synchronized (this.ae) {
            cwVar = this.az;
        }
        return cwVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.net.Socket j(boolean r2, boolean r3, boolean r4) {
        /*
            r1 = this;
            boolean r0 = com.bytedance.sdk.component.cw.xt.j.xt.ae.r
            if (r0 != 0) goto L13
            com.bytedance.sdk.component.cw.xt.oq r0 = r1.ae
            boolean r0 = java.lang.Thread.holdsLock(r0)
            if (r0 == 0) goto Ld
            goto L13
        Ld:
            java.lang.AssertionError r2 = new java.lang.AssertionError
            r2.<init>()
            throw r2
        L13:
            r0 = 0
            if (r4 == 0) goto L18
            r1.az = r0
        L18:
            r4 = 1
            if (r3 == 0) goto L1d
            r1.jy = r4
        L1d:
            com.bytedance.sdk.component.cw.xt.j.xt.cw r3 = r1.qv
            if (r3 == 0) goto L5d
            if (r2 == 0) goto L25
            r3.j = r4
        L25:
            com.bytedance.sdk.component.cw.xt.j.cw.cw r2 = r1.az
            if (r2 != 0) goto L5d
            boolean r2 = r1.jy
            if (r2 != 0) goto L31
            boolean r2 = r3.j
            if (r2 == 0) goto L5d
        L31:
            r1.xt(r3)
            com.bytedance.sdk.component.cw.xt.j.xt.cw r2 = r1.qv
            java.util.List<java.lang.ref.Reference<com.bytedance.sdk.component.cw.xt.j.xt.ae>> r2 = r2.r
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L59
            com.bytedance.sdk.component.cw.xt.j.xt.cw r2 = r1.qv
            long r3 = java.lang.System.nanoTime()
            r2.up = r3
            com.bytedance.sdk.component.cw.xt.j.j r2 = com.bytedance.sdk.component.cw.xt.j.j.j
            com.bytedance.sdk.component.cw.xt.oq r3 = r1.ae
            com.bytedance.sdk.component.cw.xt.j.xt.cw r4 = r1.qv
            boolean r2 = r2.j(r3, r4)
            if (r2 == 0) goto L59
            com.bytedance.sdk.component.cw.xt.j.xt.cw r2 = r1.qv
            java.net.Socket r2 = r2.cw()
            goto L5a
        L59:
            r2 = r0
        L5a:
            r1.qv = r0
            r0 = r2
        L5d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.cw.xt.j.xt.ae.j(boolean, boolean, boolean):java.net.Socket");
    }

    public void j(IOException iOException) {
        boolean z;
        Socket socketJ;
        synchronized (this.ae) {
            if (iOException instanceof az) {
                com.bytedance.sdk.component.cw.xt.j.up.xt xtVar = ((az) iOException).j;
                com.bytedance.sdk.component.cw.xt.j.up.xt xtVar2 = com.bytedance.sdk.component.cw.xt.j.up.xt.REFUSED_STREAM;
                if (xtVar == xtVar2) {
                    this.oq++;
                }
                if (xtVar != xtVar2 || this.oq > 1) {
                    this.m = null;
                    z = true;
                }
                z = false;
            } else {
                cw cwVar = this.qv;
                if (cwVar != null && (!cwVar.up() || (iOException instanceof com.bytedance.sdk.component.cw.xt.j.up.j))) {
                    if (this.qv.xt == 0) {
                        la laVar = this.m;
                        if (laVar != null && iOException != null) {
                            this.g.j(laVar, iOException);
                        }
                        this.m = null;
                    }
                    z = true;
                }
                z = false;
            }
            socketJ = j(z, false, true);
        }
        com.bytedance.sdk.component.cw.xt.j.cw.j(socketJ);
    }

    public void j(cw cwVar, boolean z) {
        if (!r && !Thread.holdsLock(this.ae)) {
            throw new AssertionError();
        }
        if (this.qv == null) {
            this.qv = cwVar;
            this.vl = z;
            cwVar.r.add(new j(this, this.tl));
            return;
        }
        throw new IllegalStateException();
    }

    public Socket j(cw cwVar) {
        if (!r && !Thread.holdsLock(this.ae)) {
            throw new AssertionError();
        }
        if (this.az == null && this.qv.r.size() == 1) {
            Reference<ae> reference = this.qv.r.get(0);
            Socket socketJ = j(true, false, false);
            this.qv = cwVar;
            cwVar.r.add(reference);
            return socketJ;
        }
        throw new IllegalStateException();
    }
}
