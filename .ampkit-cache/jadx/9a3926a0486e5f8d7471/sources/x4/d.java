package x4;

import java.security.SecureRandom;

/* JADX INFO: loaded from: classes.dex */
public class d implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final z4.b f14642a = new z4.b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f14643b;

    public d(char[] cArr, long j6) throws a5.a {
        f(cArr, j6);
    }

    private void f(char[] cArr, long j6) throws a5.a {
        if (cArr == null || cArr.length <= 0) {
            throw new a5.a("input password is null or empty, cannot initialize standard encrypter");
        }
        this.f14642a.c(cArr);
        this.f14643b = d();
        this.f14642a.c(cArr);
        byte[] bArr = this.f14643b;
        bArr[11] = (byte) (j6 >>> 24);
        bArr[10] = (byte) (j6 >>> 16);
        c(bArr);
    }

    @Override // x4.c
    public int a(byte[] bArr, int i6, int i7) throws a5.a {
        if (i7 < 0) {
            throw new a5.a("invalid length specified to decrpyt data");
        }
        for (int i8 = i6; i8 < i6 + i7; i8++) {
            bArr[i8] = b(bArr[i8]);
        }
        return i7;
    }

    protected byte b(byte b6) {
        byte b7 = (byte) ((this.f14642a.b() & 255) ^ b6);
        this.f14642a.d(b6);
        return b7;
    }

    public int c(byte[] bArr) {
        bArr.getClass();
        return a(bArr, 0, bArr.length);
    }

    protected byte[] d() {
        byte[] bArr = new byte[12];
        SecureRandom secureRandom = new SecureRandom();
        for (int i6 = 0; i6 < 12; i6++) {
            bArr[i6] = b((byte) secureRandom.nextInt(256));
        }
        return bArr;
    }

    public byte[] e() {
        return this.f14643b;
    }
}
