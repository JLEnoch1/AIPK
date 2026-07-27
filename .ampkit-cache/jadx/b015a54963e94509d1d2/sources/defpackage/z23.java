package defpackage;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.qrcode.decoder.d;
import com.google.zxing.qrcode.decoder.f;
import com.google.zxing.qrcode.detector.c;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class z23 implements j43 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final q83[] f28599b = new q83[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f28600a = new d();

    private static qm c(qm qmVar) throws NotFoundException {
        int[] iArrI = qmVar.i();
        int[] iArrE = qmVar.e();
        if (iArrI == null || iArrE == null) {
            throw NotFoundException.getNotFoundInstance();
        }
        float fD = d(iArrI, qmVar);
        int i = iArrI[1];
        int i2 = iArrE[1];
        int i3 = iArrI[0];
        int i4 = iArrE[0];
        if (i3 >= i4 || i >= i2) {
            throw NotFoundException.getNotFoundInstance();
        }
        int i5 = i2 - i;
        if (i5 != i4 - i3 && (i4 = i3 + i5) >= qmVar.k()) {
            throw NotFoundException.getNotFoundInstance();
        }
        int iRound = Math.round(((i4 - i3) + 1) / fD);
        int iRound2 = Math.round((i5 + 1) / fD);
        if (iRound <= 0 || iRound2 <= 0) {
            throw NotFoundException.getNotFoundInstance();
        }
        if (iRound2 != iRound) {
            throw NotFoundException.getNotFoundInstance();
        }
        int i6 = (int) (fD / 2.0f);
        int i7 = i + i6;
        int i8 = i3 + i6;
        int i9 = (((int) ((iRound - 1) * fD)) + i8) - i4;
        if (i9 > 0) {
            if (i9 > i6) {
                throw NotFoundException.getNotFoundInstance();
            }
            i8 -= i9;
        }
        int i10 = (((int) ((iRound2 - 1) * fD)) + i7) - i2;
        if (i10 > 0) {
            if (i10 > i6) {
                throw NotFoundException.getNotFoundInstance();
            }
            i7 -= i10;
        }
        qm qmVar2 = new qm(iRound, iRound2);
        for (int i11 = 0; i11 < iRound2; i11++) {
            int i12 = ((int) (i11 * fD)) + i7;
            for (int i13 = 0; i13 < iRound; i13++) {
                if (qmVar.d(((int) (i13 * fD)) + i8, i12)) {
                    qmVar2.n(i13, i11);
                }
            }
        }
        return qmVar2;
    }

    private static float d(int[] iArr, qm qmVar) throws NotFoundException {
        int iG = qmVar.g();
        int iK = qmVar.k();
        int i = iArr[0];
        boolean z = true;
        int i2 = iArr[1];
        int i3 = 0;
        while (i < iK && i2 < iG) {
            if (z != qmVar.d(i, i2)) {
                i3++;
                if (i3 == 5) {
                    break;
                }
                z = !z;
            }
            i++;
            i2++;
        }
        if (i == iK || i2 == iG) {
            throw NotFoundException.getNotFoundInstance();
        }
        return (i - iArr[0]) / 7.0f;
    }

    @Override // defpackage.j43
    public final g83 a(vl vlVar, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        q83[] q83VarArrB;
        ca0 ca0VarB;
        if (map == null || !map.containsKey(DecodeHintType.PURE_BARCODE)) {
            vh0 vh0VarE = new c(vlVar.b()).e(map);
            ca0 ca0VarB2 = this.f28600a.b(vh0VarE.a(), map);
            q83VarArrB = vh0VarE.b();
            ca0VarB = ca0VarB2;
        } else {
            ca0VarB = this.f28600a.b(c(vlVar.b()), map);
            q83VarArrB = f28599b;
        }
        if (ca0VarB.d() instanceof f) {
            ((f) ca0VarB.d()).a(q83VarArrB);
        }
        g83 g83Var = new g83(ca0VarB.h(), ca0VarB.e(), q83VarArrB, BarcodeFormat.QR_CODE);
        List<byte[]> listA = ca0VarB.a();
        if (listA != null) {
            g83Var.j(ResultMetadataType.BYTE_SEGMENTS, listA);
        }
        String strB = ca0VarB.b();
        if (strB != null) {
            g83Var.j(ResultMetadataType.ERROR_CORRECTION_LEVEL, strB);
        }
        if (ca0VarB.i()) {
            g83Var.j(ResultMetadataType.STRUCTURED_APPEND_SEQUENCE, Integer.valueOf(ca0VarB.g()));
            g83Var.j(ResultMetadataType.STRUCTURED_APPEND_PARITY, Integer.valueOf(ca0VarB.f()));
        }
        return g83Var;
    }

    @Override // defpackage.j43
    public g83 b(vl vlVar) throws NotFoundException, ChecksumException, FormatException {
        return a(vlVar, null);
    }

    @Override // defpackage.j43
    public void reset() {
    }
}
