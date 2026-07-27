package com.bytedance.sdk.openadsdk.az;

import com.efs.sdk.base.core.util.NetworkUtil;
import com.taobao.accs.utl.UtilityImpl;

/* JADX INFO: loaded from: classes3.dex */
public enum r {
    TYPE_2G(NetworkUtil.NETWORK_CLASS_2G),
    TYPE_3G(NetworkUtil.NETWORK_CLASS_3G),
    TYPE_4G(NetworkUtil.NETWORK_CLASS_4G),
    TYPE_5G(NetworkUtil.NETWORK_CLASS_5G),
    TYPE_WIFI("wifi"),
    TYPE_MOBILE(UtilityImpl.NET_TYPE_MOBILE),
    TYPE_UNKNOWN("unknown");

    private String tl;

    r(String str) {
        this.tl = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.tl;
    }
}
