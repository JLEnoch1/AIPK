package com.bytedance.sdk.openadsdk.core.qv.cw.cw;

import com.bytedance.sdk.openadsdk.core.tj.tj;

/* JADX INFO: loaded from: classes3.dex */
public class xt extends j {
    private boolean up = false;
    private int m = 0;
    private boolean ae = false;

    public void cw(boolean z) {
        this.ae = z;
    }

    public void j(int i) {
        this.m = i;
    }

    public void xt(boolean z) {
        this.up = z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.cw.cw.j
    protected boolean cw() {
        this.cw = 1;
        boolean z = m.r;
        int iVl = tj.vl(this.xt);
        if (z) {
            iVl = 0;
            m.r = false;
        }
        if (this.ae) {
            return r();
        }
        if (this.up) {
            int i = this.m;
            if (i == 2) {
                return r();
            }
            if (iVl == 2 && i == 1) {
                return r();
            }
        }
        if (iVl == 0) {
            return r();
        }
        return true;
    }
}
