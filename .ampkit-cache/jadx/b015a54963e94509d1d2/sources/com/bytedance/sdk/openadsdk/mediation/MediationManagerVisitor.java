package com.bytedance.sdk.openadsdk.mediation;

import android.os.Bundle;
import com.bytedance.sdk.openadsdk.TTAdManager;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import com.bytedance.sdk.openadsdk.i.j.j.az;
import com.bytedance.sdk.openadsdk.mediation.xt.j.j.xt;

/* JADX INFO: loaded from: classes3.dex */
public class MediationManagerVisitor {
    private static volatile MediationManagerVisitor j;
    private static volatile Object xt;
    private xt cw;

    private MediationManagerVisitor() {
    }

    public static MediationManagerVisitor getInstance() {
        if (j == null) {
            synchronized (MediationManagerVisitor.class) {
                if (j == null) {
                    j = new MediationManagerVisitor();
                }
            }
        }
        return j;
    }

    public synchronized IMediationManager getMediationManager() {
        Bundle bundle = new Bundle();
        bundle.putString("mediation_manager", "mediation_manager");
        TTAdManager adManager = TTAdSdk.getAdManager();
        Object obj = xt;
        if (adManager != null) {
            xt = adManager.getExtra(null, bundle);
        }
        if (xt == null) {
            return null;
        }
        if (this.cw == null) {
            this.cw = new xt(az.j(xt));
        } else if (obj != xt) {
            this.cw.j(az.j(xt));
        }
        return this.cw;
    }
}
