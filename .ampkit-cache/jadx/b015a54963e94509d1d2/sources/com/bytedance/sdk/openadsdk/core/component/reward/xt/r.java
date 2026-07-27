package com.bytedance.sdk.openadsdk.core.component.reward.xt;

import com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity;
import com.bytedance.sdk.openadsdk.core.rn.tj;
import com.bytedance.sdk.openadsdk.core.tj.n;

/* JADX INFO: loaded from: classes3.dex */
public class r {
    private n cw;
    protected boolean j;
    private boolean m = false;
    private xt r;
    private up up;
    private final TTBaseVideoActivity xt;

    public r(TTBaseVideoActivity tTBaseVideoActivity) {
        this.xt = tTBaseVideoActivity;
    }

    public void cw() {
        this.r.a();
        this.up.j(this.xt.e().ya());
    }

    public void j(xt xtVar, n nVar, String str, up upVar) {
        if (this.m) {
            return;
        }
        this.m = true;
        this.r = xtVar;
        this.cw = nVar;
        this.up = upVar;
    }

    public boolean m() {
        return this.j;
    }

    public boolean r() {
        xt xtVar = this.r;
        if (xtVar != null) {
            return xtVar.p();
        }
        return false;
    }

    public boolean up() {
        if (tj.cw(this.cw)) {
            return this.r.gq();
        }
        return false;
    }

    public void xt() {
        if (tj.xt(this.cw)) {
            if (this.r.rn() || r()) {
                boolean z = !this.j;
                this.j = z;
                this.r.j(z);
            }
        }
    }

    public void xt(boolean z) {
        this.r.m(z);
    }

    public void j() {
        if (tj.xt(this.cw) && !this.r.rn()) {
            r();
        }
    }

    public void j(boolean z) {
        xt xtVar = this.r;
        if (xtVar != null && xtVar.l()) {
            this.j = z;
            this.up.r(z);
            this.r.j(this.j);
        }
    }

    public void j(boolean z, boolean z2) {
        this.r.x();
        j(z);
        xt(z2);
    }

    public void j(int i, int i2) {
        this.r.xt(i, i2);
    }

    public void j(n nVar) {
        this.cw = nVar;
    }
}
