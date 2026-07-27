package com.facebook.drawee.generic;

import android.content.res.Resources;
import android.graphics.PointF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import com.facebook.drawee.drawable.RoundedCornersDrawable;
import com.facebook.drawee.generic.RoundingParams;
import defpackage.jl0;
import defpackage.kz2;
import defpackage.o93;
import defpackage.p93;
import defpackage.q93;
import defpackage.s93;
import defpackage.su0;
import defpackage.ub3;
import defpackage.vb3;
import defpackage.z11;
import defpackage.z21;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Drawable f9065a = new ColorDrawable(0);

    private static Drawable a(Drawable drawable, RoundingParams roundingParams, Resources resources) {
        if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            p93 p93Var = new p93(resources, bitmapDrawable.getBitmap(), bitmapDrawable.getPaint());
            b(p93Var, roundingParams);
            return p93Var;
        }
        if (drawable instanceof NinePatchDrawable) {
            s93 s93Var = new s93((NinePatchDrawable) drawable);
            b(s93Var, roundingParams);
            return s93Var;
        }
        if (!(drawable instanceof ColorDrawable)) {
            su0.w("WrappingUtils", "Don't know how to round that drawable: %s", drawable);
            return drawable;
        }
        q93 q93VarC = q93.c((ColorDrawable) drawable);
        b(q93VarC, roundingParams);
        return q93VarC;
    }

    static void b(o93 o93Var, RoundingParams roundingParams) {
        o93Var.b(roundingParams.g());
        o93Var.l(roundingParams.c());
        o93Var.a(roundingParams.a(), roundingParams.b());
        o93Var.e(roundingParams.f());
        o93Var.h(roundingParams.i());
    }

    static jl0 c(jl0 jl0Var) {
        while (true) {
            Object objJ = jl0Var.j();
            if (objJ == jl0Var || !(objJ instanceof jl0)) {
                break;
            }
            jl0Var = (jl0) objJ;
        }
        return jl0Var;
    }

    static Drawable d(@Nullable Drawable drawable, @Nullable RoundingParams roundingParams, Resources resources) {
        try {
            if (z21.d()) {
                z21.a("WrappingUtils#maybeApplyLeafRounding");
            }
            if (drawable != null && roundingParams != null && roundingParams.h() == RoundingParams.RoundingMethod.BITMAP_ONLY) {
                if (drawable instanceof z11) {
                    jl0 jl0VarC = c((z11) drawable);
                    jl0VarC.d(a(jl0VarC.d(f9065a), roundingParams, resources));
                    return drawable;
                }
                Drawable drawableA = a(drawable, roundingParams, resources);
                if (z21.d()) {
                    z21.b();
                }
                return drawableA;
            }
            if (z21.d()) {
                z21.b();
            }
            return drawable;
        } finally {
            if (z21.d()) {
                z21.b();
            }
        }
    }

    static Drawable e(@Nullable Drawable drawable, @Nullable RoundingParams roundingParams) {
        try {
            if (z21.d()) {
                z21.a("WrappingUtils#maybeWrapWithRoundedOverlayColor");
            }
            if (drawable != null && roundingParams != null && roundingParams.h() == RoundingParams.RoundingMethod.OVERLAY_COLOR) {
                RoundedCornersDrawable roundedCornersDrawable = new RoundedCornersDrawable(drawable);
                b(roundedCornersDrawable, roundingParams);
                roundedCornersDrawable.q(roundingParams.e());
                return roundedCornersDrawable;
            }
            if (z21.d()) {
                z21.b();
            }
            return drawable;
        } finally {
            if (z21.d()) {
                z21.b();
            }
        }
    }

    @Nullable
    static Drawable f(@Nullable Drawable drawable, @Nullable vb3.b bVar) {
        return g(drawable, bVar, null);
    }

    @Nullable
    static Drawable g(@Nullable Drawable drawable, @Nullable vb3.b bVar, @Nullable PointF pointF) {
        if (z21.d()) {
            z21.a("WrappingUtils#maybeWrapWithScaleType");
        }
        if (drawable == null || bVar == null) {
            if (z21.d()) {
                z21.b();
            }
            return drawable;
        }
        ub3 ub3Var = new ub3(drawable, bVar);
        if (pointF != null) {
            ub3Var.t(pointF);
        }
        if (z21.d()) {
            z21.b();
        }
        return ub3Var;
    }

    static void h(o93 o93Var) {
        o93Var.b(false);
        o93Var.f(0.0f);
        o93Var.a(0, 0.0f);
        o93Var.e(0.0f);
        o93Var.h(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static void i(jl0 jl0Var, @Nullable RoundingParams roundingParams, Resources resources) {
        jl0 jl0VarC = c(jl0Var);
        Drawable drawableJ = jl0VarC.j();
        if (roundingParams == null || roundingParams.h() != RoundingParams.RoundingMethod.BITMAP_ONLY) {
            if (drawableJ instanceof o93) {
                h((o93) drawableJ);
            }
        } else if (drawableJ instanceof o93) {
            b((o93) drawableJ, roundingParams);
        } else if (drawableJ != 0) {
            jl0VarC.d(f9065a);
            jl0VarC.d(a(drawableJ, roundingParams, resources));
        }
    }

    static void j(jl0 jl0Var, @Nullable RoundingParams roundingParams) {
        Drawable drawableJ = jl0Var.j();
        if (roundingParams == null || roundingParams.h() != RoundingParams.RoundingMethod.OVERLAY_COLOR) {
            if (drawableJ instanceof RoundedCornersDrawable) {
                Drawable drawable = f9065a;
                jl0Var.d(((RoundedCornersDrawable) drawableJ).o(drawable));
                drawable.setCallback(null);
                return;
            }
            return;
        }
        if (!(drawableJ instanceof RoundedCornersDrawable)) {
            jl0Var.d(e(jl0Var.d(f9065a), roundingParams));
            return;
        }
        RoundedCornersDrawable roundedCornersDrawable = (RoundedCornersDrawable) drawableJ;
        b(roundedCornersDrawable, roundingParams);
        roundedCornersDrawable.q(roundingParams.e());
    }

    static ub3 k(jl0 jl0Var, vb3.b bVar) {
        Drawable drawableF = f(jl0Var.d(f9065a), bVar);
        jl0Var.d(drawableF);
        kz2.h(drawableF, "Parent has no child drawable!");
        return (ub3) drawableF;
    }
}
