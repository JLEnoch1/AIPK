package defpackage;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public class wu0 extends xe {
    private final Drawable[] i;
    int j;
    int k;
    long l;
    int[] m;
    int[] n;
    int o;
    boolean[] p;
    int q;

    public wu0(Drawable[] drawableArr) {
        super(drawableArr);
        kz2.j(drawableArr.length >= 1, "At least one layer required!");
        this.i = drawableArr;
        this.m = new int[drawableArr.length];
        this.n = new int[drawableArr.length];
        this.o = 255;
        this.p = new boolean[drawableArr.length];
        this.q = 0;
        q();
    }

    private void j(Canvas canvas, Drawable drawable, int i) {
        if (drawable == null || i <= 0) {
            return;
        }
        this.q++;
        drawable.mutate().setAlpha(i);
        this.q--;
        drawable.draw(canvas);
    }

    private void q() {
        this.j = 2;
        Arrays.fill(this.m, 0);
        this.m[0] = 255;
        Arrays.fill(this.n, 0);
        this.n[0] = 255;
        Arrays.fill(this.p, false);
        this.p[0] = true;
    }

    private boolean s(float f) {
        boolean z = true;
        for (int i = 0; i < this.i.length; i++) {
            boolean z2 = this.p[i];
            int i2 = z2 ? 1 : -1;
            int[] iArr = this.n;
            int i3 = (int) (this.m[i] + (i2 * 255 * f));
            iArr[i] = i3;
            if (i3 < 0) {
                iArr[i] = 0;
            }
            if (iArr[i] > 255) {
                iArr[i] = 255;
            }
            if (z2 && iArr[i] < 255) {
                z = false;
            }
            if (!z2 && iArr[i] > 0) {
                z = false;
            }
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0053 A[LOOP:0: B:25:0x004e->B:27:0x0053, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0065 A[EDGE_INSN: B:31:0x0065->B:28:0x0065 BREAK  A[LOOP:0: B:25:0x004e->B:27:0x0053], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.xe, android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void draw(Canvas canvas) {
        boolean zS;
        Drawable[] drawableArr;
        int i = this.j;
        int i2 = 0;
        boolean z = true;
        if (i != 0) {
            if (i == 1) {
                kz2.i(this.k > 0);
                zS = s((p() - this.l) / this.k);
                this.j = zS ? 2 : 1;
            }
            while (true) {
                drawableArr = this.i;
                if (i2 < drawableArr.length) {
                    break;
                }
                j(canvas, drawableArr[i2], (this.n[i2] * this.o) / 255);
                i2++;
            }
            if (z) {
                invalidateSelf();
                return;
            }
            return;
        }
        System.arraycopy(this.n, 0, this.m, 0, this.i.length);
        this.l = p();
        zS = s(this.k == 0 ? 1.0f : 0.0f);
        this.j = zS ? 2 : 1;
        z = zS;
        while (true) {
            drawableArr = this.i;
            if (i2 < drawableArr.length) {
            }
            j(canvas, drawableArr[i2], (this.n[i2] * this.o) / 255);
            i2++;
        }
        if (z) {
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.o;
    }

    public void h() {
        this.q++;
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        if (this.q == 0) {
            super.invalidateSelf();
        }
    }

    public void k() {
        this.q--;
        invalidateSelf();
    }

    public void l() {
        this.j = 0;
        Arrays.fill(this.p, true);
        invalidateSelf();
    }

    public void m(int i) {
        this.j = 0;
        this.p[i] = true;
        invalidateSelf();
    }

    public void n(int i) {
        this.j = 0;
        this.p[i] = false;
        invalidateSelf();
    }

    public void o() {
        this.j = 2;
        for (int i = 0; i < this.i.length; i++) {
            this.n[i] = this.p[i] ? 255 : 0;
        }
        invalidateSelf();
    }

    protected long p() {
        return SystemClock.uptimeMillis();
    }

    public void r(int i) {
        this.k = i;
        if (this.j == 1) {
            this.j = 0;
        }
    }

    @Override // defpackage.xe, android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (this.o != i) {
            this.o = i;
            invalidateSelf();
        }
    }
}
