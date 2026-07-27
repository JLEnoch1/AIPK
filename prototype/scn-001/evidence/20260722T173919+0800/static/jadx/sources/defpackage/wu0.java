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
        To view partially-correct add '--show-bad-code' argument
    */
    public void draw(android.graphics.Canvas r9) {
        /*
            r8 = this;
            int r0 = r8.j
            r1 = 2
            r2 = 0
            r3 = 1
            if (r0 == 0) goto L2b
            if (r0 == r3) goto La
            goto L4e
        La:
            int r0 = r8.k
            if (r0 <= 0) goto L10
            r0 = 1
            goto L11
        L10:
            r0 = 0
        L11:
            defpackage.kz2.i(r0)
            long r4 = r8.p()
            long r6 = r8.l
            long r4 = r4 - r6
            float r0 = (float) r4
            int r4 = r8.k
            float r4 = (float) r4
            float r0 = r0 / r4
            boolean r0 = r8.s(r0)
            if (r0 == 0) goto L27
            goto L28
        L27:
            r1 = 1
        L28:
            r8.j = r1
            goto L4d
        L2b:
            int[] r0 = r8.n
            int[] r4 = r8.m
            android.graphics.drawable.Drawable[] r5 = r8.i
            int r5 = r5.length
            java.lang.System.arraycopy(r0, r2, r4, r2, r5)
            long r4 = r8.p()
            r8.l = r4
            int r0 = r8.k
            if (r0 != 0) goto L42
            r0 = 1065353216(0x3f800000, float:1.0)
            goto L43
        L42:
            r0 = 0
        L43:
            boolean r0 = r8.s(r0)
            if (r0 == 0) goto L4a
            goto L4b
        L4a:
            r1 = 1
        L4b:
            r8.j = r1
        L4d:
            r3 = r0
        L4e:
            android.graphics.drawable.Drawable[] r0 = r8.i
            int r1 = r0.length
            if (r2 >= r1) goto L65
            r0 = r0[r2]
            int[] r1 = r8.n
            r1 = r1[r2]
            int r4 = r8.o
            int r1 = r1 * r4
            int r1 = r1 / 255
            r8.j(r9, r0, r1)
            int r2 = r2 + 1
            goto L4e
        L65:
            if (r3 != 0) goto L6a
            r8.invalidateSelf()
        L6a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wu0.draw(android.graphics.Canvas):void");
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
