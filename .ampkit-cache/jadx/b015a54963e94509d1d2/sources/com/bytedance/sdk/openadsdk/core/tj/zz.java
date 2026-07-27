package com.bytedance.sdk.openadsdk.core.tj;

/* JADX INFO: loaded from: classes3.dex */
public class zz {
    private int cw;
    private int j;
    private int r = 1;
    private int up = 0;
    private int xt;

    private int ae() {
        return com.bytedance.sdk.openadsdk.core.rn.ed.r(com.bytedance.sdk.openadsdk.core.v.getContext(), com.bytedance.sdk.openadsdk.core.rn.ed.r(com.bytedance.sdk.openadsdk.core.v.getContext()));
    }

    private int m() {
        return com.bytedance.sdk.openadsdk.core.rn.ed.r(com.bytedance.sdk.openadsdk.core.v.getContext(), com.bytedance.sdk.openadsdk.core.rn.ed.up(com.bytedance.sdk.openadsdk.core.v.getContext()));
    }

    public int cw() {
        return this.cw;
    }

    public int j() {
        return this.j;
    }

    public int r() {
        return this.r == 2 ? 2 : 1;
    }

    public int up() {
        return this.up;
    }

    public int xt() {
        return this.xt;
    }

    public void cw(int i) {
        if (i > 0 && i < m()) {
            this.cw = i;
            return;
        }
        int i2 = this.j;
        if (i2 == 3 || i2 == 4) {
            this.cw = 30;
        } else {
            this.cw = 16;
        }
    }

    public void j(int i) {
        if (i == 1 || i == 2 || i == 3 || i == 4) {
            this.j = i;
        } else {
            this.j = 2;
        }
    }

    public void r(int i) {
        this.r = i;
    }

    public void up(int i) {
        this.up = i;
    }

    public void xt(int i) {
        if (i <= 0 || i >= ae()) {
            this.xt = 16;
        } else {
            this.xt = i;
        }
    }

    public static boolean j(n nVar) {
        return (nVar == null || nVar.pq() == null || nVar.pq().up() != 1) ? false : true;
    }
}
