package com.bytedance.sdk.openadsdk.mediation.custom;

import com.bykv.vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.bykv.vk.openvk.api.proto.ValueSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class MediationCustomServiceConfig {
    private int cw;
    private String j;
    private Map<String, Object> m = new HashMap();
    private int r;
    private String up;
    private String xt;

    public MediationCustomServiceConfig(String str, String str2, int i, int i2, String str3) {
        this.j = str;
        this.xt = str2;
        this.cw = i;
        this.r = i2;
        this.up = str3;
    }

    public String getADNNetworkName() {
        return this.j;
    }

    public String getADNNetworkSlotId() {
        return this.xt;
    }

    public int getAdStyleType() {
        return this.cw;
    }

    public String getCustomAdapterJson() {
        return this.up;
    }

    public Map<String, Object> getExtraData() {
        return this.m;
    }

    public int getSubAdtype() {
        return this.r;
    }

    public String toString() {
        return "MediationCustomServiceConfig{mADNNetworkName='" + this.j + "', mADNNetworkSlotId='" + this.xt + "', mAdStyleType=" + this.cw + ", mSubAdtype=" + this.r + ", mCustomAdapterJson='" + this.up + "'}";
    }

    public MediationCustomServiceConfig(ValueSet valueSet) {
        if (valueSet != null) {
            this.j = valueSet.stringValue(AVMDLDataLoader.KeyIsLiveGetPlayCacheSec);
            this.xt = valueSet.stringValue(2);
            this.cw = valueSet.intValue(AVMDLDataLoader.KeyIsLiveMaxTrySwitchP2pTimes);
            this.r = valueSet.intValue(8094);
            this.up = valueSet.stringValue(8547);
            Map<? extends String, ? extends Object> map = (Map) valueSet.objectValue(8075, Map.class);
            if (map == null || map.size() <= 0) {
                return;
            }
            this.m.putAll(map);
        }
    }
}
