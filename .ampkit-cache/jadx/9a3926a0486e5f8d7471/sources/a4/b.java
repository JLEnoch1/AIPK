package a4;

import b4.c;
import b4.f;
import com.google.zxing.g;
import com.google.zxing.r;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class b implements r {
    private static s3.b b(f fVar, int i6, int i7, int i8) {
        b4.b bVarA = fVar.a();
        if (bVarA == null) {
            throw new IllegalStateException();
        }
        int iE = bVarA.e();
        int iD = bVarA.d();
        int i9 = i8 << 1;
        int i10 = iE + i9;
        int i11 = i9 + iD;
        int iMax = Math.max(i6, i10);
        int iMax2 = Math.max(i7, i11);
        int iMin = Math.min(iMax / i10, iMax2 / i11);
        int i12 = (iMax - (iE * iMin)) / 2;
        int i13 = (iMax2 - (iD * iMin)) / 2;
        s3.b bVar = new s3.b(iMax, iMax2);
        int i14 = 0;
        while (i14 < iD) {
            int i15 = i12;
            int i16 = 0;
            while (i16 < iE) {
                if (bVarA.b(i16, i14) == 1) {
                    bVar.k(i15, i13, iMin, iMin);
                }
                i16++;
                i15 += iMin;
            }
            i14++;
            i13 += iMin;
        }
        return bVar;
    }

    @Override // com.google.zxing.r
    public s3.b a(String str, com.google.zxing.a aVar, int i6, int i7, Map map) {
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Found empty contents");
        }
        if (aVar != com.google.zxing.a.QR_CODE) {
            throw new IllegalArgumentException("Can only encode QR_CODE, but got " + aVar);
        }
        if (i6 < 0 || i7 < 0) {
            throw new IllegalArgumentException("Requested dimensions are too small: " + i6 + 'x' + i7);
        }
        com.google.zxing.qrcode.decoder.f fVarValueOf = com.google.zxing.qrcode.decoder.f.L;
        int i8 = 4;
        if (map != null) {
            g gVar = g.ERROR_CORRECTION;
            if (map.containsKey(gVar)) {
                fVarValueOf = com.google.zxing.qrcode.decoder.f.valueOf(map.get(gVar).toString());
            }
            g gVar2 = g.MARGIN;
            if (map.containsKey(gVar2)) {
                i8 = Integer.parseInt(map.get(gVar2).toString());
            }
        }
        return b(c.n(str, fVarValueOf, map), i6, i7, i8);
    }
}
