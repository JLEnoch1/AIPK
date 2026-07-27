package com.google.zxing.qrcode.decoder;

/* JADX INFO: loaded from: classes.dex */
final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s3.b f5978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private j f5979b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private g f5980c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f5981d;

    a(s3.b bVar) throws com.google.zxing.h {
        int iG = bVar.g();
        if (iG < 21 || (iG & 3) != 1) {
            throw com.google.zxing.h.getFormatInstance();
        }
        this.f5978a = bVar;
    }

    private int a(int i6, int i7, int i8) {
        return this.f5981d ? this.f5978a.e(i7, i6) : this.f5978a.e(i6, i7) ? (i8 << 1) | 1 : i8 << 1;
    }

    void b() {
        int i6 = 0;
        while (i6 < this.f5978a.i()) {
            int i7 = i6 + 1;
            for (int i8 = i7; i8 < this.f5978a.g(); i8++) {
                if (this.f5978a.e(i6, i8) != this.f5978a.e(i8, i6)) {
                    this.f5978a.d(i8, i6);
                    this.f5978a.d(i6, i8);
                }
            }
            i6 = i7;
        }
    }

    byte[] c() throws com.google.zxing.h {
        g gVarD = d();
        j jVarE = e();
        c cVar = c.values()[gVarD.c()];
        int iG = this.f5978a.g();
        cVar.unmaskBitMatrix(this.f5978a, iG);
        s3.b bVarA = jVarE.a();
        byte[] bArr = new byte[jVarE.h()];
        int i6 = iG - 1;
        boolean z5 = true;
        int i7 = i6;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        while (i7 > 0) {
            if (i7 == 6) {
                i7--;
            }
            for (int i11 = 0; i11 < iG; i11++) {
                int i12 = z5 ? i6 - i11 : i11;
                for (int i13 = 0; i13 < 2; i13++) {
                    int i14 = i7 - i13;
                    if (!bVarA.e(i14, i12)) {
                        i9++;
                        i10 <<= 1;
                        if (this.f5978a.e(i14, i12)) {
                            i10 |= 1;
                        }
                        if (i9 == 8) {
                            bArr[i8] = (byte) i10;
                            i8++;
                            i9 = 0;
                            i10 = 0;
                        }
                    }
                }
            }
            z5 = !z5;
            i7 -= 2;
        }
        if (i8 == jVarE.h()) {
            return bArr;
        }
        throw com.google.zxing.h.getFormatInstance();
    }

    g d() throws com.google.zxing.h {
        g gVar = this.f5980c;
        if (gVar != null) {
            return gVar;
        }
        int iA = 0;
        int iA2 = 0;
        for (int i6 = 0; i6 < 6; i6++) {
            iA2 = a(i6, 8, iA2);
        }
        int iA3 = a(8, 7, a(8, 8, a(7, 8, iA2)));
        for (int i7 = 5; i7 >= 0; i7--) {
            iA3 = a(8, i7, iA3);
        }
        int iG = this.f5978a.g();
        int i8 = iG - 7;
        for (int i9 = iG - 1; i9 >= i8; i9--) {
            iA = a(8, i9, iA);
        }
        for (int i10 = iG - 8; i10 < iG; i10++) {
            iA = a(i10, 8, iA);
        }
        g gVarA = g.a(iA3, iA);
        this.f5980c = gVarA;
        if (gVarA != null) {
            return gVarA;
        }
        throw com.google.zxing.h.getFormatInstance();
    }

    j e() throws com.google.zxing.h {
        j jVar = this.f5979b;
        if (jVar != null) {
            return jVar;
        }
        int iG = this.f5978a.g();
        int i6 = (iG - 17) / 4;
        if (i6 <= 6) {
            return j.i(i6);
        }
        int i7 = iG - 11;
        int iA = 0;
        int iA2 = 0;
        for (int i8 = 5; i8 >= 0; i8--) {
            for (int i9 = iG - 9; i9 >= i7; i9--) {
                iA2 = a(i9, i8, iA2);
            }
        }
        j jVarC = j.c(iA2);
        if (jVarC != null && jVarC.e() == iG) {
            this.f5979b = jVarC;
            return jVarC;
        }
        for (int i10 = 5; i10 >= 0; i10--) {
            for (int i11 = iG - 9; i11 >= i7; i11--) {
                iA = a(i10, i11, iA);
            }
        }
        j jVarC2 = j.c(iA);
        if (jVarC2 == null || jVarC2.e() != iG) {
            throw com.google.zxing.h.getFormatInstance();
        }
        this.f5979b = jVarC2;
        return jVarC2;
    }

    void f() {
        if (this.f5980c == null) {
            return;
        }
        c.values()[this.f5980c.c()].unmaskBitMatrix(this.f5978a, this.f5978a.g());
    }

    void g(boolean z5) {
        this.f5979b = null;
        this.f5980c = null;
        this.f5981d = z5;
    }
}
