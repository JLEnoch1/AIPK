package com.bytedance.sdk.component.cw.xt.j.up;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class ws {
    private int j;
    private final int[] xt = new int[10];

    int cw() {
        if ((this.j & 2) != 0) {
            return this.xt[1];
        }
        return -1;
    }

    void j() {
        this.j = 0;
        Arrays.fill(this.xt, 0);
    }

    int r(int i) {
        return (this.j & 32) != 0 ? this.xt[5] : i;
    }

    int xt(int i) {
        return this.xt[i];
    }

    int cw(int i) {
        return (this.j & 16) != 0 ? this.xt[4] : i;
    }

    int r() {
        if ((this.j & 128) != 0) {
            return this.xt[7];
        }
        return 65535;
    }

    int xt() {
        return Integer.bitCount(this.j);
    }

    ws j(int i, int i2) {
        if (i >= 0) {
            int[] iArr = this.xt;
            if (i < iArr.length) {
                this.j = (1 << i) | this.j;
                iArr[i] = i2;
            }
        }
        return this;
    }

    boolean j(int i) {
        return ((1 << i) & this.j) != 0;
    }

    void j(ws wsVar) {
        for (int i = 0; i < 10; i++) {
            if (wsVar.j(i)) {
                j(i, wsVar.xt(i));
            }
        }
    }
}
