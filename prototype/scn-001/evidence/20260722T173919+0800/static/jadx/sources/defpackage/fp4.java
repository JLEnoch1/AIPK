package defpackage;

import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes5.dex */
public class fp4 {
    public static boolean a(short[][] sArr, short[][] sArr2) {
        throw null;
    }

    public static byte[][] b(short[][] sArr) {
        byte[][] bArr = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, sArr.length, sArr[0].length);
        for (int i = 0; i < sArr.length; i++) {
            for (int i2 = 0; i2 < sArr[0].length; i2++) {
                bArr[i][i2] = (byte) sArr[i][i2];
            }
        }
        return bArr;
    }
}
