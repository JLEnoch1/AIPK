package y4;

import i5.i0;
import okhttp3.dnsoverhttps.DnsOverHttps;
import okhttp3.internal.http2.Http2Connection;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f14753a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d f14754b;

    public b(c cVar) {
        this(cVar, null);
    }

    private byte[] b(d dVar, byte[] bArr, int i6, int i7) {
        byte[] bArr2 = bArr == null ? new byte[0] : bArr;
        int iB = dVar.b();
        int iE = e(i7, iB);
        int i8 = i7 - ((iE - 1) * iB);
        byte[] bArr3 = new byte[iE * iB];
        int i9 = 0;
        for (int i10 = 1; i10 <= iE; i10++) {
            c(bArr3, i9, dVar, bArr2, i6, i10);
            i9 += iB;
        }
        if (i8 >= iB) {
            return bArr3;
        }
        byte[] bArr4 = new byte[i7];
        System.arraycopy(bArr3, 0, bArr4, 0, i7);
        return bArr4;
    }

    private void c(byte[] bArr, int i6, d dVar, byte[] bArr2, int i7, int i8) {
        int iB = dVar.b();
        byte[] bArr3 = new byte[iB];
        byte[] bArrA = new byte[bArr2.length + 4];
        System.arraycopy(bArr2, 0, bArrA, 0, bArr2.length);
        a(bArrA, bArr2.length, i8);
        for (int i9 = 0; i9 < i7; i9++) {
            bArrA = dVar.a(bArrA);
            g(bArr3, bArrA);
        }
        System.arraycopy(bArr3, 0, bArr, i6, iB);
    }

    private void d(byte[] bArr) {
        if (this.f14754b == null) {
            this.f14754b = new a(this.f14753a.a());
        }
        this.f14754b.c(bArr);
    }

    private int e(int i6, int i7) {
        return (i6 / i7) + (i6 % i7 > 0 ? 1 : 0);
    }

    private void g(byte[] bArr, byte[] bArr2) {
        for (int i6 = 0; i6 < bArr.length; i6++) {
            bArr[i6] = (byte) (bArr[i6] ^ bArr2[i6]);
        }
    }

    protected void a(byte[] bArr, int i6, int i7) {
        bArr[i6] = (byte) (i7 / Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE);
        bArr[i6 + 1] = (byte) (i7 / DnsOverHttps.MAX_RESPONSE_SIZE);
        bArr[i6 + 2] = (byte) (i7 / 256);
        bArr[i6 + 3] = (byte) i7;
    }

    public byte[] f(char[] cArr, int i6) {
        cArr.getClass();
        d(i0.a(cArr));
        if (i6 == 0) {
            i6 = this.f14754b.b();
        }
        return b(this.f14754b, this.f14753a.c(), this.f14753a.b(), i6);
    }

    public b(c cVar, d dVar) {
        this.f14753a = cVar;
        this.f14754b = dVar;
    }
}
