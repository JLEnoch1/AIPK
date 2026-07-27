package com.bytedance.sdk.component.cw.j;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes2.dex */
public final class oq implements mi {
    private final Inflater cw;
    private final qv r;
    private final up xt;
    private int j = 0;
    private final CRC32 up = new CRC32();

    public oq(mi miVar) {
        if (miVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        Inflater inflater = new Inflater(true);
        this.cw = inflater;
        up upVarJ = vl.j(miVar);
        this.xt = upVarJ;
        this.r = new qv(upVarJ, inflater);
    }

    private void cw() throws IOException {
        j("CRC", this.xt.vl(), (int) this.up.getValue());
        j("ISIZE", this.xt.vl(), (int) this.cw.getBytesWritten());
    }

    private void xt() throws IOException {
        this.xt.j(10L);
        byte bXt = this.xt.cw().xt(3L);
        boolean z = ((bXt >> 1) & 1) == 1;
        if (z) {
            j(this.xt.cw(), 0L, 10L);
        }
        j("ID1ID2", 8075, this.xt.g());
        this.xt.tl(8L);
        if (((bXt >> 2) & 1) == 1) {
            this.xt.j(2L);
            if (z) {
                j(this.xt.cw(), 0L, 2L);
            }
            long jQv = this.xt.cw().qv();
            this.xt.j(jQv);
            if (z) {
                j(this.xt.cw(), 0L, jQv);
            }
            this.xt.tl(jQv);
        }
        if (((bXt >> 3) & 1) == 1) {
            long j = this.xt.j((byte) 0);
            if (j == -1) {
                throw new EOFException();
            }
            if (z) {
                j(this.xt.cw(), 0L, j + 1);
            }
            this.xt.tl(j + 1);
        }
        if (((bXt >> 4) & 1) == 1) {
            long j2 = this.xt.j((byte) 0);
            if (j2 == -1) {
                throw new EOFException();
            }
            if (z) {
                j(this.xt.cw(), 0L, j2 + 1);
            }
            this.xt.tl(j2 + 1);
        }
        if (z) {
            j("FHCRC", this.xt.qv(), (short) this.up.getValue());
            this.up.reset();
        }
    }

    @Override // com.bytedance.sdk.component.cw.j.mi, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.r.close();
    }

    @Override // com.bytedance.sdk.component.cw.j.mi
    public long j(cw cwVar, long j) throws IOException {
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j)));
        }
        if (j == 0) {
            return 0L;
        }
        if (this.j == 0) {
            xt();
            this.j = 1;
        }
        if (this.j == 1) {
            long j2 = cwVar.xt;
            long j3 = this.r.j(cwVar, j);
            if (j3 != -1) {
                j(cwVar, j2, j3);
                return j3;
            }
            this.j = 2;
        }
        if (this.j == 2) {
            cw();
            this.j = 3;
            if (!this.xt.up()) {
                throw new IOException("gzip finished without exhausting source");
            }
        }
        return -1L;
    }

    @Override // com.bytedance.sdk.component.cw.j.mi
    public kt j() {
        return this.xt.j();
    }

    private void j(cw cwVar, long j, long j2) {
        az azVar = cwVar.j;
        while (true) {
            int i = azVar.cw;
            int i2 = azVar.xt;
            if (j < i - i2) {
                break;
            }
            j -= (long) (i - i2);
            azVar = azVar.m;
        }
        while (j2 > 0) {
            int i3 = (int) (((long) azVar.xt) + j);
            int iMin = (int) Math.min(azVar.cw - i3, j2);
            this.up.update(azVar.j, i3, iMin);
            j2 -= (long) iMin;
            azVar = azVar.m;
            j = 0;
        }
    }

    private void j(String str, int i, int i2) throws IOException {
        if (i2 != i) {
            throw new IOException(String.format("%s: actual 0x%08x != expected 0x%08x", str, Integer.valueOf(i2), Integer.valueOf(i)));
        }
    }
}
