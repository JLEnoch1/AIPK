package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.tj.n;

/* JADX INFO: loaded from: classes3.dex */
public class qv {
    private String ae;
    private com.bytedance.sdk.openadsdk.core.qv.xt.cw cw;
    private final Context j;
    private View m;
    private com.bytedance.sdk.openadsdk.core.nativeexpress.m r;
    private com.bytedance.sdk.openadsdk.core.nativeexpress.up up;
    private final n xt;

    public qv(Context context, n nVar, View view, String str) {
        this.ae = "rewarded_video";
        this.xt = nVar;
        this.j = context;
        this.m = view;
        if (TextUtils.isEmpty(str)) {
            this.ae = com.bytedance.sdk.openadsdk.core.rn.uf.xt(com.bytedance.sdk.openadsdk.core.rn.uf.tl(nVar));
        } else {
            this.ae = str;
        }
        if (nVar.jl() == 4) {
            this.cw = com.bytedance.sdk.openadsdk.core.qv.tl.j(context, nVar, this.ae, false);
        }
        String str2 = this.ae;
        com.bytedance.sdk.openadsdk.core.nativeexpress.m mVar = new com.bytedance.sdk.openadsdk.core.nativeexpress.m(context, nVar, str2, com.bytedance.sdk.openadsdk.core.rn.uf.xt(str2));
        this.r = mVar;
        mVar.j(this.m);
        ((com.bytedance.sdk.openadsdk.core.xt.j.j.j) this.r.j(com.bytedance.sdk.openadsdk.core.xt.j.j.j.class)).j(this.cw);
        String str3 = this.ae;
        com.bytedance.sdk.openadsdk.core.nativeexpress.up upVar = new com.bytedance.sdk.openadsdk.core.nativeexpress.up(context, nVar, str3, com.bytedance.sdk.openadsdk.core.rn.uf.xt(str3));
        this.up = upVar;
        upVar.j(this.m);
        ((com.bytedance.sdk.openadsdk.core.xt.j.j.j) this.up.j(com.bytedance.sdk.openadsdk.core.xt.j.j.j.class)).j(this.cw);
    }

    public void j(int i, com.bytedance.sdk.openadsdk.core.tj.x xVar) {
        com.bytedance.sdk.openadsdk.core.nativeexpress.up upVar;
        if (i == -1 || xVar == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.tj.qv qvVar = new com.bytedance.sdk.openadsdk.core.tj.qv();
        qvVar.j(xVar.j);
        qvVar.xt(xVar.xt);
        qvVar.cw(xVar.cw);
        qvVar.r(xVar.r);
        qvVar.j(xVar.az);
        qvVar.j(xVar.av);
        if (i != 1) {
            if (i == 2 && (upVar = this.up) != null) {
                upVar.j(xVar);
                this.up.j(qvVar);
                this.up.j(this.m, qvVar);
                return;
            }
            return;
        }
        com.bytedance.sdk.openadsdk.core.nativeexpress.m mVar = this.r;
        if (mVar != null) {
            mVar.j(xVar);
            this.r.j(qvVar);
            this.r.j(this.m, qvVar);
        }
    }
}
