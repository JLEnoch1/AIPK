package com.bytedance.sdk.openadsdk.core.component.splash;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.ws;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.ln;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.sm;
import com.bytedance.sdk.openadsdk.core.v;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class m {
    public static int cw(com.bytedance.sdk.openadsdk.core.tj.j jVar) {
        if (jVar != null) {
            return jVar.j();
        }
        return 0;
    }

    public static void j(long j, boolean z, boolean z2, n nVar, long j2, String str) {
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j;
        String str2 = z ? z2 ? "load_video_success" : "load_video_error" : z2 ? "download_video_image_success" : "download_video_image_fail";
        if (z) {
            Map<String, Object> mapJ = uf.j(z2, nVar, jElapsedRealtime, j2, str);
            mapJ.put("splash_show_type", 1);
            com.bytedance.sdk.openadsdk.core.jy.cw.up(nVar, "splash_ad", str2, mapJ);
        } else {
            Map<String, Object> mapXt = uf.xt(z2, nVar, jElapsedRealtime, j2, str);
            mapXt.put("splash_show_type", 2);
            com.bytedance.sdk.openadsdk.core.jy.cw.r(nVar, "splash_ad", str2, mapXt);
        }
    }

    public static boolean xt(com.bytedance.sdk.openadsdk.core.tj.j jVar) {
        return (jVar == null || jVar.xt() == null || jVar.xt().isEmpty() || jVar.xt().get(0) == null) ? false : true;
    }

    public static boolean xt(n nVar) {
        if (nVar == null || nVar.wf() == 1 || ln.ws(nVar) == null || TextUtils.isEmpty(ln.j(nVar))) {
            return true;
        }
        nVar.g(true);
        return false;
    }

    public static void j(com.bytedance.sdk.openadsdk.core.tj.j jVar) {
        com.bykv.vk.openvk.component.video.api.cw.r rVarJ;
        if (xt(jVar)) {
            n nVar = jVar.xt().get(0);
            int iG = uf.g(nVar);
            com.bykv.vk.openvk.component.video.api.cw.cw cwVarWs = ln.ws(nVar);
            if (cwVarWs != null) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                String strVl = cwVarWs.vl();
                if (TextUtils.isEmpty(strVl)) {
                    j(jElapsedRealtime, true, false, nVar, -1L, "preLoadVideo videoUrl is null");
                    return;
                }
                if (TextUtils.isEmpty(cwVarWs.az())) {
                    com.bytedance.sdk.component.utils.up.xt(strVl);
                }
                if (nVar.ih()) {
                    rVarJ = ln.j(2, nVar);
                } else {
                    rVarJ = ln.j(3, nVar);
                }
                rVarJ.j("material_meta", nVar);
                if (!v.xt().tl(String.valueOf(iG)) || ws.r(v.getContext())) {
                    cwVarWs.up(0);
                    com.bykv.vk.openvk.component.video.j.j.j();
                    com.bytedance.sdk.openadsdk.core.video.r.xt.j(rVarJ, new com.bykv.vk.openvk.component.video.api.up.xt() { // from class: com.bytedance.sdk.openadsdk.core.component.splash.m.1
                        @Override // com.bykv.vk.openvk.component.video.api.up.j.InterfaceC0185j
                        public void j(com.bykv.vk.openvk.component.video.api.cw.r rVar, int i) {
                        }

                        @Override // com.bykv.vk.openvk.component.video.api.up.j.InterfaceC0185j
                        public void j(com.bykv.vk.openvk.component.video.api.cw.r rVar, int i, String str) {
                        }
                    });
                }
            }
        }
    }

    public static int j(sm smVar) {
        if (smVar == null) {
            return 0;
        }
        int iCw = cw(smVar.xt());
        return iCw <= 0 ? j(smVar.j()) : iCw;
    }

    public static int j(n nVar) {
        if (nVar != null) {
            return uf.g(nVar);
        }
        return 0;
    }
}
