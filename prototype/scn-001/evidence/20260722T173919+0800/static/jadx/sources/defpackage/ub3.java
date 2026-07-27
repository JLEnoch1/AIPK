package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import defpackage.vb3;

/* JADX INFO: loaded from: classes3.dex */
public class ub3 extends z11 {
    vb3.b e;
    Object f;
    PointF g;
    int h;
    int i;
    Matrix j;
    private Matrix k;

    public ub3(Drawable drawable, vb3.b bVar) {
        super((Drawable) kz2.g(drawable));
        this.g = null;
        this.h = 0;
        this.i = 0;
        this.k = new Matrix();
        this.e = bVar;
    }

    private void r() {
        boolean z;
        vb3.b bVar = this.e;
        boolean z2 = true;
        if (bVar instanceof vb3.l) {
            Object state = ((vb3.l) bVar).getState();
            z = state == null || !state.equals(this.f);
            this.f = state;
        } else {
            z = false;
        }
        if (this.h == getCurrent().getIntrinsicWidth() && this.i == getCurrent().getIntrinsicHeight()) {
            z2 = false;
        }
        if (z2 || z) {
            q();
        }
    }

    @Override // defpackage.z11, defpackage.zz3
    public void c(Matrix matrix) {
        m(matrix);
        r();
        Matrix matrix2 = this.j;
        if (matrix2 != null) {
            matrix.preConcat(matrix2);
        }
    }

    @Override // defpackage.z11, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        r();
        if (this.j == null) {
            super.draw(canvas);
            return;
        }
        int iSave = canvas.save();
        canvas.clipRect(getBounds());
        canvas.concat(this.j);
        super.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // defpackage.z11
    public Drawable o(Drawable drawable) {
        Drawable drawableO = super.o(drawable);
        q();
        return drawableO;
    }

    @Override // defpackage.z11, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        q();
    }

    void q() {
        Drawable current = getCurrent();
        Rect bounds = getBounds();
        int iWidth = bounds.width();
        int iHeight = bounds.height();
        int intrinsicWidth = current.getIntrinsicWidth();
        this.h = intrinsicWidth;
        int intrinsicHeight = current.getIntrinsicHeight();
        this.i = intrinsicHeight;
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            current.setBounds(bounds);
            this.j = null;
            return;
        }
        if (intrinsicWidth == iWidth && intrinsicHeight == iHeight) {
            current.setBounds(bounds);
            this.j = null;
        } else {
            if (this.e == vb3.b.f27043a) {
                current.setBounds(bounds);
                this.j = null;
                return;
            }
            current.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
            vb3.b bVar = this.e;
            Matrix matrix = this.k;
            PointF pointF = this.g;
            bVar.a(matrix, bounds, intrinsicWidth, intrinsicHeight, pointF != null ? pointF.x : 0.5f, pointF != null ? pointF.y : 0.5f);
            this.j = this.k;
        }
    }

    public vb3.b s() {
        return this.e;
    }

    public void t(PointF pointF) {
        if (ql2.a(this.g, pointF)) {
            return;
        }
        if (this.g == null) {
            this.g = new PointF();
        }
        this.g.set(pointF);
        q();
        invalidateSelf();
    }

    public void u(vb3.b bVar) {
        if (ql2.a(this.e, bVar)) {
            return;
        }
        this.e = bVar;
        this.f = null;
        q();
        invalidateSelf();
    }
}
