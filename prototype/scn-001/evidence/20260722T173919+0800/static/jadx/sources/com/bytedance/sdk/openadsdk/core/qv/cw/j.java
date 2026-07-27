package com.bytedance.sdk.openadsdk.core.qv.cw;

import android.content.Context;
import com.bytedance.sdk.openadsdk.core.qv.xt.r;
import com.bytedance.sdk.openadsdk.core.tj.n;

/* JADX INFO: loaded from: classes3.dex */
public class j extends xt implements com.bytedance.sdk.openadsdk.core.qv.xt.r {
    private r.j ch;

    public j(Context context, n nVar, String str, boolean z) {
        super(context, nVar, str, z);
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.xt.r
    public void j(r.j jVar) {
        this.ch = jVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.qv.cw.up, com.bytedance.sdk.openadsdk.core.qv.xt.cw
    public void xt() {
        super.xt();
        this.ch = null;
    }
}
