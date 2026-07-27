package com.bytedance.sdk.openadsdk.core.component.reward;

import android.os.Bundle;
import android.os.RemoteException;
import com.bytedance.sdk.component.oq.g;
import com.bytedance.sdk.component.oq.oq;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.av;
import com.bytedance.sdk.openadsdk.core.multipro.aidl.xt.r;
import com.bytedance.sdk.openadsdk.core.multipro.aidl.xt.up;
import com.bytedance.sdk.openadsdk.core.v;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes3.dex */
public class j {
    protected static HashMap<Integer, av> j = new HashMap<>();
    private static final ExecutorService xt = com.bytedance.sdk.component.oq.cw.j(new oq("RewardFullCallback"));

    public static void j(final int i, final String str, final String str2, final Bundle bundle) {
        xt.execute(new g("executeMultiProcessCallback") { // from class: com.bytedance.sdk.openadsdk.core.component.reward.j.1
            @Override // java.lang.Runnable
            public void run() {
                av avVarJ = j.j.get(Integer.valueOf(i));
                if (avVarJ == null) {
                    avVarJ = av.j.j(com.bytedance.sdk.openadsdk.core.multipro.aidl.j.j(v.getContext()).j(i));
                    j.j.put(Integer.valueOf(i), avVarJ);
                }
                if (avVarJ == null) {
                    return;
                }
                try {
                    int i2 = i;
                    if (i2 == 0) {
                        avVarJ.j(str, str2, bundle);
                    } else if (i2 == 1) {
                        avVarJ.j(str, str2);
                    } else {
                        if (i2 != 5) {
                            return;
                        }
                        avVarJ.xt(str, str2, bundle);
                    }
                } catch (RemoteException e) {
                    vl.j(e);
                }
            }
        });
    }

    public static void j(final String str, final com.bytedance.sdk.openadsdk.a.j.xt.j.j jVar) {
        xt.execute(new g("registerMultiProcessListener") { // from class: com.bytedance.sdk.openadsdk.core.component.reward.j.2
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.openadsdk.core.multipro.aidl.j jVarJ = com.bytedance.sdk.openadsdk.core.multipro.aidl.j.j(v.getContext());
                if (jVar != null) {
                    up upVar = new up(jVar);
                    av avVarJ = av.j.j(jVarJ.j(0));
                    if (avVarJ != null) {
                        try {
                            avVarJ.j(str, upVar);
                        } catch (RemoteException e) {
                            vl.j(e);
                        }
                    }
                }
            }
        });
    }

    public static void j(final String str, final com.bytedance.sdk.openadsdk.a.j.xt.j.xt xtVar) {
        xt.execute(new g("registerMultiProcessListener") { // from class: com.bytedance.sdk.openadsdk.core.component.reward.j.3
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.openadsdk.core.multipro.aidl.j jVarJ = com.bytedance.sdk.openadsdk.core.multipro.aidl.j.j(v.getContext());
                if (xtVar != null) {
                    r rVar = new r(xtVar);
                    av avVarJ = av.j.j(jVarJ.j(5));
                    if (avVarJ != null) {
                        try {
                            avVarJ.j(str, rVar);
                        } catch (RemoteException e) {
                            vl.j(e);
                        }
                    }
                }
            }
        });
    }

    public static void j(final String str, final com.bytedance.sdk.openadsdk.x.j.xt.j.j jVar) {
        xt.execute(new g("registerMultiProcessListener") { // from class: com.bytedance.sdk.openadsdk.core.component.reward.j.4
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.openadsdk.core.multipro.aidl.j jVarJ = com.bytedance.sdk.openadsdk.core.multipro.aidl.j.j(v.getContext());
                if (jVar != null) {
                    com.bytedance.sdk.openadsdk.core.multipro.aidl.xt.cw cwVar = new com.bytedance.sdk.openadsdk.core.multipro.aidl.xt.cw(jVar);
                    av avVarJ = av.j.j(jVarJ.j(1));
                    if (avVarJ != null) {
                        try {
                            avVarJ.j(str, cwVar);
                        } catch (RemoteException e) {
                            vl.j(e);
                        }
                    }
                }
            }
        });
    }
}
