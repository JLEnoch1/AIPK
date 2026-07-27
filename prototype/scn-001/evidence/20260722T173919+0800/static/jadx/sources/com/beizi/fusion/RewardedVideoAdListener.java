package com.beizi.fusion;

/* JADX INFO: loaded from: classes2.dex */
public interface RewardedVideoAdListener extends a {
    void onRewarded();

    void onRewardedVideoAdClosed();

    void onRewardedVideoAdFailedToLoad(int i);

    void onRewardedVideoAdLoaded();

    void onRewardedVideoAdShown();

    void onRewardedVideoClick();

    void onRewardedVideoComplete();
}
