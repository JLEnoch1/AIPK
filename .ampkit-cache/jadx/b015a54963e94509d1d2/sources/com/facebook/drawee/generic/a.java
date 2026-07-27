package com.facebook.drawee.generic;

import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import defpackage.g93;
import defpackage.gi3;
import defpackage.jl0;
import defpackage.kz2;
import defpackage.s12;
import defpackage.ub3;
import defpackage.vb3;
import defpackage.wu0;
import defpackage.z11;
import defpackage.z21;
import java.util.Iterator;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class a implements gi3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Drawable f9059a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Resources f9060b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private RoundingParams f9061c;
    private final g93 d;
    private final wu0 e;
    private final z11 f;

    a(b bVar) {
        int i = 0;
        ColorDrawable colorDrawable = new ColorDrawable(0);
        this.f9059a = colorDrawable;
        if (z21.d()) {
            z21.a("GenericDraweeHierarchy()");
        }
        this.f9060b = bVar.getResources();
        this.f9061c = bVar.r();
        z11 z11Var = new z11(colorDrawable);
        this.f = z11Var;
        int i2 = 1;
        int size = (bVar.j() != null ? bVar.j().size() : 1) + (bVar.m() != null ? 1 : 0);
        Drawable[] drawableArr = new Drawable[size + 6];
        drawableArr[0] = h(bVar.e(), null);
        drawableArr[1] = h(bVar.k(), bVar.l());
        drawableArr[2] = g(z11Var, bVar.d(), bVar.c(), bVar.b());
        drawableArr[3] = h(bVar.n(), bVar.o());
        drawableArr[4] = h(bVar.p(), bVar.q());
        drawableArr[5] = h(bVar.h(), bVar.i());
        if (size > 0) {
            if (bVar.j() != null) {
                Iterator<Drawable> it = bVar.j().iterator();
                while (it.hasNext()) {
                    drawableArr[i + 6] = h(it.next(), null);
                    i++;
                }
                i2 = i;
            }
            if (bVar.m() != null) {
                drawableArr[i2 + 6] = h(bVar.m(), null);
            }
        }
        wu0 wu0Var = new wu0(drawableArr);
        this.e = wu0Var;
        wu0Var.r(bVar.g());
        g93 g93Var = new g93(c.e(wu0Var, this.f9061c));
        this.d = g93Var;
        g93Var.mutate();
        p();
        if (z21.d()) {
            z21.b();
        }
    }

    @Nullable
    private Drawable g(Drawable drawable, @Nullable vb3.b bVar, @Nullable PointF pointF, @Nullable ColorFilter colorFilter) {
        drawable.setColorFilter(colorFilter);
        return c.g(drawable, bVar, pointF);
    }

    @Nullable
    private Drawable h(@Nullable Drawable drawable, @Nullable vb3.b bVar) {
        return c.f(c.d(drawable, this.f9061c, this.f9060b), bVar);
    }

    private void i(int i) {
        if (i >= 0) {
            this.e.m(i);
        }
    }

    private void j() {
        k(1);
        k(2);
        k(3);
        k(4);
        k(5);
    }

    private void k(int i) {
        if (i >= 0) {
            this.e.n(i);
        }
    }

    private jl0 m(int i) {
        jl0 jl0VarD = this.e.d(i);
        if (jl0VarD.j() instanceof s12) {
            jl0VarD = (s12) jl0VarD.j();
        }
        return jl0VarD.j() instanceof ub3 ? (ub3) jl0VarD.j() : jl0VarD;
    }

    private ub3 n(int i) {
        jl0 jl0VarM = m(i);
        return jl0VarM instanceof ub3 ? (ub3) jl0VarM : c.k(jl0VarM, vb3.b.f27043a);
    }

    private void o() {
        this.f.d(this.f9059a);
    }

    private void p() {
        wu0 wu0Var = this.e;
        if (wu0Var != null) {
            wu0Var.h();
            this.e.l();
            j();
            i(1);
            this.e.o();
            this.e.k();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void r(float f) {
        Drawable drawableB = this.e.b(3);
        if (drawableB == 0) {
            return;
        }
        if (f >= 0.999f) {
            if (drawableB instanceof Animatable) {
                ((Animatable) drawableB).stop();
            }
            k(3);
        } else {
            if (drawableB instanceof Animatable) {
                ((Animatable) drawableB).start();
            }
            i(3);
        }
        drawableB.setLevel(Math.round(f * 10000.0f));
    }

    @Override // defpackage.gi3
    public void a(Throwable th) {
        this.e.h();
        j();
        if (this.e.b(4) != null) {
            i(4);
        } else {
            i(1);
        }
        this.e.k();
    }

    @Override // defpackage.gi3
    public void b(Throwable th) {
        this.e.h();
        j();
        if (this.e.b(5) != null) {
            i(5);
        } else {
            i(1);
        }
        this.e.k();
    }

    @Override // defpackage.gi3
    public void c(float f, boolean z) {
        if (this.e.b(3) == null) {
            return;
        }
        this.e.h();
        r(f);
        if (z) {
            this.e.o();
        }
        this.e.k();
    }

    @Override // defpackage.xl0
    public Drawable d() {
        return this.d;
    }

    @Override // defpackage.gi3
    public void e(Drawable drawable, float f, boolean z) {
        Drawable drawableD = c.d(drawable, this.f9061c, this.f9060b);
        drawableD.mutate();
        this.f.d(drawableD);
        this.e.h();
        j();
        i(2);
        r(f);
        if (z) {
            this.e.o();
        }
        this.e.k();
    }

    @Override // defpackage.gi3
    public void f(@Nullable Drawable drawable) {
        this.d.q(drawable);
    }

    public void l(RectF rectF) {
        this.f.n(rectF);
    }

    public void q(vb3.b bVar) {
        kz2.g(bVar);
        n(2).u(bVar);
    }

    @Override // defpackage.gi3
    public void reset() {
        o();
        p();
    }

    public void s(@Nullable RoundingParams roundingParams) {
        this.f9061c = roundingParams;
        c.j(this.d, roundingParams);
        for (int i = 0; i < this.e.e(); i++) {
            c.i(m(i), this.f9061c, this.f9060b);
        }
    }
}
