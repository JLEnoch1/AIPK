package com.google.zxing.qrcode.decoder;

import com.google.zxing.m;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u3.c f5986a = new u3.c(u3.a.f14022l);

    private void a(byte[] bArr, int i6) throws com.google.zxing.d {
        int length = bArr.length;
        int[] iArr = new int[length];
        for (int i7 = 0; i7 < length; i7++) {
            iArr[i7] = bArr[i7] & 255;
        }
        try {
            this.f5986a.a(iArr, bArr.length - i6);
            for (int i8 = 0; i8 < i6; i8++) {
                bArr[i8] = (byte) iArr[i8];
            }
        } catch (u3.e unused) {
            throw com.google.zxing.d.getChecksumInstance();
        }
    }

    private s3.e b(a aVar, Map map) throws com.google.zxing.d, com.google.zxing.h {
        j jVarE = aVar.e();
        f fVarD = aVar.d().d();
        b[] bVarArrB = b.b(aVar.c(), jVarE, fVarD);
        int iC = 0;
        for (b bVar : bVarArrB) {
            iC += bVar.c();
        }
        byte[] bArr = new byte[iC];
        int i6 = 0;
        for (b bVar2 : bVarArrB) {
            byte[] bArrA = bVar2.a();
            int iC2 = bVar2.c();
            a(bArrA, iC2);
            int i7 = 0;
            while (i7 < iC2) {
                bArr[i6] = bArrA[i7];
                i7++;
                i6++;
            }
        }
        return d.a(bArr, jVarE, fVarD, map);
    }

    public s3.e c(s3.b bVar, Map map) throws m {
        com.google.zxing.d e6;
        a aVar = new a(bVar);
        com.google.zxing.h hVar = null;
        try {
            return b(aVar, map);
        } catch (com.google.zxing.d e7) {
            e6 = e7;
            try {
                aVar.f();
                aVar.g(true);
                aVar.e();
                aVar.d();
                aVar.b();
                s3.e eVarB = b(aVar, map);
                eVarB.i(new i(true));
                return eVarB;
            } catch (com.google.zxing.d | com.google.zxing.h e8) {
                if (hVar != null) {
                    throw hVar;
                }
                if (e6 != null) {
                    throw e6;
                }
                throw e8;
            }
        } catch (com.google.zxing.h e9) {
            e6 = null;
            hVar = e9;
            aVar.f();
            aVar.g(true);
            aVar.e();
            aVar.d();
            aVar.b();
            s3.e eVarB2 = b(aVar, map);
            eVarB2.i(new i(true));
            return eVarB2;
        }
    }
}
