package defpackage;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.f04;

/* JADX INFO: loaded from: classes2.dex */
public abstract class hk1<Z> extends ha4<ImageView, Z> implements f04.a {

    @Nullable
    private Animatable h;

    public hk1(ImageView imageView) {
        super(imageView);
    }

    private void e(@Nullable Z z) {
        if (!(z instanceof Animatable)) {
            this.h = null;
            return;
        }
        Animatable animatable = (Animatable) z;
        this.h = animatable;
        animatable.start();
    }

    private void p(@Nullable Z z) {
        o(z);
        e(z);
    }

    public void f(Drawable drawable) {
        ((ImageView) this.f21800a).setImageDrawable(drawable);
    }

    @Override // defpackage.is3
    public void i(@NonNull Z z, @Nullable f04<? super Z> f04Var) {
        if (f04Var == null || !f04Var.a(z, this)) {
            p(z);
        } else {
            e(z);
        }
    }

    @Override // defpackage.ha4, defpackage.hl, defpackage.is3
    public void j(@Nullable Drawable drawable) {
        super.j(drawable);
        p(null);
        f(drawable);
    }

    @Override // defpackage.ha4, defpackage.hl, defpackage.is3
    public void k(@Nullable Drawable drawable) {
        super.k(drawable);
        Animatable animatable = this.h;
        if (animatable != null) {
            animatable.stop();
        }
        p(null);
        f(drawable);
    }

    @Override // defpackage.hl, defpackage.is3
    public void n(@Nullable Drawable drawable) {
        super.n(drawable);
        p(null);
        f(drawable);
    }

    protected abstract void o(@Nullable Z z);

    @Override // defpackage.hl, defpackage.mu1
    public void onStart() {
        Animatable animatable = this.h;
        if (animatable != null) {
            animatable.start();
        }
    }

    @Override // defpackage.hl, defpackage.mu1
    public void onStop() {
        Animatable animatable = this.h;
        if (animatable != null) {
            animatable.stop();
        }
    }
}
