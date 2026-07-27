package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class le0 implements hl0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Resources f23899a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final hl0 f23900b;

    public le0(Resources resources, @Nullable hl0 hl0Var) {
        this.f23899a = resources;
        this.f23900b = hl0Var;
    }

    private static boolean c(zx zxVar) {
        return (zxVar.F() == 1 || zxVar.F() == 0) ? false : true;
    }

    private static boolean d(zx zxVar) {
        return (zxVar.H() == 0 || zxVar.H() == -1) ? false : true;
    }

    @Override // defpackage.hl0
    @Nullable
    public Drawable a(vx vxVar) {
        try {
            if (z21.d()) {
                z21.a("DefaultDrawableFactory#createDrawable");
            }
            if (vxVar instanceof zx) {
                zx zxVar = (zx) vxVar;
                BitmapDrawable bitmapDrawable = new BitmapDrawable(this.f23899a, zxVar.I());
                if (!d(zxVar) && !c(zxVar)) {
                    return bitmapDrawable;
                }
                xo2 xo2Var = new xo2(bitmapDrawable, zxVar.H(), zxVar.F());
                if (z21.d()) {
                    z21.b();
                }
                return xo2Var;
            }
            hl0 hl0Var = this.f23900b;
            if (hl0Var == null || !hl0Var.b(vxVar)) {
                if (!z21.d()) {
                    return null;
                }
                z21.b();
                return null;
            }
            Drawable drawableA = this.f23900b.a(vxVar);
            if (z21.d()) {
                z21.b();
            }
            return drawableA;
        } finally {
            if (z21.d()) {
                z21.b();
            }
        }
    }

    @Override // defpackage.hl0
    public boolean b(vx vxVar) {
        return true;
    }
}
