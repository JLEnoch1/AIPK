package com.bytedance.sdk.openadsdk.core.multipro.aidl.xt;

import android.os.Bundle;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.i;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public class r extends i.j {
    private final com.bytedance.sdk.openadsdk.a.j.xt.j.xt j;

    public r(com.bytedance.sdk.openadsdk.a.j.xt.j.xt xtVar) {
        this.j = xtVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.i
    public Bundle j(int i) {
        com.bytedance.sdk.openadsdk.a.j.xt.j.xt xtVar = this.j;
        final Bundle bundle = new Bundle();
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        if (xtVar != null) {
            xtVar.j(i, new com.bytedance.sdk.openadsdk.w.j.j.xt.j.j() { // from class: com.bytedance.sdk.openadsdk.core.multipro.aidl.xt.r.1
                @Override // com.bytedance.sdk.openadsdk.w.j.j.xt.j.j
                public void j(Bundle bundle2) {
                    bundle.putAll(bundle2);
                    countDownLatch.countDown();
                }
            });
        }
        try {
            countDownLatch.await(10L, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            vl.j(e);
        }
        return bundle;
    }
}
