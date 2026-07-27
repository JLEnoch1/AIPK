package com.bytedance.sdk.component.cw.j;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes2.dex */
public final class qv implements mi {
    private int cw;
    private final up j;
    private boolean r;
    private final Inflater xt;

    qv(up upVar, Inflater inflater) {
        if (upVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        if (inflater == null) {
            throw new IllegalArgumentException("inflater == null");
        }
        this.j = upVar;
        this.xt = inflater;
    }

    private void cw() throws IOException {
        int i = this.cw;
        if (i == 0) {
            return;
        }
        int remaining = i - this.xt.getRemaining();
        this.cw -= remaining;
        this.j.tl(remaining);
    }

    @Override // com.bytedance.sdk.component.cw.j.mi, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.r) {
            return;
        }
        this.xt.end();
        this.r = true;
        this.j.close();
    }

    @Override // com.bytedance.sdk.component.cw.j.mi
    public long j(cw cwVar, long j) throws IOException {
        boolean zXt;
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j)));
        }
        if (this.r) {
            throw new IllegalStateException("closed");
        }
        if (j == 0) {
            return 0L;
        }
        do {
            zXt = xt();
            try {
                az azVarUp = cwVar.up(1);
                int iInflate = this.xt.inflate(azVarUp.j, azVarUp.cw, (int) Math.min(j, 8192 - azVarUp.cw));
                if (iInflate > 0) {
                    azVarUp.cw += iInflate;
                    long j2 = iInflate;
                    cwVar.xt += j2;
                    return j2;
                }
                if (!this.xt.finished() && !this.xt.needsDictionary()) {
                }
                cw();
                if (azVarUp.xt != azVarUp.cw) {
                    return -1L;
                }
                cwVar.j = azVarUp.xt();
                av.j(azVarUp);
                return -1L;
            } catch (DataFormatException e) {
                throw new IOException(e);
            }
        } while (!zXt);
        throw new EOFException("source exhausted prematurely");
    }

    public final boolean xt() throws IOException {
        if (!this.xt.needsInput()) {
            return false;
        }
        cw();
        if (this.xt.getRemaining() != 0) {
            throw new IllegalStateException("?");
        }
        if (this.j.up()) {
            return true;
        }
        az azVar = this.j.cw().j;
        int i = azVar.cw;
        int i2 = azVar.xt;
        int i3 = i - i2;
        this.cw = i3;
        this.xt.setInput(azVar.j, i2, i3);
        return false;
    }

    @Override // com.bytedance.sdk.component.cw.j.mi
    public kt j() {
        return this.j.j();
    }
}
