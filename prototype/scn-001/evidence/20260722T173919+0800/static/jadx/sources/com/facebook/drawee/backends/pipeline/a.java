package com.facebook.drawee.backends.pipeline;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.facebook.common.internal.ImmutableList;
import com.facebook.common.time.AwakeTimeSinceBootClock;
import defpackage.b21;
import defpackage.cj1;
import defpackage.dj1;
import defpackage.e21;
import defpackage.er3;
import defpackage.g90;
import defpackage.hl0;
import defpackage.ij1;
import defpackage.kh0;
import defpackage.kj1;
import defpackage.kz2;
import defpackage.l90;
import defpackage.le0;
import defpackage.ql2;
import defpackage.s63;
import defpackage.su0;
import defpackage.t62;
import defpackage.ub3;
import defpackage.ul0;
import defpackage.vb3;
import defpackage.vx;
import defpackage.xi1;
import defpackage.xl0;
import defpackage.xr;
import defpackage.y70;
import defpackage.yx;
import defpackage.z21;
import defpackage.zi1;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes3.dex */
public class a extends com.facebook.drawee.controller.a<yx<vx>, xi1> {
    private static final Class<?> H = a.class;
    private er3<y70<yx<vx>>> A;
    private boolean B;

    @Nullable
    private ImmutableList<hl0> C;

    @Nullable
    private kj1 D;

    @GuardedBy
    @Nullable
    private Set<s63> E;

    @GuardedBy
    @Nullable
    private cj1 F;
    private l90 G;
    private final Resources v;
    private final hl0 w;

    @Nullable
    private final ImmutableList<hl0> x;

    @Nullable
    private final t62<xr, vx> y;
    private xr z;

    public a(Resources resources, kh0 kh0Var, hl0 hl0Var, Executor executor, @Nullable t62<xr, vx> t62Var, @Nullable ImmutableList<hl0> immutableList) {
        super(kh0Var, executor, null, null);
        this.v = resources;
        this.w = new le0(resources, hl0Var);
        this.x = immutableList;
        this.y = t62Var;
    }

    private void W(er3<y70<yx<vx>>> er3Var) {
        this.A = er3Var;
        a0(null);
    }

    private Drawable Z(@Nullable ImmutableList<hl0> immutableList, vx vxVar) {
        Drawable drawableA;
        if (immutableList == null) {
            return null;
        }
        for (hl0 hl0Var : immutableList) {
            if (hl0Var.b(vxVar) && (drawableA = hl0Var.a(vxVar)) != null) {
                return drawableA;
            }
        }
        return null;
    }

    private void a0(@Nullable vx vxVar) {
        ub3 ub3VarA;
        if (this.B) {
            if (l() == null) {
                g90 g90Var = new g90();
                zi1 zi1Var = new zi1(g90Var);
                this.G = new l90();
                g(zi1Var);
                H(g90Var);
            }
            if (this.F == null) {
                O(this.G);
            }
            if (l() instanceof g90) {
                g90 g90Var2 = (g90) l();
                g90Var2.f(o());
                xl0 xl0VarC = c();
                vb3.b bVarS = null;
                if (xl0VarC != null && (ub3VarA = vb3.a(xl0VarC.d())) != null) {
                    bVarS = ub3VarA.s();
                }
                g90Var2.j(bVarS);
                g90Var2.i(this.G.b());
                if (vxVar == null) {
                    g90Var2.e();
                } else {
                    g90Var2.g(vxVar.getWidth(), vxVar.getHeight());
                    g90Var2.h(vxVar.q());
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.drawee.controller.a
    protected void C(@Nullable Drawable drawable) {
        if (drawable instanceof ul0) {
            ((ul0) drawable).a();
        }
    }

    public synchronized void O(cj1 cj1Var) {
        cj1 cj1Var2 = this.F;
        if (cj1Var2 instanceof b21) {
            ((b21) cj1Var2).b(cj1Var);
        } else if (cj1Var2 != null) {
            this.F = new b21(cj1Var2, cj1Var);
        } else {
            this.F = cj1Var;
        }
    }

    public synchronized void P(s63 s63Var) {
        if (this.E == null) {
            this.E = new HashSet();
        }
        this.E.add(s63Var);
    }

    protected void Q() {
        synchronized (this) {
            this.F = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.drawee.controller.a
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public Drawable h(yx<vx> yxVar) {
        try {
            if (z21.d()) {
                z21.a("PipelineDraweeController#createDrawable");
            }
            kz2.i(yx.F(yxVar));
            vx vxVarA = yxVar.A();
            a0(vxVarA);
            Drawable drawableZ = Z(this.C, vxVarA);
            if (drawableZ != null) {
                return drawableZ;
            }
            Drawable drawableZ2 = Z(this.x, vxVarA);
            if (drawableZ2 != null) {
                if (z21.d()) {
                    z21.b();
                }
                return drawableZ2;
            }
            Drawable drawableA = this.w.a(vxVarA);
            if (drawableA != null) {
                if (z21.d()) {
                    z21.b();
                }
                return drawableA;
            }
            throw new UnsupportedOperationException("Unrecognized image class: " + vxVarA);
        } finally {
            if (z21.d()) {
                z21.b();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.drawee.controller.a
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public yx<vx> j() {
        xr xrVar;
        if (z21.d()) {
            z21.a("PipelineDraweeController#getCachedImage");
        }
        try {
            t62<xr, vx> t62Var = this.y;
            if (t62Var != null && (xrVar = this.z) != null) {
                yx<vx> yxVar = t62Var.get(xrVar);
                if (yxVar != null && !yxVar.A().h().a()) {
                    yxVar.close();
                    return null;
                }
                if (z21.d()) {
                    z21.b();
                }
                return yxVar;
            }
            if (z21.d()) {
                z21.b();
            }
            return null;
        } finally {
            if (z21.d()) {
                z21.b();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.drawee.controller.a
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public int q(@Nullable yx<vx> yxVar) {
        if (yxVar != null) {
            return yxVar.D();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.drawee.controller.a
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public xi1 r(yx<vx> yxVar) {
        kz2.i(yx.F(yxVar));
        return yxVar.A();
    }

    @Nullable
    public synchronized s63 V() {
        dj1 dj1Var = this.F != null ? new dj1(o(), this.F) : null;
        Set<s63> set = this.E;
        if (set == null) {
            return dj1Var;
        }
        e21 e21Var = new e21(set);
        if (dj1Var != null) {
            e21Var.l(dj1Var);
        }
        return e21Var;
    }

    public void X(er3<y70<yx<vx>>> er3Var, String str, xr xrVar, Object obj, @Nullable ImmutableList<hl0> immutableList, @Nullable cj1 cj1Var) {
        if (z21.d()) {
            z21.a("PipelineDraweeController#initialize");
        }
        super.u(str, obj);
        W(er3Var);
        this.z = xrVar;
        f0(immutableList);
        Q();
        a0(null);
        O(cj1Var);
        if (z21.d()) {
            z21.b();
        }
    }

    protected synchronized void Y(@Nullable ij1 ij1Var) {
        kj1 kj1Var = this.D;
        if (kj1Var != null) {
            kj1Var.q();
        }
        if (ij1Var != null) {
            if (this.D == null) {
                this.D = new kj1(AwakeTimeSinceBootClock.get(), this);
            }
            this.D.l(ij1Var);
            this.D.r(true);
        }
    }

    @Override // com.facebook.drawee.controller.a, defpackage.wl0
    public void a(@Nullable xl0 xl0Var) {
        super.a(xl0Var);
        a0(null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.drawee.controller.a
    /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
    public void z(String str, yx<vx> yxVar) {
        super.z(str, yxVar);
        synchronized (this) {
            cj1 cj1Var = this.F;
            if (cj1Var != null) {
                cj1Var.a(str, 5, true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.drawee.controller.a
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public void E(@Nullable yx<vx> yxVar) {
        yx.w(yxVar);
    }

    public synchronized void d0(cj1 cj1Var) {
        cj1 cj1Var2 = this.F;
        if (cj1Var2 instanceof b21) {
            ((b21) cj1Var2).c(cj1Var);
        } else if (cj1Var2 != null) {
            this.F = new b21(cj1Var2, cj1Var);
        } else {
            this.F = cj1Var;
        }
    }

    public synchronized void e0(s63 s63Var) {
        Set<s63> set = this.E;
        if (set == null) {
            return;
        }
        set.remove(s63Var);
    }

    public void f0(@Nullable ImmutableList<hl0> immutableList) {
        this.C = immutableList;
    }

    public void g0(boolean z) {
        this.B = z;
    }

    protected Resources getResources() {
        return this.v;
    }

    @Override // com.facebook.drawee.controller.a
    protected y70<yx<vx>> m() {
        if (z21.d()) {
            z21.a("PipelineDraweeController#getDataSource");
        }
        if (su0.l(2)) {
            su0.n(H, "controller %x: getDataSource", Integer.valueOf(System.identityHashCode(this)));
        }
        y70<yx<vx>> y70Var = this.A.get();
        if (z21.d()) {
            z21.b();
        }
        return y70Var;
    }

    @Override // com.facebook.drawee.controller.a
    public String toString() {
        return ql2.d(this).b("super", super.toString()).b("dataSourceSupplier", this.A).toString();
    }
}
