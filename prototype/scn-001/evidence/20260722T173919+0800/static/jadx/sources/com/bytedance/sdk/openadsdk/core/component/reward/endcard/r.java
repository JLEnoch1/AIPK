package com.bytedance.sdk.openadsdk.core.component.reward.endcard;

import com.bytedance.sdk.openadsdk.core.tj.n;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
class r extends com.bytedance.sdk.openadsdk.core.mi.r {
    private final String cw;
    private final WeakReference<com.bytedance.sdk.openadsdk.core.w.r> j;
    private final n xt;

    r(n nVar, String str, com.bytedance.sdk.openadsdk.core.w.r rVar) {
        this.xt = nVar;
        this.cw = str;
        this.j = new WeakReference<>(rVar);
    }

    @Override // com.bytedance.sdk.openadsdk.az.j
    public void j() {
        WeakReference<com.bytedance.sdk.openadsdk.core.w.r> weakReference = this.j;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.j.get().j();
    }

    @Override // com.bytedance.sdk.openadsdk.az.j
    public void j(int i, String str) {
        WeakReference<com.bytedance.sdk.openadsdk.core.w.r> weakReference = this.j;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.j.get();
    }
}
