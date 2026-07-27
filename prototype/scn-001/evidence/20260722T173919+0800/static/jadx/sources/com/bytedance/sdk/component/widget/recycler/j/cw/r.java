package com.bytedance.sdk.component.widget.recycler.j.cw;

import android.view.View;
import android.view.ViewParent;

/* JADX INFO: loaded from: classes2.dex */
public class r {
    private final View cw;
    private ViewParent j;
    private boolean r;
    private int[] up;
    private ViewParent xt;

    public r(View view) {
        this.cw = view;
    }

    private ViewParent r(int i) {
        if (i == 0) {
            return this.j;
        }
        if (i != 1) {
            return null;
        }
        return this.xt;
    }

    public void cw() {
        cw(0);
    }

    public void j(boolean z) {
        if (this.r) {
            ae.oq(this.cw);
        }
        this.r = z;
    }

    public boolean xt() {
        return j(0);
    }

    public void cw(int i) {
        ViewParent viewParentR = r(i);
        if (viewParentR != null) {
            tl.j(viewParentR, this.cw, i);
            j(i, (ViewParent) null);
        }
    }

    public boolean xt(int i) {
        return j(i, 0);
    }

    public boolean j() {
        return this.r;
    }

    public boolean j(int i) {
        return r(i) != null;
    }

    public boolean j(int i, int i2) {
        if (j(i2)) {
            return true;
        }
        if (!j()) {
            return false;
        }
        View view = this.cw;
        for (ViewParent parent = this.cw.getParent(); parent != null; parent = parent.getParent()) {
            if (tl.j(parent, view, this.cw, i, i2)) {
                j(i2, parent);
                tl.xt(parent, view, this.cw, i, i2);
                return true;
            }
            if (parent instanceof View) {
                view = (View) parent;
            }
        }
        return false;
    }

    public boolean j(int i, int i2, int i3, int i4, int[] iArr) {
        return j(i, i2, i3, i4, iArr, 0);
    }

    public boolean j(int i, int i2, int i3, int i4, int[] iArr, int i5) {
        ViewParent viewParentR;
        int i6;
        int i7;
        if (!j() || (viewParentR = r(i5)) == null) {
            return false;
        }
        if (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            if (iArr != null) {
                iArr[0] = 0;
                iArr[1] = 0;
            }
            return false;
        }
        if (iArr != null) {
            this.cw.getLocationInWindow(iArr);
            i6 = iArr[0];
            i7 = iArr[1];
        } else {
            i6 = 0;
            i7 = 0;
        }
        tl.j(viewParentR, this.cw, i, i2, i3, i4, i5);
        if (iArr != null) {
            this.cw.getLocationInWindow(iArr);
            iArr[0] = iArr[0] - i6;
            iArr[1] = iArr[1] - i7;
        }
        return true;
    }

    public boolean j(int i, int i2, int[] iArr, int[] iArr2) {
        return j(i, i2, iArr, iArr2, 0);
    }

    public boolean j(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        ViewParent viewParentR;
        int i4;
        int i5;
        if (!j() || (viewParentR = r(i3)) == null) {
            return false;
        }
        if (i == 0 && i2 == 0) {
            if (iArr2 != null) {
                iArr2[0] = 0;
                iArr2[1] = 0;
            }
            return false;
        }
        if (iArr2 != null) {
            this.cw.getLocationInWindow(iArr2);
            i4 = iArr2[0];
            i5 = iArr2[1];
        } else {
            i4 = 0;
            i5 = 0;
        }
        if (iArr == null) {
            if (this.up == null) {
                this.up = new int[2];
            }
            iArr = this.up;
        }
        iArr[0] = 0;
        iArr[1] = 0;
        tl.j(viewParentR, this.cw, i, i2, iArr, i3);
        if (iArr2 != null) {
            this.cw.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i4;
            iArr2[1] = iArr2[1] - i5;
        }
        return (iArr[0] == 0 && iArr[1] == 0) ? false : true;
    }

    public boolean j(float f, float f2, boolean z) {
        ViewParent viewParentR;
        if (!j() || (viewParentR = r(0)) == null) {
            return false;
        }
        return tl.j(viewParentR, this.cw, f, f2, z);
    }

    public boolean j(float f, float f2) {
        ViewParent viewParentR;
        if (!j() || (viewParentR = r(0)) == null) {
            return false;
        }
        return tl.j(viewParentR, this.cw, f, f2);
    }

    private void j(int i, ViewParent viewParent) {
        if (i == 0) {
            this.j = viewParent;
        } else {
            if (i != 1) {
                return;
            }
            this.xt = viewParent;
        }
    }
}
