package com.bytedance.sdk.openadsdk.core.component.splash.xt.j;

import com.bytedance.sdk.component.m.qv;
import com.bytedance.sdk.component.m.ws;
import com.bytedance.sdk.openadsdk.ats.ATSMethod;
import com.bytedance.sdk.openadsdk.core.component.splash.cw.j.ae;
import com.bytedance.sdk.openadsdk.core.component.splash.cw.j.tl;
import com.bytedance.sdk.openadsdk.core.rn.av;
import com.bytedance.sdk.openadsdk.core.rn.i;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.v;
import com.bytedance.sdk.openadsdk.l.g;

/* JADX INFO: loaded from: classes3.dex */
public class xt implements com.bytedance.sdk.openadsdk.core.component.splash.cw.xt.j {
    private ae j = new ae();

    private void xt(final com.bytedance.sdk.openadsdk.core.component.splash.cw.j.xt xtVar, final com.bytedance.sdk.openadsdk.core.component.splash.cw.cw.cw<tl, ae> cwVar) {
        if (xtVar == null || cwVar == null) {
            return;
        }
        this.j.xt(xtVar.ws());
        this.j.j(xtVar.xt());
        if (v.xt().g(xtVar.g()) == 4) {
            tl tlVar = new tl(xtVar.xt(), xtVar.ws());
            tlVar.j(false);
            tlVar.j(xtVar.j());
            tlVar.j(xtVar.cw());
            cwVar.xt(tlVar);
            return;
        }
        com.bytedance.sdk.openadsdk.ws.xt xtVarUp = xtVar.up();
        if (xtVarUp == null) {
            this.j.xt(2);
            this.j.j("image request fail");
            this.j.j(false);
            cwVar.j(this.j);
            return;
        }
        com.bytedance.sdk.openadsdk.core.ae.j.j("Splash_FullLink", "加载图片素材 " + xtVar.xt().ej());
        i.j(xtVarUp, xtVar.m(), xtVar.ae(), new i.j() { // from class: com.bytedance.sdk.openadsdk.core.component.splash.xt.j.xt.1
            @Override // com.bytedance.sdk.openadsdk.core.rn.i.j
            public void j(com.bytedance.sdk.openadsdk.core.v.j.xt xtVar2, qv qvVar) {
                tl tlVar2 = new tl(xtVar2, xtVar.xt(), xtVar.ws());
                tlVar2.j(false);
                tlVar2.j(xtVar.j());
                tlVar2.up(xtVar.cw());
                if (qvVar != null) {
                    tlVar2.j(qvVar.ae());
                    tlVar2.xt(qvVar.g());
                    tlVar2.xt(av.j(qvVar.ae()));
                    if (qvVar.oq() != null) {
                        tlVar2.xt(qvVar.oq().xt());
                        tlVar2.cw(qvVar.oq().j());
                        tlVar2.r(qvVar.oq().cw());
                    }
                }
                cwVar.xt(tlVar2);
            }

            @Override // com.bytedance.sdk.openadsdk.core.rn.i.j
            public void j() {
                xt.this.j.xt(2);
                xt.this.j.j("load image fail");
                xt.this.j.j(false);
                cwVar.j(xt.this.j);
            }
        }, g.up(), 4, new ws() { // from class: com.bytedance.sdk.openadsdk.core.component.splash.xt.j.xt.2
            @Override // com.bytedance.sdk.component.m.ws
            @ATSMethod(1)
            public void j(int i, Object obj) {
                if (i == 3 && xt.this.j(xtVar)) {
                    tl tlVar2 = new tl(xtVar.xt(), xtVar.ws());
                    tlVar2.j(false);
                    tlVar2.j(xtVar.j());
                    tlVar2.j(xtVar.cw());
                    tlVar2.r(true);
                    tlVar2.xt(false);
                    cwVar.cw(tlVar2);
                }
            }
        }, true);
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.splash.cw.xt.j
    public void j(com.bytedance.sdk.openadsdk.core.component.splash.cw.j.xt xtVar, com.bytedance.sdk.openadsdk.core.component.splash.cw.cw.cw<tl, ae> cwVar) {
        xt(xtVar, cwVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean j(com.bytedance.sdk.openadsdk.core.component.splash.cw.j.xt xtVar) {
        n nVarXt;
        if (xtVar == null || (nVarXt = xtVar.xt()) == null) {
            return false;
        }
        int iXp = nVarXt.xp();
        return iXp == 3 || iXp == 4;
    }
}
