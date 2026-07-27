package defpackage;

import kotlin.text.b;

/* JADX INFO: loaded from: classes5.dex */
public final class a44 {
    public static final int a(int i, int i2) {
        return pn1.h(i ^ Integer.MIN_VALUE, i2 ^ Integer.MIN_VALUE);
    }

    public static final int b(long j, long j2) {
        return pn1.i(j ^ Long.MIN_VALUE, j2 ^ Long.MIN_VALUE);
    }

    public static final String c(long j) {
        return d(j, 10);
    }

    public static final String d(long j, int i) {
        if (j >= 0) {
            String string = Long.toString(j, b.a(i));
            pn1.e(string, "toString(this, checkRadix(radix))");
            return string;
        }
        long j2 = i;
        long j3 = ((j >>> 1) / j2) << 1;
        long j4 = j - (j3 * j2);
        if (j4 >= j2) {
            j4 -= j2;
            j3++;
        }
        StringBuilder sb = new StringBuilder();
        String string2 = Long.toString(j3, b.a(i));
        pn1.e(string2, "toString(this, checkRadix(radix))");
        sb.append(string2);
        String string3 = Long.toString(j4, b.a(i));
        pn1.e(string3, "toString(this, checkRadix(radix))");
        sb.append(string3);
        return sb.toString();
    }
}
