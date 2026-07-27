package defpackage;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class x24 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f27631c = {24, 20, 18, 17, 12, 6, 3, 10, 9, 5};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f27632a = new int[4];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final StringBuilder f27633b = new StringBuilder();

    x24() {
    }

    private int a(om omVar, int[] iArr, StringBuilder sb) throws NotFoundException {
        int[] iArr2 = this.f27632a;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int iG = omVar.g();
        int iF = iArr[1];
        int i = 0;
        for (int i2 = 0; i2 < 5 && iF < iG; i2++) {
            int iJ = z24.j(omVar, iArr2, iF, z24.h);
            sb.append((char) ((iJ % 10) + 48));
            for (int i3 : iArr2) {
                iF += i3;
            }
            if (iJ >= 10) {
                i |= 1 << (4 - i2);
            }
            if (i2 != 4) {
                iF = omVar.f(omVar.e(iF));
            }
        }
        if (sb.length() != 5) {
            throw NotFoundException.getNotFoundInstance();
        }
        if (d(sb.toString()) == c(i)) {
            return iF;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    private static int c(int i) throws NotFoundException {
        for (int i2 = 0; i2 < 10; i2++) {
            if (i == f27631c[i2]) {
                return i2;
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    private static int d(CharSequence charSequence) {
        int length = charSequence.length();
        int iCharAt = 0;
        for (int i = length - 2; i >= 0; i -= 2) {
            iCharAt += charSequence.charAt(i) - '0';
        }
        int iCharAt2 = iCharAt * 3;
        for (int i2 = length - 1; i2 >= 0; i2 -= 2) {
            iCharAt2 += charSequence.charAt(i2) - '0';
        }
        return (iCharAt2 * 3) % 10;
    }

    private static String e(String str) {
        String str2;
        String strValueOf;
        char cCharAt = str.charAt(0);
        if (cCharAt == '0') {
            str2 = "£";
        } else if (cCharAt != '5') {
            str2 = "";
            if (cCharAt == '9') {
                if ("90000".equals(str)) {
                    return null;
                }
                if ("99991".equals(str)) {
                    return "0.00";
                }
                if ("99990".equals(str)) {
                    return "Used";
                }
            }
        } else {
            str2 = "$";
        }
        int i = Integer.parseInt(str.substring(1));
        String strValueOf2 = String.valueOf(i / 100);
        int i2 = i % 100;
        if (i2 < 10) {
            strValueOf = "0" + i2;
        } else {
            strValueOf = String.valueOf(i2);
        }
        return str2 + strValueOf2 + '.' + strValueOf;
    }

    private static Map<ResultMetadataType, Object> f(String str) {
        String strE;
        if (str.length() != 5 || (strE = e(str)) == null) {
            return null;
        }
        EnumMap enumMap = new EnumMap(ResultMetadataType.class);
        enumMap.put(ResultMetadataType.SUGGESTED_PRICE, strE);
        return enumMap;
    }

    g83 b(int i, om omVar, int[] iArr) throws NotFoundException {
        StringBuilder sb = this.f27633b;
        sb.setLength(0);
        int iA = a(omVar, iArr, sb);
        String string = sb.toString();
        Map<ResultMetadataType, Object> mapF = f(string);
        float f = i;
        g83 g83Var = new g83(string, null, new q83[]{new q83((iArr[0] + iArr[1]) / 2.0f, f), new q83(iA, f)}, BarcodeFormat.UPC_EAN_EXTENSION);
        if (mapF != null) {
            g83Var.i(mapF);
        }
        return g83Var;
    }
}
