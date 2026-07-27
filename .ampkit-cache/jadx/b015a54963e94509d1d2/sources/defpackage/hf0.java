package defpackage;

import android.graphics.Bitmap;
import com.facebook.imagepipeline.decoder.DecodeException;
import java.util.Map;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class hf0 implements ni1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ni1 f21851a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ni1 f21852b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final sw2 f21853c;
    private final ni1 d;

    @Nullable
    private final Map<si1, ni1> e;

    class a implements ni1 {
        a() {
        }

        @Override // defpackage.ni1
        public vx a(io0 io0Var, int i, b33 b33Var, ki1 ki1Var) {
            si1 si1VarH = io0Var.H();
            if (si1VarH == jf0.f23052a) {
                return hf0.this.d(io0Var, i, b33Var, ki1Var);
            }
            if (si1VarH == jf0.f23054c) {
                return hf0.this.c(io0Var, i, b33Var, ki1Var);
            }
            if (si1VarH == jf0.j) {
                return hf0.this.b(io0Var, i, b33Var, ki1Var);
            }
            if (si1VarH != si1.f26209c) {
                return hf0.this.e(io0Var, ki1Var);
            }
            throw new DecodeException("unknown image format", io0Var);
        }
    }

    public hf0(ni1 ni1Var, ni1 ni1Var2, sw2 sw2Var) {
        this(ni1Var, ni1Var2, sw2Var, null);
    }

    private void f(@Nullable eo eoVar, yx<Bitmap> yxVar) {
        if (eoVar == null) {
            return;
        }
        Bitmap bitmapA = yxVar.A();
        if (eoVar.a()) {
            bitmapA.setHasAlpha(true);
        }
        eoVar.b(bitmapA);
    }

    @Override // defpackage.ni1
    public vx a(io0 io0Var, int i, b33 b33Var, ki1 ki1Var) {
        ni1 ni1Var;
        ni1 ni1Var2 = ki1Var.h;
        if (ni1Var2 != null) {
            return ni1Var2.a(io0Var, i, b33Var, ki1Var);
        }
        si1 si1VarH = io0Var.H();
        if (si1VarH == null || si1VarH == si1.f26209c) {
            si1VarH = ti1.c(io0Var.getInputStream());
            io0Var.v0(si1VarH);
        }
        Map<si1, ni1> map = this.e;
        return (map == null || (ni1Var = map.get(si1VarH)) == null) ? this.d.a(io0Var, i, b33Var, ki1Var) : ni1Var.a(io0Var, i, b33Var, ki1Var);
    }

    public vx b(io0 io0Var, int i, b33 b33Var, ki1 ki1Var) {
        return this.f21852b.a(io0Var, i, b33Var, ki1Var);
    }

    public vx c(io0 io0Var, int i, b33 b33Var, ki1 ki1Var) {
        ni1 ni1Var;
        return (ki1Var.e || (ni1Var = this.f21851a) == null) ? e(io0Var, ki1Var) : ni1Var.a(io0Var, i, b33Var, ki1Var);
    }

    public zx d(io0 io0Var, int i, b33 b33Var, ki1 ki1Var) {
        yx<Bitmap> yxVarA = this.f21853c.a(io0Var, ki1Var.g, null, i, ki1Var.f);
        try {
            f(null, yxVarA);
            return new zx(yxVarA, b33Var, io0Var.I(), io0Var.E());
        } finally {
            yxVarA.close();
        }
    }

    public zx e(io0 io0Var, ki1 ki1Var) {
        yx<Bitmap> yxVarB = this.f21853c.b(io0Var, ki1Var.g, null, ki1Var.f);
        try {
            f(null, yxVarB);
            return new zx(yxVarB, mk1.d, io0Var.I(), io0Var.E());
        } finally {
            yxVarB.close();
        }
    }

    public hf0(ni1 ni1Var, ni1 ni1Var2, sw2 sw2Var, @Nullable Map<si1, ni1> map) {
        this.d = new a();
        this.f21851a = ni1Var;
        this.f21852b = ni1Var2;
        this.f21853c = sw2Var;
        this.e = map;
    }
}
