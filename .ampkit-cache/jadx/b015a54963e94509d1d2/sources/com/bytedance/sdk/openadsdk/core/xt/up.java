package com.bytedance.sdk.openadsdk.core.xt;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.qv;

/* JADX INFO: loaded from: classes3.dex */
public abstract class up extends j {
    public up(Context context, n nVar, String str, int i) {
        super(context, nVar, str, i);
    }

    @Override // com.bytedance.sdk.openadsdk.core.xt.xt, com.bytedance.sdk.openadsdk.core.xt.r
    public void j(View view, qv qvVar) {
        if (n.up(this.j)) {
            return;
        }
        super.j(view, qvVar);
        com.bytedance.sdk.openadsdk.core.xt.j.xt xtVar = (com.bytedance.sdk.openadsdk.core.xt.j.xt) this.tl.j(com.bytedance.sdk.openadsdk.core.xt.j.xt.class);
        if (xtVar == null || !xtVar.xt(view)) {
            return;
        }
        xt(view, qvVar);
    }

    protected abstract void xt(View view, qv qvVar);
}
