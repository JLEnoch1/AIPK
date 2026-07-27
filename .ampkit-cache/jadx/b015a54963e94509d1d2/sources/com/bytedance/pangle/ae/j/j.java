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
    */
    private void up() throws IOException {
        if (this.qv == null) {
            this.tl.xt(524291);
            this.tl.cw();
            this.qv = m.j(this.tl);
            this.vl.up();
            this.oq = true;
        }
        int i = this.m;
        if (i == this.xt) {
            return;
        }
        r();
        while (true) {
            if (this.ae) {
                this.ae = false;
                this.vl.m();
            }
            if (i == this.r && this.vl.r() == 1 && this.vl.xt() == 0) {
                this.m = this.xt;
                return;
            }
            int iXt = i == this.j ? 1048834 : this.tl.xt();
            if (iXt == 524672) {
                int iXt2 = this.tl.xt();
                if (iXt2 < 8 || iXt2 % 4 != 0) {
                    break;
                } else {
                    this.tl.j((iXt2 / 4) - 2);
                }
            } else {
                if (iXt < 1048832 || iXt > 1048836) {
                    break;
                }
                if (iXt == 1048834 && i == -1) {
                    this.m = this.j;
                    return;
                }
                this.tl.cw();
                this.tl.xt();
                this.tl.cw();
                if (iXt == 1048832 || iXt == 1048833) {
                    if (iXt == 1048832) {
                        this.vl.j(this.tl.xt(), this.tl.xt());
                    } else {
                        this.tl.cw();
                        this.tl.cw();
                        this.vl.cw();
                    }
                } else if (iXt == 1048834) {
                    this.tl.xt();
                    this.tl.xt();
                    this.tl.cw();
                    int iXt3 = this.tl.xt() & 65535;
                    this.tl.xt();
                    this.g = this.tl.j(iXt3 * 5);
                    int i2 = 3;
                    while (true) {
                        int[] iArr = this.g;
                        if (i2 < iArr.length) {
                            iArr[i2] = iArr[i2] >>> 24;
                            i2 += 5;
                        } else {
                            this.vl.up();
                            this.m = this.cw;
                            return;
                        }
                    }
                } else {
                    if (iXt == 1048835) {
                        this.tl.xt();
                        this.tl.xt();
                        this.m = this.r;
                        this.ae = true;
                        return;
                    }
                    if (iXt == 1048836) {
                        this.tl.xt();
                        this.tl.cw();
                        this.tl.cw();
                        this.m = this.up;
                        return;
                    }
                }
            }
        }
    }

    public int xt(int i) {
        return this.g[up(i) + 3];
    }

    public String j(int i) {
        int i2 = this.g[up(i) + 1];
        return i2 == -1 ? "" : this.qv.j(i2);
    }
}
