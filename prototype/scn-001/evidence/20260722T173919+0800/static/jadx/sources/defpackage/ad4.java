package defpackage;

import java.io.UnsupportedEncodingException;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class ad4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f1247a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f1248b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean f1249c = e();

    @Nullable
    public static zc4 d = null;
    private static boolean e = false;
    private static final byte[] f = a("RIFF");
    private static final byte[] g = a("WEBP");
    private static final byte[] h = a("VP8 ");
    private static final byte[] i = a("VP8L");
    private static final byte[] j = a("VP8X");

    private static byte[] a(String str) {
        try {
            return str.getBytes("ASCII");
        } catch (UnsupportedEncodingException e2) {
            throw new RuntimeException("ASCII not found!", e2);
        }
    }

    public static boolean b(byte[] bArr, int i2) {
        return j(bArr, i2 + 12, j) && ((bArr[i2 + 20] & 2) == 2);
    }

    public static boolean c(byte[] bArr, int i2, int i3) {
        return i3 >= 21 && j(bArr, i2 + 12, j);
    }

    public static boolean d(byte[] bArr, int i2) {
        return j(bArr, i2 + 12, j) && ((bArr[i2 + 20] & 16) == 16);
    }

    private static boolean e() {
        return true;
    }

    public static boolean f(byte[] bArr, int i2) {
        return j(bArr, i2 + 12, i);
    }

    public static boolean g(byte[] bArr, int i2) {
        return j(bArr, i2 + 12, h);
    }

    public static boolean h(byte[] bArr, int i2, int i3) {
        return i3 >= 20 && j(bArr, i2, f) && j(bArr, i2 + 8, g);
    }

    @Nullable
    public static zc4 i() {
        zc4 zc4Var;
        if (e) {
            return d;
        }
        try {
            zc4Var = (zc4) Class.forName("com.facebook.webpsupport.WebpBitmapFactoryImpl").newInstance();
        } catch (Throwable unused) {
            zc4Var = null;
        }
        e = true;
        return zc4Var;
    }

    private static boolean j(byte[] bArr, int i2, byte[] bArr2) {
        if (bArr2 == null || bArr == null || bArr2.length + i2 > bArr.length) {
            return false;
        }
        for (int i3 = 0; i3 < bArr2.length; i3++) {
            if (bArr[i3 + i2] != bArr2[i3]) {
                return false;
            }
        }
        return true;
    }
}
