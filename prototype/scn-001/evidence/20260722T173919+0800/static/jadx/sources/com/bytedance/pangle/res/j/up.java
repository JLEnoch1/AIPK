package com.bytedance.pangle.res.j;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public class up extends oq {
    private long j;

    public up(InputStream inputStream) {
        super(inputStream);
    }

    @Override // com.bytedance.pangle.res.j.oq
    protected synchronized void j(int i) {
        if (i != -1) {
            this.j += (long) i;
        }
    }

    @Override // com.bytedance.pangle.res.j.oq, java.io.FilterInputStream, java.io.InputStream
    public synchronized long skip(long j) throws IOException {
        long jSkip;
        jSkip = super.skip(j);
        this.j += jSkip;
        return jSkip;
    }

    public synchronized long xt() {
        return this.j;
    }

    public int j() {
        long jXt = xt();
        if (jXt <= 2147483647L) {
            return (int) jXt;
        }
        throw new ArithmeticException("The byte count " + jXt + " is too large to be converted to an int");
    }
}
