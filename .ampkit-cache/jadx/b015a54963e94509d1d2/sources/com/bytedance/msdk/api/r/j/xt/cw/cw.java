package com.bytedance.msdk.api.r.j.xt.cw;

import android.util.SparseArray;
import com.bykv.vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.bytedance.sdk.openadsdk.i.r;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class cw {
    private final int cw;
    private final String j;
    private final int r;
    private final String up;
    private final String xt;

    public cw(String str, String str2, int i, int i2, String str3) {
        this.j = str;
        this.xt = str2;
        this.cw = i;
        this.r = i2;
        this.up = str3;
    }

    public SparseArray<Object> j() {
        r rVarJ = r.j();
        rVarJ.j(AVMDLDataLoader.KeyIsLiveGetPlayCacheSec, this.j);
        rVarJ.j(2, this.xt);
        rVarJ.j(AVMDLDataLoader.KeyIsLiveMaxTrySwitchP2pTimes, Integer.valueOf(this.cw));
        rVarJ.j(8094, Integer.valueOf(this.r));
        rVarJ.j(8547, this.up);
        if (com.bytedance.msdk.core.j.qv().z() != null) {
            HashMap map = new HashMap();
            map.put("live_ad_custom_config", com.bytedance.msdk.core.j.qv().z());
            rVarJ.j(8075, map);
        }
        return rVarJ.xt();
    }

    public int xt() {
        return this.cw;
    }
}
