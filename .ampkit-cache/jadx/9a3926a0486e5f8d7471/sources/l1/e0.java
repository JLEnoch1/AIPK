package l1;

import c1.a;
import com.google.android.exoplayer2.util.s0;

/* JADX INFO: loaded from: classes.dex */
final class e0 extends c1.a {

    private static final class a implements a.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.google.android.exoplayer2.util.k0 f11672a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.google.android.exoplayer2.util.y f11673b = new com.google.android.exoplayer2.util.y();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f11674c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f11675d;

        public a(int i6, com.google.android.exoplayer2.util.k0 k0Var, int i7) {
            this.f11674c = i6;
            this.f11672a = k0Var;
            this.f11675d = i7;
        }

        private a.e c(com.google.android.exoplayer2.util.y yVar, long j6, long j7) {
            int iA;
            int iA2;
            int iE = yVar.e();
            long j8 = -1;
            long j9 = -1;
            long j10 = -9223372036854775807L;
            while (yVar.a() >= 188 && (iA2 = (iA = j0.a(yVar.c(), yVar.d(), iE)) + 188) <= iE) {
                long jB = j0.b(yVar, iA, this.f11674c);
                if (jB != -9223372036854775807L) {
                    long jB2 = this.f11672a.b(jB);
                    if (jB2 > j6) {
                        return j10 == -9223372036854775807L ? a.e.d(jB2, j7) : a.e.e(j7 + j9);
                    }
                    if (100000 + jB2 > j6) {
                        return a.e.e(j7 + ((long) iA));
                    }
                    j9 = iA;
                    j10 = jB2;
                }
                yVar.M(iA2);
                j8 = iA2;
            }
            return j10 != -9223372036854775807L ? a.e.f(j10, j7 + j8) : a.e.f3280d;
        }

        @Override // c1.a.f
        public void a() {
            this.f11673b.J(s0.f4806f);
        }

        @Override // c1.a.f
        public a.e b(c1.j jVar, long j6) {
            long jP = jVar.p();
            int iMin = (int) Math.min(this.f11675d, jVar.a() - jP);
            this.f11673b.I(iMin);
            jVar.n(this.f11673b.c(), 0, iMin);
            return c(this.f11673b, j6, jP);
        }
    }

    public e0(com.google.android.exoplayer2.util.k0 k0Var, long j6, long j7, int i6, int i7) {
        super(new a.b(), new a(i6, k0Var, i7), j6, 0L, j6 + 1, 0L, j7, 188L, 940);
    }
}
