package defpackage;

import android.os.Looper;
import android.util.SparseArray;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import androidx.core.view.PointerIconCompat;
import com.bykv.vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.cntrust.securecore.bean.Algorithm;
import com.google.android.exoplayer2.ExoPlaybackException;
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
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.b0;
import com.taobao.accs.data.Message;
import defpackage.b6;
import defpackage.kv1;
import java.io.IOException;
import java.util.Collection;
import java.util.List;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes3.dex */
public class tc0 implements z5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final px f26450a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h2.b f26451b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h2.d f26452c;
    private final a d;
    private final SparseArray<b6.a> e;
    private kv1<b6> f;
    private y1 g;
    private rc1 h;
    private boolean i;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final h2.b f26453a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ImmutableList<o.b> f26454b = ImmutableList.of();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private ImmutableMap<o.b, h2> f26455c = ImmutableMap.of();

        @Nullable
        private o.b d;
        private o.b e;
        private o.b f;

        public a(h2.b bVar) {
            this.f26453a = bVar;
        }

        private void b(ImmutableMap.b<o.b, h2> bVar, @Nullable o.b bVar2, h2 h2Var) {
            if (bVar2 == null) {
                return;
            }
            if (h2Var.f(bVar2.f23244a) != -1) {
                bVar.d(bVar2, h2Var);
                return;
            }
            h2 h2Var2 = this.f26455c.get(bVar2);
            if (h2Var2 != null) {
                bVar.d(bVar2, h2Var2);
            }
        }

        @Nullable
        private static o.b c(y1 y1Var, ImmutableList<o.b> immutableList, @Nullable o.b bVar, h2.b bVar2) {
            h2 h2VarS = y1Var.s();
            int iB = y1Var.B();
            Object objQ = h2VarS.u() ? null : h2VarS.q(iB);
            int iG = (y1Var.c() || h2VarS.u()) ? -1 : h2VarS.j(iB, bVar2).g(p54.E0(y1Var.getCurrentPosition()) - bVar2.q());
            for (int i = 0; i < immutableList.size(); i++) {
                o.b bVar3 = immutableList.get(i);
                if (i(bVar3, objQ, y1Var.c(), y1Var.o(), y1Var.F(), iG)) {
                    return bVar3;
                }
            }
            if (immutableList.isEmpty() && bVar != null) {
                if (i(bVar, objQ, y1Var.c(), y1Var.o(), y1Var.F(), iG)) {
                    return bVar;
                }
            }
            return null;
        }

        private static boolean i(o.b bVar, @Nullable Object obj, boolean z, int i, int i2, int i3) {
            if (bVar.f23244a.equals(obj)) {
                return (z && bVar.f23245b == i && bVar.f23246c == i2) || (!z && bVar.f23245b == -1 && bVar.e == i3);
            }
            return false;
        }

        private void m(h2 h2Var) {
            ImmutableMap.b<o.b, h2> bVarBuilder = ImmutableMap.builder();
            if (this.f26454b.isEmpty()) {
                b(bVarBuilder, this.e, h2Var);
                if (!sl2.a(this.f, this.e)) {
                    b(bVarBuilder, this.f, h2Var);
                }
                if (!sl2.a(this.d, this.e) && !sl2.a(this.d, this.f)) {
                    b(bVarBuilder, this.d, h2Var);
                }
            } else {
                for (int i = 0; i < this.f26454b.size(); i++) {
                    b(bVarBuilder, this.f26454b.get(i), h2Var);
                }
                if (!this.f26454b.contains(this.d)) {
                    b(bVarBuilder, this.d, h2Var);
                }
            }
            this.f26455c = bVarBuilder.b();
        }

        @Nullable
        public o.b d() {
            return this.d;
        }

        @Nullable
        public o.b e() {
            if (this.f26454b.isEmpty()) {
                return null;
            }
            return (o.b) b0.g(this.f26454b);
        }

        @Nullable
        public h2 f(o.b bVar) {
            return this.f26455c.get(bVar);
        }

        @Nullable
        public o.b g() {
            return this.e;
        }

        @Nullable
        public o.b h() {
            return this.f;
        }

        public void j(y1 y1Var) {
            this.d = c(y1Var, this.f26454b, this.e, this.f26453a);
        }

        public void k(List<o.b> list, @Nullable o.b bVar, y1 y1Var) {
            this.f26454b = ImmutableList.copyOf((Collection) list);
            if (!list.isEmpty()) {
                this.e = list.get(0);
                this.f = (o.b) mf.e(bVar);
            }
            if (this.d == null) {
                this.d = c(y1Var, this.f26454b, this.e, this.f26453a);
            }
            m(y1Var.s());
        }

        public void l(y1 y1Var) {
            this.d = c(y1Var, this.f26454b, this.e, this.f26453a);
            m(y1Var.s());
        }
    }

    public tc0(px pxVar) {
        this.f26450a = (px) mf.e(pxVar);
        this.f = new kv1<>(p54.Q(), pxVar, new kv1.b() { // from class: qb0
            @Override // kv1.b
            public final void a(Object obj, gy0 gy0Var) {
                tc0.d1((b6) obj, gy0Var);
            }
        });
        h2.b bVar = new h2.b();
        this.f26451b = bVar;
        this.f26452c = new h2.d();
        this.d = new a(bVar);
        this.e = new SparseArray<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void D1(b6.a aVar, boolean z, b6 b6Var) {
        b6Var.v0(aVar, z);
        b6Var.p0(aVar, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void T1(b6.a aVar, int i, y1.e eVar, y1.e eVar2, b6 b6Var) {
        b6Var.C(aVar, i);
        b6Var.F(aVar, eVar, eVar2, i);
    }

    private b6.a X0(@Nullable o.b bVar) {
        mf.e(this.g);
        h2 h2VarF = bVar == null ? null : this.d.f(bVar);
        if (bVar != null && h2VarF != null) {
            return W0(h2VarF, h2VarF.l(bVar.f23244a, this.f26451b).f9460c, bVar);
        }
        int currentMediaItemIndex = this.g.getCurrentMediaItemIndex();
        h2 h2VarS = this.g.s();
        if (!(currentMediaItemIndex < h2VarS.t())) {
            h2VarS = h2.f9455a;
        }
        return W0(h2VarS, currentMediaItemIndex, null);
    }

    private b6.a Y0() {
        return X0(this.d.e());
    }

    private b6.a Z0(int i, @Nullable o.b bVar) {
        mf.e(this.g);
        if (bVar != null) {
            return this.d.f(bVar) != null ? X0(bVar) : W0(h2.f9455a, i, bVar);
        }
        h2 h2VarS = this.g.s();
        if (!(i < h2VarS.t())) {
            h2VarS = h2.f9455a;
        }
        return W0(h2VarS, i, null);
    }

    private b6.a a1() {
        return X0(this.d.g());
    }

    private b6.a b1() {
        return X0(this.d.h());
    }

    private b6.a c1(@Nullable PlaybackException playbackException) {
        k52 k52Var;
        return (!(playbackException instanceof ExoPlaybackException) || (k52Var = ((ExoPlaybackException) playbackException).mediaPeriodId) == null) ? V0() : X0(new o.b(k52Var));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void d1(b6 b6Var, gy0 gy0Var) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void d2(b6.a aVar, String str, long j, long j2, b6 b6Var) {
        b6Var.D(aVar, str, j);
        b6Var.V(aVar, str, j2, j);
        b6Var.s(aVar, 2, str, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void f2(b6.a aVar, y90 y90Var, b6 b6Var) {
        b6Var.x(aVar, y90Var);
        b6Var.e(aVar, 2, y90Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void g2(b6.a aVar, y90 y90Var, b6 b6Var) {
        b6Var.b0(aVar, y90Var);
        b6Var.z(aVar, 2, y90Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void h1(b6.a aVar, String str, long j, long j2, b6 b6Var) {
        b6Var.a0(aVar, str, j);
        b6Var.P(aVar, str, j2, j);
        b6Var.s(aVar, 1, str, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void i2(b6.a aVar, v0 v0Var, ea0 ea0Var, b6 b6Var) {
        b6Var.O(aVar, v0Var);
        b6Var.n0(aVar, v0Var, ea0Var);
        b6Var.o0(aVar, 2, v0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void j1(b6.a aVar, y90 y90Var, b6 b6Var) {
        b6Var.t0(aVar, y90Var);
        b6Var.e(aVar, 1, y90Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void j2(b6.a aVar, w74 w74Var, b6 b6Var) {
        b6Var.p(aVar, w74Var);
        b6Var.q(aVar, w74Var.f27313a, w74Var.f27314b, w74Var.f27315c, w74Var.d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void k1(b6.a aVar, y90 y90Var, b6 b6Var) {
        b6Var.W(aVar, y90Var);
        b6Var.z(aVar, 1, y90Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void l1(b6.a aVar, v0 v0Var, ea0 ea0Var, b6 b6Var) {
        b6Var.L(aVar, v0Var);
        b6Var.t(aVar, v0Var, ea0Var);
        b6Var.o0(aVar, 1, v0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m2(y1 y1Var, b6 b6Var, gy0 gy0Var) {
        b6Var.y0(y1Var, new b6.b(gy0Var, this.e));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n2() {
        final b6.a aVarV0 = V0();
        o2(aVarV0, Algorithm.SGD_SM4_CFB_ID, new kv1.a() { // from class: jc0
            @Override // kv1.a
            public final void invoke(Object obj) {
                ((b6) obj).l(aVarV0);
            }
        });
        this.f.j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void z1(b6.a aVar, int i, b6 b6Var) {
        b6Var.M(aVar);
        b6Var.c0(aVar, i);
    }

    @Override // com.google.android.exoplayer2.drm.h
    public final void A(int i, @Nullable o.b bVar, final Exception exc) {
        final b6.a aVarZ0 = Z0(i, bVar);
        o2(aVarZ0, 1024, new kv1.a() { // from class: yb0
            @Override // kv1.a
            public final void invoke(Object obj) {
                ((b6) obj).u0(aVarZ0, exc);
            }
        });
    }

    @Override // com.google.android.exoplayer2.source.p
    public final void B(int i, @Nullable o.b bVar, final sv1 sv1Var, final n32 n32Var) {
        final b6.a aVarZ0 = Z0(i, bVar);
        o2(aVarZ0, 1002, new kv1.a() { // from class: qa0
            @Override // kv1.a
            public final void invoke(Object obj) {
                ((b6) obj).B(aVarZ0, sv1Var, n32Var);
            }
        });
    }

    @Override // defpackage.z5
    public final void C(List<o.b> list, @Nullable o.b bVar) {
        this.d.k(list, bVar, (y1) mf.e(this.g));
    }

    @Override // defpackage.z5
    @CallSuper
    public void D(b6 b6Var) {
        mf.e(b6Var);
        this.f.c(b6Var);
    }

    @Override // com.google.android.exoplayer2.source.p
    public final void E(int i, @Nullable o.b bVar, final sv1 sv1Var, final n32 n32Var) {
        final b6.a aVarZ0 = Z0(i, bVar);
        o2(aVarZ0, 1000, new kv1.a() { // from class: xb0
            @Override // kv1.a
            public final void invoke(Object obj) {
                ((b6) obj).k(aVarZ0, sv1Var, n32Var);
            }
        });
    }

    @Override // com.google.android.exoplayer2.source.p
    public final void F(int i, @Nullable o.b bVar, final sv1 sv1Var, final n32 n32Var, final IOException iOException, final boolean z) {
        final b6.a aVarZ0 = Z0(i, bVar);
        o2(aVarZ0, 1003, new kv1.a() { // from class: ob0
            @Override // kv1.a
            public final void invoke(Object obj) {
                ((b6) obj).h(aVarZ0, sv1Var, n32Var, iOException, z);
            }
        });
    }

    @Override // com.google.android.exoplayer2.drm.h
    public final void G(int i, @Nullable o.b bVar) {
        final b6.a aVarZ0 = Z0(i, bVar);
        o2(aVarZ0, Message.EXT_HEADER_VALUE_MAX_LEN, new kv1.a() { // from class: hc0
            @Override // kv1.a
            public final void invoke(Object obj) {
                ((b6) obj).a(aVarZ0);
            }
        });
    }

    @Override // com.google.android.exoplayer2.drm.h
    public final void H(int i, @Nullable o.b bVar, final int i2) {
        final b6.a aVarZ0 = Z0(i, bVar);
        o2(aVarZ0, 1022, new kv1.a() { // from class: ub0
            @Override // kv1.a
            public final void invoke(Object obj) {
                tc0.z1(aVarZ0, i2, (b6) obj);
            }
        });
    }

    @Override // com.google.android.exoplayer2.drm.h
    public final void I(int i, @Nullable o.b bVar) {
        final b6.a aVarZ0 = Z0(i, bVar);
        o2(aVarZ0, 1027, new kv1.a() { // from class: va0
            @Override // kv1.a
            public final void invoke(Object obj) {
                ((b6) obj).l0(aVarZ0);
            }
        });
    }

    @Override // com.google.android.exoplayer2.drm.h
    public final void J(int i, @Nullable o.b bVar) {
        final b6.a aVarZ0 = Z0(i, bVar);
        o2(aVarZ0, 1025, new kv1.a() { // from class: mc0
            @Override // kv1.a
            public final void invoke(Object obj) {
                ((b6) obj).x0(aVarZ0);
            }
        });
    }

    protected final b6.a V0() {
        return X0(this.d.d());
    }

    @RequiresNonNull({"player"})
    protected final b6.a W0(h2 h2Var, int i, @Nullable o.b bVar) {
        long jH;
        o.b bVar2 = h2Var.u() ? null : bVar;
        long jC = this.f26450a.c();
        boolean z = h2Var.equals(this.g.s()) && i == this.g.getCurrentMediaItemIndex();
        long jD = 0;
        if (bVar2 != null && bVar2.b()) {
            if (z && this.g.o() == bVar2.f23245b && this.g.F() == bVar2.f23246c) {
                jD = this.g.getCurrentPosition();
            }
        } else {
            if (z) {
                jH = this.g.H();
                return new b6.a(jC, h2Var, i, bVar2, jH, this.g.s(), this.g.getCurrentMediaItemIndex(), this.d.d(), this.g.getCurrentPosition(), this.g.e());
            }
            if (!h2Var.u()) {
                jD = h2Var.r(i, this.f26452c).d();
            }
        }
        jH = jD;
        return new b6.a(jC, h2Var, i, bVar2, jH, this.g.s(), this.g.getCurrentMediaItemIndex(), this.d.d(), this.g.getCurrentPosition(), this.g.e());
    }

    @Override // defpackage.z5
    public final void a(final Exception exc) {
        final b6.a aVarB1 = b1();
        o2(aVarB1, PointerIconCompat.TYPE_HORIZONTAL_DOUBLE_ARROW, new kv1.a() { // from class: za0
            @Override // kv1.a
            public final void invoke(Object obj) {
                ((b6) obj).d(aVarB1, exc);
            }
        });
    }

    @Override // defpackage.z5
    public final void b(final String str) {
        final b6.a aVarB1 = b1();
        o2(aVarB1, PointerIconCompat.TYPE_ZOOM_OUT, new kv1.a() { // from class: ka0
            @Override // kv1.a
            public final void invoke(Object obj) {
                ((b6) obj).Z(aVarB1, str);
            }
        });
    }

    @Override // defpackage.z5
    public final void c(final String str, final long j, final long j2) {
        final b6.a aVarB1 = b1();
        o2(aVarB1, PointerIconCompat.TYPE_TOP_RIGHT_DIAGONAL_DOUBLE_ARROW, new kv1.a() { // from class: sc0
            @Override // kv1.a
            public final void invoke(Object obj) {
                tc0.d2(aVarB1, str, j2, j, (b6) obj);
            }
        });
    }

    @Override // defpackage.z5
    public final void d(final String str) {
        final b6.a aVarB1 = b1();
        o2(aVarB1, PointerIconCompat.TYPE_NO_DROP, new kv1.a() { // from class: sa0
            @Override // kv1.a
            public final void invoke(Object obj) {
                ((b6) obj).I(aVarB1, str);
            }
        });
    }

    @Override // defpackage.z5
    public final void e(final String str, final long j, final long j2) {
        final b6.a aVarB1 = b1();
        o2(aVarB1, PointerIconCompat.TYPE_TEXT, new kv1.a() { // from class: pa0
            @Override // kv1.a
            public final void invoke(Object obj) {
                tc0.h1(aVarB1, str, j2, j, (b6) obj);
            }
        });
    }

    @Override // defpackage.z5
    public final void f(final v0 v0Var, @Nullable final ea0 ea0Var) {
        final b6.a aVarB1 = b1();
        o2(aVarB1, PointerIconCompat.TYPE_VERTICAL_TEXT, new kv1.a() { // from class: gb0
            @Override // kv1.a
            public final void invoke(Object obj) {
                tc0.l1(aVarB1, v0Var, ea0Var, (b6) obj);
            }
        });
    }

    @Override // defpackage.z5
    public final void g(final long j) {
        final b6.a aVarB1 = b1();
        o2(aVarB1, 1010, new kv1.a() { // from class: ua0
            @Override // kv1.a
            public final void invoke(Object obj) {
                ((b6) obj).j(aVarB1, j);
            }
        });
    }

    @Override // defpackage.z5
    public final void h(final Exception exc) {
        final b6.a aVarB1 = b1();
        o2(aVarB1, AVMDLDataLoader.KeyIsPreloadStragetyWhenPlay, new kv1.a() { // from class: pc0
            @Override // kv1.a
            public final void invoke(Object obj) {
                ((b6) obj).S(aVarB1, exc);
            }
        });
    }

    @Override // defpackage.z5
    public final void i(final y90 y90Var) {
        final b6.a aVarA1 = a1();
        o2(aVarA1, 1020, new kv1.a() { // from class: fb0
            @Override // kv1.a
            public final void invoke(Object obj) {
                tc0.f2(aVarA1, y90Var, (b6) obj);
            }
        });
    }

    @Override // defpackage.z5
    public final void j(final y90 y90Var) {
        final b6.a aVarB1 = b1();
        o2(aVarB1, PointerIconCompat.TYPE_VERTICAL_DOUBLE_ARROW, new kv1.a() { // from class: ma0
            @Override // kv1.a
            public final void invoke(Object obj) {
                tc0.g2(aVarB1, y90Var, (b6) obj);
            }
        });
    }

    @Override // defpackage.z5
    public final void k(final y90 y90Var) {
        final b6.a aVarA1 = a1();
        o2(aVarA1, PointerIconCompat.TYPE_ALL_SCROLL, new kv1.a() { // from class: sb0
            @Override // kv1.a
            public final void invoke(Object obj) {
                tc0.j1(aVarA1, y90Var, (b6) obj);
            }
        });
    }

    @Override // defpackage.z5
    public final void l(final int i, final long j) {
        final b6.a aVarA1 = a1();
        o2(aVarA1, PointerIconCompat.TYPE_ZOOM_IN, new kv1.a() { // from class: db0
            @Override // kv1.a
            public final void invoke(Object obj) {
                ((b6) obj).m0(aVarA1, i, j);
            }
        });
    }

    @Override // defpackage.z5
    public final void m(final Object obj, final long j) {
        final b6.a aVarB1 = b1();
        o2(aVarB1, 26, new kv1.a() { // from class: gc0
            @Override // kv1.a
            public final void invoke(Object obj2) {
                ((b6) obj2).u(aVarB1, obj, j);
            }
        });
    }

    @Override // defpackage.z5
    public final void n(final v0 v0Var, @Nullable final ea0 ea0Var) {
        final b6.a aVarB1 = b1();
        o2(aVarB1, PointerIconCompat.TYPE_TOP_LEFT_DIAGONAL_DOUBLE_ARROW, new kv1.a() { // from class: tb0
            @Override // kv1.a
            public final void invoke(Object obj) {
                tc0.i2(aVarB1, v0Var, ea0Var, (b6) obj);
            }
        });
    }

    @Override // defpackage.z5
    public final void o(final Exception exc) {
        final b6.a aVarB1 = b1();
        o2(aVarB1, 1029, new kv1.a() { // from class: rb0
            @Override // kv1.a
            public final void invoke(Object obj) {
                ((b6) obj).c(aVarB1, exc);
            }
        });
    }

    protected final void o2(b6.a aVar, int i, kv1.a<b6> aVar2) {
        this.e.put(i, aVar);
        this.f.l(i, aVar2);
    }

    @Override // com.google.android.exoplayer2.y1.d
    public final void onAudioAttributesChanged(final com.google.android.exoplayer2.audio.a aVar) {
        final b6.a aVarB1 = b1();
        o2(aVarB1, 20, new kv1.a() { // from class: ya0
            @Override // kv1.a
            public final void invoke(Object obj) {
                ((b6) obj).R(aVarB1, aVar);
            }
        });
    }

    @Override // com.google.android.exoplayer2.y1.d
    public void onAvailableCommandsChanged(final y1.b bVar) {
        final b6.a aVarV0 = V0();
        o2(aVarV0, 13, new kv1.a() { // from class: kb0
            @Override // kv1.a
            public final void invoke(Object obj) {
                ((b6) obj).q0(aVarV0, bVar);
            }
        });
    }

    @Override // com.google.android.exoplayer2.y1.d
    public void onCues(final List<h60> list) {
        final b6.a aVarV0 = V0();
        o2(aVarV0, 27, new kv1.a() { // from class: cc0
            @Override // kv1.a
            public final void invoke(Object obj) {
                ((b6) obj).f(aVarV0, list);
            }
        });
    }

    @Override // com.google.android.exoplayer2.y1.d
    public void onDeviceInfoChanged(final j jVar) {
        final b6.a aVarV0 = V0();
        o2(aVarV0, 29, new kv1.a() { // from class: ta0
            @Override // kv1.a
            public final void invoke(Object obj) {
                ((b6) obj).j0(aVarV0, jVar);
            }
        });
    }

    @Override // com.google.android.exoplayer2.y1.d
    public void onDeviceVolumeChanged(final int i, final boolean z) {
        final b6.a aVarV0 = V0();
        o2(aVarV0, 30, new kv1.a() { // from class: la0
            @Override // kv1.a
            public final void invoke(Object obj) {
                ((b6) obj).k0(aVarV0, i, z);
            }
        });
    }

    @Override // com.google.android.exoplayer2.y1.d
    public void onEvents(y1 y1Var, y1.c cVar) {
    }

    @Override // com.google.android.exoplayer2.y1.d
    public final void onIsLoadingChanged(final boolean z) {
        final b6.a aVarV0 = V0();
        o2(aVarV0, 3, new kv1.a() { // from class: vb0
            @Override // kv1.a
            public final void invoke(Object obj) {
                tc0.D1(aVarV0, z, (b6) obj);
            }
        });
    }

    @Override // com.google.android.exoplayer2.y1.d
    public void onIsPlayingChanged(final boolean z) {
        final b6.a aVarV0 = V0();
        o2(aVarV0, 7, new kv1.a() { // from class: xa0
            @Override // kv1.a
            public final void invoke(Object obj) {
                ((b6) obj).b(aVarV0, z);
            }
        });
    }

    @Override // com.google.android.exoplayer2.y1.d
    public void onLoadingChanged(boolean z) {
    }

    @Override // com.google.android.exoplayer2.y1.d
    public final void onMediaItemTransition(@Nullable final z0 z0Var, final int i) {
        final b6.a aVarV0 = V0();
        o2(aVarV0, 1, new kv1.a() { // from class: eb0
            @Override // kv1.a
            public final void invoke(Object obj) {
                ((b6) obj).s0(aVarV0, z0Var, i);
            }
        });
    }

    @Override // com.google.android.exoplayer2.y1.d
    public void onMediaMetadataChanged(final a1 a1Var) {
        final b6.a aVarV0 = V0();
        o2(aVarV0, 14, new kv1.a() { // from class: lc0
            @Override // kv1.a
            public final void invoke(Object obj) {
                ((b6) obj).E(aVarV0, a1Var);
            }
        });
    }

    @Override // com.google.android.exoplayer2.y1.d
    public final void onMetadata(final Metadata metadata) {
        final b6.a aVarV0 = V0();
        o2(aVarV0, 28, new kv1.a() { // from class: ia0
            @Override // kv1.a
            public final void invoke(Object obj) {
                ((b6) obj).d0(aVarV0, metadata);
            }
        });
    }

    @Override // com.google.android.exoplayer2.y1.d
    public final void onPlayWhenReadyChanged(final boolean z, final int i) {
        final b6.a aVarV0 = V0();
        o2(aVarV0, 5, new kv1.a() { // from class: mb0
            @Override // kv1.a
            public final void invoke(Object obj) {
                ((b6) obj).r0(aVarV0, z, i);
            }
        });
    }

    @Override // com.google.android.exoplayer2.y1.d
    public final void onPlaybackParametersChanged(final x1 x1Var) {
        final b6.a aVarV0 = V0();
        o2(aVarV0, 12, new kv1.a() { // from class: wb0
            @Override // kv1.a
            public final void invoke(Object obj) {
                ((b6) obj).U(aVarV0, x1Var);
            }
        });
    }

    @Override // com.google.android.exoplayer2.y1.d
    public final void onPlaybackStateChanged(final int i) {
        final b6.a aVarV0 = V0();
        o2(aVarV0, 4, new kv1.a() { // from class: ac0
            @Override // kv1.a
            public final void invoke(Object obj) {
                ((b6) obj).K(aVarV0, i);
            }
        });
    }

    @Override // com.google.android.exoplayer2.y1.d
    public final void onPlaybackSuppressionReasonChanged(final int i) {
        final b6.a aVarV0 = V0();
        o2(aVarV0, 6, new kv1.a() { // from class: bb0
            @Override // kv1.a
            public final void invoke(Object obj) {
                ((b6) obj).w0(aVarV0, i);
            }
        });
    }

    @Override // com.google.android.exoplayer2.y1.d
    public final void onPlayerError(final PlaybackException playbackException) {
        final b6.a aVarC1 = c1(playbackException);
        o2(aVarC1, 10, new kv1.a() { // from class: oa0
            @Override // kv1.a
            public final void invoke(Object obj) {
                ((b6) obj).v(aVarC1, playbackException);
            }
        });
    }

    @Override // com.google.android.exoplayer2.y1.d
    public void onPlayerErrorChanged(@Nullable final PlaybackException playbackException) {
        final b6.a aVarC1 = c1(playbackException);
        o2(aVarC1, 10, new kv1.a() { // from class: ja0
            @Override // kv1.a
            public final void invoke(Object obj) {
                ((b6) obj).r(aVarC1, playbackException);
            }
        });
    }

    @Override // com.google.android.exoplayer2.y1.d
    public final void onPlayerStateChanged(final boolean z, final int i) {
        final b6.a aVarV0 = V0();
        o2(aVarV0, -1, new kv1.a() { // from class: cb0
            @Override // kv1.a
            public final void invoke(Object obj) {
                ((b6) obj).X(aVarV0, z, i);
            }
        });
    }

    @Override // com.google.android.exoplayer2.y1.d
    public void onPositionDiscontinuity(int i) {
    }

    @Override // com.google.android.exoplayer2.y1.d
    public final void onPositionDiscontinuity(final y1.e eVar, final y1.e eVar2, final int i) {
        if (i == 1) {
            this.i = false;
        }
        this.d.j((y1) mf.e(this.g));
        final b6.a aVarV0 = V0();
        o2(aVarV0, 11, new kv1.a() { // from class: dc0
            @Override // kv1.a
            public final void invoke(Object obj) {
                tc0.T1(aVarV0, i, eVar, eVar2, (b6) obj);
            }
        });
    }

    @Override // com.google.android.exoplayer2.y1.d
    public void onRenderedFirstFrame() {
    }

    @Override // com.google.android.exoplayer2.y1.d
    public final void onRepeatModeChanged(final int i) {
        final b6.a aVarV0 = V0();
        o2(aVarV0, 8, new kv1.a() { // from class: jb0
            @Override // kv1.a
            public final void invoke(Object obj) {
                ((b6) obj).Q(aVarV0, i);
            }
        });
    }

    @Override // com.google.android.exoplayer2.y1.d
    public final void onSeekProcessed() {
        final b6.a aVarV0 = V0();
        o2(aVarV0, -1, new kv1.a() { // from class: bc0
            @Override // kv1.a
            public final void invoke(Object obj) {
                ((b6) obj).Y(aVarV0);
            }
        });
    }

    @Override // com.google.android.exoplayer2.y1.d
    public final void onSkipSilenceEnabledChanged(final boolean z) {
        final b6.a aVarB1 = b1();
        o2(aVarB1, 23, new kv1.a() { // from class: nc0
            @Override // kv1.a
            public final void invoke(Object obj) {
                ((b6) obj).g(aVarB1, z);
            }
        });
    }

    @Override // com.google.android.exoplayer2.y1.d
    public final void onSurfaceSizeChanged(final int i, final int i2) {
        final b6.a aVarB1 = b1();
        o2(aVarB1, 24, new kv1.a() { // from class: lb0
            @Override // kv1.a
            public final void invoke(Object obj) {
                ((b6) obj).n(aVarB1, i, i2);
            }
        });
    }

    @Override // com.google.android.exoplayer2.y1.d
    public final void onTimelineChanged(h2 h2Var, final int i) {
        this.d.l((y1) mf.e(this.g));
        final b6.a aVarV0 = V0();
        o2(aVarV0, 0, new kv1.a() { // from class: zb0
            @Override // kv1.a
            public final void invoke(Object obj) {
                ((b6) obj).T(aVarV0, i);
            }
        });
    }

    @Override // com.google.android.exoplayer2.y1.d
    public void onTracksChanged(final i2 i2Var) {
        final b6.a aVarV0 = V0();
        o2(aVarV0, 2, new kv1.a() { // from class: wa0
            @Override // kv1.a
            public final void invoke(Object obj) {
                ((b6) obj).y(aVarV0, i2Var);
            }
        });
    }

    @Override // com.google.android.exoplayer2.y1.d
    public final void onVideoSizeChanged(final w74 w74Var) {
        final b6.a aVarB1 = b1();
        o2(aVarB1, 25, new kv1.a() { // from class: ic0
            @Override // kv1.a
            public final void invoke(Object obj) {
                tc0.j2(aVarB1, w74Var, (b6) obj);
            }
        });
    }

    @Override // com.google.android.exoplayer2.y1.d
    public final void onVolumeChanged(final float f) {
        final b6.a aVarB1 = b1();
        o2(aVarB1, 22, new kv1.a() { // from class: pb0
            @Override // kv1.a
            public final void invoke(Object obj) {
                ((b6) obj).f0(aVarB1, f);
            }
        });
    }

    @Override // defpackage.z5
    public final void p(final int i, final long j, final long j2) {
        final b6.a aVarB1 = b1();
        o2(aVarB1, 1011, new kv1.a() { // from class: fc0
            @Override // kv1.a
            public final void invoke(Object obj) {
                ((b6) obj).g0(aVarB1, i, j, j2);
            }
        });
    }

    @Override // defpackage.z5
    public final void q(final y90 y90Var) {
        final b6.a aVarB1 = b1();
        o2(aVarB1, 1007, new kv1.a() { // from class: ib0
            @Override // kv1.a
            public final void invoke(Object obj) {
                tc0.k1(aVarB1, y90Var, (b6) obj);
            }
        });
    }

    @Override // defpackage.z5
    public final void r(final long j, final int i) {
        final b6.a aVarA1 = a1();
        o2(aVarA1, PointerIconCompat.TYPE_GRABBING, new kv1.a() { // from class: qc0
            @Override // kv1.a
            public final void invoke(Object obj) {
                ((b6) obj).i(aVarA1, j, i);
            }
        });
    }

    @Override // defpackage.z5
    @CallSuper
    public void release() {
        ((rc1) mf.i(this.h)).i(new Runnable() { // from class: na0
            @Override // java.lang.Runnable
            public final void run() {
                this.f24528a.n2();
            }
        });
    }

    @Override // com.google.android.exoplayer2.source.p
    public final void s(int i, @Nullable o.b bVar, final n32 n32Var) {
        final b6.a aVarZ0 = Z0(i, bVar);
        o2(aVarZ0, 1004, new kv1.a() { // from class: ab0
            @Override // kv1.a
            public final void invoke(Object obj) {
                ((b6) obj).i0(aVarZ0, n32Var);
            }
        });
    }

    @Override // xj.a
    public final void t(final int i, final long j, final long j2) {
        final b6.a aVarY0 = Y0();
        o2(aVarY0, 1006, new kv1.a() { // from class: oc0
            @Override // kv1.a
            public final void invoke(Object obj) {
                ((b6) obj).h0(aVarY0, i, j, j2);
            }
        });
    }

    @Override // defpackage.z5
    public final void u() {
        if (this.i) {
            return;
        }
        final b6.a aVarV0 = V0();
        this.i = true;
        o2(aVarV0, -1, new kv1.a() { // from class: rc0
            @Override // kv1.a
            public final void invoke(Object obj) {
                ((b6) obj).N(aVarV0);
            }
        });
    }

    @Override // defpackage.z5
    @CallSuper
    public void v(final y1 y1Var, Looper looper) {
        mf.g(this.g == null || this.d.f26454b.isEmpty());
        this.g = (y1) mf.e(y1Var);
        this.h = this.f26450a.b(looper, null);
        this.f = this.f.e(looper, new kv1.b() { // from class: ra0
            @Override // kv1.b
            public final void a(Object obj, gy0 gy0Var) {
                this.f25848a.m2(y1Var, (b6) obj, gy0Var);
            }
        });
    }

    @Override // com.google.android.exoplayer2.drm.h
    public final void w(int i, @Nullable o.b bVar) {
        final b6.a aVarZ0 = Z0(i, bVar);
        o2(aVarZ0, Algorithm.SGD_SM4_CBC_ID, new kv1.a() { // from class: kc0
            @Override // kv1.a
            public final void invoke(Object obj) {
                ((b6) obj).H(aVarZ0);
            }
        });
    }

    @Override // com.google.android.exoplayer2.drm.h
    public /* synthetic */ void x(int i, o.b bVar) {
        am0.a(this, i, bVar);
    }

    @Override // com.google.android.exoplayer2.source.p
    public final void y(int i, @Nullable o.b bVar, final sv1 sv1Var, final n32 n32Var) {
        final b6.a aVarZ0 = Z0(i, bVar);
        o2(aVarZ0, 1001, new kv1.a() { // from class: ec0
            @Override // kv1.a
            public final void invoke(Object obj) {
                ((b6) obj).e0(aVarZ0, sv1Var, n32Var);
            }
        });
    }

    @Override // com.google.android.exoplayer2.source.p
    public final void z(int i, @Nullable o.b bVar, final n32 n32Var) {
        final b6.a aVarZ0 = Z0(i, bVar);
        o2(aVarZ0, 1005, new kv1.a() { // from class: hb0
            @Override // kv1.a
            public final void invoke(Object obj) {
                ((b6) obj).m(aVarZ0, n32Var);
            }
        });
    }

    @Override // com.google.android.exoplayer2.y1.d
    public void onCues(final l60 l60Var) {
        final b6.a aVarV0 = V0();
        o2(aVarV0, 27, new kv1.a() { // from class: nb0
            @Override // kv1.a
            public final void invoke(Object obj) {
                ((b6) obj).A(aVarV0, l60Var);
            }
        });
    }
}
