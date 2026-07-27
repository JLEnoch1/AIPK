package defpackage;

import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import com.google.zxing.ResultMetadataType;
import java.util.Arrays;
import java.util.EnumMap;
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
    */
    private g83 d(vl vlVar, Map<DecodeHintType, ?> map) throws NotFoundException {
        int i;
        int i2;
        int i3;
        fn2 fn2Var;
        Map<DecodeHintType, ?> map2;
        int i4;
        Map<DecodeHintType, ?> map3 = map;
        int iE = vlVar.e();
        int iD = vlVar.d();
        om omVar = new om(iE);
        int i5 = iD >> 1;
        char c2 = 0;
        int i6 = 1;
        boolean z = map3 != null && map3.containsKey(DecodeHintType.TRY_HARDER);
        int iMax = Math.max(1, iD >> (z ? 8 : 5));
        int i7 = z ? iD : 15;
        int i8 = 0;
        while (i8 < i7) {
            i = i8 + 1;
            int i9 = i / 2;
            if (!((i8 & 1) == 0)) {
                i9 = -i9;
            }
            i2 = (i9 * iMax) + i5;
            if (i2 < 0 || i2 >= iD) {
                break;
            }
            i8 = i;
            iE = iE;
            c2 = 0;
            i6 = 1;
        }
        throw NotFoundException.getNotFoundInstance();
        while (i3 < 2) {
            if (i3 == i6) {
                omVar.k();
                if (map3 != null) {
                    DecodeHintType decodeHintType = DecodeHintType.NEED_RESULT_POINT_CALLBACK;
                    if (map3.containsKey(decodeHintType)) {
                        EnumMap enumMap = new EnumMap(DecodeHintType.class);
                        enumMap.putAll(map3);
                        enumMap.remove(decodeHintType);
                        fn2Var = this;
                        map3 = enumMap;
                    } else {
                        fn2Var = this;
                    }
                }
            }
            try {
                g83 g83VarC = fn2Var.c(i2, omVar, map3);
                if (i3 == i6) {
                    g83VarC.j(ResultMetadataType.ORIENTATION, 180);
                    q83[] q83VarArrF = g83VarC.f();
                    if (q83VarArrF != null) {
                        map2 = map3;
                        float f = iE;
                        try {
                            i4 = iE;
                            try {
                                q83VarArrF[0] = new q83((f - q83VarArrF[c2].c()) - 1.0f, q83VarArrF[c2].d());
                                try {
                                    q83VarArrF[1] = new q83((f - q83VarArrF[1].c()) - 1.0f, q83VarArrF[1].d());
                                } catch (ReaderException unused) {
                                    continue;
                                    i3++;
                                    map3 = map2;
                                    iE = i4;
                                    c2 = 0;
                                    i6 = 1;
                                }
                            } catch (ReaderException unused2) {
                                i3++;
                                map3 = map2;
                                iE = i4;
                                c2 = 0;
                                i6 = 1;
                            }
                        } catch (ReaderException unused3) {
                            i4 = iE;
                            i3++;
                            map3 = map2;
                            iE = i4;
                            c2 = 0;
                            i6 = 1;
                        }
                    }
                }
                return g83VarC;
            } catch (ReaderException unused4) {
                map2 = map3;
            }
        }
        continue;
        i8 = i;
        iE = iE;
        c2 = 0;
        i6 = 1;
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
