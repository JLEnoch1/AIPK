package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Rect;

/* JADX INFO: loaded from: classes3.dex */
public abstract class xn3 extends vn3 {
    private vn3[] E = O();
    private int F;

    public xn3() {
        M();
        N(this.E);
    }

    private void M() {
        vn3[] vn3VarArr = this.E;
        if (vn3VarArr != null) {
            for (vn3 vn3Var : vn3VarArr) {
                vn3Var.setCallback(this);
            }
        }
    }

    public void J(Canvas canvas) {
        vn3[] vn3VarArr = this.E;
        if (vn3VarArr != null) {
            for (vn3 vn3Var : vn3VarArr) {
                int iSave = canvas.save();
                vn3Var.draw(canvas);
                canvas.restoreToCount(iSave);
            }
        }
    }

    public vn3 K(int i) {
        vn3[] vn3VarArr = this.E;
        if (vn3VarArr == null) {
            return null;
        }
        return vn3VarArr[i];
    }

    public int L() {
        vn3[] vn3VarArr = this.E;
        if (vn3VarArr == null) {
            return 0;
        }
        return vn3VarArr.length;
    }

    public void N(vn3... vn3VarArr) {
    }

    public abstract vn3[] O();

    @Override // defpackage.vn3
    protected void b(Canvas canvas) {
    }

    @Override // defpackage.vn3
    public int c() {
        return this.F;
    }

    @Override // defpackage.vn3, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        super.draw(canvas);
        J(canvas);
    }

    @Override // defpackage.vn3, android.graphics.drawable.Animatable
    public boolean isRunning() {
        return a9.b(this.E) || super.isRunning();
    }

    @Override // defpackage.vn3, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        for (vn3 vn3Var : this.E) {
            vn3Var.setBounds(rect);
        }
    }

    @Override // defpackage.vn3
    public ValueAnimator r() {
        return null;
    }

    @Override // defpackage.vn3, android.graphics.drawable.Animatable
    public void start() {
        super.start();
        a9.e(this.E);
    }

    @Override // defpackage.vn3, android.graphics.drawable.Animatable
    public void stop() {
        super.stop();
        a9.f(this.E);
    }

    @Override // defpackage.vn3
    public void u(int i) {
        this.F = i;
        for (int i2 = 0; i2 < L(); i2++) {
            K(i2).u(i);
        }
    }
}
