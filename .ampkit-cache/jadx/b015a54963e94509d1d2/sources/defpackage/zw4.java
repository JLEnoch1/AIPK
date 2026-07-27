package defpackage;

import io.flutter.embedding.android.KeyboardMap;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zw4 {
    public static int a(byte[] bArr, int i) {
        int i2 = bArr[i] << 24;
        int i3 = i + 1;
        int i4 = i2 | ((bArr[i3] & 255) << 16);
        int i5 = i3 + 1;
        return (bArr[i5 + 1] & 255) | i4 | ((bArr[i5] & 255) << 8);
    }

    public static void b(int i, byte[] bArr, int i2) {
        bArr[i2] = (byte) (i >>> 24);
        int i3 = i2 + 1;
        bArr[i3] = (byte) (i >>> 16);
        int i4 = i3 + 1;
        bArr[i4] = (byte) (i >>> 8);
        bArr[i4 + 1] = (byte) i;
    }

    public static void c(long j, byte[] bArr, int i) {
        b((int) (j >>> 32), bArr, i);
        b((int) (j & KeyboardMap.kValueMask), bArr, i + 4);
    }
}
