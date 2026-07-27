package defpackage;

import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.a1;
import com.google.android.exoplayer2.h2;
import com.google.android.exoplayer2.i2;
import com.google.android.exoplayer2.j;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.o;
import com.google.android.exoplayer2.v0;
import com.google.android.exoplayer2.x1;
import com.google.android.exoplayer2.y1;
import com.google.android.exoplayer2.z0;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface b6 {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f2005a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final h2 f2006b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f2007c;

        @Nullable
        public final o.b d;
        public final long e;
        public final h2 f;
        public final int g;

        @Nullable
        public final o.b h;
        public final long i;
        public final long j;

        public a(long j, h2 h2Var, int i, @Nullable o.b bVar, long j2, h2 h2Var2, int i2, @Nullable o.b bVar2, long j3, long j4) {
            this.f2005a = j;
            this.f2006b = h2Var;
            this.f2007c = i;
            this.d = bVar;
            this.e = j2;
            this.f = h2Var2;
            this.g = i2;
            this.h = bVar2;
            this.i = j3;
            this.j = j4;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.f2005a == aVar.f2005a && this.f2007c == aVar.f2007c && this.e == aVar.e && this.g == aVar.g && this.i == aVar.i && this.j == aVar.j && sl2.a(this.f2006b, aVar.f2006b) && sl2.a(this.d, aVar.d) && sl2.a(this.f, aVar.f) && sl2.a(this.h, aVar.h);
        }

        public int hashCode() {
            return sl2.b(Long.valueOf(this.f2005a), this.f2006b, Integer.valueOf(this.f2007c), this.d, Long.valueOf(this.e), this.f, Integer.valueOf(this.g), this.h, Long.valueOf(this.i), Long.valueOf(this.j));
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final gy0 f2008a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final SparseArray<a> f2009b;

        public b(gy0 gy0Var, SparseArray<a> sparseArray) {
            this.f2008a = gy0Var;
            SparseArray<a> sparseArray2 = new SparseArray<>(gy0Var.c());
            for (int i = 0; i < gy0Var.c(); i++) {
                int iB = gy0Var.b(i);
                sparseArray2.append(iB, (a) mf.e(sparseArray.get(iB)));
            }
            this.f2009b = sparseArray2;
        }

        public boolean a(int i) {
            return this.f2008a.a(i);
        }

        public int b(int i) {
            return this.f2008a.b(i);
        }

        public a c(int i) {
            return (a) mf.e(this.f2009b.get(i));
        }

        public int d() {
            return this.f2008a.c();
        }
    }

    void A(a aVar, l60 l60Var);

    void B(a aVar, sv1 sv1Var, n32 n32Var);

    @Deprecated
    void C(a aVar, int i);

    @Deprecated
    void D(a aVar, String str, long j);

    void E(a aVar, a1 a1Var);

    void F(a aVar, y1.e eVar, y1.e eVar2, int i);

    void H(a aVar);

    void I(a aVar, String str);

    void K(a aVar, int i);

    @Deprecated
    void L(a aVar, v0 v0Var);

    @Deprecated
    void M(a aVar);

    @Deprecated
    void N(a aVar);

    @Deprecated
    void O(a aVar, v0 v0Var);

    void P(a aVar, String str, long j, long j2);

    void Q(a aVar, int i);

    void R(a aVar, com.google.android.exoplayer2.audio.a aVar2);

    void S(a aVar, Exception exc);

    void T(a aVar, int i);

    void U(a aVar, x1 x1Var);

    void V(a aVar, String str, long j, long j2);

    void W(a aVar, y90 y90Var);

    @Deprecated
    void X(a aVar, boolean z, int i);

    @Deprecated
    void Y(a aVar);

    void Z(a aVar, String str);

    void a(a aVar);

    @Deprecated
    void a0(a aVar, String str, long j);

    void b(a aVar, boolean z);

    void b0(a aVar, y90 y90Var);

    void c(a aVar, Exception exc);

    void c0(a aVar, int i);

    void d(a aVar, Exception exc);

    void d0(a aVar, Metadata metadata);

    @Deprecated
    void e(a aVar, int i, y90 y90Var);

    void e0(a aVar, sv1 sv1Var, n32 n32Var);

    @Deprecated
    void f(a aVar, List<h60> list);

    void f0(a aVar, float f);

    void g(a aVar, boolean z);

    void g0(a aVar, int i, long j, long j2);

    void h(a aVar, sv1 sv1Var, n32 n32Var, IOException iOException, boolean z);

    void h0(a aVar, int i, long j, long j2);

    void i(a aVar, long j, int i);

    void i0(a aVar, n32 n32Var);

    void j(a aVar, long j);

    void j0(a aVar, j jVar);

    void k(a aVar, sv1 sv1Var, n32 n32Var);

    void k0(a aVar, int i, boolean z);

    void l(a aVar);

    void l0(a aVar);

    void m(a aVar, n32 n32Var);

    void m0(a aVar, int i, long j);

    void n(a aVar, int i, int i2);

    void n0(a aVar, v0 v0Var, @Nullable ea0 ea0Var);

    @Deprecated
    void o0(a aVar, int i, v0 v0Var);

    void p(a aVar, w74 w74Var);

    void p0(a aVar, boolean z);

    @Deprecated
    void q(a aVar, int i, int i2, int i3, float f);

    void q0(a aVar, y1.b bVar);

    void r(a aVar, @Nullable PlaybackException playbackException);

    void r0(a aVar, boolean z, int i);

    @Deprecated
    void s(a aVar, int i, String str, long j);

    void s0(a aVar, @Nullable z0 z0Var, int i);

    void t(a aVar, v0 v0Var, @Nullable ea0 ea0Var);

    void t0(a aVar, y90 y90Var);

    void u(a aVar, Object obj, long j);

    void u0(a aVar, Exception exc);

    void v(a aVar, PlaybackException playbackException);

    @Deprecated
    void v0(a aVar, boolean z);

    void w0(a aVar, int i);

    void x(a aVar, y90 y90Var);

    void x0(a aVar);

    void y(a aVar, i2 i2Var);

    void y0(y1 y1Var, b bVar);

    @Deprecated
    void z(a aVar, int i, y90 y90Var);
}
