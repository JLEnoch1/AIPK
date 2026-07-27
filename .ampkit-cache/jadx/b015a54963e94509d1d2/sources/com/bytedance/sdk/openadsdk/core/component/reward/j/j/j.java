package com.bytedance.sdk.openadsdk.core.component.reward.j.j;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.component.g.xt.r;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.ln;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.v.up;
import com.bytedance.sdk.openadsdk.l.g;
import java.io.File;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class j {
    private static final Map<n, Long> j = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.component.reward.j.j.j$j, reason: collision with other inner class name */
    public interface InterfaceC0317j<T> {
        void j(boolean z, T t);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void xt(boolean z, boolean z2, n nVar, long j2, String str) {
        Long lRemove = j.remove(nVar);
        long jElapsedRealtime = lRemove == null ? 0L : SystemClock.elapsedRealtime() - lRemove.longValue();
        String str2 = z2 ? "load_video_success" : "load_video_error";
        if (z2 || str == null) {
            str = null;
        }
        com.bytedance.sdk.openadsdk.core.jy.cw.up(nVar, z ? "rewarded_video" : "fullscreen_interstitial_ad", str2, uf.j(z2, nVar, jElapsedRealtime, j2, str));
    }

    public static void j(final boolean z, final n nVar, final InterfaceC0317j<Object> interfaceC0317j) {
        if (com.bytedance.sdk.openadsdk.core.video.cw.j.j(nVar)) {
            return;
        }
        j.put(nVar, Long.valueOf(SystemClock.elapsedRealtime()));
        if (!TextUtils.isEmpty(ln.j(nVar))) {
            if (interfaceC0317j != null) {
                interfaceC0317j.j(false, null);
            }
            xt(z, false, nVar, -1L, " meta == null or meta.getVideo() == null ");
        } else {
            String strJ = ln.j(nVar);
            File fileJ = j(ln.ae(nVar), nVar.ly());
            com.bytedance.sdk.component.g.xt.xt xtVarR = up.j().xt().r();
            xtVarR.j(strJ);
            xtVarR.j(fileJ.getParent(), fileJ.getName());
            xtVarR.j(new com.bytedance.sdk.component.g.j.j() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.j.j.j.1
                @Override // com.bytedance.sdk.component.g.j.j
                public void j(r rVar, com.bytedance.sdk.component.g.xt xtVar) {
                    if (xtVar.tl() && xtVar.ae() != null && xtVar.ae().exists()) {
                        InterfaceC0317j interfaceC0317j2 = interfaceC0317j;
                        if (interfaceC0317j2 != null) {
                            interfaceC0317j2.j(true, null);
                        }
                        vl.j("MetaResourceCacheManager", "onResponse: RewardFullVideo preload success ");
                        j.xt(z, true, nVar, xtVar.j(), xtVar.xt());
                        return;
                    }
                    InterfaceC0317j interfaceC0317j3 = interfaceC0317j;
                    if (interfaceC0317j3 != null) {
                        interfaceC0317j3.j(false, null);
                    }
                    vl.j("MetaResourceCacheManager", "onResponse: RewardFullVideo preload fail ");
                    j.xt(z, false, nVar, xtVar.j(), xtVar.xt());
                }

                @Override // com.bytedance.sdk.component.g.j.j
                public void j(r rVar, IOException iOException) {
                    InterfaceC0317j interfaceC0317j2 = interfaceC0317j;
                    if (interfaceC0317j2 != null) {
                        interfaceC0317j2.j(false, null);
                    }
                    vl.j("MetaResourceCacheManager", "onFailure: RewardFullVideo preload fail ");
                    j.xt(z, false, nVar, -2L, iOException.getMessage());
                }
            });
        }
    }

    private static File j(String str, int i) {
        return new File(g.j(i).j(), str);
    }
}
