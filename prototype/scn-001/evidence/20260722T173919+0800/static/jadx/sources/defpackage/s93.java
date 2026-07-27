package defpackage;

import android.graphics.Canvas;
import android.graphics.drawable.NinePatchDrawable;

/* JADX INFO: loaded from: classes3.dex */
public class s93 extends r93 {
    public s93(NinePatchDrawable ninePatchDrawable) {
        super(ninePatchDrawable);
    }

    @Override // defpackage.r93, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (z21.d()) {
            z21.a("RoundedNinePatchDrawable#draw");
        }
        if (!c()) {
            super.draw(canvas);
            if (z21.d()) {
                z21.b();
                return;
            }
            return;
        }
        i();
        d();
        canvas.clipPath(this.e);
        super.draw(canvas);
        if (z21.d()) {
            z21.b();
        }
    }
}
