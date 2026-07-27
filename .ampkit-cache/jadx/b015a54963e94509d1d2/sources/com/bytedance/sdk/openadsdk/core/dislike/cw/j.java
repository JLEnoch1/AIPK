package com.bytedance.sdk.openadsdk.core.dislike.cw;

import com.bytedance.sdk.openadsdk.i.cw.xt.m;
import com.bytedance.sdk.openadsdk.i.cw.xt.r;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class j extends r {
    private final xt j;

    public j(xt xtVar) {
        this.j = xtVar;
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.r
    public List<m> j() {
        xt xtVar = this.j;
        if (xtVar == null) {
            return null;
        }
        return xtVar.j();
    }
}
