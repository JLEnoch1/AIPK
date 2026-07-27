package defpackage;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class g93 extends z11 implements sa4 {

    @Nullable
    Drawable e;

    @Nullable
    private ta4 f;

    public g93(Drawable drawable) {
        super(drawable);
        this.e = null;
    }

    @Override // defpackage.z11, android.graphics.drawable.Drawable
    @SuppressLint({"WrongCall"})
    public void draw(Canvas canvas) {
        if (isVisible()) {
            ta4 ta4Var = this.f;
            if (ta4Var != null) {
                ta4Var.onDraw();
            }
            super.draw(canvas);
            Drawable drawable = this.e;
            if (drawable != null) {
                drawable.setBounds(getBounds());
                this.e.draw(canvas);
            }
        }
    }

    @Override // defpackage.z11, android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return -1;
    }

    @Override // defpackage.z11, android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return -1;
    }

    @Override // defpackage.sa4
    public void k(@Nullable ta4 ta4Var) {
        this.f = ta4Var;
    }

    public void q(@Nullable Drawable drawable) {
        this.e = drawable;
        invalidateSelf();
    }

    @Override // defpackage.z11, android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        ta4 ta4Var = this.f;
        if (ta4Var != null) {
            ta4Var.a(z);
        }
        return super.setVisible(z, z2);
    }
}
