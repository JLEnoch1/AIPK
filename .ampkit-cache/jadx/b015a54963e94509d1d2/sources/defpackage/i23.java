package defpackage;

import defpackage.yl;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class i23 extends yl {

    private static final class b implements yl.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final wx3 f22074a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final cq2 f22075b;

        private yl.e c(cq2 cq2Var, long j, long j2) {
            int iF = -1;
            long j3 = -9223372036854775807L;
            int iF2 = -1;
            while (cq2Var.a() >= 4) {
                if (i23.k(cq2Var.e(), cq2Var.f()) != 442) {
                    cq2Var.T(1);
                } else {
                    cq2Var.T(4);
                    long jL = j23.l(cq2Var);
                    if (jL != -9223372036854775807L) {
                        long jB = this.f22074a.b(jL);
                        if (jB > j) {
                            return j3 == -9223372036854775807L ? yl.e.d(jB, j2) : yl.e.e(j2 + ((long) iF2));
                        }
                        if (100000 + jB > j) {
                            return yl.e.e(j2 + ((long) cq2Var.f()));
                        }
                        iF2 = cq2Var.f();
                        j3 = jB;
                    }
                    d(cq2Var);
                    iF = cq2Var.f();
                }
            }
            return j3 != -9223372036854775807L ? yl.e.f(j3, j2 + ((long) iF)) : yl.e.d;
        }

        private static void d(cq2 cq2Var) {
            int iK;
            int iG = cq2Var.g();
            if (cq2Var.a() < 10) {
                cq2Var.S(iG);
                return;
            }
            cq2Var.T(9);
            int iF = cq2Var.F() & 7;
            if (cq2Var.a() < iF) {
                cq2Var.S(iG);
                return;
            }
            cq2Var.T(iF);
            if (cq2Var.a() < 4) {
                cq2Var.S(iG);
                return;
            }
            if (i23.k(cq2Var.e(), cq2Var.f()) == 443) {
                cq2Var.T(4);
                int iL = cq2Var.L();
                if (cq2Var.a() < iL) {
                    cq2Var.S(iG);
                    return;
                }
                cq2Var.T(iL);
            }
            while (cq2Var.a() >= 4 && (iK = i23.k(cq2Var.e(), cq2Var.f())) != 442 && iK != 441 && (iK >>> 8) == 1) {
                cq2Var.T(4);
                if (cq2Var.a() < 2) {
                    cq2Var.S(iG);
                    return;
                }
                cq2Var.S(Math.min(cq2Var.g(), cq2Var.f() + cq2Var.L()));
            }
        }

        @Override // yl.f
        public yl.e a(os0 os0Var, long j) throws IOException {
            long position = os0Var.getPosition();
            int iMin = (int) Math.min(20000L, os0Var.getLength() - position);
            this.f22075b.O(iMin);
            os0Var.o(this.f22075b.e(), 0, iMin);
            return c(this.f22075b, j, position);
        }

        @Override // yl.f
        public void b() {
            this.f22075b.P(p54.f);
        }

        private b(wx3 wx3Var) {
            this.f22074a = wx3Var;
            this.f22075b = new cq2();
        }
    }

    public i23(wx3 wx3Var, long j, long j2) {
        super(new yl.b(), new b(wx3Var), j, 0L, j + 1, 0L, j2, 188L, 1000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int k(byte[] bArr, int i) {
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }
}
