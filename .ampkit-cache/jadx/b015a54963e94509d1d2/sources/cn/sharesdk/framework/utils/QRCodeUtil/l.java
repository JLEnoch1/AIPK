package cn.sharesdk.framework.utils.QRCodeUtil;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class l implements Writer {
    private static c a(cn.sharesdk.framework.utils.QRCodeUtil.a.f fVar, int i, int i2, int i3) {
        cn.sharesdk.framework.utils.QRCodeUtil.a.b bVarA = fVar.a();
        if (bVarA == null) {
            throw new IllegalStateException();
        }
        int iB = bVarA.b();
        int iA = bVarA.a();
        int i4 = i3 * 2;
        int i5 = iB + i4;
        int i6 = i4 + iA;
        int iMax = Math.max(i, i5);
        int iMax2 = Math.max(i2, i6);
        int iMin = Math.min(iMax / i5, iMax2 / i6);
        int i7 = (iMax - (iB * iMin)) / 2;
        int i8 = (iMax2 - (iA * iMin)) / 2;
        c cVar = new c(iMax, iMax2);
        int i9 = 0;
        while (i9 < iA) {
            int i10 = i7;
            int i11 = 0;
            while (i11 < iB) {
                if (bVarA.a(i11, i9) == 1) {
                    cVar.a(i10, i8, iMin, iMin);
                }
                i11++;
                i10 += iMin;
            }
            i9++;
            i8 += iMin;
        }
        return cVar;
    }

    @Override // cn.sharesdk.framework.utils.QRCodeUtil.Writer
    public c encode(String str, a aVar, int i, int i2) throws WriterException {
        return encode(str, aVar, i, i2, null);
    }

    @Override // cn.sharesdk.framework.utils.QRCodeUtil.Writer
    public c encode(String str, a aVar, int i, int i2, Map<e, ?> map) throws WriterException {
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Found empty contents");
        }
        if (aVar != a.QR_CODE) {
            throw new IllegalArgumentException("Can only encode QR_CODE, but got " + aVar);
        }
        if (i < 0 || i2 < 0) {
            throw new IllegalArgumentException("Requested dimensions are too small: " + i + 'x' + i2);
        }
        f fVarValueOf = f.L;
        int i3 = 4;
        if (map != null) {
            e eVar = e.ERROR_CORRECTION;
            if (map.containsKey(eVar)) {
                fVarValueOf = f.valueOf(map.get(eVar).toString());
            }
            e eVar2 = e.MARGIN;
            if (map.containsKey(eVar2)) {
                i3 = Integer.parseInt(map.get(eVar2).toString());
            }
        }
        return a(cn.sharesdk.framework.utils.QRCodeUtil.a.c.a(str, fVarValueOf, map), i, i2, i3);
    }
}
