package c1;

import java.io.EOFException;
import s1.h;

/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.y f3370a = new com.google.android.exoplayer2.util.y(10);

    public n1.a a(j jVar, h.a aVar) {
        n1.a aVarE = null;
        int i6 = 0;
        while (true) {
            try {
                jVar.n(this.f3370a.c(), 0, 10);
                this.f3370a.M(0);
                if (this.f3370a.D() != 4801587) {
                    break;
                }
                this.f3370a.N(3);
                int iZ = this.f3370a.z();
                int i7 = iZ + 10;
                if (aVarE == null) {
                    byte[] bArr = new byte[i7];
                    System.arraycopy(this.f3370a.c(), 0, bArr, 0, 10);
                    jVar.n(bArr, 10, iZ);
                    aVarE = new s1.h(aVar).e(bArr, i7);
                } else {
                    jVar.o(iZ);
                }
                i6 += i7;
            } catch (EOFException unused) {
            }
        }
        jVar.g();
        jVar.o(i6);
        return aVarE;
    }
}
