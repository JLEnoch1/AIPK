package com.beizi.fusion;

/* JADX INFO: loaded from: classes2.dex */
public interface AdListener extends a {
    void onAdClicked();

    void onAdClosed();

    void onAdFailedToLoad(int i);

    void onAdLoaded();

    void onAdShown();

    void onAdTick(long j);
}
