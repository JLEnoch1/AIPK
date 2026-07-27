package defpackage;

import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bykv.vk.component.ttvideo.player.C;
import com.google.android.exoplayer2.v0;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zd3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    final w33 f28670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f28671b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final long f28672c;

    public static abstract class a extends zd3 {
        final long d;
        final long e;

        @Nullable
        final List<d> f;
        private final long g;
        private final long h;

        @VisibleForTesting
        final long i;

        public a(@Nullable w33 w33Var, long j, long j2, long j3, long j4, @Nullable List<d> list, long j5, long j6, long j7) {
            super(w33Var, j, j2);
            this.d = j3;
            this.e = j4;
            this.f = list;
            this.i = j5;
            this.g = j6;
            this.h = j7;
        }

        public long c(long j, long j2) {
            long jG = g(j);
            return jG != -1 ? jG : (int) (i((j2 - this.h) + this.i, j) - d(j, j2));
        }

        public long d(long j, long j2) {
            if (g(j) == -1) {
                long j3 = this.g;
                if (j3 != -9223372036854775807L) {
                    return Math.max(e(), i((j2 - this.h) - j3, j));
                }
            }
            return e();
        }

        public long e() {
            return this.d;
        }

        public long f(long j, long j2) {
            if (this.f != null) {
                return -9223372036854775807L;
            }
            long jD = d(j, j2) + c(j, j2);
            return (j(jD) + h(jD, j)) - this.i;
        }

        public abstract long g(long j);

        public final long h(long j, long j2) {
            List<d> list = this.f;
            if (list != null) {
                return (list.get((int) (j - this.d)).f28674b * C.MICROS_PER_SECOND) / this.f28671b;
            }
            long jG = g(j2);
            return (jG == -1 || j != (e() + jG) - 1) ? (this.e * C.MICROS_PER_SECOND) / this.f28671b : j2 - j(j);
        }

        public long i(long j, long j2) {
            long jE = e();
            long jG = g(j2);
            if (jG == 0) {
                return jE;
            }
            if (this.f == null) {
                long j3 = this.d + (j / ((this.e * C.MICROS_PER_SECOND) / this.f28671b));
                return j3 < jE ? jE : jG == -1 ? j3 : Math.min(j3, (jE + jG) - 1);
            }
            long j4 = (jG + jE) - 1;
            long j5 = jE;
            while (j5 <= j4) {
                long j6 = ((j4 - j5) / 2) + j5;
                long j7 = j(j6);
                if (j7 < j) {
                    j5 = j6 + 1;
                } else {
                    if (j7 <= j) {
                        return j6;
                    }
                    j4 = j6 - 1;
                }
            }
            return j5 == jE ? j5 : j4;
        }

        public final long j(long j) {
            List<d> list = this.f;
            return p54.R0(list != null ? list.get((int) (j - this.d)).f28673a - this.f28672c : (j - this.d) * this.e, C.MICROS_PER_SECOND, this.f28671b);
        }

        public abstract w33 k(l63 l63Var, long j);

        public boolean l() {
            return this.f != null;
        }
    }

    public static final class b extends a {

        @Nullable
        final List<w33> j;

        public b(w33 w33Var, long j, long j2, long j3, long j4, @Nullable List<d> list, long j5, @Nullable List<w33> list2, long j6, long j7) {
            super(w33Var, j, j2, j3, j4, list, j5, j6, j7);
            this.j = list2;
        }

        @Override // zd3.a
        public long g(long j) {
            return this.j.size();
        }

        @Override // zd3.a
        public w33 k(l63 l63Var, long j) {
            return this.j.get((int) (j - this.d));
        }

        @Override // zd3.a
        public boolean l() {
            return true;
        }
    }

    public static final class c extends a {

        @Nullable
        final u44 j;

        @Nullable
        final u44 k;
        final long l;

        public c(w33 w33Var, long j, long j2, long j3, long j4, long j5, @Nullable List<d> list, long j6, @Nullable u44 u44Var, @Nullable u44 u44Var2, long j7, long j8) {
            super(w33Var, j, j2, j3, j5, list, j6, j7, j8);
            this.j = u44Var;
            this.k = u44Var2;
            this.l = j4;
        }

        @Override // defpackage.zd3
        @Nullable
        public w33 a(l63 l63Var) {
            u44 u44Var = this.j;
            if (u44Var == null) {
                return super.a(l63Var);
            }
            v0 v0Var = l63Var.f23833b;
            return new w33(u44Var.a(v0Var.f10199a, 0L, v0Var.h, 0L), 0L, -1L);
        }

        @Override // zd3.a
        public long g(long j) {
            if (this.f != null) {
                return r0.size();
            }
            long j2 = this.l;
            if (j2 != -1) {
                return (j2 - this.d) + 1;
            }
            if (j != -9223372036854775807L) {
                return tl.a(BigInteger.valueOf(j).multiply(BigInteger.valueOf(this.f28671b)), BigInteger.valueOf(this.e).multiply(BigInteger.valueOf(C.MICROS_PER_SECOND)), RoundingMode.CEILING).longValue();
            }
            return -1L;
        }

        @Override // zd3.a
        public w33 k(l63 l63Var, long j) {
            List<d> list = this.f;
            long j2 = list != null ? list.get((int) (j - this.d)).f28673a : (j - this.d) * this.e;
            u44 u44Var = this.k;
            v0 v0Var = l63Var.f23833b;
            return new w33(u44Var.a(v0Var.f10199a, j, v0Var.h, j2), 0L, -1L);
        }
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final long f28673a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f28674b;

        public d(long j, long j2) {
            this.f28673a = j;
            this.f28674b = j2;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || d.class != obj.getClass()) {
                return false;
            }
            d dVar = (d) obj;
            return this.f28673a == dVar.f28673a && this.f28674b == dVar.f28674b;
        }

        public int hashCode() {
            return (((int) this.f28673a) * 31) + ((int) this.f28674b);
        }
    }

    public zd3(@Nullable w33 w33Var, long j, long j2) {
        this.f28670a = w33Var;
        this.f28671b = j;
        this.f28672c = j2;
    }

    @Nullable
    public w33 a(l63 l63Var) {
        return this.f28670a;
    }

    public long b() {
        return p54.R0(this.f28672c, C.MICROS_PER_SECOND, this.f28671b);
    }

    public static class e extends zd3 {
        final long d;
        final long e;

        public e(@Nullable w33 w33Var, long j, long j2, long j3, long j4) {
            super(w33Var, j, j2);
            this.d = j3;
            this.e = j4;
        }

        @Nullable
        public w33 c() {
            long j = this.e;
            if (j <= 0) {
                return null;
            }
            return new w33(null, this.d, j);
        }

        public e() {
            this(null, 1L, 0L, 0L, 0L);
        }
    }
}
