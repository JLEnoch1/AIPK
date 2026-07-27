package com.bykv.vk.openvk.component.video.j.j.j;

import android.content.Context;
import com.bykv.vk.openvk.component.video.api.cw.r;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.component.xt.j.vl;
import com.bytedance.sdk.component.xt.j.ws;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.net.SocketTimeoutException;
import java.nio.channels.FileLock;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class xt implements cw {
    private static final HashMap<String, xt> j = new HashMap<>();
    private long m;
    private RandomAccessFile oq;
    private final r qv;
    private File r;
    private File up;
    private xt vl;
    private volatile long xt;
    private final Object cw = new Object();
    private volatile long ae = -1;
    private volatile boolean tl = false;
    private volatile boolean g = false;

    public xt(Context context, r rVar) {
        this.xt = -2147483648L;
        this.m = 0L;
        this.oq = null;
        this.qv = rVar;
        try {
            this.r = com.bykv.vk.openvk.component.video.j.up.cw.xt(rVar.up(), rVar.i());
            this.up = com.bykv.vk.openvk.component.video.j.up.cw.cw(rVar.up(), rVar.i());
            if (tl()) {
                this.oq = new RandomAccessFile(this.up, "r");
            } else {
                this.oq = new RandomAccessFile(this.r, "rw");
            }
            if (tl()) {
                return;
            }
            this.m = this.r.length();
            if (!up()) {
                com.bykv.vk.openvk.component.video.api.m.cw.xt("CSJ_MediaDLPlay", "no process lock, no download " + m());
            } else {
                synchronized (xt.class) {
                    if (ae()) {
                        xt();
                    } else {
                        xt xtVar = this.vl;
                        if (xtVar != null) {
                            this.xt = xtVar.j();
                        }
                    }
                }
            }
        } catch (Throwable unused) {
            com.bykv.vk.openvk.component.video.api.m.cw.xt("CSJ_MediaDLPlay", "Error using file ", rVar.av(), " as disc cache");
        }
    }

    private boolean ae() {
        String strM = m();
        synchronized (xt.class) {
            HashMap<String, xt> map = j;
            xt xtVar = map.get(strM);
            this.vl = xtVar;
            if (xtVar != null) {
                return false;
            }
            map.put(strM, this);
            return true;
        }
    }

    private long g() {
        return tl() ? this.up.length() : this.r.length();
    }

    private String m() {
        r rVar = this.qv;
        return rVar == null ? "" : rVar.i();
    }

    private boolean tl() {
        return this.up.exists() && this.up.length() > 0;
    }

    private boolean up() {
        RandomAccessFile randomAccessFile = this.oq;
        if (randomAccessFile == null) {
            return false;
        }
        try {
            FileLock fileLockTryLock = randomAccessFile.getChannel().tryLock();
            if (fileLockTryLock == null) {
                if (fileLockTryLock != null) {
                    try {
                        fileLockTryLock.close();
                    } catch (IOException unused) {
                    }
                }
                return false;
            }
            try {
                fileLockTryLock.close();
                return true;
            } catch (IOException unused2) {
                return true;
            }
        } catch (IOException unused3) {
            return false;
        }
    }

    @Override // com.bykv.vk.openvk.component.video.j.j.j.cw
    public void cw() {
        try {
            if (!this.tl) {
                this.oq.close();
            }
            File file = this.r;
            if (file != null) {
                file.setLastModified(System.currentTimeMillis());
            }
            File file2 = this.up;
            if (file2 != null) {
                file2.setLastModified(System.currentTimeMillis());
            }
        } finally {
            try {
            } catch (Throwable th) {
            }
        }
        j(false);
        synchronized (this.cw) {
            this.tl = true;
        }
    }

    @Override // com.bykv.vk.openvk.component.video.j.j.j.cw
    public long r() throws IOException {
        if (!tl()) {
            synchronized (this.cw) {
                int i = 0;
                do {
                    if (this.xt == -2147483648L) {
                        try {
                            xt xtVar = this.vl;
                            if (xtVar != null) {
                                this.xt = xtVar.j();
                            }
                            i += 15;
                            this.cw.wait(5L);
                        } catch (InterruptedException e) {
                            vl.j(e);
                            throw new IOException("total length InterruptException");
                        }
                    }
                } while (i <= 10000);
                return -1L;
            }
        }
        this.xt = this.up.length();
        com.bykv.vk.openvk.component.video.api.m.cw.j("CSJ_MediaDLPlay", "totalLength= ", Long.valueOf(this.xt));
        return this.xt;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(boolean z) {
        String strM = m();
        synchronized (xt.class) {
            if (z) {
                j.remove(strM);
            } else {
                HashMap<String, xt> map = j;
                if (map.get(strM) == this) {
                    map.remove(strM);
                }
            }
        }
    }

    public void xt() {
        vl.j jVar;
        if (com.bykv.vk.openvk.component.video.api.cw.cw() != null) {
            jVar = com.bykv.vk.openvk.component.video.api.cw.cw().xt();
        } else {
            jVar = new vl.j("v_cache");
        }
        long jMi = this.qv.mi();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        jVar.j(jMi, timeUnit).xt(this.qv.kt(), timeUnit).cw(this.qv.tj(), timeUnit);
        com.bytedance.sdk.component.xt.j.vl vlVarJ = jVar.j();
        this.qv.i();
        vlVarJ.j(new ws.j().j("RANGE", "bytes=" + this.m + Constants.ACCEPT_TIME_SEPARATOR_SERVER).j(this.qv.av()).j().xt()).j(new com.bytedance.sdk.component.xt.j.cw() { // from class: com.bykv.vk.openvk.component.video.j.j.j.xt.1
            @Override // com.bytedance.sdk.component.xt.j.cw
            public void onFailure(com.bytedance.sdk.component.xt.j.xt xtVar, IOException iOException) {
                xt.this.g = false;
                xt.this.xt = -1L;
                xt.this.j(true);
            }

            /* JADX WARN: Code restructure failed: missing block: B:100:0x01ed, code lost:
            
                if (com.bykv.vk.openvk.component.video.j.up.cw.j(r19.j.oq, r0, r8, r12) == false) goto L208;
             */
            /* JADX WARN: Code restructure failed: missing block: B:101:0x01ef, code lost:
            
                r8 = r8 + ((long) r12);
             */
            /* JADX WARN: Code restructure failed: missing block: B:102:0x01f1, code lost:
            
                monitor-exit(r3);
             */
            /* JADX WARN: Code restructure failed: missing block: B:104:0x01f8, code lost:
            
                com.bytedance.sdk.component.utils.vl.xt("CSJ_MediaDLPlay", "append error, try again：" + r8 + "  offset = " + r12 + " key= " + r19.j.qv.i() + " fb: " + r11.valid() + " channel " + r10.isOpen());
             */
            /* JADX WARN: Code restructure failed: missing block: B:105:0x023d, code lost:
            
                monitor-exit(r3);
             */
            /* JADX WARN: Code restructure failed: missing block: B:106:0x023e, code lost:
            
                r16.close();
             */
            /* JADX WARN: Code restructure failed: missing block: B:107:0x0241, code lost:
            
                if (r7 == null) goto L109;
             */
            /* JADX WARN: Code restructure failed: missing block: B:108:0x0243, code lost:
            
                r7.close();
             */
            /* JADX WARN: Code restructure failed: missing block: B:109:0x0246, code lost:
            
                r21.close();
                r2 = r19.j.r.length();
             */
            /* JADX WARN: Code restructure failed: missing block: B:110:0x0259, code lost:
            
                if (r19.j.g == false) goto L222;
             */
            /* JADX WARN: Code restructure failed: missing block: B:112:0x0263, code lost:
            
                if (r2 != r19.j.xt) goto L223;
             */
            /* JADX WARN: Code restructure failed: missing block: B:114:0x0269, code lost:
            
                if (r2 <= 0) goto L224;
             */
            /* JADX WARN: Code restructure failed: missing block: B:115:0x026b, code lost:
            
                r0 = r19.j;
                r0.j(r0.xt);
             */
            /* JADX WARN: Code restructure failed: missing block: B:116:0x0274, code lost:
            
                return;
             */
            /* JADX WARN: Code restructure failed: missing block: B:117:0x0275, code lost:
            
                r0 = move-exception;
             */
            /* JADX WARN: Code restructure failed: missing block: B:118:0x0276, code lost:
            
                com.bykv.vk.openvk.component.video.api.m.cw.xt("CSJ_MediaDLPlay", "close stream error", r0);
             */
            /* JADX WARN: Code restructure failed: missing block: B:119:0x027d, code lost:
            
                return;
             */
            /* JADX WARN: Code restructure failed: missing block: B:219:?, code lost:
            
                return;
             */
            /* JADX WARN: Code restructure failed: missing block: B:220:?, code lost:
            
                return;
             */
            /* JADX WARN: Code restructure failed: missing block: B:221:?, code lost:
            
                return;
             */
            /* JADX WARN: Code restructure failed: missing block: B:222:?, code lost:
            
                return;
             */
            /* JADX WARN: Code restructure failed: missing block: B:223:?, code lost:
            
                return;
             */
            /* JADX WARN: Code restructure failed: missing block: B:224:?, code lost:
            
                return;
             */
            /* JADX WARN: Code restructure failed: missing block: B:79:0x0178, code lost:
            
                r3 = r19.j.cw;
             */
            /* JADX WARN: Code restructure failed: missing block: B:80:0x017e, code lost:
            
                monitor-enter(r3);
             */
            /* JADX WARN: Code restructure failed: missing block: B:82:0x0185, code lost:
            
                if (r19.j.tl == false) goto L99;
             */
            /* JADX WARN: Code restructure failed: missing block: B:83:0x0187, code lost:
            
                com.bykv.vk.openvk.component.video.api.m.cw.xt("CSJ_MediaDLPlay", "close stream " + r19.j.qv.i());
             */
            /* JADX WARN: Code restructure failed: missing block: B:84:0x01a4, code lost:
            
                monitor-exit(r3);
             */
            /* JADX WARN: Code restructure failed: missing block: B:85:0x01a5, code lost:
            
                r16.close();
             */
            /* JADX WARN: Code restructure failed: missing block: B:86:0x01a8, code lost:
            
                if (r7 == null) goto L88;
             */
            /* JADX WARN: Code restructure failed: missing block: B:87:0x01aa, code lost:
            
                r7.close();
             */
            /* JADX WARN: Code restructure failed: missing block: B:88:0x01ad, code lost:
            
                r21.close();
                r2 = r19.j.r.length();
             */
            /* JADX WARN: Code restructure failed: missing block: B:89:0x01c0, code lost:
            
                if (r19.j.g == false) goto L219;
             */
            /* JADX WARN: Code restructure failed: missing block: B:91:0x01ca, code lost:
            
                if (r2 != r19.j.xt) goto L220;
             */
            /* JADX WARN: Code restructure failed: missing block: B:93:0x01ce, code lost:
            
                if (r2 <= r5) goto L221;
             */
            /* JADX WARN: Code restructure failed: missing block: B:94:0x01d0, code lost:
            
                r0 = r19.j;
                r0.j(r0.xt);
             */
            /* JADX WARN: Code restructure failed: missing block: B:95:0x01d9, code lost:
            
                return;
             */
            /* JADX WARN: Code restructure failed: missing block: B:96:0x01da, code lost:
            
                r0 = move-exception;
             */
            /* JADX WARN: Code restructure failed: missing block: B:97:0x01db, code lost:
            
                com.bykv.vk.openvk.component.video.api.m.cw.xt("CSJ_MediaDLPlay", "close stream error", r0);
             */
            /* JADX WARN: Code restructure failed: missing block: B:98:0x01e2, code lost:
            
                return;
             */
            @Override // com.bytedance.sdk.component.xt.j.cw
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void onResponse(com.bytedance.sdk.component.xt.j.xt r20, com.bytedance.sdk.component.xt.j.av r21) throws java.io.IOException {
                /*
                    Method dump skipped, instruction units count: 953
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bykv.vk.openvk.component.video.j.j.j.xt.AnonymousClass1.onResponse(com.bytedance.sdk.component.xt.j.xt, com.bytedance.sdk.component.xt.j.av):void");
            }
        });
    }

    public long j() {
        return this.xt;
    }

    @Override // com.bykv.vk.openvk.component.video.j.j.j.cw
    public int j(long j2, byte[] bArr, int i, int i2) throws IOException {
        try {
            if (j2 == this.xt) {
                return -1;
            }
            int i3 = 0;
            int i4 = 0;
            while (!this.tl) {
                synchronized (this.cw) {
                    if (j2 < g()) {
                        this.oq.seek(j2);
                        i4 = this.oq.read(bArr, i, i2);
                    } else {
                        i3 += 33;
                        this.cw.wait(33L);
                    }
                }
                if (i4 > 0) {
                    return i4;
                }
                if (i3 >= 10000) {
                    throw new SocketTimeoutException();
                }
            }
            return -1;
        } catch (Throwable th) {
            if (th instanceof IOException) {
                throw th;
            }
            throw new IOException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(long j2) throws IOException {
        synchronized (this.cw) {
            if (this.up.exists() && this.up.length() >= j2) {
                this.qv.av();
                this.qv.i();
                return;
            }
            try {
            } finally {
            }
            if (this.r.renameTo(this.up)) {
                RandomAccessFile randomAccessFile = this.oq;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                if (!this.tl) {
                    this.oq = new RandomAccessFile(this.up, "rw");
                }
                this.qv.i();
                this.qv.av();
                return;
            }
            throw new IOException("Error renaming file " + this.r + " to " + this.up + " for completion!");
        }
    }
}
