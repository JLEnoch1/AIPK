package defpackage;

import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public abstract class fn2 implements j43 {
    /* JADX WARN: Code restructure failed: missing block: B:28:0x004d, code lost:
    
        r3 = r22.c(r11, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0051, code lost:
    
        r12 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00e1, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private defpackage.g83 d(defpackage.vl r22, java.util.Map<com.google.zxing.DecodeHintType, ?> r23) throws com.google.zxing.NotFoundException {
        /*
            Method dump skipped, instruction units count: 239
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fn2.d(vl, java.util.Map):g83");
    }

    protected static float e(int[] iArr, int[] iArr2, float f) {
        int length = iArr.length;
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            i += iArr[i3];
            i2 += iArr2[i3];
        }
        if (i < i2) {
            return Float.POSITIVE_INFINITY;
        }
        float f2 = i;
        float f3 = f2 / i2;
        float f4 = f * f3;
        float f5 = 0.0f;
        for (int i4 = 0; i4 < length; i4++) {
            float f6 = iArr2[i4] * f3;
            float f7 = iArr[i4];
            float f8 = f7 > f6 ? f7 - f6 : f6 - f7;
            if (f8 > f4) {
                return Float.POSITIVE_INFINITY;
            }
            f5 += f8;
        }
        return f5 / f2;
    }

    protected static void f(om omVar, int i, int[] iArr) throws NotFoundException {
        int length = iArr.length;
        int i2 = 0;
        Arrays.fill(iArr, 0, length, 0);
        int iG = omVar.g();
        if (i >= iG) {
            throw NotFoundException.getNotFoundInstance();
        }
        boolean z = !omVar.c(i);
        while (i < iG) {
            if (!(omVar.c(i) ^ z)) {
                i2++;
                if (i2 == length) {
                    break;
                }
                iArr[i2] = 1;
                z = !z;
            } else {
                iArr[i2] = iArr[i2] + 1;
            }
            i++;
        }
        if (i2 != length) {
            if (i2 != length - 1 || i != iG) {
                throw NotFoundException.getNotFoundInstance();
            }
        }
    }

    protected static void g(om omVar, int i, int[] iArr) throws NotFoundException {
        int length = iArr.length;
        boolean zC = omVar.c(i);
        while (i > 0 && length >= 0) {
            i--;
            if (omVar.c(i) != zC) {
                length--;
                zC = !zC;
            }
        }
        if (length >= 0) {
            throw NotFoundException.getNotFoundInstance();
        }
        f(omVar, i + 1, iArr);
    }

    @Override // defpackage.j43
    public g83 a(vl vlVar, Map<DecodeHintType, ?> map) throws NotFoundException, FormatException {
        try {
            return d(vlVar, map);
        } catch (NotFoundException e) {
            if (!(map != null && map.containsKey(DecodeHintType.TRY_HARDER)) || !vlVar.f()) {
                throw e;
            }
            vl vlVarG = vlVar.g();
            g83 g83VarD = d(vlVarG, map);
            Map<ResultMetadataType, Object> mapE = g83VarD.e();
            int iIntValue = 270;
            if (mapE != null) {
                ResultMetadataType resultMetadataType = ResultMetadataType.ORIENTATION;
                if (mapE.containsKey(resultMetadataType)) {
                    iIntValue = (((Integer) mapE.get(resultMetadataType)).intValue() + 270) % 360;
                }
            }
            g83VarD.j(ResultMetadataType.ORIENTATION, Integer.valueOf(iIntValue));
            q83[] q83VarArrF = g83VarD.f();
            if (q83VarArrF != null) {
                int iD = vlVarG.d();
                for (int i = 0; i < q83VarArrF.length; i++) {
                    q83VarArrF[i] = new q83((iD - q83VarArrF[i].d()) - 1.0f, q83VarArrF[i].c());
                }
            }
            return g83VarD;
        }
    }

    @Override // defpackage.j43
    public g83 b(vl vlVar) throws NotFoundException, FormatException {
        return a(vlVar, null);
    }

    public abstract g83 c(int i, om omVar, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException;

    @Override // defpackage.j43
    public void reset() {
    }
}
