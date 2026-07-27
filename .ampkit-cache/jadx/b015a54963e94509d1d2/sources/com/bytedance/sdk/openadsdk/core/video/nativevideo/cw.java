package com.bytedance.sdk.openadsdk.core.video.nativevideo;

import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.core.tj.n;

/* JADX INFO: loaded from: classes3.dex */
public class cw extends r {
    public cw(Context context, ViewGroup viewGroup, n nVar, String str, boolean z, boolean z2, boolean z3) {
        super(context, viewGroup, nVar, str, z, z2, z3);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.r
    public void j(int i, int i2) {
        super.j(i, i2);
        m mVar = this.up;
        if (mVar == null || i <= 0 || i2 <= 0) {
            return;
        }
        mVar.cw(i, i2);
        this.up.j(i, i2);
        xt(-1, -1);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.r
    protected com.bykv.vk.openvk.component.video.api.renderview.xt v() {
        m mVar = this.up;
        if (mVar != null) {
            return mVar.i();
        }
        return null;
    }
}
