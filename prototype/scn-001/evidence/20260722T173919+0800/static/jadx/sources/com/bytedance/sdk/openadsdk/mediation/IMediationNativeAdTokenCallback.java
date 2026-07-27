package com.bytedance.sdk.openadsdk.mediation;

/* JADX INFO: loaded from: classes3.dex */
public interface IMediationNativeAdTokenCallback {
    void onAdTokenLoaded(String str, IMediationNativeTokenInfo iMediationNativeTokenInfo);

    void onAdTokenLoadedFail(int i, String str);
}
