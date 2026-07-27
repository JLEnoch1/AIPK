package com.bytedance.sdk.openadsdk.core.component.reward.swiper;

import com.bykv.vk.openvk.component.video.api.cw.r;
import com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity;
import com.bytedance.sdk.openadsdk.core.component.reward.draw.xt;
import com.bytedance.sdk.openadsdk.core.jy.cw;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.s;
import com.bytedance.sdk.openadsdk.core.rn.rn;
import com.bytedance.sdk.openadsdk.core.tj.l;
import com.bytedance.sdk.openadsdk.core.tj.ln;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.l.oq;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class j extends xt {
    private boolean up;

    public j(TTBaseVideoActivity tTBaseVideoActivity, n nVar, String str, boolean z, boolean z2) {
        super(tTBaseVideoActivity, nVar, str, z, z2);
    }

    public void cw(boolean z) {
        this.up = z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.draw.xt
    public void j(NativeExpressView nativeExpressView) {
        Map<String, Object> mapNd = this.j.nd();
        if (nativeExpressView.getDynamicShowType() == 0) {
            s.j(mapNd, this.xt, nativeExpressView);
        } else {
            mapNd.put("dynamic_show_type", Integer.valueOf(nativeExpressView.getDynamicShowType()));
        }
        l lVarNg = this.xt.ng();
        Double dRh = null;
        if (lVarNg != null) {
            mapNd.put("refresh_num", Integer.valueOf(lVarNg.cw()));
            if (this.up) {
                dRh = this.j.rh();
            }
        }
        cw.j(this.xt, this.cw, mapNd, dRh);
        com.bytedance.sdk.openadsdk.core.a.j.j().r();
        rn.j(this.xt.ae());
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.draw.xt
    public r qv() {
        r rVarJ = ln.j(1, this.xt);
        rVarJ.xt(this.xt.fs());
        rVarJ.xt(100);
        rVarJ.cw(100);
        rVarJ.cw(this.xt.os());
        rVarJ.xt(this.r);
        if (oq.j(this.xt)) {
            rVarJ.j(true);
        }
        return rVarJ;
    }
}
