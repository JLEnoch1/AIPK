package a4;

import com.google.zxing.c;
import com.google.zxing.k;
import com.google.zxing.m;
import com.google.zxing.n;
import com.google.zxing.o;
import com.google.zxing.p;
import com.google.zxing.qrcode.decoder.e;
import com.google.zxing.qrcode.decoder.i;
import java.util.List;
import java.util.Map;
import s3.g;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final p[] f130b = new p[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f131a = new e();

    private static s3.b c(s3.b bVar) throws k {
        int[] iArrH = bVar.h();
        int[] iArrF = bVar.f();
        if (iArrH == null || iArrF == null) {
            throw k.getNotFoundInstance();
        }
        float fD = d(iArrH, bVar);
        int i6 = iArrH[1];
        int i7 = iArrF[1];
        int i8 = iArrH[0];
        int i9 = iArrF[0];
        if (i8 >= i9 || i6 >= i7) {
            throw k.getNotFoundInstance();
        }
        int i10 = i7 - i6;
        if (i10 != i9 - i8 && (i9 = i8 + i10) >= bVar.i()) {
            throw k.getNotFoundInstance();
        }
        int iRound = Math.round(((i9 - i8) + 1) / fD);
        int iRound2 = Math.round((i10 + 1) / fD);
        if (iRound <= 0 || iRound2 <= 0) {
            throw k.getNotFoundInstance();
        }
        if (iRound2 != iRound) {
            throw k.getNotFoundInstance();
        }
        int i11 = (int) (fD / 2.0f);
        int i12 = i6 + i11;
        int i13 = i8 + i11;
        int i14 = (((int) ((iRound - 1) * fD)) + i13) - i9;
        if (i14 > 0) {
            if (i14 > i11) {
                throw k.getNotFoundInstance();
            }
            i13 -= i14;
        }
        int i15 = (((int) ((iRound2 - 1) * fD)) + i12) - i7;
        if (i15 > 0) {
            if (i15 > i11) {
                throw k.getNotFoundInstance();
            }
            i12 -= i15;
        }
        s3.b bVar2 = new s3.b(iRound, iRound2);
        for (int i16 = 0; i16 < iRound2; i16++) {
            int i17 = ((int) (i16 * fD)) + i12;
            for (int i18 = 0; i18 < iRound; i18++) {
                if (bVar.e(((int) (i18 * fD)) + i13, i17)) {
                    bVar2.j(i18, i16);
                }
            }
        }
        return bVar2;
    }

    private static float d(int[] iArr, s3.b bVar) throws k {
        int iG = bVar.g();
        int i6 = bVar.i();
        int i7 = iArr[0];
        boolean z5 = true;
        int i8 = iArr[1];
        int i9 = 0;
        while (i7 < i6 && i8 < iG) {
            if (z5 != bVar.e(i7, i8)) {
                i9++;
                if (i9 == 5) {
                    break;
                }
                z5 = !z5;
            }
            i7++;
            i8++;
        }
        if (i7 == i6 || i8 == iG) {
            throw k.getNotFoundInstance();
        }
        return (i7 - iArr[0]) / 7.0f;
    }

    public n a(c cVar) {
        return b(cVar, null);
    }

    public final n b(c cVar, Map map) throws m {
        p[] pVarArrB;
        s3.e eVarC;
        if (map == null || !map.containsKey(com.google.zxing.e.PURE_BARCODE)) {
            g gVarE = new com.google.zxing.qrcode.detector.c(cVar.a()).e(map);
            s3.e eVarC2 = this.f131a.c(gVarE.a(), map);
            pVarArrB = gVarE.b();
            eVarC = eVarC2;
        } else {
            eVarC = this.f131a.c(c(cVar.a()), map);
            pVarArrB = f130b;
        }
        if (eVarC.c() instanceof i) {
            ((i) eVarC.c()).a(pVarArrB);
        }
        n nVar = new n(eVarC.g(), eVarC.d(), pVarArrB, com.google.zxing.a.QR_CODE);
        List listA = eVarC.a();
        if (listA != null) {
            nVar.b(o.BYTE_SEGMENTS, listA);
        }
        String strB = eVarC.b();
        if (strB != null) {
            nVar.b(o.ERROR_CORRECTION_LEVEL, strB);
        }
        if (eVarC.h()) {
            nVar.b(o.STRUCTURED_APPEND_SEQUENCE, Integer.valueOf(eVarC.f()));
            nVar.b(o.STRUCTURED_APPEND_PARITY, Integer.valueOf(eVarC.e()));
        }
        return nVar;
    }
}
