package com.bytedance.sdk.openadsdk.core.component.reward.j;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.sdk.component.oq.g;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.nd;
import com.bytedance.sdk.openadsdk.core.v;
import com.bytedance.sdk.openadsdk.l.ae;
import com.umeng.analytics.pro.f;

/* JADX INFO: loaded from: classes3.dex */
public abstract class xt {
    protected Context j;
    private com.bytedance.sdk.openadsdk.core.up.up.r xt;

    protected xt(Context context) {
        this.j = context == null ? v.getContext() : context.getApplicationContext();
        this.xt = new com.bytedance.sdk.openadsdk.core.up.up.r(xt() ? 7 : 8);
    }

    public void j(final String str) {
        ae.j(new g("rewardFull preloadOnDestroy") { // from class: com.bytedance.sdk.openadsdk.core.component.reward.j.xt.1
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVarJ = com.bytedance.sdk.openadsdk.core.component.reward.j.j.xt.j().j(str);
                if (xtVarJ == null || TextUtils.isEmpty(xtVarJ.r())) {
                    return;
                }
                int i = xt.this.xt() ? 7 : 8;
                n nVarJ = com.bytedance.sdk.openadsdk.core.up.r.r.j(i).j(xtVarJ.r(), false, 0L);
                if (v.xt().xt(xtVarJ.r()) && nVarJ != null) {
                    if (nVarJ.c() + nVarJ.ch() < System.currentTimeMillis()) {
                        com.bytedance.sdk.openadsdk.core.up.r.r.j(i).j(xtVarJ.r());
                    }
                }
                if (nVarJ == null) {
                    xt.this.j(xtVarJ);
                }
            }
        });
    }

    protected abstract boolean xt();

    public void j(com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar) {
        if (this.xt != null) {
            this.xt.j(xtVar, j(xtVar, null, true, null));
        }
    }

    public void j(com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, cw cwVar) {
        if (xtVar != null) {
            xtVar.r();
        }
        j(xtVar, cwVar, null);
    }

    public void j(com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, final cw cwVar, com.bytedance.sdk.openadsdk.core.component.reward.business.xt.cw cwVar2) {
        boolean z = (cwVar2 == null || !cwVar2.cw()) && com.bytedance.sdk.openadsdk.core.live.up.r.j(xtVar.f());
        nd ndVarJ = j(xtVar, cwVar2, false, cwVar);
        com.bytedance.sdk.openadsdk.core.up.up.r rVar = this.xt;
        if (rVar != null) {
            rVar.j(xtVar, ndVarJ, z ? -1 : 0, new com.bytedance.sdk.openadsdk.core.up.up.up() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.j.xt.2
                @Override // com.bytedance.sdk.openadsdk.core.up.up.up
                public void j(Object obj) {
                    cw cwVar3 = cwVar;
                    if (cwVar3 != null) {
                        cwVar3.j(obj);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.up.up.up
                public void xt(Object obj) {
                    cw cwVar3 = cwVar;
                    if (cwVar3 != null) {
                        cwVar3.xt(obj);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.up.up.up
                public void j(int i, String str) {
                    cw cwVar3 = cwVar;
                    if (cwVar3 != null) {
                        cwVar3.j(i, str);
                    }
                }
            });
        }
    }

    private nd j(com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, com.bytedance.sdk.openadsdk.core.component.reward.business.xt.cw cwVar, boolean z, cw cwVar2) {
        boolean z2;
        nd ndVar = new nd();
        if (z) {
            ndVar.j = 2;
        }
        if (v.xt().oq(xtVar.r()) || xtVar.tl() > 0.0f) {
            ndVar.m = 2;
        }
        if (cwVar == null || !cwVar.cw()) {
            z2 = false;
        } else {
            ndVar.xt = cwVar.j();
            ndVar.cw = cwVar.xt();
            z2 = true;
            ndVar.r = 1;
        }
        if (cwVar2 != null) {
            ndVar.tl = cwVar2.j();
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("is_playAgain", z2);
        bundle.putBoolean("is_preload", z);
        bundle.putLong(f.p, ndVar.tl);
        ndVar.az = bundle;
        return ndVar;
    }
}
