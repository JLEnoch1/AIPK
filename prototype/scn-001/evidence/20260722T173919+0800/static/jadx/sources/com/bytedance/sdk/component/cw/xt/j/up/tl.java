package com.bytedance.sdk.component.cw.xt.j.up;

import com.bytedance.sdk.component.cw.j.kt;
import com.bytedance.sdk.component.cw.j.mi;
import com.bytedance.sdk.component.cw.xt.j.up.r;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
final class tl implements Closeable {
    static final Logger j = Logger.getLogger(up.class.getName());
    private final com.bytedance.sdk.component.cw.j.up cw;
    private final j r;
    private final boolean up;
    final r.j xt;

    interface xt {
        void j(int i, int i2, List<cw> list) throws IOException;

        void j(int i, long j);

        void j(int i, com.bytedance.sdk.component.cw.xt.j.up.xt xtVar);

        void j(int i, com.bytedance.sdk.component.cw.xt.j.up.xt xtVar, com.bytedance.sdk.component.cw.j.m mVar);

        void j(boolean z, int i, int i2);

        void j(boolean z, int i, int i2, List<cw> list);

        void j(boolean z, int i, com.bytedance.sdk.component.cw.j.up upVar, int i2) throws IOException;

        void j(boolean z, ws wsVar);
    }

    tl(com.bytedance.sdk.component.cw.j.up upVar, boolean z) {
        this.cw = upVar;
        this.up = z;
        j jVar = new j(upVar);
        this.r = jVar;
        this.xt = new r.j(4096, jVar);
    }

    private void ae(xt xtVar, int i, byte b2, int i2) throws IOException {
        if (i != 8) {
            throw up.xt("TYPE_PING length != 8: %s", Integer.valueOf(i));
        }
        if (i2 != 0) {
            throw up.xt("TYPE_PING streamId != 0", new Object[0]);
        }
        xtVar.j((b2 & 1) != 0, this.cw.oq(), this.cw.oq());
    }

    private void cw(xt xtVar, int i, byte b2, int i2) throws IOException {
        if (i != 5) {
            throw up.xt("TYPE_PRIORITY length: %d != 5", Integer.valueOf(i));
        }
        if (i2 == 0) {
            throw up.xt("TYPE_PRIORITY streamId == 0", new Object[0]);
        }
        j(xtVar, i2);
    }

    private void g(xt xtVar, int i, byte b2, int i2) throws IOException {
        if (i != 4) {
            throw up.xt("TYPE_WINDOW_UPDATE length !=4: %s", Integer.valueOf(i));
        }
        long jOq = ((long) this.cw.oq()) & 2147483647L;
        if (jOq == 0) {
            throw up.xt("windowSizeIncrement was 0", Long.valueOf(jOq));
        }
        xtVar.j(i2, jOq);
    }

    private void m(xt xtVar, int i, byte b2, int i2) throws IOException {
        if (i2 == 0) {
            throw up.xt("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0", new Object[0]);
        }
        short sTl = (b2 & 8) != 0 ? (short) (this.cw.tl() & 255) : (short) 0;
        xtVar.j(i2, this.cw.oq() & Integer.MAX_VALUE, j(j(i - 4, b2, sTl), sTl, b2, i2));
    }

    private void r(xt xtVar, int i, byte b2, int i2) throws IOException {
        if (i != 4) {
            throw up.xt("TYPE_RST_STREAM length: %d != 4", Integer.valueOf(i));
        }
        if (i2 == 0) {
            throw up.xt("TYPE_RST_STREAM streamId == 0", new Object[0]);
        }
        int iOq = this.cw.oq();
        com.bytedance.sdk.component.cw.xt.j.up.xt xtVarJ = com.bytedance.sdk.component.cw.xt.j.up.xt.j(iOq);
        if (xtVarJ == null) {
            throw up.xt("TYPE_RST_STREAM unexpected error code: %d", Integer.valueOf(iOq));
        }
        xtVar.j(i2, xtVarJ);
    }

    private void tl(xt xtVar, int i, byte b2, int i2) throws IOException {
        if (i < 8) {
            throw up.xt("TYPE_GOAWAY length < 8: %s", Integer.valueOf(i));
        }
        if (i2 != 0) {
            throw up.xt("TYPE_GOAWAY streamId != 0", new Object[0]);
        }
        int iOq = this.cw.oq();
        int iOq2 = this.cw.oq();
        int i3 = i - 8;
        com.bytedance.sdk.component.cw.xt.j.up.xt xtVarJ = com.bytedance.sdk.component.cw.xt.j.up.xt.j(iOq2);
        if (xtVarJ == null) {
            throw up.xt("TYPE_GOAWAY unexpected error code: %d", Integer.valueOf(iOq2));
        }
        com.bytedance.sdk.component.cw.j.m mVarCw = com.bytedance.sdk.component.cw.j.m.xt;
        if (i3 > 0) {
            mVarCw = this.cw.cw(i3);
        }
        xtVar.j(iOq, xtVarJ, mVarCw);
    }

    private void up(xt xtVar, int i, byte b2, int i2) throws IOException {
        if (i2 != 0) {
            throw up.xt("TYPE_SETTINGS streamId != 0", new Object[0]);
        }
        if ((b2 & 1) != 0) {
            if (i != 0) {
                throw up.xt("FRAME_SIZE_ERROR ack frame should be empty!", new Object[0]);
            }
            return;
        }
        if (i % 6 != 0) {
            throw up.xt("TYPE_SETTINGS length %% 6 != 0: %s", Integer.valueOf(i));
        }
        ws wsVar = new ws();
        for (int i3 = 0; i3 < i; i3 += 6) {
            short sG = this.cw.g();
            int iOq = this.cw.oq();
            if (sG == 2) {
                if (iOq != 0 && iOq != 1) {
                    throw up.xt("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1", new Object[0]);
                }
            } else if (sG == 3) {
                sG = 4;
            } else if (sG != 4) {
                if (sG == 5 && (iOq < 16384 || iOq > 16777215)) {
                    throw up.xt("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: %s", Integer.valueOf(iOq));
                }
            } else {
                if (iOq < 0) {
                    throw up.xt("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1", new Object[0]);
                }
                sG = 7;
            }
            wsVar.j(sG, iOq);
        }
        xtVar.j(false, wsVar);
    }

    private void xt(xt xtVar, int i, byte b2, int i2) throws IOException {
        if (i2 == 0) {
            throw up.xt("PROTOCOL_ERROR: TYPE_DATA streamId == 0", new Object[0]);
        }
        boolean z = (b2 & 1) != 0;
        if ((b2 & 32) != 0) {
            throw up.xt("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA", new Object[0]);
        }
        short sTl = (b2 & 8) != 0 ? (short) (this.cw.tl() & 255) : (short) 0;
        xtVar.j(z, i2, this.cw, j(i, b2, sTl));
        this.cw.tl(sTl);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.cw.close();
    }

    public void j(xt xtVar) throws IOException {
        if (this.up) {
            if (!j(true, xtVar)) {
                throw up.xt("Required SETTINGS preface not received", new Object[0]);
            }
            return;
        }
        com.bytedance.sdk.component.cw.j.up upVar = this.cw;
        com.bytedance.sdk.component.cw.j.m mVar = up.j;
        com.bytedance.sdk.component.cw.j.m mVarCw = upVar.cw(mVar.ae());
        Logger logger = j;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(com.bytedance.sdk.component.cw.xt.j.cw.j("<< CONNECTION %s", mVarCw.up()));
        }
        if (!mVar.equals(mVarCw)) {
            throw up.xt("Expected a connection header but was %s", mVarCw.j());
        }
    }

    static final class j implements mi {
        int cw;
        int j;
        private final com.bytedance.sdk.component.cw.j.up m;
        int r;
        short up;
        byte xt;

        j(com.bytedance.sdk.component.cw.j.up upVar) {
            this.m = upVar;
        }

        private void xt() throws IOException {
            int i = this.cw;
            int iJ = tl.j(this.m);
            this.r = iJ;
            this.j = iJ;
            byte bTl = (byte) (this.m.tl() & 255);
            this.xt = (byte) (this.m.tl() & 255);
            Logger logger = tl.j;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(up.j(true, this.cw, this.j, bTl, this.xt));
            }
            int iOq = this.m.oq() & Integer.MAX_VALUE;
            this.cw = iOq;
            if (bTl != 9) {
                throw up.xt("%s != TYPE_CONTINUATION", Byte.valueOf(bTl));
            }
            if (iOq != i) {
                throw up.xt("TYPE_CONTINUATION streamId changed", new Object[0]);
            }
        }

        @Override // com.bytedance.sdk.component.cw.j.mi, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }

        @Override // com.bytedance.sdk.component.cw.j.mi
        public long j(com.bytedance.sdk.component.cw.j.cw cwVar, long j) throws IOException {
            while (true) {
                int i = this.r;
                if (i != 0) {
                    long j2 = this.m.j(cwVar, Math.min(j, i));
                    if (j2 == -1) {
                        return -1L;
                    }
                    this.r = (int) (((long) this.r) - j2);
                    return j2;
                }
                this.m.tl(this.up);
                this.up = (short) 0;
                if ((this.xt & 4) != 0) {
                    return -1L;
                }
                xt();
            }
        }

        @Override // com.bytedance.sdk.component.cw.j.mi
        public kt j() {
            return this.m.j();
        }
    }

    public boolean j(boolean z, xt xtVar) throws IOException {
        try {
            this.cw.j(9L);
            int iJ = j(this.cw);
            if (iJ < 0 || iJ > 16384) {
                throw up.xt("FRAME_SIZE_ERROR: %s", Integer.valueOf(iJ));
            }
            byte bTl = (byte) (this.cw.tl() & 255);
            if (z && bTl != 4) {
                throw up.xt("Expected a SETTINGS frame but was %s", Byte.valueOf(bTl));
            }
            byte bTl2 = (byte) (this.cw.tl() & 255);
            int iOq = this.cw.oq() & Integer.MAX_VALUE;
            Logger logger = j;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(up.j(true, iOq, iJ, bTl, bTl2));
            }
            switch (bTl) {
                case 0:
                    xt(xtVar, iJ, bTl2, iOq);
                    return true;
                case 1:
                    j(xtVar, iJ, bTl2, iOq);
                    return true;
                case 2:
                    cw(xtVar, iJ, bTl2, iOq);
                    return true;
                case 3:
                    r(xtVar, iJ, bTl2, iOq);
                    return true;
                case 4:
                    up(xtVar, iJ, bTl2, iOq);
                    return true;
                case 5:
                    m(xtVar, iJ, bTl2, iOq);
                    return true;
                case 6:
                    ae(xtVar, iJ, bTl2, iOq);
                    return true;
                case 7:
                    tl(xtVar, iJ, bTl2, iOq);
                    return true;
                case 8:
                    g(xtVar, iJ, bTl2, iOq);
                    return true;
                default:
                    this.cw.tl(iJ);
                    return true;
            }
        } catch (IOException unused) {
            return false;
        }
    }

    private void j(xt xtVar, int i, byte b2, int i2) throws IOException {
        if (i2 != 0) {
            boolean z = (b2 & 1) != 0;
            short sTl = (b2 & 8) != 0 ? (short) (this.cw.tl() & 255) : (short) 0;
            if ((b2 & 32) != 0) {
                j(xtVar, i2);
                i -= 5;
            }
            xtVar.j(z, i2, -1, j(j(i, b2, sTl), sTl, b2, i2));
            return;
        }
        throw up.xt("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0", new Object[0]);
    }

    private List<cw> j(int i, short s, byte b2, int i2) throws IOException {
        j jVar = this.r;
        jVar.r = i;
        jVar.j = i;
        jVar.up = s;
        jVar.xt = b2;
        jVar.cw = i2;
        this.xt.j();
        return this.xt.xt();
    }

    private void j(xt xtVar, int i) throws IOException {
        this.cw.oq();
        this.cw.tl();
    }

    static int j(com.bytedance.sdk.component.cw.j.up upVar) throws IOException {
        return (upVar.tl() & 255) | ((upVar.tl() & 255) << 16) | ((upVar.tl() & 255) << 8);
    }

    static int j(int i, byte b2, short s) throws IOException {
        if ((b2 & 8) != 0) {
            i--;
        }
        if (s <= i) {
            return (short) (i - s);
        }
        throw up.xt("PROTOCOL_ERROR padding %s > remaining length %s", Short.valueOf(s), Integer.valueOf(i));
    }
}
