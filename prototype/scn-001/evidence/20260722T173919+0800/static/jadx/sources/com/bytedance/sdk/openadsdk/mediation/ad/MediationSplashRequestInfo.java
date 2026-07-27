package com.bytedance.sdk.openadsdk.mediation.ad;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public abstract class MediationSplashRequestInfo implements IMediationSplashRequestInfo {
    private String cw;
    private String j;
    private String r;
    private String xt;

    public MediationSplashRequestInfo(String str, String str2, String str3, String str4) {
        this.j = str;
        this.xt = str2;
        this.cw = str3;
        this.r = str4;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.IMediationSplashRequestInfo
    @Nullable
    public String getAdnName() {
        return this.j;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.IMediationSplashRequestInfo
    @Nullable
    public String getAdnSlotId() {
        return this.xt;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.IMediationSplashRequestInfo
    @Nullable
    public String getAppId() {
        return this.cw;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.IMediationSplashRequestInfo
    @Nullable
    public String getAppkey() {
        return this.r;
    }
}
