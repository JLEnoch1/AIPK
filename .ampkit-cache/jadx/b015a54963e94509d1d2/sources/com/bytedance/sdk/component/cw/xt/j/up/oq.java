package com.bytedance.sdk.component.cw.xt.j.up;

import com.bytedance.sdk.component.cw.xt.j.up.r;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
final class oq implements Closeable {
    private static final Logger xt = Logger.getLogger(up.class.getName());
    private boolean ae;
    private final com.bytedance.sdk.component.cw.j.r cw;
    final r.xt j;
    private int m;
    private final boolean r;
    private final com.bytedance.sdk.component.cw.j.cw up;

    oq(com.bytedance.sdk.component.cw.j.r rVar, boolean z) {
        this.cw = rVar;
        this.r = z;
        com.bytedance.sdk.component.cw.j.cw cwVar = new com.bytedance.sdk.component.cw.j.cw();
        this.up = cwVar;
        this.j = new r.xt(cwVar);
        this.m = 16384;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        this.ae = true;
        this.cw.close();
    }

    public int cw() {
        return this.m;
    }

    public synchronized void j() throws IOException {
        if (this.ae) {
            throw new IOException("closed");
        }
        if (this.r) {
            Logger logger = xt;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(com.bytedance.sdk.component.cw.xt.j.cw.j(">> CONNECTION %s", up.j.up()));
            }
            this.cw.cw(up.j.tl());
            this.cw.flush();
        }
    }

    public synchronized void xt() throws IOException {
        if (this.ae) {
            throw new IOException("closed");
        }
        this.cw.flush();
    }

    public synchronized void xt(ws wsVar) throws IOException {
        if (!this.ae) {
            int i = 0;
            j(0, wsVar.xt() * 6, (byte) 4, (byte) 0);
            while (i < 10) {
                if (wsVar.j(i)) {
                    this.cw.tl(i == 4 ? 3 : i == 7 ? 4 : i);
                    this.cw.ae(wsVar.xt(i));
                }
                i++;
            }
            this.cw.flush();
        } else {
            throw new IOException("closed");
        }
    }

    public synchronized void j(ws wsVar) throws IOException {
        if (!this.ae) {
            this.m = wsVar.r(this.m);
            if (wsVar.cw() != -1) {
                this.j.j(wsVar.cw());
            }
            j(0, 0, (byte) 4, (byte) 1);
            this.cw.flush();
        } else {
            throw new IOException("closed");
        }
    }

    private void xt(int i, long j) throws IOException {
        while (j > 0) {
            int iMin = (int) Math.min(this.m, j);
            long j2 = iMin;
            j -= j2;
            j(i, iMin, (byte) 9, j == 0 ? (byte) 4 : (byte) 0);
            this.cw.a_(this.up, j2);
        }
    }

    public synchronized void j(int i, int i2, List<cw> list) throws IOException {
        if (!this.ae) {
            this.j.j(list);
            long jXt = this.up.xt();
            int iMin = (int) Math.min(this.m - 4, jXt);
            long j = iMin;
            j(i, iMin + 4, (byte) 5, jXt == j ? (byte) 4 : (byte) 0);
            this.cw.ae(i2 & Integer.MAX_VALUE);
            this.cw.a_(this.up, j);
            if (jXt > j) {
                xt(i, jXt - j);
            }
        } else {
            throw new IOException("closed");
        }
    }

    public synchronized void j(boolean z, int i, int i2, List<cw> list) throws IOException {
        if (!this.ae) {
            j(z, i, list);
        } else {
            throw new IOException("closed");
        }
    }

    public synchronized void j(int i, xt xtVar) throws IOException {
        if (!this.ae) {
            if (xtVar.ae != -1) {
                j(i, 4, (byte) 3, (byte) 0);
                this.cw.ae(xtVar.ae);
                this.cw.flush();
            } else {
                throw new IllegalArgumentException();
            }
        } else {
            throw new IOException("closed");
        }
    }

    public synchronized void j(boolean z, int i, com.bytedance.sdk.component.cw.j.cw cwVar, int i2) throws IOException {
        if (!this.ae) {
            j(i, z ? (byte) 1 : (byte) 0, cwVar, i2);
        } else {
            throw new IOException("closed");
        }
    }

    void j(int i, byte b2, com.bytedance.sdk.component.cw.j.cw cwVar, int i2) throws IOException {
        j(i, i2, (byte) 0, b2);
        if (i2 > 0) {
            this.cw.a_(cwVar, i2);
        }
    }

    public synchronized void j(boolean z, int i, int i2) throws IOException {
        if (!this.ae) {
            j(0, 8, (byte) 6, z ? (byte) 1 : (byte) 0);
            this.cw.ae(i);
            this.cw.ae(i2);
            this.cw.flush();
        } else {
            throw new IOException("closed");
        }
    }

    public synchronized void j(int i, xt xtVar, byte[] bArr) throws IOException {
        if (!this.ae) {
            if (xtVar.ae != -1) {
                j(0, bArr.length + 8, (byte) 7, (byte) 0);
                this.cw.ae(i);
                this.cw.ae(xtVar.ae);
                if (bArr.length > 0) {
                    this.cw.cw(bArr);
                }
                this.cw.flush();
            } else {
                throw up.j("errorCode.httpCode == -1", new Object[0]);
            }
        } else {
            throw new IOException("closed");
        }
    }

    public synchronized void j(int i, long j) throws IOException {
        if (this.ae) {
            throw new IOException("closed");
        }
        if (j != 0 && j <= 2147483647L) {
            j(i, 4, (byte) 8, (byte) 0);
            this.cw.ae((int) j);
            this.cw.flush();
        } else {
            throw up.j("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: %s", Long.valueOf(j));
        }
    }

    public void j(int i, int i2, byte b2, byte b3) throws IOException {
        Logger logger = xt;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(up.j(false, i, i2, b2, b3));
        }
        int i3 = this.m;
        if (i2 > i3) {
            throw up.j("FRAME_SIZE_ERROR length > %d: %d", Integer.valueOf(i3), Integer.valueOf(i2));
        }
        if ((Integer.MIN_VALUE & i) != 0) {
            throw up.j("reserved bit set: %s", Integer.valueOf(i));
        }
        j(this.cw, i2);
        this.cw.g(b2 & 255);
        this.cw.g(b3 & 255);
        this.cw.ae(i & Integer.MAX_VALUE);
    }

    private static void j(com.bytedance.sdk.component.cw.j.r rVar, int i) throws IOException {
        rVar.g((i >>> 16) & 255);
        rVar.g((i >>> 8) & 255);
        rVar.g(i & 255);
    }

    void j(boolean z, int i, List<cw> list) throws IOException {
        if (!this.ae) {
            this.j.j(list);
            long jXt = this.up.xt();
            int iMin = (int) Math.min(this.m, jXt);
            long j = iMin;
            byte b2 = jXt == j ? (byte) 4 : (byte) 0;
            if (z) {
                b2 = (byte) (b2 | 1);
            }
            j(i, iMin, (byte) 1, b2);
            this.cw.a_(this.up, j);
            if (jXt > j) {
                xt(i, jXt - j);
                return;
            }
            return;
        }
        throw new IOException("closed");
    }
}
