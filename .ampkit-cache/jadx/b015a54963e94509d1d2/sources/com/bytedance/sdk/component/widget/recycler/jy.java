package com.bytedance.sdk.component.widget.recycler;

import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
class jy {
    final xt j;
    j xt = new j();

    interface xt {
        int j();

        int j(View view);

        View j(int i);

        int xt();

        int xt(View view);
    }

    jy(xt xtVar) {
        this.j = xtVar;
    }

    View j(int i, int i2, int i3, int i4) {
        int iJ = this.j.j();
        int iXt = this.j.xt();
        int i5 = i2 > i ? 1 : -1;
        View view = null;
        while (i != i2) {
            View viewJ = this.j.j(i);
            this.xt.j(iJ, iXt, this.j.j(viewJ), this.j.xt(viewJ));
            if (i3 != 0) {
                this.xt.j();
                this.xt.j(i3);
                if (this.xt.xt()) {
                    return viewJ;
                }
            }
            if (i4 != 0) {
                this.xt.j();
                this.xt.j(i4);
                if (this.xt.xt()) {
                    view = viewJ;
                }
            }
            i += i5;
        }
        return view;
    }

    static class j {
        int cw;
        int j = 0;
        int r;
        int up;
        int xt;

        j() {
        }

        int j(int i, int i2) {
            if (i > i2) {
                return 1;
            }
            return i == i2 ? 2 : 4;
        }

        void j(int i, int i2, int i3, int i4) {
            this.xt = i;
            this.cw = i2;
            this.r = i3;
            this.up = i4;
        }

        boolean xt() {
            int i = this.j;
            if ((i & 7) != 0 && (i & (j(this.r, this.xt) << 0)) == 0) {
                return false;
            }
            int i2 = this.j;
            if ((i2 & 112) != 0 && (i2 & (j(this.r, this.cw) << 4)) == 0) {
                return false;
            }
            int i3 = this.j;
            if ((i3 & 1792) != 0 && (i3 & (j(this.up, this.xt) << 8)) == 0) {
                return false;
            }
            int i4 = this.j;
            return (i4 & 28672) == 0 || (i4 & (j(this.up, this.cw) << 12)) != 0;
        }

        void j(int i) {
            this.j = i | this.j;
        }

        void j() {
            this.j = 0;
        }
    }
}
