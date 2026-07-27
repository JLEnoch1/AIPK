package defpackage;

import defpackage.on4;
import java.util.Hashtable;

/* JADX INFO: loaded from: classes4.dex */
public class aq4 implements iu4 {
    public static final byte[] h = {1};
    public static final Hashtable i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public up4 f1895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f1896b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f1897c;
    public long d;
    public rx4 e;
    public int f;
    public int g;

    static {
        Hashtable hashtable = new Hashtable();
        i = hashtable;
        hashtable.put("SHA-1", 440);
        hashtable.put("SHA-224", 440);
        hashtable.put("SHA-256", 440);
        hashtable.put("SHA-512/256", 440);
        hashtable.put("SHA-512/224", 440);
        hashtable.put("SHA-384", 888);
        hashtable.put("SHA-512", 888);
    }

    public aq4(up4 up4Var, int i2, rx4 rx4Var, byte[] bArr, byte[] bArr2) {
        if (i2 > tx4.a(up4Var)) {
            throw new IllegalArgumentException("Requested security strength is not supported by the derivation function");
        }
        on4.a aVar = (on4.a) rx4Var;
        if (aVar.a() < i2) {
            throw new IllegalArgumentException("Not enough entropy for security strength required");
        }
        this.f1895a = up4Var;
        this.e = aVar;
        this.f = i2;
        this.g = ((Integer) i.get("SHA-512")).intValue();
        byte[] bArrB = tx4.b(this.f1895a, fo4.d(c(), bArr2, bArr), this.g);
        this.f1896b = bArrB;
        byte[] bArr3 = new byte[bArrB.length + 1];
        System.arraycopy(bArrB, 0, bArr3, 1, bArrB.length);
        this.f1897c = tx4.b(this.f1895a, bArr3, this.g);
        this.d = 1L;
    }

    public int a(byte[] bArr, byte[] bArr2, boolean z) {
        int length = bArr.length * 8;
        if (length > 262144) {
            throw new IllegalArgumentException("Number of bits per request limited to 262144");
        }
        if (this.d > 140737488355328L) {
            return -1;
        }
        if (z) {
            e(null);
        }
        byte[] bArr3 = this.f1896b;
        this.f1895a.getClass();
        int i2 = length / 8;
        int i3 = i2 / 64;
        int length2 = bArr3.length;
        byte[] bArr4 = new byte[length2];
        System.arraycopy(bArr3, 0, bArr4, 0, bArr3.length);
        byte[] bArr5 = new byte[i2];
        this.f1895a.getClass();
        byte[] bArr6 = new byte[64];
        for (int i4 = 0; i4 <= i3; i4++) {
            ((xp4) this.f1895a).f(bArr4, 0, length2);
            ((xp4) this.f1895a).a(bArr6, 0);
            int i5 = i4 * 64;
            int i6 = i2 - i5;
            if (i6 > 64) {
                i6 = 64;
            }
            System.arraycopy(bArr6, 0, bArr5, i5, i6);
            b(bArr4, h);
        }
        byte[] bArr7 = this.f1896b;
        byte[] bArr8 = new byte[bArr7.length + 1];
        System.arraycopy(bArr7, 0, bArr8, 1, bArr7.length);
        bArr8[0] = 3;
        b(this.f1896b, d(bArr8));
        b(this.f1896b, this.f1897c);
        b(this.f1896b, new byte[]{(byte) (r4 >> 24), (byte) (r4 >> 16), (byte) (r4 >> 8), (byte) this.d});
        this.d++;
        System.arraycopy(bArr5, 0, bArr, 0, bArr.length);
        return length;
    }

    public final void b(byte[] bArr, byte[] bArr2) {
        int i2 = 0;
        for (int i3 = 1; i3 <= bArr2.length; i3++) {
            int i4 = (bArr[bArr.length - i3] & 255) + (bArr2[bArr2.length - i3] & 255) + i2;
            i2 = i4 > 255 ? 1 : 0;
            bArr[bArr.length - i3] = (byte) i4;
        }
        for (int length = bArr2.length + 1; length <= bArr.length; length++) {
            int i5 = (bArr[bArr.length - length] & 255) + i2;
            i2 = i5 > 255 ? 1 : 0;
            bArr[bArr.length - length] = (byte) i5;
        }
    }

    public final byte[] c() {
        byte[] bArrB = ((on4.a) this.e).b();
        if (bArrB.length >= (this.f + 7) / 8) {
            return bArrB;
        }
        throw new IllegalStateException("Insufficient entropy provided by entropy source");
    }

    public final byte[] d(byte[] bArr) {
        this.f1895a.getClass();
        byte[] bArr2 = new byte[64];
        ((xp4) this.f1895a).f(bArr, 0, bArr.length);
        ((xp4) this.f1895a).a(bArr2, 0);
        return bArr2;
    }

    public void e(byte[] bArr) {
        byte[] bArrB = tx4.b(this.f1895a, fo4.e(h, this.f1896b, c(), bArr), this.g);
        this.f1896b = bArrB;
        byte[] bArr2 = new byte[bArrB.length + 1];
        bArr2[0] = 0;
        System.arraycopy(bArrB, 0, bArr2, 1, bArrB.length);
        this.f1897c = tx4.b(this.f1895a, bArr2, this.g);
        this.d = 1L;
    }
}
