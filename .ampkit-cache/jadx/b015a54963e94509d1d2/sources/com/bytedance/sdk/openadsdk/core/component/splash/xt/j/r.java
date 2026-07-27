package com.bytedance.sdk.openadsdk.core.component.splash.xt.j;

import android.os.SystemClock;
import android.text.TextUtils;
import com.baidu.mapapi.SDKInitializer;
import com.bytedance.sdk.component.utils.up;
import com.bytedance.sdk.component.utils.ws;
import com.bytedance.sdk.openadsdk.core.component.splash.cw.j.ae;
import com.bytedance.sdk.openadsdk.core.component.splash.cw.j.tl;
import com.bytedance.sdk.openadsdk.core.tj.ln;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.v;
import com.bytedance.sdk.openadsdk.l.g;

/* JADX INFO: loaded from: classes3.dex */
public class r implements com.bytedance.sdk.openadsdk.core.component.splash.cw.xt.j {
    private ae j = new ae();

    private void xt(com.bytedance.sdk.openadsdk.core.component.splash.cw.j.xt xtVar, com.bytedance.sdk.openadsdk.core.component.splash.cw.cw.cw<tl, ae> cwVar) {
        if (xtVar == null || cwVar == null) {
            return;
        }
        this.j.xt(xtVar.ws());
        this.j.j(xtVar.xt());
        int iG = xtVar.g();
        com.bykv.vk.openvk.component.video.api.cw.cw cwVarTl = xtVar.tl();
        this.j.j(true);
        if (cwVarTl == null) {
            this.j.xt(2);
            this.j.j("no video info");
            cwVar.j(this.j);
            return;
        }
        String strVl = cwVarTl.vl();
        if (TextUtils.isEmpty(strVl)) {
            this.j.xt(2);
            this.j.j("no video url");
            cwVar.j(this.j);
            return;
        }
        String strAz = cwVarTl.az();
        if (TextUtils.isEmpty(strAz)) {
            strAz = up.xt(strVl);
        }
        if (TextUtils.isEmpty(strAz)) {
            this.j.xt(2);
            this.j.j("no video cahce filename");
            cwVar.j(this.j);
            return;
        }
        com.bytedance.sdk.openadsdk.core.ae.j.j("Splash_FullLink", "加载视频素材");
        n nVarXt = xtVar.xt();
        if (nVarXt == null) {
            return;
        }
        boolean zOq = xtVar.oq();
        cwVarTl.up(1);
        if (cwVarTl.av() == 0) {
            cwVarTl.r(307200);
        }
        com.bykv.vk.openvk.component.video.api.cw.r rVarJ = zOq ? ln.j(2, nVarXt) : ln.j(3, nVarXt);
        rVarJ.j("material_meta", nVarXt);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (g.j(nVarXt.ly()).j(rVarJ)) {
            tl tlVar = new tl(xtVar.xt(), xtVar.ws());
            tlVar.j(true);
            tlVar.cw(true);
            tlVar.j(xtVar.j());
            tlVar.up(xtVar.cw());
            cwVar.xt(tlVar);
            rVarJ.g(1);
            com.bytedance.sdk.openadsdk.core.video.r.xt.j(rVarJ, nVarXt, SystemClock.elapsedRealtime() - jElapsedRealtime);
            return;
        }
        if (v.xt().tl(String.valueOf(iG)) && !ws.r(v.getContext())) {
            this.j.xt(2);
            this.j.j(SDKInitializer.SDK_BROADCAST_ACTION_STRING_NETWORK_ERROR);
            cwVar.j(this.j);
        } else {
            if (xtVar.xt() == null || xtVar.xt().wf() != 3) {
                com.bykv.vk.openvk.component.video.j.j.j();
                j(rVarJ, xtVar, xtVar.xt(), cwVar);
                return;
            }
            tl tlVar2 = new tl(xtVar.xt(), xtVar.ws());
            tlVar2.j(true);
            tlVar2.cw(false);
            tlVar2.j(xtVar.j());
            tlVar2.up(xtVar.cw());
            tlVar2.j(ln.j(xtVar.xt()));
            cwVar.xt(tlVar2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.splash.cw.xt.j
    public void j(com.bytedance.sdk.openadsdk.core.component.splash.cw.j.xt xtVar, com.bytedance.sdk.openadsdk.core.component.splash.cw.cw.cw<tl, ae> cwVar) {
        xt(xtVar, cwVar);
    }

    private void j(com.bykv.vk.openvk.component.video.api.cw.r rVar, final com.bytedance.sdk.openadsdk.core.component.splash.cw.j.xt xtVar, n nVar, final com.bytedance.sdk.openadsdk.core.component.splash.cw.cw.cw<tl, ae> cwVar) {
        if (nVar == null || cwVar == null || xtVar == null || rVar == null || ln.ws(nVar) == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.video.r.xt.j(rVar, new com.bykv.vk.openvk.component.video.api.up.xt() { // from class: com.bytedance.sdk.openadsdk.core.component.splash.xt.j.r.1
            @Override // com.bykv.vk.openvk.component.video.api.up.j.InterfaceC0185j
            public void j(com.bykv.vk.openvk.component.video.api.cw.r rVar2, int i) {
                if (cwVar != null) {
                    tl tlVar = new tl(xtVar.xt(), xtVar.ws());
                    tlVar.j(true);
                    tlVar.cw(false);
                    tlVar.j((com.bytedance.sdk.component.g.xt) null);
                    tlVar.j(xtVar.j());
                    tlVar.up(xtVar.cw());
                    cwVar.xt(tlVar);
                }
            }

            @Override // com.bykv.vk.openvk.component.video.api.up.j.InterfaceC0185j
            public void j(com.bykv.vk.openvk.component.video.api.cw.r rVar2, int i, String str) {
                if (cwVar != null) {
                    r.this.j.xt(2);
                    r.this.j.j("preload video fail");
                    cwVar.j(r.this.j);
                }
            }
        });
    }
}
