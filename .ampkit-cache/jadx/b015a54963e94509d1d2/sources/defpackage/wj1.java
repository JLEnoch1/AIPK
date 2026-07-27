package defpackage;

import android.content.Context;
import android.os.Build;
import androidx.annotation.Nullable;
import androidx.core.util.Pools;
import com.facebook.common.memory.PooledByteBuffer;
import javax.annotation.concurrent.NotThreadSafe;

/* JADX INFO: loaded from: classes3.dex */
@NotThreadSafe
public class wj1 {
    private static final Class<?> s = wj1.class;
    private static wj1 t;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final qw3 f27436a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final uj1 f27437b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private j50<xr, vx> f27438c;
    private yl1<xr, vx> d;
    private j50<xr, PooledByteBuffer> e;
    private yl1<xr, PooledByteBuffer> f;
    private eq g;
    private iv0 h;
    private ni1 i;
    private tj1 j;
    private fk1 k;
    private e13 l;
    private h13 m;
    private eq n;
    private iv0 o;
    private rw2 p;
    private sw2 q;
    private q8 r;

    public wj1(uj1 uj1Var) {
        if (z21.d()) {
            z21.a("ImagePipelineConfig()");
        }
        this.f27437b = (uj1) kz2.g(uj1Var);
        this.f27436a = new qw3(uj1Var.h().a());
        if (z21.d()) {
            z21.b();
        }
    }

    public static rw2 a(yx2 yx2Var, sw2 sw2Var) {
        return new jf(yx2Var.a());
    }

    public static sw2 b(yx2 yx2Var, boolean z) {
        if (Build.VERSION.SDK_INT >= 26) {
            int iD = yx2Var.d();
            return new wo2(yx2Var.a(), iD, new Pools.SynchronizedPool(iD));
        }
        int iD2 = yx2Var.d();
        return new kf(yx2Var.a(), iD2, new Pools.SynchronizedPool(iD2));
    }

    @Nullable
    private q8 d() {
        if (this.r == null) {
            this.r = r8.a(o(), this.f27437b.h(), e());
        }
        return this.r;
    }

    private ni1 i() {
        ni1 ni1VarB;
        ni1 ni1VarC;
        if (this.i == null) {
            if (this.f27437b.l() != null) {
                this.i = this.f27437b.l();
            } else {
                q8 q8VarD = d();
                if (q8VarD != null) {
                    ni1VarB = q8VarD.b(this.f27437b.a());
                    ni1VarC = q8VarD.c(this.f27437b.a());
                } else {
                    ni1VarB = null;
                    ni1VarC = null;
                }
                this.f27437b.m();
                this.i = new hf0(ni1VarB, ni1VarC, p());
            }
        }
        return this.i;
    }

    private fk1 k() {
        if (this.k == null) {
            if (this.f27437b.n() == null && this.f27437b.p() == null && this.f27437b.i().l()) {
                this.k = new vl3(this.f27437b.i().d());
            } else {
                this.k = new uc2(this.f27437b.i().d(), this.f27437b.i().g(), this.f27437b.n(), this.f27437b.p());
            }
        }
        return this.k;
    }

    public static wj1 l() {
        return (wj1) kz2.h(t, "ImagePipelineFactory was not initialized!");
    }

    private e13 q() {
        if (this.l == null) {
            this.l = this.f27437b.i().e().a(this.f27437b.getContext(), this.f27437b.w().j(), i(), this.f27437b.x(), this.f27437b.B(), this.f27437b.C(), this.f27437b.i().j(), this.f27437b.h(), this.f27437b.w().h(this.f27437b.s()), f(), h(), m(), s(), this.f27437b.d(), o(), this.f27437b.i().c(), this.f27437b.i().b(), this.f27437b.i().a(), this.f27437b.i().d());
        }
        return this.l;
    }

    private h13 r() {
        boolean z = Build.VERSION.SDK_INT >= 24 && this.f27437b.i().f();
        if (this.m == null) {
            this.m = new h13(this.f27437b.getContext().getApplicationContext().getContentResolver(), q(), this.f27437b.v(), this.f27437b.C(), this.f27437b.i().n(), this.f27436a, this.f27437b.B(), z, this.f27437b.i().m(), this.f27437b.A(), k());
        }
        return this.m;
    }

    private eq s() {
        if (this.n == null) {
            this.n = new eq(t(), this.f27437b.w().h(this.f27437b.s()), this.f27437b.w().i(), this.f27437b.h().e(), this.f27437b.h().b(), this.f27437b.k());
        }
        return this.n;
    }

    public static synchronized void u(uj1 uj1Var) {
        if (t != null) {
            su0.s(s, "ImagePipelineFactory has already been initialized! `ImagePipelineFactory.initialize(...)` should only be called once to avoid unexpected behavior.");
        }
        t = new wj1(uj1Var);
    }

    public static synchronized void v(Context context) {
        if (z21.d()) {
            z21.a("ImagePipelineFactory#initialize");
        }
        u(uj1.D(context).C());
        if (z21.d()) {
            z21.b();
        }
    }

    @Nullable
    public hl0 c(Context context) {
        q8 q8VarD = d();
        if (q8VarD == null) {
            return null;
        }
        return q8VarD.a(context);
    }

    public j50<xr, vx> e() {
        if (this.f27438c == null) {
            this.f27438c = in.a(this.f27437b.b(), this.f27437b.u(), this.f27437b.c());
        }
        return this.f27438c;
    }

    public yl1<xr, vx> f() {
        if (this.d == null) {
            this.d = sn.a(e(), this.f27437b.k());
        }
        return this.d;
    }

    public j50<xr, PooledByteBuffer> g() {
        if (this.e == null) {
            this.e = go0.a(this.f27437b.g(), this.f27437b.u());
        }
        return this.e;
    }

    public yl1<xr, PooledByteBuffer> h() {
        if (this.f == null) {
            this.f = jo0.a(g(), this.f27437b.k());
        }
        return this.f;
    }

    public tj1 j() {
        if (this.j == null) {
            this.j = new tj1(r(), this.f27437b.y(), this.f27437b.q(), f(), h(), m(), s(), this.f27437b.d(), this.f27436a, fr3.a(Boolean.FALSE), this.f27437b.i().k());
        }
        return this.j;
    }

    public eq m() {
        if (this.g == null) {
            this.g = new eq(n(), this.f27437b.w().h(this.f27437b.s()), this.f27437b.w().i(), this.f27437b.h().e(), this.f27437b.h().b(), this.f27437b.k());
        }
        return this.g;
    }

    public iv0 n() {
        if (this.h == null) {
            this.h = this.f27437b.j().a(this.f27437b.r());
        }
        return this.h;
    }

    public rw2 o() {
        if (this.p == null) {
            this.p = a(this.f27437b.w(), p());
        }
        return this.p;
    }

    public sw2 p() {
        if (this.q == null) {
            this.q = b(this.f27437b.w(), this.f27437b.i().n());
        }
        return this.q;
    }

    public iv0 t() {
        if (this.o == null) {
            this.o = this.f27437b.j().a(this.f27437b.z());
        }
        return this.o;
    }
}
