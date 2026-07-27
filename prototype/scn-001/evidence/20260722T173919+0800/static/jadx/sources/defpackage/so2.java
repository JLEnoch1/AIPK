package defpackage;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.v0;
import com.google.common.collect.ImmutableList;
import defpackage.aq3;
import java.util.Arrays;
import java.util.List;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;

/* JADX INFO: loaded from: classes3.dex */
final class so2 extends aq3 {
    private static final byte[] o = {79, 112, 117, 115, 72, 101, 97, 100};
    private static final byte[] p = {79, 112, 117, 115, 84, 97, 103, 115};
    private boolean n;

    so2() {
    }

    private static boolean n(cq2 cq2Var, byte[] bArr) {
        if (cq2Var.a() < bArr.length) {
            return false;
        }
        int iF = cq2Var.f();
        byte[] bArr2 = new byte[bArr.length];
        cq2Var.j(bArr2, 0, bArr.length);
        cq2Var.S(iF);
        return Arrays.equals(bArr2, bArr);
    }

    public static boolean o(cq2 cq2Var) {
        return n(cq2Var, o);
    }

    @Override // defpackage.aq3
    protected long f(cq2 cq2Var) {
        return c(to2.e(cq2Var.e()));
    }

    @Override // defpackage.aq3
    @EnsuresNonNullIf(expression = {"#3.format"}, result = false)
    protected boolean i(cq2 cq2Var, long j, aq3.b bVar) throws ParserException {
        if (n(cq2Var, o)) {
            byte[] bArrCopyOf = Arrays.copyOf(cq2Var.e(), cq2Var.g());
            int iC = to2.c(bArrCopyOf);
            List<byte[]> listA = to2.a(bArrCopyOf);
            if (bVar.f1893a != null) {
                return true;
            }
            bVar.f1893a = new v0.b().g0("audio/opus").J(iC).h0(48000).V(listA).G();
            return true;
        }
        byte[] bArr = p;
        if (!n(cq2Var, bArr)) {
            mf.i(bVar.f1893a);
            return false;
        }
        mf.i(bVar.f1893a);
        if (this.n) {
            return true;
        }
        this.n = true;
        cq2Var.T(bArr.length);
        Metadata metadataC = ya4.c(ImmutableList.copyOf(ya4.j(cq2Var, false, false).f28353b));
        if (metadataC == null) {
            return true;
        }
        bVar.f1893a = bVar.f1893a.b().Z(metadataC.b(bVar.f1893a.j)).G();
        return true;
    }

    @Override // defpackage.aq3
    protected void l(boolean z) {
        super.l(z);
        if (z) {
            this.n = false;
        }
    }
}
