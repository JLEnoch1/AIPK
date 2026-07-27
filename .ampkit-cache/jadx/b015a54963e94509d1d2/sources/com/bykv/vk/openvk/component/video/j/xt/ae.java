package com.bykv.vk.openvk.component.video.j.xt;

import android.os.SystemClock;
import android.util.Log;
import anet.channel.request.Request;
import com.bykv.vk.openvk.component.video.j.xt.g;
import com.bykv.vk.openvk.component.video.j.xt.tl;
import com.bykv.vk.openvk.component.video.j.xt.vl;
import com.bykv.vk.openvk.component.video.j.xt.xt;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.SocketTimeoutException;

/* JADX INFO: loaded from: classes2.dex */
class ae extends com.bykv.vk.openvk.component.video.j.xt.j {
    private volatile com.bykv.vk.openvk.component.video.j.xt.xt av;
    private final r az;
    private volatile boolean i;
    private final Socket jy;
    private final cw ws;

    public interface cw {
        void j(ae aeVar);

        void xt(ae aeVar);
    }

    private static class xt {
        private boolean cw;
        private final OutputStream j;
        private int xt;

        xt(OutputStream outputStream, int i) {
            this.j = outputStream;
            this.xt = i;
        }

        boolean j() {
            return this.cw;
        }

        void xt(byte[] bArr, int i, int i2) throws com.bykv.vk.openvk.component.video.j.xt.cw.r {
            try {
                this.j.write(bArr, i, i2);
                this.xt += i2;
            } catch (IOException e) {
                throw new com.bykv.vk.openvk.component.video.j.xt.cw.r(e);
            }
        }

        void j(byte[] bArr, int i, int i2) throws com.bykv.vk.openvk.component.video.j.xt.cw.r {
            if (this.cw) {
                return;
            }
            try {
                this.j.write(bArr, i, i2);
                this.cw = true;
            } catch (IOException e) {
                throw new com.bykv.vk.openvk.component.video.j.xt.cw.r(e);
            }
        }

        int xt() {
            return this.xt;
        }
    }

    ae(j jVar) {
        super(jVar.j, jVar.xt);
        this.i = true;
        this.jy = jVar.cw;
        this.ws = jVar.r;
        this.az = r.cw();
    }

    private void cw(xt xtVar, vl.j jVar) throws Throwable {
        if (this.i) {
            File fileCw = this.j.cw(this.tl);
            long length = fileCw.length();
            com.bykv.vk.openvk.component.video.j.xt.xt.j jVarQuery = this.xt.query(this.tl, this.g.cw.j);
            int iXt = xtVar.xt();
            if (length > xtVar.xt()) {
                if (up.cw) {
                    com.bytedance.sdk.component.utils.vl.j("TAG_PROXY_ProxyTask", "cache hit, remainSize: " + (length - ((long) iXt)));
                }
                j(jVarQuery, fileCw, xtVar, jVar);
                return;
            }
        }
        r(xtVar, jVar);
    }

    private void g() {
        com.bykv.vk.openvk.component.video.j.xt.xt xtVar = this.av;
        this.av = null;
        if (xtVar != null) {
            xtVar.j();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11, types: [com.bykv.vk.openvk.component.video.j.xt.tl] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r2v40 */
    /* JADX WARN: Type inference failed for: r2v41 */
    /* JADX WARN: Type inference failed for: r2v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [com.bykv.vk.openvk.component.video.j.xt.tl] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    private void r(xt xtVar, vl.j jVar) throws Throwable {
        String strJ;
        int i;
        byte[] bArr;
        InputStream inputStreamR;
        int i2;
        ?? r2;
        tl tlVar;
        tl tlVar2;
        g();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int iXt = xtVar.xt();
        com.bykv.vk.openvk.component.video.j.xt.up.j jVarJ = j(jVar, iXt, this.g.cw.up, "GET");
        if (jVarJ == null) {
            return;
        }
        ?? r5 = 0;
        r5 = 0;
        int i3 = 0;
        try {
            strJ = com.bykv.vk.openvk.component.video.j.cw.j.j(jVarJ, false, true);
        } catch (Throwable th) {
            th = th;
        }
        if (strJ != null) {
            throw new com.bykv.vk.openvk.component.video.j.xt.cw.cw(strJ + ", rawKey: " + this.ae + ", url: " + jVar);
        }
        com.bykv.vk.openvk.component.video.j.xt.xt.j jVarQuery = this.xt.query(this.tl, m());
        int iJ = com.bykv.vk.openvk.component.video.j.cw.j.j(jVarJ);
        if (jVarQuery != null && jVarQuery.cw != iJ) {
            if (up.cw) {
                com.bytedance.sdk.component.utils.vl.r("TAG_PROXY_ProxyTask", "Content-Length not match, old: " + jVarQuery.cw + ", " + iJ + ", key: " + this.tl);
            }
            throw new com.bykv.vk.openvk.component.video.j.xt.cw.xt("Content-Length not match, old length: " + jVarQuery.cw + ", new length: " + iJ + ", rawKey: " + this.ae + ", currentUrl: " + jVar + ", previousInfo: " + jVarQuery.up);
        }
        if (!xtVar.j()) {
            String strJ2 = com.bykv.vk.openvk.component.video.j.cw.j.j(jVarJ, iXt);
            up();
            byte[] bytes = strJ2.getBytes(com.bykv.vk.openvk.component.video.j.cw.j.j);
            xtVar.j(bytes, 0, bytes.length);
        }
        up();
        File fileR = this.j.r(this.tl);
        ?? r22 = this.i;
        try {
            if (r22 == 0 || fileR == null || fileR.length() < xtVar.xt()) {
                if (up.cw) {
                    com.bytedance.sdk.component.utils.vl.xt("TAG_PROXY_ProxyTask", "can't write to cache file in network task, cache file size: " + fileR.length() + ", from: " + xtVar.xt());
                }
                r22 = 0;
            } else {
                com.bykv.vk.openvk.component.video.j.cw.j.j(jVarJ, this.xt, this.tl, this.g.cw.j);
                try {
                    tlVar2 = new tl(fileR, "rwd");
                } catch (tl.j e) {
                    e = e;
                }
                try {
                    tlVar2.j(xtVar.xt());
                    tlVar = tlVar2;
                } catch (tl.j e2) {
                    e = e2;
                    com.bytedance.sdk.component.utils.vl.j(e);
                    tlVar = null;
                }
                r22 = tlVar;
                if (up.cw) {
                    com.bytedance.sdk.component.utils.vl.j("TAG_PROXY_ProxyTask", "can write to cache file in network task, cache file size: " + fileR.length() + ", from: " + xtVar.xt());
                    r22 = tlVar;
                }
            }
            com.bykv.vk.openvk.component.video.j.xt.xt.j jVarQuery2 = this.xt.query(this.tl, m());
            i = jVarQuery2 == null ? 0 : jVarQuery2.cw;
            bArr = new byte[8192];
            inputStreamR = jVarJ.r();
            i2 = 0;
            r2 = r22;
        } catch (Throwable th2) {
            th = th2;
            r5 = r22;
        }
        while (true) {
            try {
                int i4 = inputStreamR.read(bArr);
                if (i4 < 0) {
                    break;
                }
                up();
                if (i4 > 0) {
                    xtVar.xt(bArr, 0, i4);
                    i2 += i4;
                    r2 = r2;
                    if (r2 != 0) {
                        try {
                            r2.j(bArr, 0, i4);
                            r2 = r2;
                        } catch (Throwable th3) {
                            r2.j();
                            try {
                                if (up.cw) {
                                    com.bytedance.sdk.component.utils.vl.r("TAG_PROXY_ProxyTask", "append to cache file error in network task!!! " + Log.getStackTraceString(th3));
                                }
                                r2 = 0;
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        }
                    }
                    j(i, xtVar.xt());
                }
                up();
                r2 = r2;
            } catch (Throwable th5) {
                th = th5;
                r5 = r2;
            }
            th = th5;
            r5 = r2;
            i3 = i2;
            com.bykv.vk.openvk.component.video.j.cw.j.j(jVarJ.r());
            if (r5 != 0) {
                r5.j();
            }
            this.cw.addAndGet(i3);
            this.r.addAndGet(SystemClock.elapsedRealtime() - jElapsedRealtime);
            throw th;
        }
        if (up.cw) {
            com.bytedance.sdk.component.utils.vl.j("TAG_PROXY_ProxyTask", "read from net complete!");
        }
        cw();
        com.bykv.vk.openvk.component.video.j.cw.j.j(jVarJ.r());
        if (r2 != 0) {
            r2.j();
        }
        this.cw.addAndGet(i2);
        this.r.addAndGet(SystemClock.elapsedRealtime() - jElapsedRealtime);
    }

    private xt tl() {
        try {
            this.g = g.j(this.jy.getInputStream());
            OutputStream outputStream = this.jy.getOutputStream();
            com.bykv.vk.openvk.component.video.j.xt.j.j jVar = this.g.cw.j == 1 ? up.j : up.xt;
            if (jVar == null) {
                if (up.cw) {
                    com.bytedance.sdk.component.utils.vl.r("TAG_PROXY_ProxyTask", "cache is null");
                }
                return null;
            }
            this.j = jVar;
            this.ae = this.g.cw.xt;
            this.tl = this.g.cw.cw;
            this.oq = new vl(this.g.cw.ae);
            this.m = this.g.xt;
            if (up.cw) {
                com.bytedance.sdk.component.utils.vl.j("TAG_PROXY_ProxyTask", "request from MediaPlayer:    " + this.g.toString());
            }
            return new xt(outputStream, this.g.cw.r);
        } catch (g.r e) {
            com.bykv.vk.openvk.component.video.j.cw.j.j(this.jy);
            if (up.cw) {
                com.bytedance.sdk.component.utils.vl.r("TAG_PROXY_ProxyTask", Log.getStackTraceString(e));
            }
            if (this.j != null) {
                ae();
            }
            return null;
        } catch (IOException e2) {
            com.bykv.vk.openvk.component.video.j.cw.j.j(this.jy);
            if (up.cw) {
                com.bytedance.sdk.component.utils.vl.r("TAG_PROXY_ProxyTask", Log.getStackTraceString(e2));
            }
            if (this.j != null) {
                ae();
            }
            return null;
        }
    }

    private void xt(xt xtVar, vl.j jVar) throws IOException, com.bykv.vk.openvk.component.video.j.xt.cw.r {
        byte[] bArrJ = j(this.xt.query(this.tl, this.g.cw.j), xtVar, jVar);
        if (bArrJ == null) {
            return;
        }
        xtVar.j(bArrJ, 0, bArrJ.length);
    }

    @Override // java.lang.Runnable
    public void run() {
        com.bykv.vk.openvk.component.video.j.xt.xt.j jVarQuery;
        xt xtVarTl = tl();
        if (xtVarTl == null) {
            return;
        }
        cw cwVar = this.ws;
        if (cwVar != null) {
            cwVar.j(this);
        }
        this.j.j(this.tl);
        if (up.tl != 0 && ((jVarQuery = this.xt.query(this.tl, this.g.cw.j)) == null || this.j.cw(this.tl).length() < jVarQuery.cw)) {
            this.az.j(ae(), this.tl);
        }
        try {
            j(xtVarTl);
        } catch (com.bykv.vk.openvk.component.video.j.xt.cw.j e) {
            if (up.cw) {
                com.bytedance.sdk.component.utils.vl.r("TAG_PROXY_ProxyTask", Log.getStackTraceString(e));
            }
        } catch (Throwable th) {
            if (up.cw) {
                com.bytedance.sdk.component.utils.vl.r("TAG_PROXY_ProxyTask", Log.getStackTraceString(th));
            }
        }
        this.j.xt(this.tl);
        this.az.j(ae(), null);
        j();
        com.bykv.vk.openvk.component.video.j.cw.j.j(this.jy);
        cw cwVar2 = this.ws;
        if (cwVar2 != null) {
            cwVar2.xt(this);
        }
    }

    static final class j {
        Socket cw;
        com.bykv.vk.openvk.component.video.j.xt.j.j j;
        cw r;
        com.bykv.vk.openvk.component.video.j.xt.xt.cw xt;

        j() {
        }

        j j(com.bykv.vk.openvk.component.video.j.xt.xt.cw cwVar) {
            if (cwVar == null) {
                throw new IllegalArgumentException("db == null");
            }
            this.xt = cwVar;
            return this;
        }

        j j(Socket socket) {
            if (socket != null) {
                this.cw = socket;
                return this;
            }
            throw new IllegalArgumentException("socket == null");
        }

        j j(cw cwVar) {
            this.r = cwVar;
            return this;
        }

        ae j() {
            if (this.xt != null && this.cw != null) {
                return new ae(this);
            }
            throw new IllegalArgumentException();
        }
    }

    private boolean j(xt xtVar) throws Throwable {
        while (this.oq.j()) {
            up();
            vl.j jVarXt = this.oq.xt();
            try {
                j(xtVar, jVarXt);
                return true;
            } catch (com.bykv.vk.openvk.component.video.j.xt.cw.cw unused) {
                jVarXt.j();
                ae();
            } catch (com.bykv.vk.openvk.component.video.j.xt.cw.r e) {
                if (up.cw) {
                    com.bytedance.sdk.component.utils.vl.r("TAG_PROXY_ProxyTask", Log.getStackTraceString(e));
                }
                return true;
            } catch (com.bykv.vk.openvk.component.video.j.xt.cw.xt e2) {
                if (up.cw) {
                    com.bytedance.sdk.component.utils.vl.r("TAG_PROXY_ProxyTask", Log.getStackTraceString(e2));
                }
                return false;
            } catch (tl.j e3) {
                if (up.cw) {
                    com.bytedance.sdk.component.utils.vl.r("TAG_PROXY_ProxyTask", Log.getStackTraceString(e3));
                }
                this.i = false;
                ae();
            } catch (IOException e4) {
                if (e4 instanceof SocketTimeoutException) {
                    jVarXt.xt();
                }
                if (!xt()) {
                    ae();
                } else if (up.cw) {
                    if ("Canceled".equalsIgnoreCase(e4.getMessage())) {
                        com.bytedance.sdk.component.utils.vl.xt("TAG_PROXY_ProxyTask", "okhttp call canceled");
                    } else {
                        com.bytedance.sdk.component.utils.vl.r("TAG_PROXY_ProxyTask", Log.getStackTraceString(e4));
                    }
                }
            } catch (Exception e5) {
                if (up.cw) {
                    com.bytedance.sdk.component.utils.vl.r("TAG_PROXY_ProxyTask", Log.getStackTraceString(e5));
                }
            }
        }
        return false;
    }

    private void j(xt xtVar, vl.j jVar) throws Throwable {
        if (Request.Method.HEAD.equalsIgnoreCase(this.g.j.j)) {
            xt(xtVar, jVar);
        } else {
            cw(xtVar, jVar);
        }
    }

    private byte[] j(com.bykv.vk.openvk.component.video.j.xt.xt.j jVar, xt xtVar, vl.j jVar2) throws IOException {
        if (jVar != null) {
            if (up.cw) {
                com.bytedance.sdk.component.utils.vl.j("TAG_PROXY_ProxyTask", "get header from db");
            }
            return com.bykv.vk.openvk.component.video.j.cw.j.j(jVar, xtVar.xt()).getBytes(com.bykv.vk.openvk.component.video.j.cw.j.j);
        }
        com.bykv.vk.openvk.component.video.j.xt.up.j jVarJ = j(jVar2, 0, -1, Request.Method.HEAD);
        if (jVarJ == null) {
            return null;
        }
        try {
            String strJ = com.bykv.vk.openvk.component.video.j.cw.j.j(jVarJ, false, false);
            if (strJ == null) {
                com.bykv.vk.openvk.component.video.j.xt.xt.j jVarJ2 = com.bykv.vk.openvk.component.video.j.cw.j.j(jVarJ, this.xt, this.tl, this.g.cw.j);
                if (up.cw) {
                    com.bytedance.sdk.component.utils.vl.xt("TAG_PROXY_ProxyTask", "get header from network");
                }
                return com.bykv.vk.openvk.component.video.j.cw.j.j(jVarJ2, xtVar.xt()).getBytes(com.bykv.vk.openvk.component.video.j.cw.j.j);
            }
            throw new com.bykv.vk.openvk.component.video.j.xt.cw.cw(strJ + ", rawKey: " + this.ae + ", url: " + jVar2);
        } finally {
            com.bykv.vk.openvk.component.video.j.cw.j.j(jVarJ.r());
        }
    }

    private void j(com.bykv.vk.openvk.component.video.j.xt.xt.j jVar, File file, xt xtVar, vl.j jVar2) throws Throwable {
        final com.bytedance.sdk.component.oq.tl tlVar;
        com.bykv.vk.openvk.component.video.j.xt.xt xtVar2;
        if (!xtVar.j()) {
            byte[] bArrJ = j(jVar, xtVar, jVar2);
            up();
            if (bArrJ == null) {
                return;
            } else {
                xtVar.j(bArrJ, 0, bArrJ.length);
            }
        }
        tl tlVar2 = null;
        if (jVar == null && (jVar = this.xt.query(this.tl, this.g.cw.j)) == null) {
            if (up.cw) {
                com.bytedance.sdk.component.utils.vl.r("TAG_PROXY_ProxyTask", "failed to get video header info from db");
            }
            j(null, xtVar, jVar2);
            jVar = this.xt.query(this.tl, this.g.cw.j);
            if (jVar == null) {
                throw new com.bykv.vk.openvk.component.video.j.xt.cw.cw("failed to get header, rawKey: " + this.ae + ", url: " + jVar2);
            }
        }
        if (file.length() >= jVar.cw || !((xtVar2 = this.av) == null || xtVar2.xt() || xtVar2.r())) {
            tlVar = null;
        } else {
            com.bykv.vk.openvk.component.video.j.xt.xt xtVarJ = new xt.j().j(this.j).j(this.xt).j(this.ae).xt(this.tl).j(new vl(jVar2.j)).j(this.m).j(this.g).j(new xt.InterfaceC0191xt() { // from class: com.bykv.vk.openvk.component.video.j.xt.ae.1
                @Override // com.bykv.vk.openvk.component.video.j.xt.xt.InterfaceC0191xt
                public void j(com.bykv.vk.openvk.component.video.j.xt.xt xtVar3) {
                    ae.this.cw.addAndGet(xtVar3.cw.get());
                    ae.this.r.addAndGet(xtVar3.r.get());
                    synchronized (xtVar3.jy) {
                        xtVar3.jy.notifyAll();
                    }
                    if (xtVar3.r()) {
                        ae.this.az.j(ae.this.ae(), null);
                    }
                }
            }).j();
            this.av = xtVarJ;
            tlVar = new com.bytedance.sdk.component.oq.tl(xtVarJ, null, 10, 1);
            com.bytedance.sdk.component.oq.ae.xt(new com.bytedance.sdk.component.oq.g("processCacheNetWorkConcurrent") { // from class: com.bykv.vk.openvk.component.video.j.xt.ae.2
                @Override // java.lang.Runnable
                public void run() {
                    tlVar.run();
                }
            });
            if (up.cw) {
                com.bytedance.sdk.component.utils.vl.r("TAG_PROXY_ProxyTask", "fire download in process cache task");
            }
        }
        byte[] bArr = new byte[8192];
        try {
            tl tlVar3 = new tl(file, "r");
            try {
                tlVar3.j(xtVar.xt());
                int iMin = this.g.cw.up > 0 ? Math.min(jVar.cw, this.g.cw.up) : jVar.cw;
                while (xtVar.xt() < iMin) {
                    up();
                    int iJ = tlVar3.j(bArr);
                    if (iJ <= 0) {
                        com.bykv.vk.openvk.component.video.j.xt.xt xtVar3 = this.av;
                        if (xtVar3 != null) {
                            com.bykv.vk.openvk.component.video.j.xt.cw.xt xtVarG = xtVar3.g();
                            if (xtVarG == null) {
                                tl.j jVarTl = xtVar3.tl();
                                if (jVarTl != null) {
                                    throw jVarTl;
                                }
                            } else {
                                throw xtVarG;
                            }
                        }
                        if (xtVar3 != null && !xtVar3.xt() && !xtVar3.r()) {
                            up();
                            synchronized (xtVar3.jy) {
                                try {
                                    xtVar3.jy.wait(1000L);
                                } catch (InterruptedException e) {
                                    com.bytedance.sdk.component.utils.vl.j(e);
                                }
                            }
                        }
                        if (up.cw) {
                            com.bytedance.sdk.component.utils.vl.r("TAG_PROXY_ProxyTask", "download task has finished!!!");
                        }
                        throw new com.bykv.vk.openvk.component.video.j.xt.cw.cw("illegal state download task has finished, rawKey: " + this.ae + ", url: " + jVar2);
                    }
                    xtVar.xt(bArr, 0, iJ);
                    up();
                }
                if (up.cw) {
                    com.bytedance.sdk.component.utils.vl.j("TAG_PROXY_ProxyTask", "read cache file complete: " + xtVar.xt() + ", " + iMin);
                }
                cw();
                tlVar3.j();
                if (tlVar != null) {
                    try {
                        tlVar.get();
                    } catch (Throwable th) {
                        com.bytedance.sdk.component.utils.vl.j(th);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                tlVar2 = tlVar3;
                if (tlVar2 != null) {
                    tlVar2.j();
                }
                if (tlVar != null) {
                    try {
                        tlVar.get();
                    } catch (Throwable th3) {
                        com.bytedance.sdk.component.utils.vl.j(th3);
                    }
                }
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    @Override // com.bykv.vk.openvk.component.video.j.xt.j
    public void j() {
        super.j();
        g();
    }
}
