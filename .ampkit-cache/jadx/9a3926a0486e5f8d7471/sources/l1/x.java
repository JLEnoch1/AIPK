package l1;

import c1.a;
import com.google.android.exoplayer2.util.s0;

/* JADX INFO: loaded from: classes.dex */
final class x extends c1.a {

    private static final class b implements a.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.google.android.exoplayer2.util.k0 f11976a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.google.android.exoplayer2.util.y f11977b;

        private b(com.google.android.exoplayer2.util.k0 k0Var) {
            this.f11976a = k0Var;
            this.f11977b = new com.google.android.exoplayer2.util.y();
        }

        private a.e c(com.google.android.exoplayer2.util.y yVar, long j6, long j7) {
            int iD = -1;
            long j8 = -9223372036854775807L;
            int iD2 = -1;
            while (yVar.a() >= 4) {
                if (x.k(yVar.c(), yVar.d()) != 442) {
                    yVar.N(1);
                } else {
                    yVar.N(4);
                    long jL = y.l(yVar);
                    if (jL != -9223372036854775807L) {
                        long jB = this.f11976a.b(jL);
                        if (jB > j6) {
                            return j8 == -9223372036854775807L ? a.e.d(jB, j7) : a.e.e(j7 + ((long) iD2));
                        }
                        if (100000 + jB > j6) {
                            return a.e.e(j7 + ((long) yVar.d()));
                        }
                        iD2 = yVar.d();
                        j8 = jB;
                    }
                    d(yVar);
                    iD = yVar.d();
                }
            }
            return j8 != -9223372036854775807L ? a.e.f(j8, j7 + ((long) iD)) : a.e.f3280d;
        }

        private static void d(com.google.android.exoplayer2.util.y yVar) {
            int iK;
            int iE = yVar.e();
            if (yVar.a() < 10) {
                yVar.M(iE);
                return;
            }
            yVar.N(9);
            int iA = yVar.A() & 7;
            if (yVar.a() < iA) {
                yVar.M(iE);
                return;
            }
            yVar.N(iA);
            if (yVar.a() < 4) {
                yVar.M(iE);
                return;
            }
            if (x.k(yVar.c(), yVar.d()) == 443) {
                yVar.N(4);
                int iG = yVar.G();
                if (yVar.a() < iG) {
                    yVar.M(iE);
                    return;
                }
                yVar.N(iG);
            }
            while (yVar.a() >= 4 && (iK = x.k(yVar.c(), yVar.d())) != 442 && iK != 441 && (iK >>> 8) == 1) {
                yVar.N(4);
                if (yVar.a() < 2) {
                    yVar.M(iE);
                    return;
                }
                yVar.M(Math.min(yVar.e(), yVar.d() + yVar.G()));
            }
        }

        @Override // c1.a.f
        public void a() {
            this.f11977b.J(s0.f4806f);
        }

        @Override // c1.a.f
        public a.e b(c1.j jVar, long j6) {
            long jP = jVar.p();
            int iMin = (int) Math.min(20000L, jVar.a() - jP);
            this.f11977b.I(iMin);
            jVar.n(this.f11977b.c(), 0, iMin);
            return c(this.f11977b, j6, jP);
        }
    }

    public x(com.google.android.exoplayer2.util.k0 k0Var, long j6, long j7) {
        super(new a.b(), new b(k0Var), j6, 0L, j6 + 1, 0L, j7, 188L, 1000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int k(byte[] bArr, int i6) {
        return (bArr[i6 + 3] & 255) | ((bArr[i6] & 255) << 24) | ((bArr[i6 + 1] & 255) << 16) | ((bArr[i6 + 2] & 255) << 8);
    }
}
