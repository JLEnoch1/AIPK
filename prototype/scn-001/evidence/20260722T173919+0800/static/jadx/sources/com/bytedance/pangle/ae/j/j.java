package com.bytedance.pangle.ae.j;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
class j {
    private boolean ae;
    private int[] g;
    private int m;
    private m qv;
    private xt tl;
    private boolean oq = false;
    private final cw vl = new cw();
    int j = 0;
    int xt = 1;
    int cw = 2;
    int r = 3;
    int up = 4;

    public j() {
        r();
    }

    private int up(int i) {
        if (this.m != 2) {
            throw new IndexOutOfBoundsException("Current event is not START_TAG.");
        }
        int i2 = i * 5;
        if (i2 < this.g.length) {
            return i2;
        }
        throw new IndexOutOfBoundsException("Invalid attribute index (" + i + ").");
    }

    public int cw() {
        if (this.m != 2) {
            return -1;
        }
        return this.g.length / 5;
    }

    public void j(InputStream inputStream) {
        j();
        if (inputStream != null) {
            this.tl = new xt(inputStream);
        }
    }

    public String r(int i) {
        int iUp = up(i);
        int[] iArr = this.g;
        if (iArr[iUp + 3] != 3) {
            return "";
        }
        return this.qv.j(iArr[iUp + 2]);
    }

    public int xt() throws IOException {
        try {
            if (this.tl == null) {
                throw new IOException("Parser is not opened.");
            }
            up();
            return this.m;
        } catch (IOException e) {
            j();
            throw e;
        }
    }

    public int cw(int i) {
        return this.g[up(i) + 4];
    }

    public void j() {
        if (this.oq) {
            this.oq = false;
            this.tl.j();
            this.qv = null;
            this.tl = null;
            this.vl.j();
            r();
        }
    }

    private void r() {
        this.g = null;
        this.m = -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0096, code lost:
    
        throw new java.io.IOException("Invalid resource ids size (" + r2 + ").");
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x016d, code lost:
    
        throw new java.io.IOException("Invalid chunk type (" + r2 + ").");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void up() throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 366
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.pangle.ae.j.j.up():void");
    }

    public int xt(int i) {
        return this.g[up(i) + 3];
    }

    public String j(int i) {
        int i2 = this.g[up(i) + 1];
        return i2 == -1 ? "" : this.qv.j(i2);
    }
}
