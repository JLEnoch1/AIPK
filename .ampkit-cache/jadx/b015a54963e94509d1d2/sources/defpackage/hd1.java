package defpackage;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ParserException;
import defpackage.jd2;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class hd1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<byte[]> f21826a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f21827b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f21828c;
    public final int d;
    public final float e;

    @Nullable
    public final String f;

    private hd1(List<byte[]> list, int i, int i2, int i3, float f, @Nullable String str) {
        this.f21826a = list;
        this.f21827b = i;
        this.f21828c = i2;
        this.d = i3;
        this.e = f;
        this.f = str;
    }

    public static hd1 a(cq2 cq2Var) throws ParserException {
        int i;
        int i2;
        try {
            cq2Var.T(21);
            int iF = cq2Var.F() & 3;
            int iF2 = cq2Var.F();
            int iF3 = cq2Var.f();
            int i3 = 0;
            int i4 = 0;
            for (int i5 = 0; i5 < iF2; i5++) {
                cq2Var.T(1);
                int iL = cq2Var.L();
                for (int i6 = 0; i6 < iL; i6++) {
                    int iL2 = cq2Var.L();
                    i4 += iL2 + 4;
                    cq2Var.T(iL2);
                }
            }
            cq2Var.S(iF3);
            byte[] bArr = new byte[i4];
            String strC = null;
            int i7 = 0;
            int i8 = 0;
            int i9 = -1;
            int i10 = -1;
            float f = 1.0f;
            while (i7 < iF2) {
                int iF4 = cq2Var.F() & 63;
                int iL3 = cq2Var.L();
                int i11 = 0;
                while (i11 < iL3) {
                    int iL4 = cq2Var.L();
                    byte[] bArr2 = jd2.f23021a;
                    int i12 = iF2;
                    System.arraycopy(bArr2, i3, bArr, i8, bArr2.length);
                    int length = i8 + bArr2.length;
                    System.arraycopy(cq2Var.e(), cq2Var.f(), bArr, length, iL4);
                    if (iF4 == 33 && i11 == 0) {
                        jd2.a aVarH = jd2.h(bArr, length, length + iL4);
                        int i13 = aVarH.h;
                        i10 = aVarH.i;
                        f = aVarH.j;
                        i = iF4;
                        i2 = iL3;
                        i9 = i13;
                        strC = ky.c(aVarH.f23024a, aVarH.f23025b, aVarH.f23026c, aVarH.d, aVarH.e, aVarH.f);
                    } else {
                        i = iF4;
                        i2 = iL3;
                    }
                    i8 = length + iL4;
                    cq2Var.T(iL4);
                    i11++;
                    iF2 = i12;
                    iF4 = i;
                    iL3 = i2;
                    i3 = 0;
                }
                i7++;
                i3 = 0;
            }
            return new hd1(i4 == 0 ? Collections.emptyList() : Collections.singletonList(bArr), iF + 1, i9, i10, f, strC);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw ParserException.createForMalformedContainer("Error parsing HEVC config", e);
        }
    }
}
