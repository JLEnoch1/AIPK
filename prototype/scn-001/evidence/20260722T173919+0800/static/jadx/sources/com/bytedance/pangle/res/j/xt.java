package com.bytedance.pangle.res.j;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class xt {
    private int[] av;
    private int az;
    private final byte[] g;
    private int i;
    private ae oq;
    private final tl tl;
    private int[] vl;
    private boolean ws;
    HashMap<Integer, Integer> j = new HashMap<>();
    boolean xt = false;
    private boolean qv = false;
    private final j jy = new j();
    int cw = 0;
    int r = 1;
    int up = 2;
    int m = 3;
    int ae = 4;

    public xt(byte[] bArr, tl tlVar) {
        this.tl = tlVar;
        this.g = bArr;
        r();
    }

    private void r() {
        this.az = -1;
        this.av = null;
        this.i = -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00e7, code lost:
    
        throw new java.io.IOException("Invalid resource ids size (" + r2 + ").");
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0215, code lost:
    
        throw new java.io.IOException("Invalid chunk type (" + r2 + ").");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void up() throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 534
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.pangle.res.j.xt.up():void");
    }

    public int cw() throws IOException {
        return xt();
    }

    public void j(InputStream inputStream) {
        j();
        if (inputStream != null) {
            this.oq = new ae(new g(new up(inputStream)));
        }
    }

    public int xt() throws IOException {
        if (this.oq == null) {
            throw new RuntimeException("Parser is not opened.");
        }
        try {
            up();
            return this.az;
        } catch (IOException e) {
            j();
            throw e;
        }
    }

    private static final class j {
        private int cw;
        private int[] j = new int[32];
        private int xt;

        public boolean cw() {
            int i;
            int[] iArr;
            int i2;
            int i3 = this.xt;
            if (i3 == 0 || (i2 = (iArr = this.j)[i3 - 1]) == 0) {
                return false;
            }
            int i4 = i2 - 1;
            int i5 = i - 2;
            iArr[i5] = i4;
            iArr[i5 - ((i4 * 2) + 1)] = i4;
            this.xt = i3 - 2;
            return true;
        }

        public void j() {
            this.xt = 0;
            this.cw = 0;
        }

        public void m() {
            int i = this.xt;
            if (i == 0) {
                return;
            }
            int i2 = i - 1;
            int i3 = this.j[i2] * 2;
            if ((i2 - 1) - i3 == 0) {
                return;
            }
            this.xt = i - (i3 + 2);
            this.cw--;
        }

        public int r() {
            return this.cw;
        }

        public void up() {
            j(2);
            int i = this.xt;
            int[] iArr = this.j;
            iArr[i] = 0;
            iArr[i + 1] = 0;
            this.xt = i + 2;
            this.cw++;
        }

        public int xt() {
            int i = this.xt;
            if (i == 0) {
                return 0;
            }
            return this.j[i - 1];
        }

        public void j(int i, int i2) {
            if (this.cw == 0) {
                up();
            }
            j(2);
            int i3 = this.xt;
            int i4 = i3 - 1;
            int[] iArr = this.j;
            int i5 = iArr[i4];
            int i6 = (i4 - 1) - (i5 * 2);
            int i7 = i5 + 1;
            iArr[i6] = i7;
            iArr[i4] = i;
            iArr[i4 + 1] = i2;
            iArr[i4 + 2] = i7;
            this.xt = i3 + 2;
        }

        private void j(int i) {
            int[] iArr = this.j;
            int length = iArr.length;
            int i2 = this.xt;
            int i3 = length - i2;
            if (i3 > i) {
                return;
            }
            int[] iArr2 = new int[(iArr.length + i3) * 2];
            System.arraycopy(iArr, 0, iArr2, 0, i2);
            this.j = iArr2;
        }
    }

    public void j() {
        if (this.qv) {
            this.qv = false;
            this.oq = null;
            this.vl = null;
            this.jy.j();
            r();
        }
    }

    public void xt(InputStream inputStream) {
        j(inputStream);
    }
}
