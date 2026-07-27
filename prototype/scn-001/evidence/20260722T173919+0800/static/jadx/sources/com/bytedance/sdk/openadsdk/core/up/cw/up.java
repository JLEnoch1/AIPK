package com.bytedance.sdk.openadsdk.core.up.cw;

import com.bytedance.sdk.component.oq.g;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.l.ae;

/* JADX INFO: loaded from: classes3.dex */
public class up implements j {
    private final int j;

    public up(int i) {
        this.j = i;
    }

    @Override // com.bytedance.sdk.openadsdk.core.up.cw.j
    public void cw(com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, n nVar) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.up.cw.j
    public void j(com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, n nVar, Object obj, boolean z) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.up.cw.j
    public boolean j(String str) {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.up.cw.j
    public void xt(com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, n nVar) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.up.cw.j
    public void xt(String str) {
        com.bytedance.sdk.openadsdk.core.up.r.r.j(this.j).xt(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.up.cw.j
    public void j(final com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, final n nVar) {
        if (nVar.xj() <= 0) {
            nVar.up((System.currentTimeMillis() + 10500000) / 1000);
        }
        ae.r(new g("PreloadStrategyShowDelete-onNetworkResponse") { // from class: com.bytedance.sdk.openadsdk.core.up.cw.up.1
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.openadsdk.core.up.r.r.j(up.this.j).j(xtVar, nVar, false);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.up.cw.j
    public n j(String str, long j) {
        return com.bytedance.sdk.openadsdk.core.up.r.r.j(this.j).j(str, false, j);
    }

    @Override // com.bytedance.sdk.openadsdk.core.up.cw.j
    public void j(final String str, final n nVar) {
        ae.j(new g("PreloadStrategyShowDelete-onShow") { // from class: com.bytedance.sdk.openadsdk.core.up.cw.up.2
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.openadsdk.core.up.r.r.j(up.this.j).j(str, nVar.kj());
            }
        });
    }
}
