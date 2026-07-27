package cn.sharesdk.dingding.friends;

import com.umeng.analytics.pro.ei;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final char[] f2613a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f2614b;

    static {
        char[] charArray = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".toCharArray();
        f2613a = charArray;
        int[] iArr = new int[256];
        f2614b = iArr;
        Arrays.fill(iArr, -1);
        int length = charArray.length;
        for (int i = 0; i < length; i++) {
            f2614b[f2613a[i]] = i;
        }
        f2614b[61] = 0;
    }

    public static final byte[] a(byte[] bArr, boolean z) {
        int length = bArr != null ? bArr.length : 0;
        if (length == 0) {
            return new byte[0];
        }
        int i = (length / 3) * 3;
        int i2 = length - 1;
        int i3 = ((i2 / 3) + 1) << 2;
        int i4 = i3 + (z ? ((i3 - 1) / 76) << 1 : 0);
        byte[] bArr2 = new byte[i4];
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (i5 < i) {
            int i8 = i5 + 1;
            int i9 = i8 + 1;
            int i10 = ((bArr[i5] & 255) << 16) | ((bArr[i8] & 255) << 8);
            int i11 = i9 + 1;
            int i12 = i10 | (bArr[i9] & 255);
            int i13 = i6 + 1;
            char[] cArr = f2613a;
            bArr2[i6] = (byte) cArr[(i12 >>> 18) & 63];
            int i14 = i13 + 1;
            bArr2[i13] = (byte) cArr[(i12 >>> 12) & 63];
            int i15 = i14 + 1;
            bArr2[i14] = (byte) cArr[(i12 >>> 6) & 63];
            i6 = i15 + 1;
            bArr2[i15] = (byte) cArr[i12 & 63];
            if (z && (i7 = i7 + 1) == 19 && i6 < i4 - 2) {
                int i16 = i6 + 1;
                bArr2[i6] = ei.k;
                i6 = i16 + 1;
                bArr2[i16] = 10;
                i7 = 0;
            }
            i5 = i11;
        }
        int i17 = length - i;
        if (i17 > 0) {
            int i18 = ((bArr[i] & 255) << 10) | (i17 == 2 ? (bArr[i2] & 255) << 2 : 0);
            char[] cArr2 = f2613a;
            bArr2[i4 - 4] = (byte) cArr2[i18 >> 12];
            bArr2[i4 - 3] = (byte) cArr2[(i18 >>> 6) & 63];
            bArr2[i4 - 2] = i17 == 2 ? (byte) cArr2[i18 & 63] : (byte) 61;
            bArr2[i4 - 1] = 61;
        }
        return bArr2;
    }
}
