package s2;

import com.google.android.exoplayer2.f1;
import com.google.android.exoplayer2.util.y;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f13457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f13458b;

    private e(List list, int i6) {
        this.f13457a = list;
        this.f13458b = i6;
    }

    public static e a(y yVar) throws f1 {
        try {
            yVar.N(21);
            int iA = yVar.A() & 3;
            int iA2 = yVar.A();
            int iD = yVar.d();
            int i6 = 0;
            for (int i7 = 0; i7 < iA2; i7++) {
                yVar.N(1);
                int iG = yVar.G();
                for (int i8 = 0; i8 < iG; i8++) {
                    int iG2 = yVar.G();
                    i6 += iG2 + 4;
                    yVar.N(iG2);
                }
            }
            yVar.M(iD);
            byte[] bArr = new byte[i6];
            int i9 = 0;
            for (int i10 = 0; i10 < iA2; i10++) {
                yVar.N(1);
                int iG3 = yVar.G();
                for (int i11 = 0; i11 < iG3; i11++) {
                    int iG4 = yVar.G();
                    byte[] bArr2 = com.google.android.exoplayer2.util.r.f4780a;
                    System.arraycopy(bArr2, 0, bArr, i9, bArr2.length);
                    int length = i9 + bArr2.length;
                    System.arraycopy(yVar.c(), yVar.d(), bArr, length, iG4);
                    i9 = length + iG4;
                    yVar.N(iG4);
                }
            }
            return new e(i6 == 0 ? null : Collections.singletonList(bArr), iA + 1);
        } catch (ArrayIndexOutOfBoundsException e6) {
            throw new f1("Error parsing HEVC config", e6);
        }
    }
}
