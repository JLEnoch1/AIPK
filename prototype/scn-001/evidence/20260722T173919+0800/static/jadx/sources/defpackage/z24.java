package defpackage;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import com.google.zxing.ResultMetadataType;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public abstract class z24 extends fn2 {
    static final int[] d = {1, 1, 1};
    static final int[] e = {1, 1, 1, 1, 1};
    static final int[] f = {1, 1, 1, 1, 1, 1};
    static final int[][] g;
    static final int[][] h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final StringBuilder f28601a = new StringBuilder(20);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final y24 f28602b = new y24();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final cn0 f28603c = new cn0();

    static {
        int[][] iArr = {new int[]{3, 2, 1, 1}, new int[]{2, 2, 2, 1}, new int[]{2, 1, 2, 2}, new int[]{1, 4, 1, 1}, new int[]{1, 1, 3, 2}, new int[]{1, 2, 3, 1}, new int[]{1, 1, 1, 4}, new int[]{1, 3, 1, 2}, new int[]{1, 2, 1, 3}, new int[]{3, 1, 1, 2}};
        g = iArr;
        int[][] iArr2 = new int[20][];
        h = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, 10);
        for (int i = 10; i < 20; i++) {
            int[] iArr3 = g[i - 10];
            int[] iArr4 = new int[iArr3.length];
            for (int i2 = 0; i2 < iArr3.length; i2++) {
                iArr4[i2] = iArr3[(iArr3.length - i2) - 1];
            }
            h[i] = iArr4;
        }
    }

    protected z24() {
    }

    static boolean i(CharSequence charSequence) throws FormatException {
        int length = charSequence.length();
        if (length == 0) {
            return false;
        }
        int i = 0;
        for (int i2 = length - 2; i2 >= 0; i2 -= 2) {
            int iCharAt = charSequence.charAt(i2) - '0';
            if (iCharAt < 0 || iCharAt > 9) {
                throw FormatException.getFormatInstance();
            }
            i += iCharAt;
        }
        int i3 = i * 3;
        for (int i4 = length - 1; i4 >= 0; i4 -= 2) {
            int iCharAt2 = charSequence.charAt(i4) - '0';
            if (iCharAt2 < 0 || iCharAt2 > 9) {
                throw FormatException.getFormatInstance();
            }
            i3 += iCharAt2;
        }
        return i3 % 10 == 0;
    }

    static int j(om omVar, int[] iArr, int i, int[][] iArr2) throws NotFoundException {
        fn2.f(omVar, i, iArr);
        int length = iArr2.length;
        float f2 = 0.48f;
        int i2 = -1;
        for (int i3 = 0; i3 < length; i3++) {
            float fE = fn2.e(iArr, iArr2[i3], 0.7f);
            if (fE < f2) {
                i2 = i3;
                f2 = fE;
            }
        }
        if (i2 >= 0) {
            return i2;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    static int[] n(om omVar, int i, boolean z, int[] iArr) throws NotFoundException {
        return o(omVar, i, z, iArr, new int[iArr.length]);
    }

    private static int[] o(om omVar, int i, boolean z, int[] iArr, int[] iArr2) throws NotFoundException {
        int iG = omVar.g();
        int iF = z ? omVar.f(i) : omVar.e(i);
        int length = iArr.length;
        boolean z2 = z;
        int i2 = 0;
        int i3 = iF;
        while (iF < iG) {
            if (omVar.c(iF) ^ z2) {
                iArr2[i2] = iArr2[i2] + 1;
            } else {
                int i4 = length - 1;
                if (i2 != i4) {
                    i2++;
                } else {
                    if (fn2.e(iArr2, iArr, 0.7f) < 0.48f) {
                        return new int[]{i3, iF};
                    }
                    i3 += iArr2[0] + iArr2[1];
                    int i5 = length - 2;
                    System.arraycopy(iArr2, 2, iArr2, 0, i5);
                    iArr2[i5] = 0;
                    iArr2[i4] = 0;
                    i2--;
                }
                iArr2[i2] = 1;
                z2 = !z2;
            }
            iF++;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    static int[] p(om omVar) throws NotFoundException {
        int[] iArr = new int[d.length];
        int[] iArrO = null;
        boolean zH = false;
        int i = 0;
        while (!zH) {
            int[] iArr2 = d;
            Arrays.fill(iArr, 0, iArr2.length, 0);
            iArrO = o(omVar, i, false, iArr2, iArr);
            int i2 = iArrO[0];
            int i3 = iArrO[1];
            int i4 = i2 - (i3 - i2);
            if (i4 >= 0) {
                zH = omVar.h(i4, i2, false);
            }
            i = i3;
        }
        return iArrO;
    }

    @Override // defpackage.fn2
    public g83 c(int i, om omVar, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        return m(i, omVar, p(omVar), map);
    }

    boolean h(String str) throws FormatException {
        return i(str);
    }

    int[] k(om omVar, int i) throws NotFoundException {
        return n(omVar, i, false, d);
    }

    protected abstract int l(om omVar, int[] iArr, StringBuilder sb) throws NotFoundException;

    public g83 m(int i, om omVar, int[] iArr, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        int length;
        String strC;
        r83 r83Var = map == null ? null : (r83) map.get(DecodeHintType.NEED_RESULT_POINT_CALLBACK);
        boolean z = true;
        if (r83Var != null) {
            r83Var.a(new q83((iArr[0] + iArr[1]) / 2.0f, i));
        }
        StringBuilder sb = this.f28601a;
        sb.setLength(0);
        int iL = l(omVar, iArr, sb);
        if (r83Var != null) {
            r83Var.a(new q83(iL, i));
        }
        int[] iArrK = k(omVar, iL);
        if (r83Var != null) {
            r83Var.a(new q83((iArrK[0] + iArrK[1]) / 2.0f, i));
        }
        int i2 = iArrK[1];
        int i3 = (i2 - iArrK[0]) + i2;
        if (i3 >= omVar.g() || !omVar.h(i2, i3, false)) {
            throw NotFoundException.getNotFoundInstance();
        }
        String string = sb.toString();
        if (string.length() < 8) {
            throw FormatException.getFormatInstance();
        }
        if (!h(string)) {
            throw ChecksumException.getChecksumInstance();
        }
        BarcodeFormat barcodeFormatQ = q();
        float f2 = i;
        g83 g83Var = new g83(string, null, new q83[]{new q83((iArr[1] + iArr[0]) / 2.0f, f2), new q83((iArrK[1] + iArrK[0]) / 2.0f, f2)}, barcodeFormatQ);
        try {
            g83 g83VarA = this.f28602b.a(i, omVar, iArrK[1]);
            g83Var.j(ResultMetadataType.UPC_EAN_EXTENSION, g83VarA.g());
            g83Var.i(g83VarA.e());
            g83Var.a(g83VarA.f());
            length = g83VarA.g().length();
        } catch (ReaderException unused) {
            length = 0;
        }
        int[] iArr2 = map != null ? (int[]) map.get(DecodeHintType.ALLOWED_EAN_EXTENSIONS) : null;
        if (iArr2 != null) {
            int length2 = iArr2.length;
            int i4 = 0;
            while (true) {
                if (i4 >= length2) {
                    z = false;
                    break;
                }
                if (length == iArr2[i4]) {
                    break;
                }
                i4++;
            }
            if (!z) {
                throw NotFoundException.getNotFoundInstance();
            }
        }
        if ((barcodeFormatQ == BarcodeFormat.EAN_13 || barcodeFormatQ == BarcodeFormat.UPC_A) && (strC = this.f28603c.c(string)) != null) {
            g83Var.j(ResultMetadataType.POSSIBLE_COUNTRY, strC);
        }
        return g83Var;
    }

    abstract BarcodeFormat q();
}
