package com.bytedance.sdk.component.widget.recycler;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.component.widget.recycler.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class xt {
    final InterfaceC0299xt j;
    final j xt = new j();
    final List<View> cw = new ArrayList();

    /* JADX INFO: renamed from: com.bytedance.sdk.component.widget.recycler.xt$xt, reason: collision with other inner class name */
    interface InterfaceC0299xt {
        void cw(int i);

        void cw(View view);

        int j();

        int j(View view);

        void j(int i);

        void j(View view, int i);

        void j(View view, int i, ViewGroup.LayoutParams layoutParams);

        void r(View view);

        View xt(int i);

        RecyclerView.v xt(View view);

        void xt();
    }

    xt(InterfaceC0299xt interfaceC0299xt) {
        this.j = interfaceC0299xt;
    }

    private void ae(View view) {
        this.cw.add(view);
        this.j.cw(view);
    }

    private int m(int i) {
        if (i < 0) {
            return -1;
        }
        int iJ = this.j.j();
        int i2 = i;
        while (i2 < iJ) {
            int iUp = i - (i2 - this.xt.up(i2));
            if (iUp == 0) {
                while (this.xt.cw(i2)) {
                    i2++;
                }
                return i2;
            }
            i2 += iUp;
        }
        return -1;
    }

    private boolean tl(View view) {
        if (!this.cw.remove(view)) {
            return false;
        }
        this.j.r(view);
        return true;
    }

    View cw(int i) {
        int size = this.cw.size();
        for (int i2 = 0; i2 < size; i2++) {
            View view = this.cw.get(i2);
            RecyclerView.v vVarXt = this.j.xt(view);
            if (vVarXt.r() == i && !vVarXt.ws() && !vVarXt.i()) {
                return view;
            }
        }
        return null;
    }

    void j(View view, boolean z) {
        j(view, -1, z);
    }

    View r(int i) {
        return this.j.xt(i);
    }

    public String toString() {
        return this.xt.toString() + ", hidden list:" + this.cw.size();
    }

    void up(int i) {
        int iM = m(i);
        this.xt.r(iM);
        this.j.cw(iM);
    }

    View xt(int i) {
        return this.j.xt(m(i));
    }

    static class j {
        long j = 0;
        j xt;

        j() {
        }

        private void xt() {
            if (this.xt == null) {
                this.xt = new j();
            }
        }

        boolean cw(int i) {
            if (i < 64) {
                return (this.j & (1 << i)) != 0;
            }
            xt();
            return this.xt.cw(i - 64);
        }

        void insert(int i, boolean z) {
            if (i >= 64) {
                xt();
                this.xt.insert(i - 64, z);
                return;
            }
            long j = this.j;
            boolean z2 = (Long.MIN_VALUE & j) != 0;
            long j2 = (1 << i) - 1;
            this.j = ((j & (~j2)) << 1) | (j & j2);
            if (z) {
                j(i);
            } else {
                xt(i);
            }
            if (z2 || this.xt != null) {
                xt();
                this.xt.insert(0, z2);
            }
        }

        void j(int i) {
            if (i < 64) {
                this.j |= 1 << i;
            } else {
                xt();
                this.xt.j(i - 64);
            }
        }

        boolean r(int i) {
            if (i >= 64) {
                xt();
                return this.xt.r(i - 64);
            }
            long j = 1 << i;
            long j2 = this.j;
            boolean z = (j2 & j) != 0;
            long j3 = j2 & (~j);
            this.j = j3;
            long j4 = j - 1;
            this.j = (j3 & j4) | Long.rotateRight((~j4) & j3, 1);
            j jVar = this.xt;
            if (jVar != null) {
                if (jVar.cw(0)) {
                    j(63);
                }
                this.xt.r(0);
            }
            return z;
        }

        public String toString() {
            if (this.xt == null) {
                return Long.toBinaryString(this.j);
            }
            return this.xt.toString() + "xx" + Long.toBinaryString(this.j);
        }

        int up(int i) {
            j jVar = this.xt;
            return jVar == null ? i >= 64 ? Long.bitCount(this.j) : Long.bitCount(this.j & ((1 << i) - 1)) : i < 64 ? Long.bitCount(this.j & ((1 << i) - 1)) : jVar.up(i - 64) + Long.bitCount(this.j);
        }

        void xt(int i) {
            if (i >= 64) {
                j jVar = this.xt;
                if (jVar != null) {
                    jVar.xt(i - 64);
                    return;
                }
                return;
            }
            this.j &= ~(1 << i);
        }

        void j() {
            this.j = 0L;
            j jVar = this.xt;
            if (jVar != null) {
                jVar.j();
            }
        }
    }

    void j(View view, int i, boolean z) {
        int iJ = i < 0 ? this.j.j() : m(i);
        this.xt.insert(iJ, z);
        if (z) {
            ae(view);
        }
        this.j.j(view, iJ);
    }

    void r(View view) {
        int iJ = this.j.j(view);
        if (iJ < 0) {
            throw new IllegalArgumentException("view is not a child, cannot hide ".concat(String.valueOf(view)));
        }
        this.xt.j(iJ);
        ae(view);
    }

    int xt() {
        return this.j.j() - this.cw.size();
    }

    boolean m(View view) {
        int iJ = this.j.j(view);
        if (iJ == -1) {
            tl(view);
            return true;
        }
        if (!this.xt.cw(iJ)) {
            return false;
        }
        this.xt.r(iJ);
        tl(view);
        this.j.j(iJ);
        return true;
    }

    void up(View view) {
        int iJ = this.j.j(view);
        if (iJ >= 0) {
            if (this.xt.cw(iJ)) {
                this.xt.xt(iJ);
                tl(view);
                return;
            }
            throw new RuntimeException("trying to unhide a view that was not hidden".concat(String.valueOf(view)));
        }
        throw new IllegalArgumentException("view is not a child, cannot hide ".concat(String.valueOf(view)));
    }

    int xt(View view) {
        int iJ = this.j.j(view);
        if (iJ == -1 || this.xt.cw(iJ)) {
            return -1;
        }
        return iJ - this.xt.up(iJ);
    }

    int cw() {
        return this.j.j();
    }

    boolean cw(View view) {
        return this.cw.contains(view);
    }

    void j(View view) {
        int iJ = this.j.j(view);
        if (iJ >= 0) {
            if (this.xt.r(iJ)) {
                tl(view);
            }
            this.j.j(iJ);
        }
    }

    void j(int i) {
        int iM = m(i);
        View viewXt = this.j.xt(iM);
        if (viewXt != null) {
            if (this.xt.r(iM)) {
                tl(viewXt);
            }
            this.j.j(iM);
        }
    }

    void j() {
        this.xt.j();
        for (int size = this.cw.size() - 1; size >= 0; size--) {
            this.j.r(this.cw.get(size));
            this.cw.remove(size);
        }
        this.j.xt();
    }

    void j(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        int iM;
        if (i < 0) {
            iM = this.j.j();
        } else {
            iM = m(i);
        }
        this.xt.insert(iM, z);
        if (z) {
            ae(view);
        }
        this.j.j(view, iM, layoutParams);
    }
}
