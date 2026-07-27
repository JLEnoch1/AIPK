package com.google.zxing.qrcode.decoder;

import com.google.zxing.qrcode.decoder.j;

/* JADX INFO: loaded from: classes.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f5982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f5983b;

    private b(int i6, byte[] bArr) {
        this.f5982a = i6;
        this.f5983b = bArr;
    }

    static b[] b(byte[] bArr, j jVar, f fVar) {
        if (bArr.length != jVar.h()) {
            throw new IllegalArgumentException();
        }
        j.b bVarF = jVar.f(fVar);
        j.a[] aVarArrA = bVarF.a();
        int iA = 0;
        for (j.a aVar : aVarArrA) {
            iA += aVar.a();
        }
        b[] bVarArr = new b[iA];
        int i6 = 0;
        for (j.a aVar2 : aVarArrA) {
            int i7 = 0;
            while (i7 < aVar2.a()) {
                int iB = aVar2.b();
                bVarArr[i6] = new b(iB, new byte[bVarF.b() + iB]);
                i7++;
                i6++;
            }
        }
        int length = bVarArr[0].f5983b.length;
        int i8 = iA - 1;
        while (i8 >= 0 && bVarArr[i8].f5983b.length != length) {
            i8--;
        }
        int i9 = i8 + 1;
        int iB2 = length - bVarF.b();
        int i10 = 0;
        for (int i11 = 0; i11 < iB2; i11++) {
            int i12 = 0;
            while (i12 < i6) {
                bVarArr[i12].f5983b[i11] = bArr[i10];
                i12++;
                i10++;
            }
        }
        int i13 = i9;
        while (i13 < i6) {
            bVarArr[i13].f5983b[iB2] = bArr[i10];
            i13++;
            i10++;
        }
        int length2 = bVarArr[0].f5983b.length;
        while (iB2 < length2) {
            int i14 = 0;
            while (i14 < i6) {
                bVarArr[i14].f5983b[i14 < i9 ? iB2 : iB2 + 1] = bArr[i10];
                i14++;
                i10++;
            }
            iB2++;
        }
        return bVarArr;
    }

    byte[] a() {
        return this.f5983b;
    }

    int c() {
        return this.f5982a;
    }
}
