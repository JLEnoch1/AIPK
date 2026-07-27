package com.bytedance.pangle.ae.j;

/* JADX INFO: loaded from: classes2.dex */
class cw {
    private int cw;
    private int[] j = new int[32];
    private int xt;

    private void ae() {
        int[] iArr = this.j;
        int length = iArr.length;
        int i = this.xt;
        int i2 = length - i;
        if (i2 <= 2) {
            int[] iArr2 = new int[(iArr.length + i2) * 2];
            System.arraycopy(iArr, 0, iArr2, 0, i);
            this.j = iArr2;
        }
    }

    public final void cw() {
        int i;
        int[] iArr;
        int i2;
        int i3 = this.xt;
        if (i3 == 0 || (i2 = (iArr = this.j)[i3 - 1]) == 0) {
            return;
        }
        int i4 = i2 - 1;
        int i5 = i - 2;
        iArr[i5] = i4;
        iArr[i5 - ((i4 * 2) + 1)] = i4;
        this.xt = i3 - 2;
    }

    public final void j() {
        this.xt = 0;
        this.cw = 0;
    }

    public final void m() {
        int i = this.xt;
        if (i != 0) {
            int i2 = i - 1;
            int i3 = this.j[i2] * 2;
            if ((i2 - 1) - i3 != 0) {
                this.xt = i - (i3 + 2);
                this.cw--;
            }
        }
    }

    public final int r() {
        return this.cw;
    }

    public final void up() {
        ae();
        int i = this.xt;
        int[] iArr = this.j;
        iArr[i] = 0;
        iArr[i + 1] = 0;
        this.xt = i + 2;
        this.cw++;
    }

    public final int xt() {
        int i = this.xt;
        if (i == 0) {
            return 0;
        }
        return this.j[i - 1];
    }

    public final void j(int i, int i2) {
        if (this.cw == 0) {
            up();
        }
        ae();
        int i3 = this.xt;
        int i4 = i3 - 1;
        int[] iArr = this.j;
        int i5 = iArr[i4];
        int i6 = (i4 - 1) - (i5 * 2);
        int i7 = i5 + 1;
        iArr[i6] = i7;
        iArr[i4] = i;
        iArr[i4 + 1] = i2;
        iArr[i4 + 2] = i7;
        this.xt = i3 + 2;
    }
}
