package com.bytedance.sdk.openadsdk.core.xt;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.qv;

/* JADX INFO: loaded from: classes3.dex */
public class xt extends r {
    protected final int cw;
    protected final n j;
    public int r;
    protected com.bytedance.sdk.openadsdk.core.xt.j.cw up;
    protected final String xt;

    public xt(Context context, n nVar, String str, int i) {
        super(context);
        this.r = 1;
        this.j = nVar;
        this.xt = str;
        this.cw = i;
        up();
    }

    private void up() {
        com.bytedance.sdk.openadsdk.core.xt.j.cw cwVarJ = this.tl.j(this.j, this.m, this, j());
        this.up = cwVarJ;
        cwVarJ.j(this.ae);
        ((com.bytedance.sdk.openadsdk.core.xt.j.cw.j) j(com.bytedance.sdk.openadsdk.core.xt.j.cw.j.class)).j(this.xt);
        ((com.bytedance.sdk.openadsdk.core.xt.j.j.j) j(com.bytedance.sdk.openadsdk.core.xt.j.j.j.class)).j(this.xt);
        ((com.bytedance.sdk.openadsdk.core.xt.j.j.j) j(com.bytedance.sdk.openadsdk.core.xt.j.j.j.class)).j(this.cw);
        if (j()) {
            ((com.bytedance.sdk.openadsdk.core.xt.j.j.j) j(com.bytedance.sdk.openadsdk.core.xt.j.j.j.class)).r(true);
        }
    }

    public void cw(int i) {
        this.ae.cw(i);
    }

    public void j(int i) {
        this.r = i;
        qv qvVar = this.ae;
        if (qvVar != null) {
            qvVar.j(i);
        }
    }

    protected boolean j() {
        return false;
    }

    public void r(int i) {
        this.ae.xt(i);
    }

    public qv xt() {
        return this.ae;
    }

    public void xt(View view) {
        this.ae.j(view);
    }

    public void xt(int i) {
        this.ae.r(i);
    }

    public void j(qv qvVar) {
        this.ae = qvVar;
    }

    public void j(View view) {
        this.ae.xt(view);
    }

    @Override // com.bytedance.sdk.openadsdk.core.xt.r
    public void j(View view, qv qvVar) {
        if (n.up(this.j)) {
            return;
        }
        ((com.bytedance.sdk.openadsdk.core.xt.j.j.j) j(com.bytedance.sdk.openadsdk.core.xt.j.j.j.class)).j(((com.bytedance.sdk.openadsdk.core.xt.j.cw.j) j(com.bytedance.sdk.openadsdk.core.xt.j.cw.j.class)).up());
        this.up.j(view);
        if (qvVar == null) {
            qvVar = new qv();
        }
        this.up.j(qvVar);
        this.up.j();
        n.m(this.j);
    }
}
