package defpackage;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class w24 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f27280a = new int[4];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final StringBuilder f27281b = new StringBuilder();

    w24() {
    }

    private int a(om omVar, int[] iArr, StringBuilder sb) throws NotFoundException {
        int[] iArr2 = this.f27280a;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int iG = omVar.g();
        int iF = iArr[1];
        int i = 0;
        for (int i2 = 0; i2 < 2 && iF < iG; i2++) {
            int iJ = z24.j(omVar, iArr2, iF, z24.h);
            sb.append((char) ((iJ % 10) + 48));
            for (int i3 : iArr2) {
                iF += i3;
            }
            if (iJ >= 10) {
                i |= 1 << (1 - i2);
            }
            if (i2 != 1) {
                iF = omVar.f(omVar.e(iF));
            }
        }
        if (sb.length() != 2) {
            throw NotFoundException.getNotFoundInstance();
        }
        if (Integer.parseInt(sb.toString()) % 4 == i) {
            return iF;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    private static Map<ResultMetadataType, Object> c(String str) {
        if (str.length() != 2) {
            return null;
        }
        EnumMap enumMap = new EnumMap(ResultMetadataType.class);
        enumMap.put(ResultMetadataType.ISSUE_NUMBER, Integer.valueOf(str));
        return enumMap;
    }

    g83 b(int i, om omVar, int[] iArr) throws NotFoundException {
        StringBuilder sb = this.f27281b;
        sb.setLength(0);
        int iA = a(omVar, iArr, sb);
        String string = sb.toString();
        Map<ResultMetadataType, Object> mapC = c(string);
        float f = i;
        g83 g83Var = new g83(string, null, new q83[]{new q83((iArr[0] + iArr[1]) / 2.0f, f), new q83(iA, f)}, BarcodeFormat.UPC_EAN_EXTENSION);
        if (mapC != null) {
            g83Var.i(mapC);
        }
        return g83Var;
    }
}
