package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class wc5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int[] f27379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f27380b;

    private wc5() {
    }

    private static final int a(int[] iArr, int i) {
        int i2 = iArr[i / 4];
        return (i % 4) / 2 == 0 ? i2 & 65535 : i2 >>> 16;
    }

    public static wc5 c(tf5 tf5Var) throws IOException {
        il5.a(tf5Var, 1835009);
        int iG = tf5Var.g();
        int iG2 = tf5Var.g();
        int iG3 = tf5Var.g();
        tf5Var.g();
        int iG4 = tf5Var.g();
        int iG5 = tf5Var.g();
        wc5 wc5Var = new wc5();
        wc5Var.f27379a = tf5Var.h(iG2);
        if (iG3 != 0) {
            tf5Var.h(iG3);
        }
        int i = (iG5 == 0 ? iG : iG5) - iG4;
        if (i % 4 != 0) {
            throw new IOException("String data size is not multiple of 4 (" + i + ").");
        }
        wc5Var.f27380b = tf5Var.h(i / 4);
        if (iG5 != 0) {
            int i2 = iG - iG5;
            if (i2 % 4 != 0) {
                throw new IOException("Style data size is not multiple of 4 (" + i2 + ").");
            }
            tf5Var.h(i2 / 4);
        }
        return wc5Var;
    }

    public String b(int i) {
        int[] iArr;
        if (i < 0 || (iArr = this.f27379a) == null || i >= iArr.length) {
            return null;
        }
        int i2 = iArr[i];
        int iA = a(this.f27380b, i2);
        StringBuilder sb = new StringBuilder(iA);
        while (iA != 0) {
            i2 += 2;
            sb.append((char) a(this.f27380b, i2));
            iA--;
        }
        return sb.toString();
    }
}
