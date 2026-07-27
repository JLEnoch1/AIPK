package x4;

import java.security.SecureRandom;

/* JADX INFO: loaded from: classes.dex */
public class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private z4.a f14632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private y4.a f14633b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f14635d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final byte[] f14638g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final byte[] f14639h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private byte[] f14640i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private byte[] f14641j;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SecureRandom f14634c = new SecureRandom();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f14636e = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f14637f = 0;

    public a(char[] cArr, f5.a aVar) throws a5.a {
        if (cArr == null || cArr.length == 0) {
            throw new a5.a("input password is empty or null");
        }
        if (aVar != f5.a.KEY_STRENGTH_128 && aVar != f5.a.KEY_STRENGTH_256) {
            throw new a5.a("Invalid AES key strength");
        }
        this.f14635d = false;
        this.f14639h = new byte[16];
        this.f14638g = new byte[16];
        f(cArr, aVar);
    }

    private byte[] b(int i6) throws a5.a {
        if (i6 != 8 && i6 != 16) {
            throw new a5.a("invalid salt size, cannot generate salt");
        }
        int i7 = i6 == 8 ? 2 : 4;
        byte[] bArr = new byte[i6];
        for (int i8 = 0; i8 < i7; i8++) {
            int iNextInt = this.f14634c.nextInt();
            int i9 = i8 * 4;
            bArr[i9] = (byte) (iNextInt >> 24);
            bArr[i9 + 1] = (byte) (iNextInt >> 16);
            bArr[i9 + 2] = (byte) (iNextInt >> 8);
            bArr[i9 + 3] = (byte) iNextInt;
        }
        return bArr;
    }

    private void f(char[] cArr, f5.a aVar) throws a5.a {
        byte[] bArrB = b(aVar.getSaltLength());
        this.f14641j = bArrB;
        byte[] bArrA = b.a(bArrB, cArr, aVar);
        this.f14640i = b.b(bArrA, aVar);
        this.f14632a = b.c(bArrA, aVar);
        this.f14633b = b.d(bArrA, aVar);
    }

    @Override // x4.c
    public int a(byte[] bArr, int i6, int i7) throws a5.a {
        int i8;
        if (this.f14635d) {
            throw new a5.a("AES Encrypter is in finished state (A non 16 byte block has already been passed to encrypter)");
        }
        if (i7 % 16 != 0) {
            this.f14635d = true;
        }
        int i9 = i6;
        while (true) {
            int i10 = i6 + i7;
            if (i9 >= i10) {
                return i7;
            }
            int i11 = i9 + 16;
            this.f14637f = i11 <= i10 ? 16 : i10 - i9;
            b.e(this.f14638g, this.f14636e);
            this.f14632a.e(this.f14638g, this.f14639h);
            int i12 = 0;
            while (true) {
                i8 = this.f14637f;
                if (i12 < i8) {
                    int i13 = i9 + i12;
                    bArr[i13] = (byte) (bArr[i13] ^ this.f14639h[i12]);
                    i12++;
                }
            }
            this.f14633b.e(bArr, i9, i8);
            this.f14636e++;
            i9 = i11;
        }
    }

    public byte[] c() {
        return this.f14640i;
    }

    public byte[] d() {
        byte[] bArr = new byte[10];
        System.arraycopy(this.f14633b.d(), 0, bArr, 0, 10);
        return bArr;
    }

    public byte[] e() {
        return this.f14641j;
    }
}
