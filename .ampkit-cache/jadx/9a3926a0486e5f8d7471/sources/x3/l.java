package x3;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class l extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f14621a = {1, 1, 1, 1};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f14622b = {3, 1, 1};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[][] f14623c = {new int[]{1, 1, 3, 3, 1}, new int[]{3, 1, 1, 1, 3}, new int[]{1, 3, 1, 1, 3}, new int[]{3, 3, 1, 1, 1}, new int[]{1, 1, 3, 1, 3}, new int[]{3, 1, 3, 1, 1}, new int[]{1, 3, 3, 1, 1}, new int[]{1, 1, 1, 3, 3}, new int[]{3, 1, 1, 3, 1}, new int[]{1, 3, 1, 3, 1}};

    @Override // x3.n, com.google.zxing.r
    public s3.b a(String str, com.google.zxing.a aVar, int i6, int i7, Map map) {
        if (aVar == com.google.zxing.a.ITF) {
            return super.a(str, aVar, i6, i7, map);
        }
        throw new IllegalArgumentException("Can only encode ITF, but got " + aVar);
    }

    @Override // x3.n
    public boolean[] c(String str) {
        int length = str.length();
        if (length % 2 != 0) {
            throw new IllegalArgumentException("The length of the input should be even");
        }
        if (length > 80) {
            throw new IllegalArgumentException("Requested contents should be less than 80 digits long, but got " + length);
        }
        boolean[] zArr = new boolean[(length * 9) + 9];
        int iB = n.b(zArr, 0, f14621a, true);
        for (int i6 = 0; i6 < length; i6 += 2) {
            int iDigit = Character.digit(str.charAt(i6), 10);
            int iDigit2 = Character.digit(str.charAt(i6 + 1), 10);
            int[] iArr = new int[10];
            for (int i7 = 0; i7 < 5; i7++) {
                int i8 = i7 * 2;
                int[][] iArr2 = f14623c;
                iArr[i8] = iArr2[iDigit][i7];
                iArr[i8 + 1] = iArr2[iDigit2][i7];
            }
            iB += n.b(zArr, iB, iArr, true);
        }
        n.b(zArr, iB, f14622b, true);
        return zArr;
    }
}
