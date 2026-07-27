package defpackage;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.datamatrix.decoder.c;
import com.google.zxing.datamatrix.detector.Detector;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class r70 implements j43 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final q83[] f25821b = new q83[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f25822a = new c();

    private static qm c(qm qmVar) throws NotFoundException {
        int[] iArrI = qmVar.i();
        int[] iArrE = qmVar.e();
        if (iArrI == null || iArrE == null) {
            throw NotFoundException.getNotFoundInstance();
        }
        int iD = d(iArrI, qmVar);
        int i = iArrI[1];
        int i2 = iArrE[1];
        int i3 = iArrI[0];
        int i4 = ((iArrE[0] - i3) + 1) / iD;
        int i5 = ((i2 - i) + 1) / iD;
        if (i4 <= 0 || i5 <= 0) {
            throw NotFoundException.getNotFoundInstance();
        }
        int i6 = iD / 2;
        int i7 = i + i6;
        int i8 = i3 + i6;
        qm qmVar2 = new qm(i4, i5);
        for (int i9 = 0; i9 < i5; i9++) {
            int i10 = (i9 * iD) + i7;
            for (int i11 = 0; i11 < i4; i11++) {
                if (qmVar.d((i11 * iD) + i8, i10)) {
                    qmVar2.n(i11, i9);
                }
            }
        }
        return qmVar2;
    }

    private static int d(int[] iArr, qm qmVar) throws NotFoundException {
        int iK = qmVar.k();
        int i = iArr[0];
        int i2 = iArr[1];
        while (i < iK && qmVar.d(i, i2)) {
            i++;
        }
        if (i == iK) {
            throw NotFoundException.getNotFoundInstance();
        }
        int i3 = i - iArr[0];
        if (i3 != 0) {
            return i3;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    @Override // defpackage.j43
    public g83 a(vl vlVar, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        q83[] q83VarArrB;
        ca0 ca0VarB;
        if (map == null || !map.containsKey(DecodeHintType.PURE_BARCODE)) {
            vh0 vh0VarC = new Detector(vlVar.b()).c();
            ca0 ca0VarB2 = this.f25822a.b(vh0VarC.a());
            q83VarArrB = vh0VarC.b();
            ca0VarB = ca0VarB2;
        } else {
            ca0VarB = this.f25822a.b(c(vlVar.b()));
            q83VarArrB = f25821b;
        }
        g83 g83Var = new g83(ca0VarB.h(), ca0VarB.e(), q83VarArrB, BarcodeFormat.DATA_MATRIX);
        List<byte[]> listA = ca0VarB.a();
        if (listA != null) {
            g83Var.j(ResultMetadataType.BYTE_SEGMENTS, listA);
        }
        String strB = ca0VarB.b();
        if (strB != null) {
            g83Var.j(ResultMetadataType.ERROR_CORRECTION_LEVEL, strB);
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
