package defpackage;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.NotFoundException;

/* JADX INFO: loaded from: classes4.dex */
public final class bn0 extends z24 {
    private final int[] i = new int[4];

    @Override // defpackage.z24
    protected int l(om omVar, int[] iArr, StringBuilder sb) throws NotFoundException {
        int[] iArr2 = this.i;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int iG = omVar.g();
        int i = iArr[1];
        for (int i2 = 0; i2 < 4 && i < iG; i2++) {
            sb.append((char) (z24.j(omVar, iArr2, i, z24.g) + 48));
            for (int i3 : iArr2) {
                i += i3;
            }
        }
        int i4 = z24.n(omVar, i, true, z24.e)[1];
        for (int i5 = 0; i5 < 4 && i4 < iG; i5++) {
            sb.append((char) (z24.j(omVar, iArr2, i4, z24.g) + 48));
            for (int i6 : iArr2) {
                i4 += i6;
            }
        }
        return i4;
    }

    @Override // defpackage.z24
    BarcodeFormat q() {
        return BarcodeFormat.EAN_8;
    }
}
