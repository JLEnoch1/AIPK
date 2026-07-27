package xyz.adscope.amps.ad.interstitial.adapter;

import xyz.adscope.amps.inner.AMPSBaseAdAdapterListener;

/* JADX INFO: loaded from: classes6.dex */
public interface AMPSInterstitialAdAdapterListener<T> extends AMPSBaseAdAdapterListener {
    void onSkippedAd();

    void onVideoPlayEnd();

    void onVideoPlayStart();
}
