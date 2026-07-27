package defpackage;

import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.v0;
import com.google.common.collect.ImmutableList;
import defpackage.aq3;
import defpackage.ya4;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;

/* JADX INFO: loaded from: classes3.dex */
final class xa4 extends aq3 {

    @Nullable
    private a n;
    private int o;
    private boolean p;

    @Nullable
    private ya4.d q;

    @Nullable
    private ya4.b r;

    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ya4.d f27697a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ya4.b f27698b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f27699c;
        public final ya4.c[] d;
        public final int e;

        public a(ya4.d dVar, ya4.b bVar, byte[] bArr, ya4.c[] cVarArr, int i) {
            this.f27697a = dVar;
            this.f27698b = bVar;
            this.f27699c = bArr;
            this.d = cVarArr;
            this.e = i;
        }
    }

    xa4() {
    }

    @VisibleForTesting
    static void n(cq2 cq2Var, long j) {
        if (cq2Var.b() < cq2Var.g() + 4) {
            cq2Var.P(Arrays.copyOf(cq2Var.e(), cq2Var.g() + 4));
        } else {
            cq2Var.R(cq2Var.g() + 4);
        }
        byte[] bArrE = cq2Var.e();
        bArrE[cq2Var.g() - 4] = (byte) (j & 255);
        bArrE[cq2Var.g() - 3] = (byte) ((j >>> 8) & 255);
        bArrE[cq2Var.g() - 2] = (byte) ((j >>> 16) & 255);
        bArrE[cq2Var.g() - 1] = (byte) ((j >>> 24) & 255);
    }

    private static int o(byte b2, a aVar) {
        return !aVar.d[p(b2, aVar.e, 1)].f28355a ? aVar.f27697a.g : aVar.f27697a.h;
    }

    @VisibleForTesting
    static int p(byte b2, int i, int i2) {
        return (b2 >> i2) & (255 >>> (8 - i));
    }

    public static boolean r(cq2 cq2Var) {
        try {
            return ya4.m(1, cq2Var, true);
        } catch (ParserException unused) {
            return false;
        }
    }

    @Override // defpackage.aq3
    protected void e(long j) {
        super.e(j);
        this.p = j != 0;
        ya4.d dVar = this.q;
        this.o = dVar != null ? dVar.g : 0;
    }

    @Override // defpackage.aq3
    protected long f(cq2 cq2Var) {
        if ((cq2Var.e()[0] & 1) == 1) {
            return -1L;
        }
        int iO = o(cq2Var.e()[0], (a) mf.i(this.n));
        long j = this.p ? (this.o + iO) / 4 : 0;
        n(cq2Var, j);
        this.p = true;
        this.o = iO;
        return j;
    }

    @Override // defpackage.aq3
    @EnsuresNonNullIf(expression = {"#3.format"}, result = false)
    protected boolean i(cq2 cq2Var, long j, aq3.b bVar) throws IOException {
        if (this.n != null) {
            mf.e(bVar.f1893a);
            return false;
        }
        a aVarQ = q(cq2Var);
        this.n = aVarQ;
        if (aVarQ == null) {
            return true;
        }
        ya4.d dVar = aVarQ.f27697a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(dVar.j);
        arrayList.add(aVarQ.f27699c);
        bVar.f1893a = new v0.b().g0("audio/vorbis").I(dVar.e).b0(dVar.d).J(dVar.f28359b).h0(dVar.f28360c).V(arrayList).Z(ya4.c(ImmutableList.copyOf(aVarQ.f27698b.f28353b))).G();
        return true;
    }

    @Override // defpackage.aq3
    protected void l(boolean z) {
        super.l(z);
        if (z) {
            this.n = null;
            this.q = null;
            this.r = null;
        }
        this.o = 0;
        this.p = false;
    }

    @Nullable
    @VisibleForTesting
    a q(cq2 cq2Var) throws IOException {
        ya4.d dVar = this.q;
        if (dVar == null) {
            this.q = ya4.k(cq2Var);
            return null;
        }
        ya4.b bVar = this.r;
        if (bVar == null) {
            this.r = ya4.i(cq2Var);
            return null;
        }
        byte[] bArr = new byte[cq2Var.g()];
        System.arraycopy(cq2Var.e(), 0, bArr, 0, cq2Var.g());
        return new a(dVar, bVar, bArr, ya4.l(cq2Var, dVar.f28359b), ya4.a(r4.length - 1));
    }
}
