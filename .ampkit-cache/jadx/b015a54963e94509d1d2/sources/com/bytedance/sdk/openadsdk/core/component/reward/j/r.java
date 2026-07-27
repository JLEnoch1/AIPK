package com.bytedance.sdk.openadsdk.core.component.reward.j;

import com.bytedance.sdk.openadsdk.core.tj.tl;
import com.bytedance.sdk.openadsdk.core.v;

/* JADX INFO: loaded from: classes3.dex */
public class r {
    private static final com.bytedance.sdk.openadsdk.core.up.cw.j j = new com.bytedance.sdk.openadsdk.core.up.cw.xt(7);
    private static final com.bytedance.sdk.openadsdk.core.up.cw.j xt = new com.bytedance.sdk.openadsdk.core.up.cw.xt(8);
    private static final com.bytedance.sdk.openadsdk.core.up.cw.j cw = new com.bytedance.sdk.openadsdk.core.up.cw.up(7);
    private static final com.bytedance.sdk.openadsdk.core.up.cw.j r = new com.bytedance.sdk.openadsdk.core.up.cw.up(8);
    private static final com.bytedance.sdk.openadsdk.core.up.cw.j up = new com.bytedance.sdk.openadsdk.core.up.cw.r(7);
    private static final com.bytedance.sdk.openadsdk.core.up.cw.j m = new com.bytedance.sdk.openadsdk.core.up.cw.r(8);
    private static final com.bytedance.sdk.openadsdk.core.up.cw.j ae = new com.bytedance.sdk.openadsdk.core.up.cw.cw(7);
    private static final com.bytedance.sdk.openadsdk.core.up.cw.j tl = new com.bytedance.sdk.openadsdk.core.up.cw.cw(8);

    public static int j(boolean z) {
        tl.j jVarJ = z ? tl.j() : tl.xt();
        if (!jVarJ.ae() || !v.xt().vm()) {
            return -1;
        }
        int iR = jVarJ.r();
        if (iR < 0 || iR == 2 || iR > 4) {
            return 1;
        }
        return iR;
    }

    public static com.bytedance.sdk.openadsdk.core.up.cw.j j(boolean z, boolean z2) {
        if (z2) {
            return z ? ae : tl;
        }
        int iJ = j(z);
        return iJ != -1 ? iJ != 0 ? iJ != 3 ? z ? cw : r : z ? up : m : z ? j : xt : z ? ae : tl;
    }
}
