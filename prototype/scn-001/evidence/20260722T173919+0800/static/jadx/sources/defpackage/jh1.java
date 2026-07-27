package defpackage;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.metadata.Metadata;
import defpackage.ih1;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class jh1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final cq2 f23081a = new cq2(10);

    @Nullable
    public Metadata a(os0 os0Var, @Nullable ih1.a aVar) throws IOException {
        Metadata metadataE = null;
        int i = 0;
        while (true) {
            try {
                os0Var.o(this.f23081a.e(), 0, 10);
                this.f23081a.S(0);
                if (this.f23081a.I() != 4801587) {
                    break;
                }
                this.f23081a.T(3);
                int iE = this.f23081a.E();
                int i2 = iE + 10;
                if (metadataE == null) {
                    byte[] bArr = new byte[i2];
                    System.arraycopy(this.f23081a.e(), 0, bArr, 0, 10);
                    os0Var.o(bArr, 10, iE);
                    metadataE = new ih1(aVar).e(bArr, i2);
                } else {
                    os0Var.k(iE);
                }
                i += i2;
            } catch (EOFException unused) {
            }
        }
        os0Var.e();
        os0Var.k(i);
        return metadataE;
    }
}
