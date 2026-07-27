package defpackage;

import androidx.annotation.Nullable;
import defpackage.aq3;
import defpackage.fy0;
import java.util.Arrays;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;

/* JADX INFO: loaded from: classes3.dex */
final class dy0 extends aq3 {

    @Nullable
    private fy0 n;

    @Nullable
    private a o;

    private static final class a implements yl2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private fy0 f20303a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private fy0.a f20304b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f20305c = -1;
        private long d = -1;

        public a(fy0 fy0Var, fy0.a aVar) {
            this.f20303a = fy0Var;
            this.f20304b = aVar;
        }

        @Override // defpackage.yl2
        public long a(os0 os0Var) {
            long j = this.d;
            if (j < 0) {
                return -1L;
            }
            long j2 = -(j + 2);
            this.d = -1L;
            return j2;
        }

        @Override // defpackage.yl2
        public sd3 b() {
            mf.g(this.f20305c != -1);
            return new ey0(this.f20303a, this.f20305c);
        }

        @Override // defpackage.yl2
        public void c(long j) {
            long[] jArr = this.f20304b.f21398a;
            this.d = jArr[p54.i(jArr, j, true, true)];
        }

        public void d(long j) {
            this.f20305c = j;
        }
    }

    dy0() {
    }

    private int n(cq2 cq2Var) {
        int i = (cq2Var.e()[2] & 255) >> 4;
        if (i == 6 || i == 7) {
            cq2Var.T(4);
            cq2Var.M();
        }
        int iJ = by0.j(cq2Var, i);
        cq2Var.S(0);
        return iJ;
    }

    private static boolean o(byte[] bArr) {
        return bArr[0] == -1;
    }

    public static boolean p(cq2 cq2Var) {
        return cq2Var.a() >= 5 && cq2Var.F() == 127 && cq2Var.H() == 1179402563;
    }

    @Override // defpackage.aq3
    protected long f(cq2 cq2Var) {
        if (o(cq2Var.e())) {
            return n(cq2Var);
        }
        return -1L;
    }

    @Override // defpackage.aq3
    @EnsuresNonNullIf(expression = {"#3.format"}, result = false)
    protected boolean i(cq2 cq2Var, long j, aq3.b bVar) {
        byte[] bArrE = cq2Var.e();
        fy0 fy0Var = this.n;
        if (fy0Var == null) {
            fy0 fy0Var2 = new fy0(bArrE, 17);
            this.n = fy0Var2;
            bVar.f1893a = fy0Var2.g(Arrays.copyOfRange(bArrE, 9, cq2Var.g()), null);
            return true;
        }
        if ((bArrE[0] & 127) == 3) {
            fy0.a aVarG = cy0.g(cq2Var);
            fy0 fy0VarB = fy0Var.b(aVarG);
            this.n = fy0VarB;
            this.o = new a(fy0VarB, aVarG);
            return true;
        }
        if (!o(bArrE)) {
            return true;
        }
        a aVar = this.o;
        if (aVar != null) {
            aVar.d(j);
            bVar.f1894b = this.o;
        }
        mf.e(bVar.f1893a);
        return false;
    }

    @Override // defpackage.aq3
    protected void l(boolean z) {
        super.l(z);
        if (z) {
            this.n = null;
            this.o = null;
        }
    }
}
