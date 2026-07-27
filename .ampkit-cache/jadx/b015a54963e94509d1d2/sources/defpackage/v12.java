package defpackage;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class v12 implements j43 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final q83[] f26968b = new q83[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v90 f26969a = new v90();

    private static qm c(qm qmVar) throws NotFoundException {
        int[] iArrF = qmVar.f();
        if (iArrF == null) {
            throw NotFoundException.getNotFoundInstance();
        }
        int i = iArrF[0];
        int i2 = iArrF[1];
        int i3 = iArrF[2];
        int i4 = iArrF[3];
        qm qmVar2 = new qm(30, 33);
        for (int i5 = 0; i5 < 33; i5++) {
            int i6 = (((i5 * i4) + (i4 / 2)) / 33) + i2;
            for (int i7 = 0; i7 < 30; i7++) {
                if (qmVar.d(((((i7 * i3) + (i3 / 2)) + (((i5 & 1) * i3) / 2)) / 30) + i, i6)) {
                    qmVar2.n(i7, i5);
                }
            }
        }
        return qmVar2;
    }

    @Override // defpackage.j43
    public g83 a(vl vlVar, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        if (map == null || !map.containsKey(DecodeHintType.PURE_BARCODE)) {
            throw NotFoundException.getNotFoundInstance();
        }
        ca0 ca0VarB = this.f26969a.b(c(vlVar.b()), map);
        g83 g83Var = new g83(ca0VarB.h(), ca0VarB.e(), f26968b, BarcodeFormat.MAXICODE);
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
