package com.bytedance.sdk.openadsdk.core.component.reward.cw;

import android.app.Activity;
import com.bytedance.sdk.openadsdk.core.component.reward.cw.xt;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.qa;

/* JADX INFO: loaded from: classes3.dex */
public abstract class j extends xt {
    protected boolean cw;
    protected int j;
    protected boolean m;
    protected boolean r;
    protected boolean up;
    protected int xt;

    public j(Activity activity, n nVar) {
        super(activity, nVar);
    }

    public void cw(boolean z) {
        this.m = z;
    }

    public void j(int i) {
        this.j = i;
    }

    public void r(boolean z) {
        this.up = z;
    }

    public void xt(int i) {
        this.xt = i;
    }

    public j(Activity activity, n nVar, qa qaVar) {
        super(activity, nVar, qaVar);
    }

    public void j(boolean z) {
        this.cw = z;
    }

    public void xt(boolean z) {
        this.r = z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.cw.xt
    public xt.j xt(oq oqVar) {
        jy jyVar = new jy(this.tl, this.ae);
        jyVar.xt(this.r);
        jyVar.j(this.cw);
        jyVar.j(this.j);
        jyVar.xt(this.xt);
        jyVar.r(this.qv);
        jyVar.cw(this.vl);
        jyVar.j(this.av);
        jyVar.xt(this.az);
        jyVar.cw(this.m);
        jyVar.r(this.up);
        return jyVar.xt(oqVar);
    }
}
