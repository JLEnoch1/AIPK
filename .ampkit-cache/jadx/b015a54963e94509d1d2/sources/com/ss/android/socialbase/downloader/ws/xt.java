package com.ss.android.socialbase.downloader.ws;

import android.annotation.SuppressLint;
import android.os.Process;
import com.ss.android.socialbase.downloader.downloader.vl;
import com.ss.android.socialbase.downloader.g.g;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class xt implements Runnable {
    private static final String j = "xt";
    private final m ae;
    private com.ss.android.socialbase.downloader.ae.xt cw;
    private vl g;
    private com.ss.android.socialbase.downloader.ae.cw m;
    private volatile boolean oq;
    private volatile boolean qv;
    private com.ss.android.socialbase.downloader.downloader.up r;
    private g tl;
    private final com.ss.android.socialbase.downloader.ae.r up;
    private boolean vl;
    private com.ss.android.socialbase.downloader.ae.xt xt;

    public xt(com.ss.android.socialbase.downloader.ae.xt xtVar, com.ss.android.socialbase.downloader.ae.r rVar, m mVar) {
        this.vl = false;
        this.cw = xtVar;
        this.up = rVar;
        if (rVar != null) {
            this.m = rVar.j();
        }
        this.ae = mVar;
        this.g = com.ss.android.socialbase.downloader.downloader.cw.x();
        this.cw.j(this);
    }

    private String cw() {
        return this.m.ol();
    }

    private void r() {
        g gVar = this.tl;
        if (gVar != null) {
            gVar.r();
            this.tl = null;
        }
    }

    private boolean up() {
        return this.oq || this.qv;
    }

    public void j(long j2, long j3) {
        com.ss.android.socialbase.downloader.downloader.up upVar = this.r;
        if (upVar == null) {
            return;
        }
        upVar.j(j2, j3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0017, code lost:
    
        r3.xt.j(false);
     */
    @Override // java.lang.Runnable
    @SuppressLint({"DefaultLocale"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        Process.setThreadPriority(10);
        this.xt = this.cw;
        while (true) {
            try {
                this.xt.j(this);
                if (!j(this.xt)) {
                    break;
                }
                this.xt.j(false);
                if (up()) {
                    break;
                }
                this.xt = this.ae.j(this.xt.mi());
                if (up() || this.xt == null) {
                    break;
                }
                try {
                    Thread.sleep(50L);
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.vl.j(th);
                }
            } finally {
                com.ss.android.socialbase.downloader.ae.xt xtVar = this.xt;
                if (xtVar != null) {
                    xtVar.j(false);
                }
                r();
                this.ae.j(this);
            }
        }
    }

    public void xt() {
        this.qv = true;
        com.ss.android.socialbase.downloader.downloader.up upVar = this.r;
        if (upVar != null) {
            upVar.cw();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:220:0x00fa A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00fe A[Catch: all -> 0x01b1, j -> 0x01cd, TRY_ENTER, TryCatch #4 {j -> 0x01cd, blocks: (B:22:0x004e, B:26:0x0058, B:30:0x0063, B:62:0x00f4, B:66:0x00fe, B:68:0x0102, B:79:0x0130, B:51:0x00da), top: B:200:0x004e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean j(com.ss.android.socialbase.downloader.ae.xt xtVar) {
        com.ss.android.socialbase.downloader.ae.xt xtVarUp;
        boolean z;
        long j2;
        long j3;
        com.ss.android.socialbase.downloader.up.g gVarJ;
        Throwable th;
        g gVar;
        while (true) {
            if (!xtVar.r() || !xtVar.m() || (xtVarUp = xtVar.up()) == null || xtVarUp.mi() != xtVar.mi()) {
                xtVarUp = null;
            }
            com.ss.android.socialbase.downloader.ae.xt xtVar2 = xtVarUp;
            if (xtVar2 != null && xtVar2.g()) {
                return true;
            }
            long jWs = xtVar.ws();
            long jAv = xtVar.av();
            long jWs2 = xtVar.ws();
            if (xtVar2 != null) {
                jWs2 = xtVar2.ws();
                jWs = xtVar2.ws();
                jAv = xtVar2.av();
            }
            long j4 = jWs;
            long j5 = jAv;
            long j6 = 0;
            boolean z2 = false;
            try {
                try {
                    if (up()) {
                        return false;
                    }
                    String strCw = cw();
                    boolean z3 = this.tl != null;
                    this.vl = z3;
                    xtVar.xt(z3);
                    try {
                        try {
                            if (!this.vl) {
                                List<com.ss.android.socialbase.downloader.ae.up> listJ = com.ss.android.socialbase.downloader.az.m.j(this.m.uf(), this.m.u(), j4, j5);
                                listJ.add(new com.ss.android.socialbase.downloader.ae.up("Chunk-Index", String.valueOf(xtVar.mi())));
                                com.ss.android.socialbase.downloader.az.m.j(listJ, this.m);
                                com.ss.android.socialbase.downloader.az.m.xt(listJ, this.m);
                                this.tl = com.ss.android.socialbase.downloader.downloader.cw.j(this.m.az(), this.m.ed(), strCw, listJ);
                            }
                            try {
                                g gVar2 = this.tl;
                                if (gVar2 != null && this.ae != null) {
                                    try {
                                        int iXt = gVar2.xt();
                                        if (iXt < 200 || iXt >= 300) {
                                            this.ae.j(this.tl);
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        com.bytedance.sdk.component.utils.vl.j(th);
                                    }
                                }
                            } catch (com.ss.android.socialbase.downloader.up.j e) {
                                e = e;
                                j2 = jWs2;
                                z = false;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            if (up()) {
                                return true;
                            }
                            try {
                                com.ss.android.socialbase.downloader.az.m.j(th, "downloadChunkInner");
                            } catch (com.ss.android.socialbase.downloader.up.j e2) {
                                this.ae.xt(e2);
                            }
                            return z;
                        }
                    } catch (com.ss.android.socialbase.downloader.up.j e3) {
                        try {
                            throw e3;
                        } catch (Throwable th4) {
                            th = th4;
                            th = th;
                            gVar = this.tl;
                            if (gVar == null) {
                                throw th;
                            }
                            throw th;
                        }
                    } catch (Throwable th5) {
                        try {
                            com.ss.android.socialbase.downloader.az.m.j(th5, "ChunkRunnableConnection");
                            g gVar3 = this.tl;
                            if (gVar3 != null && this.ae != null) {
                                try {
                                    int iXt2 = gVar3.xt();
                                    if (iXt2 < 200 || iXt2 >= 300) {
                                        this.ae.j(this.tl);
                                    }
                                } catch (Throwable th6) {
                                    th = th6;
                                    com.bytedance.sdk.component.utils.vl.j(th);
                                }
                            }
                            if (!up()) {
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            th = th;
                            gVar = this.tl;
                            if (gVar == null && this.ae != null) {
                                try {
                                    int iXt3 = gVar.xt();
                                    if (iXt3 < 200 || iXt3 >= 300) {
                                        this.ae.j(this.tl);
                                        throw th;
                                    }
                                    throw th;
                                } catch (Throwable th8) {
                                    com.bytedance.sdk.component.utils.vl.j(th8);
                                    throw th;
                                }
                            }
                            throw th;
                        }
                        z2 = false;
                    }
                    if (!up()) {
                        return false;
                    }
                    g gVar4 = this.tl;
                    if (gVar4 != null) {
                        if (!this.vl) {
                            try {
                                int iXt4 = gVar4.xt();
                                if (!com.ss.android.socialbase.downloader.az.m.r(iXt4)) {
                                    throw new com.ss.android.socialbase.downloader.up.j(1002, String.format("Http response error , code is : %s ", String.valueOf(iXt4)));
                                }
                            } catch (com.ss.android.socialbase.downloader.up.j e4) {
                                throw e4;
                            } catch (Throwable th9) {
                                com.ss.android.socialbase.downloader.az.m.j(th9, "ChunkRunnableGetResponseCode");
                            }
                        }
                        z = false;
                        j2 = jWs2;
                        try {
                            this.r = new com.ss.android.socialbase.downloader.downloader.up(this.m, strCw, this.tl, xtVar, this.ae);
                            if (xtVar2 != null) {
                                long jCw = xtVar2.cw(false);
                                if (j5 != 0 && j5 >= j4) {
                                    jCw = (j5 - j4) + 1;
                                }
                                this.r.j(xtVar2.ws(), xtVar2.av(), jCw);
                            }
                            try {
                                this.r.r();
                                return true;
                            } catch (com.ss.android.socialbase.downloader.up.j e5) {
                                e = e5;
                                z2 = true;
                            }
                        } catch (com.ss.android.socialbase.downloader.up.j e6) {
                            e = e6;
                            z2 = false;
                        }
                    } else {
                        throw new com.ss.android.socialbase.downloader.up.j(1022, new IOException("download can't continue, chunk connection is null"));
                    }
                } catch (com.ss.android.socialbase.downloader.up.j e7) {
                    e = e7;
                    j2 = jWs2;
                    z = false;
                }
                z2 = false;
                try {
                    if (up()) {
                        return true;
                    }
                    if (com.ss.android.socialbase.downloader.az.m.xt(e)) {
                        this.ae.j(e, z);
                        return z;
                    }
                    if (this.ae.j(e)) {
                        if (com.ss.android.socialbase.downloader.az.m.j(e)) {
                            this.ae.j(e, true);
                            return z;
                        }
                        if (!z2) {
                            j3 = j6;
                        } else if (this.r != null) {
                            if (com.ss.android.socialbase.downloader.az.j.j(32)) {
                                j3 = this.r.j() - this.r.up();
                                if (j3 > 0) {
                                    j(xtVar, this.r.up());
                                } else if (j3 < 0) {
                                }
                            } else {
                                j6 = this.r.j() - j2;
                                j(xtVar, j2);
                            }
                            j3 = j6;
                        } else {
                            this.ae.xt(e);
                            return z;
                        }
                        if (com.ss.android.socialbase.downloader.az.j.j(16)) {
                            gVarJ = this.ae.j(xtVar, e, j3);
                        } else {
                            gVarJ = this.ae.j(e, j3);
                        }
                        if (gVarJ == com.ss.android.socialbase.downloader.up.g.RETURN) {
                            return z;
                        }
                        xtVar.xt(z);
                        r();
                    } else {
                        if (this.m.zs() && !this.m.qg() && this.m.kj() > 1 && com.ss.android.socialbase.downloader.az.m.j(e, this.m)) {
                            this.ae.cw(e);
                            return z;
                        }
                        this.ae.xt(e);
                        return z;
                    }
                } finally {
                    r();
                }
            } catch (Throwable th10) {
                th = th10;
                z = false;
            }
        }
    }

    public xt(com.ss.android.socialbase.downloader.ae.xt xtVar, com.ss.android.socialbase.downloader.ae.r rVar, g gVar, m mVar) {
        this(xtVar, rVar, mVar);
        this.tl = gVar;
    }

    private void j(com.ss.android.socialbase.downloader.ae.xt xtVar, long j2) {
        com.ss.android.socialbase.downloader.ae.xt xtVarUp = xtVar.r() ? xtVar.up() : xtVar;
        if (xtVarUp != null) {
            if (xtVarUp.tl()) {
                this.g.j(xtVarUp.qv(), xtVarUp.xt(), j2);
            }
            xtVarUp.xt(j2);
            this.g.j(xtVarUp.qv(), xtVarUp.mi(), xtVarUp.xt(), j2);
            return;
        }
        if (xtVar.r()) {
            this.g.j(xtVar.qv(), xtVar.mi(), j2);
        }
    }

    public void j() {
        this.oq = true;
        com.ss.android.socialbase.downloader.downloader.up upVar = this.r;
        if (upVar != null) {
            upVar.xt();
        }
    }
}
