package q3;

import com.google.zxing.g;
import com.google.zxing.r;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import r3.c;
import s3.b;

/* JADX INFO: loaded from: classes.dex */
public final class a implements r {
    private static b b(String str, com.google.zxing.a aVar, int i6, int i7, Charset charset, int i8, int i9) {
        if (aVar == com.google.zxing.a.AZTEC) {
            return c(c.d(str.getBytes(charset), i8, i9), i6, i7);
        }
        throw new IllegalArgumentException("Can only encode AZTEC, but got " + aVar);
    }

    private static b c(r3.a aVar, int i6, int i7) {
        b bVarA = aVar.a();
        if (bVarA == null) {
            throw new IllegalStateException();
        }
        int i8 = bVarA.i();
        int iG = bVarA.g();
        int iMax = Math.max(i6, i8);
        int iMax2 = Math.max(i7, iG);
        int iMin = Math.min(iMax / i8, iMax2 / iG);
        int i9 = (iMax - (i8 * iMin)) / 2;
        int i10 = (iMax2 - (iG * iMin)) / 2;
        b bVar = new b(iMax, iMax2);
        int i11 = 0;
        while (i11 < iG) {
            int i12 = i9;
            int i13 = 0;
            while (i13 < i8) {
                if (bVarA.e(i13, i11)) {
                    bVar.k(i12, i10, iMin, iMin);
                }
                i13++;
                i12 += iMin;
            }
            i11++;
            i10 += iMin;
        }
        return bVar;
    }

    @Override // com.google.zxing.r
    public b a(String str, com.google.zxing.a aVar, int i6, int i7, Map map) {
        Charset charset;
        int i8;
        int i9;
        Charset charsetForName = StandardCharsets.ISO_8859_1;
        if (map != null) {
            g gVar = g.CHARACTER_SET;
            if (map.containsKey(gVar)) {
                charsetForName = Charset.forName(map.get(gVar).toString());
            }
            g gVar2 = g.ERROR_CORRECTION;
            int i10 = map.containsKey(gVar2) ? Integer.parseInt(map.get(gVar2).toString()) : 33;
            g gVar3 = g.AZTEC_LAYERS;
            if (map.containsKey(gVar3)) {
                charset = charsetForName;
                i8 = i10;
                i9 = Integer.parseInt(map.get(gVar3).toString());
                return b(str, aVar, i6, i7, charset, i8, i9);
            }
            charset = charsetForName;
            i8 = i10;
        } else {
            charset = charsetForName;
            i8 = 33;
        }
        i9 = 0;
        return b(str, aVar, i6, i7, charset, i8, i9);
    }
}
