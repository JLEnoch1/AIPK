package xyz.adscope.amps.ad.unified.inter;

import xyz.adscope.amps.ad.unified.AMPSUnifiedNativeAdError;

/* JADX INFO: loaded from: classes6.dex */
public interface AMPSUnifiedVideoListener {
    void onVideoClicked();

    void onVideoCompleted();

    void onVideoError(AMPSUnifiedNativeAdError aMPSUnifiedNativeAdError);

    void onVideoInit();

    void onVideoLoaded(int i);

    void onVideoLoading();

    void onVideoPause();

    void onVideoReady();

    void onVideoResume();

    void onVideoStart();

    void onVideoStop();
}
