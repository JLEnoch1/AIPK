package com.bytedance.sdk.openadsdk.core.up.cw;

import android.text.TextUtils;
import com.bytedance.sdk.component.oq.g;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.tl;
import com.bytedance.sdk.openadsdk.l.ae;
import java.lang.ref.PhantomReference;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public class r implements com.bytedance.sdk.openadsdk.core.up.cw.j {
    static ReferenceQueue<Object> xt = new ReferenceQueue<>();
    private int cw;
    Map<Object, j> j = new ConcurrentHashMap();

    private static class j {
        String j;
        String xt;

        public j(String str, String str2) {
            this.j = str;
            this.xt = str2;
        }
    }

    public r(int i) {
        this.cw = i;
    }

    @Override // com.bytedance.sdk.openadsdk.core.up.cw.j
    public void cw(final com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, final n nVar) {
        if (TextUtils.isEmpty(xtVar.tj())) {
            if (nVar.xj() <= 0) {
                nVar.up((System.currentTimeMillis() + 10500000) / 1000);
            }
            ae.r(new g("PreloadStrategyRecovery-onNetworkResponse") { // from class: com.bytedance.sdk.openadsdk.core.up.cw.r.3
                @Override // java.lang.Runnable
                public void run() {
                    System.currentTimeMillis();
                    com.bytedance.sdk.openadsdk.core.up.r.r.j(r.this.cw).j(xtVar.r(), nVar.kj(), false);
                    System.currentTimeMillis();
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.up.cw.j
    public boolean j(String str) {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.up.cw.j
    public void xt(final com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, final n nVar) {
        if (TextUtils.isEmpty(xtVar.tj())) {
            if (nVar.xj() <= 0) {
                nVar.up((System.currentTimeMillis() + 10500000) / 1000);
            }
            ae.r(new g("PreloadStrategyRecovery-onNetworkResponse") { // from class: com.bytedance.sdk.openadsdk.core.up.cw.r.2
                @Override // java.lang.Runnable
                public void run() {
                    System.currentTimeMillis();
                    tl.j jVarJ = com.bytedance.sdk.openadsdk.core.up.up.xt.j(r.this.cw);
                    if (((jVarJ != null ? jVarJ.g() : 0) & 1) == 1) {
                        com.bytedance.sdk.openadsdk.core.up.r.r.j(r.this.cw).j(xtVar, nVar, false);
                        System.currentTimeMillis();
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.up.cw.j
    public void j(final com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, final n nVar) {
        if (TextUtils.isEmpty(xtVar.tj())) {
            if (nVar.xj() <= 0) {
                nVar.up((System.currentTimeMillis() + 10500000) / 1000);
            }
            ae.r(new g("PreloadStrategyRecovery-onNetworkResponse") { // from class: com.bytedance.sdk.openadsdk.core.up.cw.r.1
                @Override // java.lang.Runnable
                public void run() {
                    System.currentTimeMillis();
                    com.bytedance.sdk.openadsdk.core.up.r.r.j(r.this.cw).j(xtVar, nVar, false);
                    System.currentTimeMillis();
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.up.cw.j
    public void xt(String str) {
        System.currentTimeMillis();
        for (Reference<? extends Object> referencePoll = xt.poll(); referencePoll != null; referencePoll = xt.poll()) {
            j jVar = this.j.get(referencePoll);
            if (jVar != null) {
                com.bytedance.sdk.openadsdk.core.up.r.r.j(this.cw).j(jVar.j, jVar.xt, false);
            }
        }
        com.bytedance.sdk.openadsdk.core.up.r.r.j(this.cw).xt(str);
        System.currentTimeMillis();
        com.bytedance.sdk.openadsdk.core.up.r.r.j(this.cw).cw(str);
        System.currentTimeMillis();
    }

    @Override // com.bytedance.sdk.openadsdk.core.up.cw.j
    public n j(String str, long j2) {
        tl.j jVarJ = com.bytedance.sdk.openadsdk.core.up.up.xt.j(this.cw);
        System.currentTimeMillis();
        n nVarJ = com.bytedance.sdk.openadsdk.core.up.r.r.j(this.cw).j(str, true, j2);
        if (nVarJ != null && jVarJ != null) {
            try {
                if (jVarJ.j(nVarJ)) {
                    com.bytedance.sdk.openadsdk.core.up.r.r.j(this.cw).j(str, nVarJ.kj());
                }
            } catch (Exception unused) {
                vl.xt("PreloadStrategyRecovery", "deleteCacheMeta error");
            }
        }
        System.currentTimeMillis();
        return nVarJ;
    }

    @Override // com.bytedance.sdk.openadsdk.core.up.cw.j
    public void j(final com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, final n nVar, final Object obj, final boolean z) {
        final String strR = xtVar.r();
        ae.r(new g("PreloadStrategyRecovery-onLoad") { // from class: com.bytedance.sdk.openadsdk.core.up.cw.r.4
            @Override // java.lang.Runnable
            public void run() {
                tl.j jVarJ = com.bytedance.sdk.openadsdk.core.up.up.xt.j(r.this.cw);
                if (jVarJ != null) {
                    try {
                        if (jVarJ.j(nVar)) {
                            return;
                        }
                    } catch (Exception unused) {
                        vl.xt("PreloadStrategyRecovery", "isDisableSdkBidding error");
                    }
                }
                System.currentTimeMillis();
                if (nVar.id() != 0) {
                    r.this.j.put(new PhantomReference(obj, r.xt), new j(strR, nVar.kj()));
                }
                if (z) {
                    return;
                }
                if (((jVarJ != null ? jVarJ.g() : 0) & 2) == 2) {
                    com.bytedance.sdk.openadsdk.core.up.r.r.j(r.this.cw).j(xtVar, nVar, true);
                    System.currentTimeMillis();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.up.cw.j
    public void j(final String str, final n nVar) {
        ae.r(new g("PreloadStrategyRecovery-onShow") { // from class: com.bytedance.sdk.openadsdk.core.up.cw.r.5
            @Override // java.lang.Runnable
            public void run() {
                System.currentTimeMillis();
                com.bytedance.sdk.openadsdk.core.up.r.r.j(r.this.cw).j(str, nVar.kj());
                System.currentTimeMillis();
            }
        });
        tl.j jVarJ = com.bytedance.sdk.openadsdk.core.up.up.xt.j(this.cw);
        if (jVarJ != null) {
            com.bytedance.sdk.openadsdk.core.up.xt.j(str, jVarJ.qv()).xt(jVarJ.qv());
        }
    }
}
