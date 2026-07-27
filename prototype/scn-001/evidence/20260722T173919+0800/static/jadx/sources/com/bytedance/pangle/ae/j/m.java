package com.bytedance.pangle.ae.j;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class m {
    private int[] j;
    private int[] xt;

    private m() {
    }

    public static m j(xt xtVar) throws IOException {
        xtVar.xt(1835009);
        int iXt = xtVar.xt();
        int iXt2 = xtVar.xt();
        int iXt3 = xtVar.xt();
        xtVar.xt();
        int iXt4 = xtVar.xt();
        int iXt5 = xtVar.xt();
        m mVar = new m();
        mVar.j = xtVar.j(iXt2);
        if (iXt3 != 0) {
            xtVar.j(iXt3);
        }
        int i = (iXt5 == 0 ? iXt : iXt5) - iXt4;
        if (i % 4 != 0) {
            throw new IOException();
        }
        mVar.xt = xtVar.j(i / 4);
        if (iXt5 != 0) {
            int i2 = iXt - iXt5;
            if (i2 % 4 != 0) {
                throw new IOException();
            }
            xtVar.j(i2 / 4);
        }
        return mVar;
    }

    public String j(int i) {
        int[] iArr;
        if (i < 0 || (iArr = this.j) == null || i >= iArr.length) {
            return null;
        }
        int i2 = iArr[i];
        int iJ = j(this.xt, i2);
        StringBuilder sb = new StringBuilder(iJ);
        while (iJ != 0) {
            i2 += 2;
            sb.append((char) j(this.xt, i2));
            iJ--;
        }
        return sb.toString();
    }

    private static final int j(int[] iArr, int i) {
        int i2 = iArr[i / 4];
        return (i % 4) / 2 == 0 ? i2 & 65535 : i2 >>> 16;
    }
}
