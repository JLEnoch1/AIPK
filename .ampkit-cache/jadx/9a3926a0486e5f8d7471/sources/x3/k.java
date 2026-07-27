package x3;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class k extends q {
    @Override // x3.n, com.google.zxing.r
    public s3.b a(String str, com.google.zxing.a aVar, int i6, int i7, Map map) {
        if (aVar == com.google.zxing.a.EAN_8) {
            return super.a(str, aVar, i6, i7, map);
        }
        throw new IllegalArgumentException("Can only encode EAN_8, but got " + aVar);
    }

    @Override // x3.n
    public boolean[] c(String str) {
        int length = str.length();
        if (length == 7) {
            try {
                str = str + p.b(str);
            } catch (com.google.zxing.h e6) {
                throw new IllegalArgumentException(e6);
            }
        } else {
            if (length != 8) {
                throw new IllegalArgumentException("Requested contents should be 8 digits long, but got " + length);
            }
            try {
                if (!p.a(str)) {
                    throw new IllegalArgumentException("Contents do not pass checksum");
                }
            } catch (com.google.zxing.h unused) {
                throw new IllegalArgumentException("Illegal contents");
            }
        }
        boolean[] zArr = new boolean[67];
        int iB = n.b(zArr, 0, p.f14625a, true) + 0;
        for (int i6 = 0; i6 <= 3; i6++) {
            iB += n.b(zArr, iB, p.f14628d[Character.digit(str.charAt(i6), 10)], false);
        }
        int iB2 = iB + n.b(zArr, iB, p.f14626b, false);
        for (int i7 = 4; i7 <= 7; i7++) {
            iB2 += n.b(zArr, iB2, p.f14628d[Character.digit(str.charAt(i7), 10)], true);
        }
        n.b(zArr, iB2, p.f14625a, true);
        return zArr;
    }
}
