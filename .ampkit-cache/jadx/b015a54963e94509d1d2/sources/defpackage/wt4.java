package defpackage;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public final class wt4 {
    static {
        BigInteger.valueOf(0L);
    }

    public static byte[] a(BigInteger bigInteger) {
        byte[] byteArray = bigInteger.toByteArray();
        if (byteArray[0] != 0) {
            return byteArray;
        }
        int length = byteArray.length - 1;
        byte[] bArr = new byte[length];
        System.arraycopy(byteArray, 1, bArr, 0, length);
        return bArr;
    }
}
